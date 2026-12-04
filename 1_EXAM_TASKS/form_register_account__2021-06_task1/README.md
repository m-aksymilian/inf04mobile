# INF.04-01-21.06-SG (= 01-22.01-SG) – Rejestruj konto

[⬅ all tasks](../README.md) · Sheets: [21.06 SG](exam_sheet_2021-06_task1_SG.pdf), [22.01 SG](exam_sheet_2022-01_task1_SG.pdf) · Keys: [21.06](grading_key_2021-06_task1_SG.pdf), [22.01](grading_key_2022-01_task1_SG.pdf)

![preview](preview.jpg)

**Copy:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/rejestracja/MainActivity.kt) · no images

## Task (from the sheet)
- Title "Rejestruj konto": background Teal `#008080`, white, bigger than the rest
- "Podaj e-mail:" + field with hint "email"; "Podaj hasło:" + password field; "Powtórz hasło:" + password field. The fields span the full width
- Button "ZATWIERDŹ" (centered) + message area (centered)
- Messages: at start "Autor" + your number → e-mail without `@`: "Nieprawidłowy adres e-mail" → different passwords: "Hasła się różnią" → OK: "Witaj <e-mail>"
- Linear layout, black and white font colors

## Key checks
- [ ] XML + LinearLayout; text, edit and button controls
- [ ] title white on `#008080`, bigger font; fields `match_parent`; hint "email"; `textPassword` ×2
- [ ] button handled by a click → function
- [ ] runs; button + message centered; at start the message shows your number
- [ ] the three messages, in this order: e-mail first, then passwords

**Replace `00000000000` with your exam number.**
Components: [INP-02](../../3_COMPONENTS/03_inputs.md#inp-02--e-mail--password-2-check--and-equal-passwords), [TXT-01](../../3_COMPONENTS/02_text.md#txt-01--title-bar-big-font-colored-background-white-text)
