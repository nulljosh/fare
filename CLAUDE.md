# Fare

Compass Card balance app. `apple/` (SwiftUI, iOS and Mac), `android/`, `linux/` (GTK), `fare.py` (CLI, TUI, web),
`shared/` (the page readers and the feature list every port uses), `brand/`.

## Rules
- compasscard.ca sits behind Imperva. Never script past its check and never hit it with plain HTTP clients
  (curl gets a challenge page and may make the check appear for the owner). Read through a real browser session.
- A feature in `shared/features.json` may `tap` only to open a flow. Anything that acts at once is `show`
  (scrolled to). Never click confirm, remove, report or replace from code. `test.mjs` checks this.
- Reading the balance never opens a Safari window or tab; only a click does. Test with made-up data, not live Safari.
- This repo is public: made-up balances and dates only, no card digits, no screenshots of the real account.
- Plain wrappers on Android and Linux, not KMP: there is nothing to share but `shared/`.

## Screenshots
- Apple: debug builds take `-fixture` (made-up card, the site is never read), `-low`, `-light`, `-dark`.
- Linux `--fixture`, Android `--ez fixture true`. `.github/workflows/ci.yml` shoots and records all three.
- README GIFs (`docs/`) are the light, low, dark shots from the `fare-apple` CI artifact, crossfaded with ffmpeg.
  `mac.gif` is a local debug build opened with `open -g -n Fare.app --args -ApplePersistenceIgnoreState YES -fixture -low -light`
  and shot with `screencapture -o -l <window>`. Keep that flag order, or no window opens.

## Website
`./deploy.sh` publishes `web/` to fare.jaybulb.com (a Cloudflare Worker with static assets, `wrangler.jsonc`).
