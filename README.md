<!--
  Owner:   Blind Art
  Created: 2026-12-14 09:20:00 CST (America/Chicago)
  File:    README.md (main project overview)
-->

# Assets Alert

**Owner:** Blind Art
**Status:** ACTIVE
**Organized:** December 14, 2026

Assets Alert keeps track of Bitcoin, crypto and stock prices and sounds a loud alarm when a price hits the target you set. It also has a website and a collection of mouse NFTs (digital collectibles).

## Features

- Price alerts for crypto (from CoinGecko) and stocks (from Twelve Data)
- An escalating alarm that is hard to sleep through, with a full-screen Stop button
- Custom alert sounds
- A dark look with a mouse mascot splash screen
- A website with a home page, a working web version of the app, an NFT showcase, a "Get Your NFT" page and an admin page for minting NFTs
- Seven mouse NFTs: A1 Skater, A2 Beta Tester, A3 Casual, A4 Business, M1 3D Glasses, M2 Miner, S1 Rapper

## Folder map

| Folder | What is inside |
|---|---|
| `source/android/AssetsAlert` | The Android app code. This is the version that built successfully. |
| `source/web` | Website pages: home page, web app, NFT showcase, admin page |
| `source/blockchain` | The NFT smart contract (complete copy) and its verification pages. See PROJECT_NOTES.txt about the mint mismatch with admin.html. |
| `assets/images/nft` | The seven NFT mouse pictures |
| `assets/images/branding` | Assets Alert logo, Blind Art logo, splash screen |
| `assets/animations` | Animated emotes (A1 Skater, S1 Rapper) |
| `assets/video` | A1 Skater Mouse video |
| `assets/nft_metadata` | NFT data files (by code, and by token number) |
| `documentation` | About This App, privacy policy, NFT collection guide, old build log |
| `configuration` | Empty for now |
| `scripts` | `build_web_site.sh` builds the website folder; `get_build_error.sh` fetches build errors |
| `.github/workflows` | Automatic jobs: build the APK, and publish the website to the gh-pages branch |
| `builds/apk` | Put finished APK files here |
| `builds/web_site` | `build_web_site.sh` puts the finished website here |
| `backups` | Put ZIP backups here |
| `archives` | Old versions kept for safety. You don't need them to work on the project. |

**Everything for Assets Alert is in this one repository.** The website at https://blin-arttina.github.io/Assets is built automatically from this branch onto the `gh-pages` branch.

Other files at the top: `USER_GUIDE.txt` (how to use things), `PROJECT_NOTES.txt` (the file check report and to-do list), and `project_metadata.json` (owner and dates).

## Credits

This project uses software and services made by others. Thank you to:

- **Android Jetpack** (Compose, Material 3, Room, DataStore, Navigation, Lifecycle, Core Splashscreen) by Google: https://github.com/androidx/androidx
- **Retrofit** by Square: https://github.com/square/retrofit
- **OkHttp** by Square: https://github.com/square/okhttp
- **Gson** by Google (used through Retrofit's converter): https://github.com/google/gson
- **ethers.js** by Richard Moore, used on the admin page: https://github.com/ethers-io/ethers.js
- **CoinGecko API**, for crypto prices: https://github.com/coingecko
- **Twelve Data API**, for stock prices: https://github.com/twelvedata
- **GitHub Actions** setup steps (checkout, setup-java, setup-gradle): https://github.com/actions and https://github.com/gradle/actions

---
© Blind Art. All rights reserved.
