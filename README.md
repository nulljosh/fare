<img src="icon.svg" width="80" alt="">

![version](https://img.shields.io/badge/version-1.0-005daa) ![license](https://img.shields.io/badge/license-MIT-005daa)

**[fare.jaybulb.com](https://fare.jaybulb.com)**

Your Compass Card balance at a glance, with the button that tops it up. Unofficial, not made by TransLink.

<img src="docs/mac.gif" width="419" alt="Fare on a Mac with a sample card: $12.40, then orange when it drops under $5, then dark mode">

<img src="docs/iphone.gif" height="480" alt="Fare on iPhone with a sample card: $12.40, then orange when it drops under $5, then dark mode"> <img src="docs/ipad.gif" height="480" alt="The same sample card on iPad">

## Features
- Shows your stored value big, with AutoLoad, pass and last tap.
- Add value, load a pass, AutoLoad, card usage and the rest of compasscard.ca are one click away. You confirm every payment on their site.
- On a Mac it never sees your password. It reads through the Safari you are already signed in to, and only opens a window when you click.

## Where it runs
| Where | How it gets your balance |
|---|---|
| Mac | A compasscard.ca tab in your signed-in Safari. Safari needs Settings, Developer, "Allow JavaScript from Apple Events" |
| iPhone, iPad | Sign in once inside the app |
| Android, Linux | The site inside the app, with the balance on top |
| `fare`, `fare tui`, `fare web`, `fare add` | The same Safari tab on a Mac. Elsewhere, the last balance the Linux app saw |

If the site asks you to tick "I am human", tick it. Fare does not try to get around that check, which is also why
there is no Joshua Tree version yet: its browser cannot pass it.

The Mac app is not sandboxed, because it asks Safari for the page, so it cannot go on the Mac App Store.

## Build
    cd apple && xcodegen generate                  # then open Fare.xcodeproj
    gradle -p android assembleDebug
    python3 linux/fare_gtk.py                      # python3-gi, GTK 4, WebKitGTK 6
    ln -s "$PWD/fare.py" ~/.local/bin/fare
    node test.mjs && python3 test_fare.py

![How it fits together](architecture.svg)
