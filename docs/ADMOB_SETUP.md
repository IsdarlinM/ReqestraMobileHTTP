# Android advertising setup

Reqestra 3.5.1 (version code 10) includes Google Mobile Ads 25.5.0 and UMP 4.0.0.
Debug uses Google's sample application and banner IDs; release uses the owner's AdMob IDs.
Only request ads after UMP permits them; privacy choices are available in About & Help when required.
One adaptive banner is restricted to Collections, History, Plugins and About, not request editors,
sessions, responses, discovery, automation or HTML previews. No workspace data is passed to ad requests.
PayPal donations remain unchanged. Ads do not unlock or block functionality.

Before distribution:
- Link the production package `com.imaria.reqestra` in AdMob and Google Play, not the former package `com.imr.reqestra`.
- In AdMob Privacy & messaging, configure applicable consent messages (European regulations and US states).
- Enter the public [Privacy Policy](../PRIVACY_POLICY.md) URL in Play Console and AdMob; verify access without signing in. The app links to it from About & Help.
- Serve web/app-ads.txt at the root of the developer website; confirm the exact line in AdMob.
- Link the developer website in Play Console and complete AdMob verification and app readiness review.
- In Play Console declare ads, advertising ID (check merged release manifest), and Data safety accurately.
  Google SDK collects IP address, interactions, diagnostics and device/account identifiers for advertising,
  analytics and fraud prevention. Do not claim that the entire app collects no data.
- Run debug/release tests, lint, bundle build and device tests; register test devices for release testing.
  Never click live ads or generate artificial impressions. Check consent rejection, offline, small
  displays, landscape, lifecycle and navigation. Verify SDK/manifest on the actual signed release.
- If version code 10 has already been uploaded, increment the code for the replacement AAB.

Official guidance:
https://developers.google.com/admob/android/quick-start
https://developers.google.com/admob/android/privacy
https://developers.google.com/admob/android/privacy/play-data-disclosure
https://support.google.com/admob/answer/9363762
