#!/bin/sh
# Publish the landing page to fare.jaybulb.com.
set -e
cd "$(dirname "$0")"
out=$(mktemp -d)
cp web/index.html brand/tokens.css icon.svg shared/features.json "$out"
npx -y wrangler@4 pages deploy "$out" --project-name fare --branch main
