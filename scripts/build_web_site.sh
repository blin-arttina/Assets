#!/bin/bash
# ============================================================
#  Assets Alert - Build the website folder
#  Owner:   Blind Art
#  Created: 2026-12-14 09:20:00 CST (America/Chicago)
#
#  What it does:
#    Gathers the web pages, pictures, video and NFT data files
#    into ONE flat folder: builds/web_site
#    That folder is exactly what goes on GitHub Pages
#    (the blin-arttina/Assets repository), because the web
#    pages and NFT data expect every file side by side.
#
#  How to run (Termux), from anywhere:
#    bash /path/to/Assets_Alert/scripts/build_web_site.sh
# ============================================================
set -e

# Find the project folder (the folder above this script)
PROJECT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$PROJECT/builds/web_site"

echo "Building website into: $OUT"
mkdir -p "$OUT"
# Clear old website files but keep the folder's README.txt note
find "$OUT" -mindepth 1 ! -name README.txt -delete

# Web pages
cp "$PROJECT"/source/web/*.html "$OUT/"

# Logos
cp "$PROJECT/assets/images/branding/assets_alert_logo.png" "$OUT/logo.png"
cp "$PROJECT/assets/images/branding/blind_art_logo.png"    "$OUT/blind_art.png"

# NFT pictures, named the way the pages and data files expect
NFT="$PROJECT/assets/images/nft"
cp "$NFT/A1_skater_mouse.png"     "$OUT/A1.png"
cp "$NFT/A2_beta_tester_mouse.png" "$OUT/A2.png"
cp "$NFT/A3_casual_mouse.png"     "$OUT/A3.png"
cp "$NFT/A4_business_mouse.png"   "$OUT/A4.png"
cp "$NFT/M1_3d_glasses_mouse.png" "$OUT/M1.png"
cp "$NFT/M2_miner_mouse.png"      "$OUT/M2.png"
cp "$NFT/S1_rapper_mouse.png"     "$OUT/S1.png"

# Animations and video
cp "$PROJECT/assets/animations/S1_rapper_mouse_emote.gif" "$OUT/S1.gif"
cp "$PROJECT/assets/animations/A1_skater_mouse_emote.gif" "$OUT/A1_emote.gif"
cp "$PROJECT/assets/video/A1_skater_mouse.mp4"            "$OUT/A1.mp4"

# NFT data files
cp "$PROJECT"/assets/nft_metadata/by_code/*.json     "$OUT/"
cp "$PROJECT"/assets/nft_metadata/by_token_id/*.json "$OUT/"

# Also keep the number names (1.json ... 7.json) the website always had,
# so an NFT contract that looks up "1.json" still finds its data
N=1
for CODE in A1 A2 A3 A4 M1 M2 S1; do
  cp "$OUT/$CODE.json" "$OUT/$N.json"
  N=$((N+1))
done

echo "Done. $(ls "$OUT" | wc -l) files are ready in builds/web_site"
