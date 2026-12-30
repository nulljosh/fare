#!/bin/sh
# Publish the landing page to fare.jaybulb.com. It borrows three files from the app, so it stays in step.
set -e
cd "$(dirname "$0")"
rm -rf dist && mkdir dist
cp web/index.html brand/tokens.css icon.svg shared/features.json dist/
npx -y wrangler@4 deploy
