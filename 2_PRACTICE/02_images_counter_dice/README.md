# 02_images_counter_dice – images, counter, dice

[⬅ all practice apps](../README.md)

![podgląd](podglad.jpg)

**Files:** [activity_main.xml](app/src/main/res/layout/activity_main.xml) · [MainActivity.kt](app/src/main/java/com/example/obrazylicznik/MainActivity.kt) · images in `app/src/main/res/drawable` (`obraz.jpg`, `kosc0..6.png`)

**Covers**
- 22.06 *Domek w górach*: `paddingTop="20dp"` · image full width (`adjustViewBounds`) · nested **horizontal** LinearLayout with POLUB / USUŃ / ZAPISZ (Teal) · counter: +1, −1 but never below 0, "<x> polubień" aligned right (`gravity="end"`) · gray line (`View`, 1dp) · bold "Opis" · gray description.
- 24.06 *Gra w kości*: 5 ImageViews in a white horizontal row (`height 60dp`, `margin 9dp`, `weight 1`) · RZUĆ KOŚĆMI → random 1..6 + image per value · points = sum of values that appear ≥ 2 times (`policzPunkty`) · game score accumulates · RESETUJ WYNIK → images back to start, both scores 0.
- 26.01 *Gra w kości*: click a die → unavailable + `alpha = 0.5f`, click again → available + `1.0f`; only available dice are rolled. **26.01 scores the plain sum** instead of `policzPunkty`: see the 26.01 exam solution.

**Images:** the trick is `grafikiKosci[liczbaOczek]`, an array of `R.drawable.*` where the index = number of pips. 24.06 used `question.jpg` + its own dice names: put them in the same array in the same order.
