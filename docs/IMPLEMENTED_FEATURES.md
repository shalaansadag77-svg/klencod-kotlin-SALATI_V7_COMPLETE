# SALATI V7 — Implemented Features (`docs/IMPLEMENTED_FEATURES.md`)

## Part 1 — Fixed Core Features
1. **User-Selected Adhan Video (`AdhanActivity.kt`)**: `"اختيار فيديو المؤذن"` system file picker, live preview before saving, replace/delete, persistent URI permission across restarts, ~44% height 3D frame preserving aspect ratio, play/pause/mute, synchronized prayer title, elegant default fallback.
2. **Verse-by-Verse Quran Reader (`QuranScreen.kt`)**: Default individual verse cards with Surah + verse number pill, Uthmani text + diacritics, copy, share with reference, bookmark, Tafsir, audio playback with active highlight, font size, Light/Dark & distraction-free mode, optional Mushaf toggle.
3. **Varied Dhikr Notification Engine (`DhikrReminderReceiver.kt`, `DhikrReminderScheduler.kt`, `AdhkarScreens.kt`)**: 18 authentic verified Dhikr texts, strictly `"اذكر الله"` title (no app name), anti-consecutive-repeat, controlled randomization, quiet hours, daily limit, persisted 20-entry notification history.
4. **3D Islamic Green Redesign (`HomeScreen.kt`, `SalatiNavigation.kt`)**: Circular-countdown mosque hero card, glowing emerald active-prayer highlight bar, 4 elevated 3D-icon quick cards, V7 Advanced Hub carousel, floating emerald-pill bottom nav bar, zero gold hex codes.
5. **Accurate Qibla Compass (`QiblaCalculator.kt`, `CompassSensorManager.kt`, `QiblaScreen.kt`)**: Exact geodesic Kaaba bearing (`21.422487, 39.826206`), `GeomagneticField` declination, display-rotation `remapCoordinateSystem`, instant first-sample snap, unwrapped shortest-arc needle rotation, 4-metric readout, manual lat/lon & city entry, interference warning, recalibration button.

## Part 2 — 7 Major V7 Islamic Features
1. **رفيق الطواف والسعي الذكي (`TawafSaiScreen.kt`)**: 7-round Tawaf & 7-circuit Sa'i with motion/step sensor confidence indicator, suspected vs. confirmed rounds, manual +1/-1/confirm controls, pause/resume, saved progress, authentic general Duas + scholarly note.
2. **ختمة على مزاجك (`KhatmaPlannerScreen.kt`)**: Exact Madani Quran structure (`114` Surahs, `6,236` Ayahs, `604` pages), work/study schedule, rest days per week, multiple Khatma goals, compassionate catch-up recalculation.
3. **مصحف المشاعر (`QuranEmotionsScreen.kt`)**: 9 emotional states, each with 3 verified Quranic verses (Surah + Ayah), 1 authentic Hadith (source + grading), Dua, brief explanation, and compassionate mental-health disclaimer.
4. **الحج والعمرة الافتراضية (`VirtualHajjUmrahScreen.kt`)**: Interactive 3D-perspective Canvas simulation with orbit/zoom touch gestures on ordinary Android phones across 8 guided stages (Airport → Ihram → Hotel → Masjid al-Haram → Tawaf → Sa'i → Tahallul → Hajj), explicitly distinguished from VR hardware and actual rituals.
5. **دعائي على الخريطة (`DuaMapScreen.kt`)**: 100% local private personal Dua map with interactive coordinate pins, add/edit/delete/export, `"حذف جميع المواقع"` privacy wipe, zero background tracking, zero public publishing.
6. **صديقي الحافظ (`SmartHifzScreen.kt`)**: Microphone recitation companion (`SpeechRecognizer` `ar-SA` with `RECORD_AUDIO` runtime permission + manual input fallback), word-level comparison against verified offline Surah verses, omissions/substitutions highlight, First-Word Hint mode, daily goal tracking, and explicit honesty notice distinguishing textual matching from unsupported Tajweed evaluation.
7. **يومك مثل يوم النبي ﷺ (`DayWithProphetScreen.kt`)**: Prayer-period Seerah & Sunnah educational timeline (zero invented historical clock times), authentic Hadith + source + grading + practical daily Sunnah checklist.

## Part 3 — Additional V7 Tools & Preserved Modules
- **أدوات صلاتي الإضافية (`V7ExtrasScreen.kt`)**: Verified Islamic Knowledge Quiz, Hajj & Umrah Preparation Checklist, Private Charity & Good-Deed Tracker, Exportable Worship Summary Report.
- **Preserved Working Modules**: Prayer Times calculation engine, Adhan Foreground Service & Alarm scheduling, Hijri Calendar, Ramadan Mode, Tasbih, Asma ul Husna, Prayer Log, Unified Search, Independent local SALATI AI (`SalatiAiScreen.kt`).
