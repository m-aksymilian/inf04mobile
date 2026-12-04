# 01 · Layouts (LAY)

[⬅ component index](README.md)

Every exam layout is a vertical `LinearLayout` with nested horizontal ones. **Always keep `android:id="@+id/main"` on the root**: the base code looks it up.

### LAY-01 · Page: vertical LinearLayout (replaces the ConstraintLayout)

Use for: start of every task. Replace the **whole** `activity_main.xml` with this, then put your controls inside.

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#F0F8FF"
    android:orientation="vertical"
    tools:context=".MainActivity">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Tytuł aplikacji"
        android:textSize="28sp" />

</LinearLayout>
```

### LAY-02 · Page margin / padding 20 (inner layout)

Use for: "margines dla całej strony 20", "margines wewnętrzny górny 20". The base code **overwrites the padding of `main`**, so the padding goes on an inner layout. Replace the whole file.

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    tools:context=".MainActivity">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:padding="20dp">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Treść strony z marginesem 20" />

    </LinearLayout>

</LinearLayout>
```

### LAY-03 · Nested horizontal layout: buttons side by side

Use for: "przyciski umiejscowione obok siebie", "zagłębiony rozkład liniowy horyzontalny". `width 0dp + weight 1` = equal parts. Want natural widths instead? Use `wrap_content` and remove `layout_weight`.

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="#008080"
    android:orientation="horizontal">

    <Button
        android:id="@+id/przyciskPierwszy"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="PIERWSZY" />

    <Button
        android:id="@+id/przyciskDrugi"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="DRUGI" />

    <Button
        android:id="@+id/przyciskTrzeci"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="TRZECI" />
</LinearLayout>
```

### LAY-04 · Edit field + button in one row

Use for: "pole edycyjne i przycisk w rozkładzie horyzontalnym" (23.01 notes). The field takes all the space the button leaves.

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <EditText
        android:id="@+id/poleNowy"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:hint="Nowy element"
        android:inputType="text" />

    <Button
        android:id="@+id/przyciskDodaj"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="DODAJ" />
</LinearLayout>
```

### LAY-05 · Image on the left, column of controls on the right

Use for: 25.01 home devices (image + name + field + button + status). Copy the whole block once per device and **give the copy new ids** (e.g. `przyciskPralka` / `przyciskOdkurzacz`): with two identical ids the second button never reacts.

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="horizontal">

    <ImageView
        android:layout_width="wrap_content"
        android:layout_height="150dp"
        android:layout_marginStart="20dp"
        android:layout_marginEnd="20dp"
        android:layout_marginBottom="20dp"
        android:adjustViewBounds="true"
        android:src="@drawable/obraz" />

    <LinearLayout
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:orientation="vertical">

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Nazwa"
            android:textSize="22sp" />

        <Button
            android:id="@+id/przyciskAkcja"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Akcja" />

        <TextView
            android:id="@+id/napisStan"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Stan: brak" />
    </LinearLayout>
</LinearLayout>
```

### LAY-06 · List fills the middle, form stays at the bottom

Use for: 26.06 notes (title on top, list, form under it). `height 0dp + weight 1` on the list = it takes all free space.

```xml
<TextView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="Notatki"
    android:textSize="28sp" />

<ListView
    android:id="@+id/listaElementow"
    android:layout_width="match_parent"
    android:layout_height="0dp"
    android:layout_weight="1" />

<EditText
    android:id="@+id/poleTekst"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:hint="Tekst"
    android:inputType="text" />

<Button
    android:id="@+id/przyciskDodaj"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:text="DODAJ" />
```

### LAY-07 · Everything centered on the screen

Use for: "wszystkie elementy widoku są wyśrodkowane" (26.01 dice). `gravity="center"` on the root centers its children horizontally **and** vertically. Replace the whole file.

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#ED27C121"
    android:gravity="center"
    android:orientation="vertical"
    tools:context=".MainActivity">

    <Button
        android:id="@+id/przyciskSrodek"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="PRZYCISK" />

    <TextView
        android:id="@+id/napisSrodek"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="0"
        android:textSize="40sp" />

</LinearLayout>
```

### LAY-08 · Scrollable page (content longer than the screen)

Use for: many controls that don't fit. The `ScrollView` is the root (with `id main`) and has **exactly one** child. Never put a `ListView` inside it. Replace the whole file.

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".MainActivity">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="Długa treść..."
            android:textSize="28sp" />

    </LinearLayout>

</ScrollView>
```

### LAY-09 · Horizontal line

Use for: "linia horyzontalna", "prostokąt o wysokości 1".

```xml
<View
    android:layout_width="match_parent"
    android:layout_height="1dp"
    android:layout_marginTop="5dp"
    android:layout_marginBottom="5dp"
    android:background="#808080" />
```
