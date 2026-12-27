# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [0.2.1] - 2026-12-27

### Added
- 2 Turkish sources from upstream: 'OkuScans' (`versionCode = 0`, uses the `duckscans` theme) and 'OkuToon' (`versionCode = 1`).
- 15 new multisrc themes from upstream: `balcony`, `blossomscans`, `ddtoon`, `fastscan`, `golgebahcesi`, `hentaireadio`, `holytema`, `kairatoon`, `lezhincomics`, `qtcms`, `qwikkomik`, `spoilerplus`, `vivicomi`, `yomiko`, `zonatmo`.

### Changed
- Project base updated from [Commit 0cafb09](https://github.com/keiyoushi/extensions-source/commit/0cafb090e6b8a3721f7859b9a128f1164eb1a6dd) to [Commit b7e8d35](https://github.com/keiyoushi/extensions-source/commit/b7e8d357b1ede708f592bac9c6256c49302af900).
- 'Gölge Bahçesi' now uses the `golgebahcesi` theme.
- Extension icons in the repository index now use the xxxhdpi versions.
- All version codes set to (previous value + 1).

---

## [0.2.0] - 2026-12-16

### Added
- 34 Turkish sources from upstream: 'AeroToon', 'AesirScans', 'Ailura Scans', 'Amanga Planet', 'Duck Scans', 'Eski Mangalar', 'Hattori Scans', 'KazeScans', 'Koreli Manga', 'Limon Manga', 'Manga Bahçesi', 'Manga Diyarı', 'Manga Kulesi', 'Manga Kütüphanem', 'Manga Portalı', 'Manga Ruhu', 'Manga Tepesi', 'MangaciX', 'MangaMAC', 'MangaWT', 'Merlin Manga', 'Nemesis scans', 'OtakuAngel', 'Paradox Scans', 'Piescans', 'Saç Güzellik', 'Seitoon', 'Shadow Çeviri', 'Slept Manga', 'TonizuToon', 'Toontaku', 'Türkçe Manga Oku', 'WebtoonOku', 'Ücra Çizgi Roman'.
- 27 English sources from upstream: 'AllManga', 'Aqua Manga', 'Arven Scans', 'BatCave', 'Comix', 'DC Universe Infinite', 'Digital Comic Museum', 'Flame Comics', 'Hive Scans', 'Kayn Scans', 'Mangabat', 'Mangakakalot', 'Manganato', 'Raven Scans', 'Read Attack on Titan Shingeki no Kyojin Manga', 'Read Black Clover Manga Online', 'Read Horimiya Online', 'Read Jujutsu Kaisen Manga Online', 'Read Solo Leveling Manga Manhwa Online', 'Read The Beginning After The End Manga Online', 'Read Tokyo Ghoul Re & Tokyo Ghoul Manga Online', 'Rolia Scan', 'Tapas', 'Tower Of God Manga Online', 'VIZ', 'Webnex', 'Weeb Central'.
- 4 multi-language sources from upstream: 'Cubari', 'GlobalComix', 'MangaFire', 'Webtoons.com'.
- New sources start at `versionCode = 1` without a theme and `versionCode = 0` with a theme. 'MangaWT', 'Shadow Çeviri' and 'Türkçe Manga Oku' were in this repository before, so their version codes continue from (previous value + 1).

### Changed
- Project base updated from [Commit bc30019](https://github.com/keiyoushi/extensions-source/commit/bc300198a7746b21bcf43040da41cfcd7421e1c1) to [Commit 0cafb09](https://github.com/keiyoushi/extensions-source/commit/0cafb090e6b8a3721f7859b9a128f1164eb1a6dd).
- Extensions are now built against extensions-lib 1.6 with the new `keiyoushi { }` build DSL.
- The extension repository now publishes `index.pb` and `index.json`; APK and JAR files are uploaded as GitHub releases. The repository link changed from `index.min.json` to `index.pb`.
- CI workflow and scripts replaced with upstream's (`publish-repo.py`, `find-base-sha.py`, `cleanup-releases.py`), adapted to this repository.
- 'Vortex Scans' moved from `src/en/arvenscans` to `src/en/vortexscans` (package name unchanged).
- All version codes set to (previous value + 1).
- `lib/` and `lib-multisrc/` now mirror upstream completely, including themes not used by any extension. Only extensions under `src/` are curated. Newly added themes start at `baseVersionCode = 1`.

### Removed
- Sources removed upstream: 'Asura Scans TR', 'Manga Şehri', 'Manga Şehri.net', 'Rüya Manga.net' (site down) and 'MangaGezgini' (site redirects to another site).
- Libraries and multisrc themes no longer present upstream (`cookieinterceptor`, `cryptoaes`, `randomua`, `seedrandom`, `zipinterceptor`; `comicaso`, `gmanga`, `gravureblogger`, `hotcomics`, `lectormoe`, `madtheme`, `paprika`, `peachscan`, `scanr`, `spicytheme`, `stalkercms`, `yuyu`).

---

## [0.1.5] - 2026-05-23

### Changed
- Project base updated from [Commit c1ab5ad](https://github.com/keiyoushi/extensions-source/commit/c1ab5ad10b21980c6b02e171ff83e9bcf3e14055) to [Commit bc30019](https://github.com/keiyoushi/extensions-source/commit/bc300198a7746b21bcf43040da41cfcd7421e1c1).

---

## [0.1.4] - 2025-12-03

### Changed
- Project base updated from [Commit 6c39204](https://github.com/keiyoushi/extensions-source/commit/6c39204da7ce110edd1ae6a6e6ee2fffa7663cf0) to [Commit c1ab5ad](https://github.com/keiyoushi/extensions-source/commit/c1ab5ad10b21980c6b02e171ff83e9bcf3e14055).

---

## [0.1.3] - 2025-10-04

### Changed
- Project base updated from [Commit 4d438ee](https://github.com/keiyoushi/extensions-source/commit/4d438eef72516e6979c02325673445842985a8a6) to [Commit 6c39204](https://github.com/keiyoushi/extensions-source/commit/6c39204da7ce110edd1ae6a6e6ee2fffa7663cf0).

---

## [0.1.2] - 2025-09-24

### Changed
- Project base updated from [Commit f0140a5](https://github.com/keiyoushi/extensions-source/commit/f0140a544ce2aca09cad9e80c20b5ccd8a37a7d2) to [Commit 4d438ee](https://github.com/keiyoushi/extensions-source/commit/4d438eef72516e6979c02325673445842985a8a6).

---

## [0.1.1] - 2025-09-03

### Added
- CHANGELOG file added
- Issue templates added

### Changed
- Project base updated from [Commit 3c66237](https://github.com/keiyoushi/extensions-source/commit/3c662379768450a6d6e8f6cc34fc7104a37bc49e) to [Commit f0140a5](https://github.com/keiyoushi/extensions-source/commit/f0140a544ce2aca09cad9e80c20b5ccd8a37a7d2).
- Updated the README file.

---

## [0.1.0] - 2025-09-01

### Changed
- The 'UzayManga' source is now fully functional.

---

## [0.0.5] - 2025-08-31

### Changed
- Started rewriting the 'UzayManga' source code from scratch, now based on the 'mangathemesia' multi-source.

---

## [0.0.4] - 2025-08-30

### Changed
- Build workflow updated to use the old script again.
- Updated the CDN url of the 'UzayManga' source.
- All 'baseVersionCode' values have been updated to 1, and all 'overrideVersionCode' values have been set to 0.

---

## [0.0.3] - 2025-08-30

### Added
- Added a Python script that builds all extension sources in the project.

### Changed
- Build workflow updated to use the new script.
- Updated nx fallback-sha in the build workflow.

---

## [0.0.2] - 2025-08-30

### Changed
- Many files under the .github folder were modified.

### Removed
- Many extension sources were removed; only selected sources were kept in the all, en, and tr folders.
- Many files under the .github folder were removed.

---

## [0.0.1] - 2025-08-30

### Added
- Initial project structure and setup
- Repository created from [Commit 3c66237](https://github.com/keiyoushi/extensions-source/commit/3c662379768450a6d6e8f6cc34fc7104a37bc49e)
