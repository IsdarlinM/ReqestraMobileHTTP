# Reqestra - HTTP & API Client — Privacy Policy

**Effective date and last updated:** December 4, 2026

**Application:** Reqestra - HTTP & API Client (Android package: `com.imaria.reqestra`).

This Privacy Policy explains how the Reqestra Android application, maintained by the developer of the [Reqestra project](https://github.com/IsdarlinM/ReqestraMobileHTTP), handles information. Reqestra is an HTTP and API development tool funded in part by advertising and optional contributions. It does not require a Reqestra account.

## 1. Information you provide and local storage

You may enter URLs, request parameters, HTTP headers, authentication credentials, cookies, request bodies, collections, environment variables and other API testing information. You may also receive response headers and bodies from the servers you contact.

Reqestra processes this information to perform the operations you initiate. Saved collections and environments, and sessions that you choose to persist, use local AES-GCM encryption with keys protected by Android Keystore. In-memory sessions are not intentionally persisted as sessions. Local history contains request metadata such as method, URL (with supported sensitive parameters redacted), status, duration and time; it does not store full request or response bodies, headers or cookies. History metadata and UI preferences are stored in app-private storage; not all local information is encrypted by the app.

Reqestra does not operate a central service that uploads or synchronizes your HTTP workspace. Do not enter personal or confidential information unless you have permission to process it.

## 2. Network requests and external destinations

When you send a request or start an authorized collection run or endpoint exploration, Reqestra transmits the request to the server you select, including any credentials or other information you include or authorize through your session settings. That server and network intermediaries may receive your IP address and request information and apply their own policies. Reqestra cannot control those parties' retention or use.

HTTPS is the secure default and certificates are validated in production. Unencrypted HTTP is available only through an explicit laboratory option. HTTP traffic may be intercepted or modified, so do not send confidential information using HTTP. User-directed requests are separate from advertising requests.

## 3. Advertising, consent and automatically processed information

The Android app integrates Google AdMob (Google Mobile Ads SDK) and Google's User Messaging Platform (UMP). Advertising and consent services may automatically collect or share:

- IP address, which can indicate approximate location;
- interactions with the app or ads, including launches, taps and ad views;
- diagnostic and performance information, including crash and startup information;
- device and account-related identifiers, including Android advertising ID and app set ID where applicable;
- consent and privacy-choice signals used to determine permitted advertising.

Google and applicable advertising partners use such information to deliver or personalize ads where permitted, measure performance, provide analytics, prevent fraud and maintain advertising services. Google may share information with its partners according to its own policies and applicable consent choices. Reqestra does not pass your API request contents, workspace credentials, cookies, tokens or response bodies to the advertising SDK as advertising data.

Reqestra uses UMP to request or update consent information and only requests ads when UMP indicates that ads may be requested. Where required, you can change your choices through **More → About & Help → Advertising privacy options**. Depending on your location and choices, ads may be personalized, non-personalized, limited or unavailable. You can also reset or delete your advertising ID in Android settings, where supported. Consent choices do not restrict the core HTTP client features.

For more information:
- [Google Privacy Policy](https://policies.google.com/privacy)
- [How Google uses information from sites or apps that use its services](https://policies.google.com/technologies/partner-sites)
- [Google Mobile Ads data disclosure](https://developers.google.com/admob/android/privacy/play-data-disclosure)
- [Google My Ad Center](https://myadcenter.google.com/)

## 4. Voluntary contributions and external links

Optional PayPal contributions open an external PayPal webpage. Reqestra does not collect payment card numbers, PayPal passwords, payment receipts or transaction confirmations through the app. Contributions do not unlock features. PayPal processes information under its [Privacy Statement](https://www.paypal.com/webapps/mpp/ua/privacy-full). Documentation, support and policy links open external websites, which have their own privacy practices.

## 5. Purposes, disclosure and legal grounds

Information is processed to provide requested HTTP functions, maintain selected local settings, manage consent, fund the app through advertising, measure advertising and prevent abuse. Where applicable, processing is based on providing the requested service, legitimate interests in security and maintaining the service, legal obligations or consent when required. The developer does not sell or share the user's saved API workspace for advertising. Google and its partners may process advertising data independently as described above, including sharing for advertising purposes under applicable privacy laws. Information may be disclosed when legally required. Third-party providers and user-selected servers may process data outside your country.

## 6. Security, retention and deletion

Persistent session secrets and saved workspace information are protected using Android Keystore-backed encryption; internal backups and device transfer are disabled in the app configuration. HTTPS protects encrypted requests in transit; explicit HTTP requests do not have that protection. Google's advertising SDK encrypts the user data it collects in transit. No security measure is absolute.

Saved workspace data remains on your device until you remove it or clear the app's storage. History is bounded to 50 entries and can be cleared in the app. Session cookies may expire; you may clear saved sessions from the Session screen. You can delete saved requests and environment variables using the relevant controls, or remove all app-local data through Android Settings → Apps → Reqestra → Storage → Clear storage. Uninstalling normally removes app-local data, but does not delete data held by external servers or Google. Clearing storage is irreversible.

Google and other external providers determine their own retention periods, subject to their policies and legal requirements. See [Google's data retention practices](https://policies.google.com/technologies/retention). For information processed by a server you choose, contact that server's operator. For advertising-related access or deletion requests, use Google's privacy controls or contact the provider. Support communications, if you choose to send them, are retained for as long as needed to respond and meet legal requirements; public GitHub posts may remain visible according to GitHub's policies.

## 7. Your privacy rights and choices

Depending on your jurisdiction, you may have rights to access, correct, delete or restrict processing of personal data, object to processing, withdraw consent, or request portability. You may also have rights to opt out of certain advertising-related sharing. Use the local deletion and advertising privacy controls described above and contact the developer for requests concerning information under the developer's control. For data held by Google, PayPal or user-selected servers, their own privacy request mechanisms apply. You may contact your applicable data protection authority.

## 8. Children's privacy

Reqestra is intended for developers and technical users, not directed at children under 13 or the applicable minimum age in their jurisdiction. The developer does not knowingly collect children's personal information. If you believe a child has provided personal information to the developer, contact us so we can address the matter.

## 9. Updates

This policy may be updated to reflect changes in the application, advertising services or applicable law. The date at the top identifies the current revision. Material changes will be communicated where required.

## 10. Privacy contact

For privacy questions or requests, contact the Reqestra developer via the [project's GitHub support page](https://github.com/IsdarlinM/ReqestraMobileHTTP/issues). Open a general privacy inquiry to request a private contact channel; do not post personal information, credentials, tokens or API data in public issues.
