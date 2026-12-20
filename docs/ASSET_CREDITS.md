# Third-party illustration and asset credits

Budget is based on Mizani. These credits cover third-party artwork inherited from the upstream
project and the replacement Budget graphics. Upstream Mizani logos, demo screenshots, the banner
and the Google Play badge were removed and are not part of this repository.

## App illustrations (Storyset)

The app includes Storyset SVG illustrations from Freepik Company. Attribution is grouped under
**Settings > About & privacy > Third-party notices**, where the app credits **Illustrations by
Storyset (storyset.com), Freepik Company**.

Storyset's [FAQ](https://storyset.com/faqs) requires attribution when free illustrations are used.
Its [Terms of Use](https://storyset.com/terms) restrict transferring, sublicensing, or reselling the
artwork. Keep the Storyset credit in the app's user-accessible Third-party notices, do not
distribute the illustrations as standalone assets, and confirm that embedding them in the intended
app distribution is covered by the license applicable to the original downloads. Retain the
download and license evidence.

| Local asset | Storyset source | App use | Adjustments |
| --- | --- | --- | --- |
| `app/src/main/assets/storyset/finance_cuate.svg` | [Finance, Cuate](https://storyset.com/illustration/finance/cuate) | Onboarding, home empty-ledger hero | Recolored gold accent `#FFC727` to Budget gold `#E8BF6A`; adapted the character skin tone to `#9B5E49`. |
| `app/src/main/assets/storyset/financial_data_cuate.svg` | [Financial data, Cuate](https://storyset.com/illustration/financial-data/cuate) | Onboarding, Insights and Recurring empty states | Recolored gold accent `#FFC727` to Budget gold `#E8BF6A`. |
| `app/src/main/assets/storyset/saving_money_cuate.svg` | [Saving money, Cuate](https://storyset.com/illustration/saving-money/cuate) | Final onboarding step | No changes. |

The app renders these illustrations from local assets and does not fetch them at runtime.

## Website photography

The website hero uses a crop of [Ninthgrid's Lagos smartphone portrait on Pexels](https://www.pexels.com/photo/portrait-of-a-happy-woman-in-lagos-using-smartphone-30689110/).
The offline section uses a crop of [Arina Krasnikova's journal-and-phone photograph](https://www.pexels.com/photo/a-woman-taking-notes-while-reading-on-her-smartphone-7005415/).
Both photos are listed as free to use on Pexels and are credited here as a courtesy. The site serves
optimized WebP crops from `website/public/assets/product/`, with local JPEG fallbacks. See the
[Pexels license](https://www.pexels.com/license/) for current terms.

## Budget replacement graphics

The following assets were created for this fork so that no upstream Mizani branding or unrelated
store listing is reused:

- App launcher icons, splash mark, in-app mark and notification icon use a new “B” mark.
- `website/public/assets/budget-logo.png`, `docs/brand/budget-logo.png` and
  `docs/brand/budget-banner.png` use the new Budget mark and wordmark.
- `website/public/assets/budget-social-preview.jpg` is a new 1200 × 630 share image.
- `website/public/assets/product/record-600.*`, `wallets-600.*`, `insights-600.*`, `home-600.webp`,
  `home-360.webp` and the files under `website/public/assets/app-screens/` are simple stylised
  mockups. They do not show real user data and are not screenshots of a released build.

The upstream project's asset provenance is recorded in the Mizani repository history. The website
loads images, fonts and scripts locally and makes no third-party image requests at runtime.
