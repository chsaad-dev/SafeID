# SafeID Legal Pages (GitHub Pages)

This folder contains static, zero-dependency HTML legal documents for **SafeID** (`com.saaddev.safeid`) by **SaadDev Labs**:

- `index.html` — Hub linking to all three legal pages
- `privacy-policy.html` — Privacy Policy (paste this URL into Google Play Console)
- `terms.html` — Terms of Service
- `disclaimer.html` — Government non-affiliation & utility disclaimer

## Support Contact

All legal documents use `saaddevlabs@gmail.com` as the support contact email.

## Enable GitHub Pages

1. Commit and push the `/docs/` folder to your `main` branch on GitHub.
2. Open your repository **Settings → Pages**.
3. Under **Build and deployment → Source**, choose **Deploy from a branch**.
4. Select branch **`main`** and folder **`/docs`**, then click **Save**.
5. After 1–2 minutes, your live URLs will be:

- **Hub:** `https://chsaad-dev.github.io/SafeID/`
- **Privacy Policy (for Google Play Console):** `https://chsaad-dev.github.io/SafeID/privacy-policy.html`
- **Terms of Service:** `https://chsaad-dev.github.io/SafeID/terms.html`
- **Disclaimer:** `https://chsaad-dev.github.io/SafeID/disclaimer.html`

> If you rename your GitHub repository or use a custom domain, update `LEGAL_BASE_URL` in `LegalDocumentScreen.kt` to match.
