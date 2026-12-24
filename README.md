# Qur'an

The Qur'an for the Light Phone III, in Arabic with a choice of English translations and recitation.

<p align="center">
  <img src="screenshots/home.png" width="240" alt="The list of surahs, with Continue at Al-Faatiha 1:1">
  <img src="screenshots/reader.png" width="240" alt="Al-Faatiha in Arabic with the English translation">
  <img src="screenshots/juz.png" width="240" alt="The juz index">
</p>

- Uthmani Arabic text bundled with the tool, in the Amiri Quran typeface. Readable offline from the first launch.
- Tap **Settings → Translation** to switch between Marmaduke Pickthall (default) and Talal Itani (ClearQuran, Allah Edition). Both work offline. The reader, English search and bookmark previews use your saved choice.
- Recitation ayah by ayah: Alafasy, Husary, Minshawi, Abdul Basit, Sudais. The current ayah is highlighted and followed, playback continues with the screen off, and any ayah can be repeated for memorisation. Optionally continues into the next surah when one ends (off by default). Audio is cached as you listen.
- Continue where you left off: your place is saved as you read and as you listen, and RESUME takes you back to it.
- Juz index, bookmarks, and search in English or Arabic (Arabic search ignores diacritics).
- Show Arabic, English or both, in three Arabic text sizes.

## Privacy

No account, no tracking, no analytics, no ads. The text and translations are on the phone; the tool only goes online to stream recitation from `cdn.islamic.network` while you listen. Bookmarks and your reading position stay on the phone.

## Sources and licenses

The code is MIT licensed (see `LICENSE`). Bundled content keeps its own terms, detailed in `NOTICE`:

- Arabic text: [Tanzil Project](https://tanzil.net), Uthmani v1.1, CC BY 3.0, distributed verbatim with its copyright notice.
- English: Marmaduke Pickthall, *The Meaning of the Glorious Koran* (1930), public domain; Tanzil's digital edition, which lightly normalizes spelling and some wording (see `NOTICE`).
- [Clear Quran (Allah Edition)](https://blog.clearquran.com/download/). Translation by Talal Itani, [ClearQuran.com](https://clearquran.com). Distributed unchanged under [CC BY-ND 4.0](https://creativecommons.org/licenses/by-nd/4.0/).
- Font: [Amiri Quran](https://github.com/aliftype/amiri), SIL Open Font License 1.1 (`tool/src/main/assets/OFL-AmiriQuran.txt`).
- Surah names: [alquran.cloud](https://alquran.cloud).
- Recitation: streamed from the Islamic Network CDN, not bundled; recordings belong to the reciters, licensed to Islamic Network for free non-commercial use.

## Build

To build it yourself, copy `tool/` into a checkout of [light-sdk](https://github.com/lightphone/light-sdk) and run `./gradlew :tool:assembleRelease`.

---

More tools for the Light Phone III: [lp3.sevgjan.dev](https://lp3.sevgjan.dev)
