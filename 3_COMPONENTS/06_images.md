# 06 · Images (IMG)

[⬅ component index](README.md)

Images from the exam archive go into `app/src/main/res/drawable` (paste them onto the `drawable` folder in the Project view). Names: **lowercase letters, digits and `_` only** (`kosc1.png` works, `Kosc-1.png` breaks the build). In XML: `@drawable/kosc1`. In code: `R.drawable.kosc1`. Never write the extension.

### IMG-01 · Image across the full width

Use for: "obraz wypełnia całą szerokość strony" (22.06). `adjustViewBounds` keeps the proportions.

```xml
<ImageView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:adjustViewBounds="true"
    android:scaleType="fitXY"
    android:src="@drawable/obraz" />
```

### IMG-02 · Image with a fixed height and margins

Use for: "obrazy mają wysokość 150", "marginesy lewy, prawy i dolny 20, górny 0" (25.01).

```xml
<ImageView
    android:layout_width="wrap_content"
    android:layout_height="150dp"
    android:layout_gravity="center_horizontal"
    android:layout_marginStart="20dp"
    android:layout_marginTop="0dp"
    android:layout_marginEnd="20dp"
    android:layout_marginBottom="20dp"
    android:adjustViewBounds="true"
    android:src="@drawable/obraz" />
```

### IMG-03 · Change the image from code (index = number of pips)

Use for: "w kontrolce obrazu wyświetlana jest grafika odpowiadająca liczbie oczek". The trick: an array of `R.drawable.*` where **index 0 = start image, 1..6 = pips**.

```xml
<ImageView
    android:id="@+id/obrazKosc"
    android:layout_width="100dp"
    android:layout_height="100dp"
    android:layout_gravity="center_horizontal"
    android:src="@drawable/kosc0" />

<Button
    android:id="@+id/przyciskPokazTrzy"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:text="POKAŻ 3" />
```

```kotlin
// IMPORTY
import android.widget.Button
import android.widget.ImageView
```

```kotlin
// POLA (nad onCreate)
val obrazyKosci = arrayOf(
    R.drawable.kosc0,
    R.drawable.kosc1,
    R.drawable.kosc2,
    R.drawable.kosc3,
    R.drawable.kosc4,
    R.drawable.kosc5,
    R.drawable.kosc6
)
lateinit var obrazKosc: ImageView
```

```kotlin
// W onCreate (pod blokiem insets)
obrazKosc = findViewById(R.id.obrazKosc)
val przyciskPokazTrzy = findViewById<Button>(R.id.przyciskPokazTrzy)
przyciskPokazTrzy.setOnClickListener {
    pokazOczka(3)
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun pokazOczka(liczbaOczek: Int) {
    obrazKosc.setImageResource(obrazyKosci[liczbaOczek])
}
```

### IMG-04 · Click on an image → 50% transparency / back to 100%

Use for: "kliknięcie na obraz… przezroczystość 50%" (26.01). `alpha` goes from 0.0f (invisible) to 1.0f (normal).

```xml
<ImageView
    android:id="@+id/obrazKlikany"
    android:layout_width="100dp"
    android:layout_height="100dp"
    android:layout_gravity="center_horizontal"
    android:src="@drawable/kosc1" />
```

```kotlin
// IMPORTY
import android.widget.ImageView
```

```kotlin
// POLA (nad onCreate)
var przezroczysty = false
lateinit var obrazKlikany: ImageView
```

```kotlin
// W onCreate (pod blokiem insets)
obrazKlikany = findViewById(R.id.obrazKlikany)
obrazKlikany.setOnClickListener {
    zmienPrzezroczystosc()
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun zmienPrzezroczystosc() {
    przezroczysty = !przezroczysty
    if (przezroczysty) {
        obrazKlikany.alpha = 0.5f
    } else {
        obrazKlikany.alpha = 1.0f
    }
}
```

### IMG-05 · Row of 5 images, equal width, white background

Use for: "pięć obrazów … wypełniały całą szerokość rozkładu, nie stykały się" (24.06: height 60, margin 9).

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="#FFFFFF"
    android:orientation="horizontal">

    <ImageView
        android:id="@+id/obraz1"
        android:layout_width="0dp"
        android:layout_height="60dp"
        android:layout_margin="9dp"
        android:layout_weight="1"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obraz2"
        android:layout_width="0dp"
        android:layout_height="60dp"
        android:layout_margin="9dp"
        android:layout_weight="1"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obraz3"
        android:layout_width="0dp"
        android:layout_height="60dp"
        android:layout_margin="9dp"
        android:layout_weight="1"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obraz4"
        android:layout_width="0dp"
        android:layout_height="60dp"
        android:layout_margin="9dp"
        android:layout_weight="1"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obraz5"
        android:layout_width="0dp"
        android:layout_height="60dp"
        android:layout_margin="9dp"
        android:layout_weight="1"
        android:src="@drawable/kosc0" />
</LinearLayout>
```

### IMG-06 · Array of images + a loop (click handler per image)

Use for: 5 dice, any "dla wszystkich obrazów". Put the views in an array once and use a loop everywhere after that. Inside `for`, every image remembers its own `i`. Needs the XML of IMG-05.
<!-- check-with: IMG-05 -->

```kotlin
// IMPORTY
import android.widget.ImageView
```

```kotlin
// POLA (nad onCreate)
lateinit var obrazy: Array<ImageView>
```

```kotlin
// W onCreate (pod blokiem insets)
obrazy = arrayOf(
    findViewById(R.id.obraz1),
    findViewById(R.id.obraz2),
    findViewById(R.id.obraz3),
    findViewById(R.id.obraz4),
    findViewById(R.id.obraz5)
)
for (i in 0 until obrazy.size) {
    obrazy[i].setOnClickListener {
        kliknietoObraz(i)
    }
}
```

```kotlin
// FUNKCJE (pod onCreate)
fun kliknietoObraz(numer: Int) {
    obrazy[numer].setImageResource(R.drawable.kosc6)
}
```

### IMG-07 · Images in two centered rows (2 + 3)

Use for: 26.01 dice layout. Rows are `wrap_content`, so the root's `gravity="center"` (LAY-07) or `layout_gravity` centers them.

```xml
<LinearLayout
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:orientation="horizontal">

    <ImageView
        android:id="@+id/obrazGora1"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:layout_margin="10dp"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obrazGora2"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:layout_margin="10dp"
        android:src="@drawable/kosc0" />
</LinearLayout>

<LinearLayout
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_horizontal"
    android:orientation="horizontal">

    <ImageView
        android:id="@+id/obrazDol1"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:layout_margin="10dp"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obrazDol2"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:layout_margin="10dp"
        android:src="@drawable/kosc0" />

    <ImageView
        android:id="@+id/obrazDol3"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:layout_margin="10dp"
        android:src="@drawable/kosc0" />
</LinearLayout>
```
