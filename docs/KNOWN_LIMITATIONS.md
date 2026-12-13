# SALATI V7 — Known Limitations (`docs/KNOWN_LIMITATIONS.md`)

1. **Smart Hifz (`صديقي الحافظ`) — No Tajweed Evaluation**: Uses Android `SpeechRecognizer` (`ar-SA`) plus word-level normalized Arabic matching against verified offline Surah verses. It detects omitted or substituted words only; it does **not** evaluate Tajweed rules, Makharij, or Ghunnah, and requires a qualified teacher for recitation certification.
2. **Virtual Hajj & Umrah (`الحج والعمرة الافتراضية`)**: Interactive 3D-perspective Canvas simulation designed for ordinary Android touchscreens. It is an educational guide—not a VR headset application and not a substitute for performing actual rituals.
3. **Tawaf & Sa'i Motion Sensing (`رفيق الطواف والسعي الذكي`)**: Phone step/motion sensors can be affected by crowds, stops, or pocket placement. Therefore, the app clearly separates suspected vs. confirmed rounds and provides instant manual `+1`, `-1`, and confirmation controls.
4. **Offline Private Dua Map (`دعائي على الخريطة`)**: Uses a lightweight offline coordinate Canvas map rather than cloud map tiles so user locations remain 100% private and zero-tracking on device.
5. **Offline Sandbox Build Verification**: APK compilation and physical hardware sensor/speech/video tests were not executed inside the offline VM and must be verified on Klencod IDE / Android Studio and a physical Android device.
6. **Optional On-Device Neural LLM**: Local Verified Islamic Knowledge Base works immediately offline; neural LLM inference requires the user to import or download a compatible `.task` model file.
