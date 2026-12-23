# Assignment 8 — Daraz Playwright UI Automation

Playwright end-to-end automation for Daraz Pakistan using Node.js and a Page Object Model. The test covers homepage loading, an electronics search, brand and PKR price filters, product result counting, a product detail page, and the selected product's free-shipping indicator when offered.

## Setup and run

```powershell
npm ci
npx playwright install chromium
npm test
```

For a visible browser run use `npm run test:headed`. Open the latest HTML report with `npm run report`.

## Project layout

- `playwright.config.js` — Chromium, locale, retries, trace, screenshot, and reporters.
- `pages/DarazPage.js` — reusable homepage, search, filtering, and product page actions.
- `tests/daraz.spec.js` — end-to-end scenario and assertions.
- `playwright-report/` and `test-results/` — generated locally and ignored by Git.

Daraz is a live storefront; product availability, brands, and free-shipping eligibility can change. The test selects the first available brand and first matching product at run time. Free shipping is checked and reported for that product, and asserted visible when the offer is present.
