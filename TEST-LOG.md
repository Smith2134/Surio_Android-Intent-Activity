# TODO 12 · Test Log and Reflection

Name: Smith Albert Surio  
Section: COM243  
Date: 2026-12-07

Device or emulator used (name and API level): Pixel 6 emulator (`emulator-5554`), API 37
Does it have a map app? Yes, Google Maps.

## Self-check result

LabSelfCheckTest: **8 / 8 passed.** The first run hit an Espresso error on Android API 37. All eight tests passed after Espresso was updated from 3.6.1 to 3.7.0.

## Manual tests

The 40-seat example and Google Maps were checked on the emulator. The self-check covered the rows marked **Automated pass**.

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | All three values appeared in Event Details. | Yes |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Self-check t06 verified `Seats: 0`. | Automated pass |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | Self-check t01 verified the title error and that the form stayed open. | Automated pass |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | Self-check t02 verified the seats error. | Automated pass |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | Self-check t03 verified the seats error. | Automated pass |
| 6 | Missing data | Open Event Details without extras | Seats unavailable · Venue unavailable · map button disabled | Self-check t07 showed the missing-data messages and a disabled map button. | Automated pass |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | Google Maps opened National University Manila. The message for when there is no map app was not tested. | Yes, with Maps |

Screenshots: `campusevents-form.png` (event form), `campusevents-details.png` (Event Details), and `campusevents-map.png` (Google Maps).

## Reflection (3–5 sentences)

1. **Why does opening Event Details use an explicit Intent?**  
   The app uses an explicit Intent because it opens the Event Details screen by name.

2. **Why does opening the venue use an implicit Intent?**  
   The app uses an implicit Intent so Android can choose a map app to open the venue.

3. **How does the details screen tell zero seats apart from missing seat data?**  
   The screen shows “Seats: 0” when it gets a zero. If it gets no seat count, it uses `-1` and shows “Seats unavailable.”
