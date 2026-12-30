# Fare

## The problem

Checking a Compass Card balance means opening compasscard.ca, ticking "I am human", signing in and finding the card. The one number you wanted is several steps away.

## What Fare does

It shows that number first. Below it are the things the site can do: add value, load a pass, AutoLoad, card usage, payment methods and help. Each opens on compasscard.ca, where you finish it yourself.

## How it reads the balance

There is no public API. Fare reads the same page you would.

- On a Mac, the app and the `fare` command ask your signed-in Safari to fetch the card page, using a Compass tab you already have open. Reading never opens a window. No password passes through Fare.
- On iPhone and iPad, the app has its own web view. You sign in once and it keeps the session for as long as the site allows.
- On Android and Linux, the site runs inside the app with the balance shown on top.

## Shared pieces

Three files in `shared/` hold everything the apps know about the site.

- `balance.js` finds the stored value in the page text.
- `card.js` finds the last tap, AutoLoad and pass.
- `features.json` lists each feature, its page and the control that opens it.

When the site changes, those files are what to fix.

## Rules it keeps

- The site's "I am human" check is yours to tick. Fare never works around it.
- Fare opens a flow and stops. It never presses a confirm, remove or report button.
- No server, no analytics, no account of its own.

## Limits

The site's layout can change without notice. A browser that cannot pass the site's check, such as the one in Joshua Tree, cannot run Fare.

## Status

Unofficial. Not made by TransLink.
