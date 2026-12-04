#!/usr/bin/env bash
# Build and sign the Reqestra Android App Bundle for Google Play.
set -Eeuo pipefail
umask 077
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"
VERSION=3.5.1
PACKAGE=com.imaria.reqestra
LOG="$HOME/reqestra-play-build.log"
DOWNLOADS="$HOME/storage/downloads"
KEYDIR="$HOME/.reqestra-signing"
DEFAULT_KEY="$KEYDIR/reqestra-upload.p12"
for cmd in java keytool jarsigner sha256sum; do command -v "$cmd" >/dev/null; done
grep -Fq 'applicationId = "com.imaria.reqestra"' app/build.gradle.kts
grep -Fq 'versionName = "3.5.1"' app/build.gradle.kts
grep -Fq 'versionCode = 10' app/build.gradle.kts
if [[ ! -d "$DOWNLOADS" ]]; then
  echo "Run termux-setup-storage first, or create ~/storage/downloads on your build host." >&2
  exit 1
fi
mkdir -p "$KEYDIR"
chmod 700 "$KEYDIR"
read -r -p "Upload keystore path [$DEFAULT_KEY]: " KEYSTORE
KEYSTORE="${KEYSTORE:-$DEFAULT_KEY}"
read -r -p "Key alias [reqestra-upload]: " ALIAS
ALIAS="${ALIAS:-reqestra-upload}"
if [[ ! -f "$KEYSTORE" ]]; then
  if [[ "$KEYSTORE" != "$DEFAULT_KEY" ]]; then echo "Existing keystore not found." >&2; exit 1; fi
  echo "Create a new upload key ONLY if no upload key has been registered for this Play app."
  read -r -p "Type CREATE to generate a new key: " CONFIRM
  [[ "$CONFIRM" == CREATE ]]
  keytool -genkeypair -keystore "$KEYSTORE" -storetype PKCS12 -alias "$ALIAS" -keyalg RSA -keysize 2048 -validity 10000
  chmod 600 "$KEYSTORE"
fi
keytool -list -keystore "$KEYSTORE" -alias "$ALIAS"
echo "=== Building and testing $PACKAGE ==="
AAB="$ROOT/app/build/outputs/bundle/release/app-release.aab"
rm -f -- "$AAB"
./gradlew --no-daemon --console=plain :app:testDebugUnitTest :app:testReleaseUnitTest :app:lintRelease :app:bundleRelease 2>&1 | tee "$LOG"
test -s "$AAB"
WORK="$(mktemp -d "$KEYDIR/build.XXXXXXXX")"
trap 'rm -rf -- "$WORK"' EXIT
SIGNED="$WORK/Reqestra-$VERSION-release.aab"
jarsigner -keystore "$KEYSTORE" -sigalg SHA256withRSA -digestalg SHA-256 -signedjar "$SIGNED" "$AAB" "$ALIAS"
LC_ALL=C jarsigner -verify "$SIGNED" | tee "$WORK/signature.txt"
grep -Fxq 'jar verified.' "$WORK/signature.txt"
if [[ -n "${BUNDLETOOL_JAR:-}" ]]; then
  java -jar "$BUNDLETOOL_JAR" validate --bundle="$SIGNED"
  ACTUAL="$(java -jar "$BUNDLETOOL_JAR" dump manifest --bundle="$SIGNED" --xpath=/manifest/@package)"
  [[ "$ACTUAL" == "$PACKAGE" ]]
else
  echo "Optional: set BUNDLETOOL_JAR to validate the bundle and its manifest before distribution."
fi
DEST="$DOWNLOADS/Reqestra-$VERSION-release.aab"
cp -- "$SIGNED" "$DEST.tmp"
mv -f -- "$DEST.tmp" "$DEST"
ls -lh -- "$DEST"
sha256sum -- "$DEST"
echo "Upload certificate:"
keytool -printcert -jarfile "$DEST"
echo "Signed AAB: $DEST"
echo "Keep the upload key and password private; compare its certificate to Play Console if already registered."
