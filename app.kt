Okay, here's a complete Android Kotlin project for a basic calculator app.

**Project Setup (Manual Steps - You'll do this in Android Studio):**

1.  **Open Android Studio.**
2.  Select **"New Project"**.
3.  Choose **"Empty Activity"** and click "Next".
4.  Configure your project:
    *   **Name:** `MyCalculator` (or whatever you like)
    *   **Package name:** `com.example.mycalculator` (or your preferred domain)
    *   **Save location:** Choose a directory
    *   **Language:** `Kotlin`
    *   **Minimum SDK version:** `API 21: Android 5.0 (Lollipop)` (or higher, as preferred)
5.  Click **"Finish"**. Android Studio will set up the project.

---

**File Contents:**

Now, replace the contents of the following files with the code provided below.

---

### `app/src/main/res/layout/activity_main.xml`

This defines the user interface (buttons, display).

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".MainActivity">

    <TextView
        android:id="@+id/tvDisplay"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginStart="16dp"
        android:layout_marginTop="32dp"
        android:layout_marginEnd="16dp"
        android:background="@android:color/darker_gray"
        android:gravity="end"
        android:padding="16dp"
        android:text="0"
        android:textColor="@android:color/white"
        android:textSize="48sp"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />

    <GridLayout
        android:id="@+id/gridLayout"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:layout_marginStart="16dp"
        android:layout_marginTop="16dp"
        android:layout_marginEnd="16dp"
        android:layout_marginBottom="16dp"
        android:columnCount="4"
        android:rowCount="5"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@+id/tvDisplay">

        <!-- Row 1 -->
        <Button
            android:id="@+id/btnAC"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_200"
            android:text="AC"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnPlusMinus"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_200"
            android:text="+/-"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnPercent"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_200"
            android:text="%"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnDivide"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_500"
            android:text="/"
            android:textColor="@android:color/white"
            android:textSize="24sp" />

        <!-- Row 2 -->
        <Button
            android:id="@+id/btn7"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="7"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btn8"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="8"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btn9"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="9"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnMultiply"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_500"
            android:text="*"
            android:textColor="@android:color/white"
            android:textSize="24sp" />

        <!-- Row 3 -->
        <Button
            android:id="@+id/btn4"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="4"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btn5"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="5"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btn6"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="6"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnSubtract"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_500"
            android:text="-"
            android:textColor="@android:color/white"
            android:textSize="24sp" />

        <!-- Row 4 -->
        <Button
            android:id="@+id/btn1"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="1"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btn2"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="2"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btn3"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="3"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnAdd"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_500"
            android:text="+"
            android:textColor="@android:color/white"
            android:textSize="24sp" />

        <!-- Row 5 -->
        <Button
            android:id="@+id/btn0"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnSpan="2"
            android:layout_columnWeight="2"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="0"
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnDot"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:text="."
            android:textSize="24sp" />

        <Button
            android:id="@+id/btnEquals"
            style="@style/Widget.AppCompat.Button"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_columnWeight="1"
            android:layout_rowWeight="1"
            android:layout_margin="4dp"
            android:backgroundTint="@color/purple_700"
            android:text="="
            android:textColor="@android:color/white"
            android:textSize="24sp" />

    </GridLayout>

</androidx.constraintlayout.widget.ConstraintLayout>
```

---

### `app/src/main/java/com/example/mycalculator/MainActivity.kt`

This contains the logic for the calculator. (Replace `com.example.mycalculator` with your actual package name).

```kotlin
package com.example.mycalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mycalculator.databinding.ActivityMainBinding
import java.math.BigDecimal
import java.math.RoundingMode

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var currentNumber: String = "0"
    private var lastNumeric: Boolean = false
    private var lastDot: Boolean = false
    private var operator: String? = null
    private var operand1: BigDecimal? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set initial display
        binding.tvDisplay.text = currentNumber

        // Assign click listeners
        setClickListeners()
    }

    private fun setClickListeners() {
        // Number buttons
        binding.btn0.setOnClickListener { onDigit(it) }
        binding.btn1.setOnClickListener { onDigit(it) }
        binding.btn2.setOnClickListener { onDigit(it) }
        binding.btn3.setOnClickListener { onDigit(it) }
        binding.btn4.setOnClickListener { onDigit(it) }
        binding.btn5.setOnClickListener { onDigit(it) }
        binding.btn6.setOnClickListener { onDigit(it) }
        binding.btn7.setOnClickListener { onDigit(it) }
        binding.btn8.setOnClickListener { onDigit(it) }
        binding.btn9.setOnClickListener { onDigit(it) }

        // Operator buttons
        binding.btnAdd.setOnClickListener { onOperator(it) }
        binding.btnSubtract.setOnClickListener { onOperator(it) }
        binding.btnMultiply.setOnClickListener { onOperator(it) }
        binding.btnDivide.setOnClickListener { onOperator(it) }

        // Special buttons
        binding.btnDot.setOnClickListener { onDecimalPoint() }
        binding.btnAC.setOnClickListener { onClear() }
        binding.btnEquals.setOnClickListener { onEquals() }
        binding.btnPlusMinus.setOnClickListener { onPlusMinus() }
        binding.btnPercent.setOnClickListener { onPercent() }
    }

    private fun onDigit(view: View) {
        val button = view as Button
        val digit = button.text.toString()

        if (currentNumber == "0" || !lastNumeric) {
            currentNumber = digit
        } else {
            currentNumber += digit
        }
        binding.tvDisplay.text = currentNumber
        lastNumeric = true
        lastDot = false
    }

    private fun onDecimalPoint() {
        if (lastNumeric && !lastDot) {
            currentNumber += "."
            binding.tvDisplay.text = currentNumber
            lastDot = true
            lastNumeric = false // After a dot, the next input should be a digit
        } else if (!lastNumeric && !lastDot) { // If starting a new number with a dot
            currentNumber = "0."
            binding.tvDisplay.text = currentNumber
            lastDot = true
            lastNumeric = false
        }
    }

    private fun onOperator(view: View) {
        if (lastNumeric || currentNumber.endsWith(".")) { // Allow operator after a number or a number ending with dot
            if (operand1 == null) {
                operand1 = currentNumber.toBigDecimalOrNull()
            } else if (operator != null) {
                // If there's an existing operator and operand1, calculate the intermediate result
                operand1 = calculate(operand1!!, currentNumber.toBigDecimalOrNull() ?: BigDecimal.ZERO, operator!!)
                binding.tvDisplay.text = formatResult(operand1!!)
            }

            operator = (view as Button).text.toString()
            lastNumeric = false
            lastDot = false
            currentNumber = "0" // Reset current number for the next operand
        }
    }

    private fun onEquals() {
        if (operand1 != null && operator != null && lastNumeric) {
            val operand2 = currentNumber.toBigDecimalOrNull() ?: BigDecimal.ZERO
            operand1 = calculate(operand1!!, operand2, operator!!)
            binding.tvDisplay.text = formatResult(operand1!!)
            currentNumber = operand1.toString()
            operator = null
            lastNumeric = true
            lastDot = currentNumber.contains(".")
        }
    }

    private fun onClear() {
        currentNumber = "0"
        operand1 = null
        operator = null
        lastNumeric = false
        lastDot = false
        binding.tvDisplay.text = currentNumber
    }

    private fun onPlusMinus() {
        if (currentNumber != "0") {
            currentNumber = if (currentNumber.startsWith("-")) {
                currentNumber.substring(1)
            } else {
                "-$currentNumber"
            }
            binding.tvDisplay.text = currentNumber
        }
    }

    private fun onPercent() {
        if (lastNumeric) {
            try {
                val value = currentNumber.toBigDecimal()
                currentNumber = (value.divide(BigDecimal(100), 10, RoundingMode.HALF_UP)).stripTrailingZeros().toPlainString()
                binding.tvDisplay.text = currentNumber
                lastDot = currentNumber.contains(".")
            } catch (e: NumberFormatException) {
                binding.tvDisplay.text = "Error"
            }
        }
    }

    private fun calculate(op1: BigDecimal, op2: BigDecimal, op: String): BigDecimal {
        return when (op) {
            "+" -> op1.add(op2)
            "-" -> op1.subtract(op2)
            "*" -> op1.multiply(op2)
            "/" -> {
                if (op2.compareTo(BigDecimal.ZERO) == 0) {
                    // Handle division by zero
                    binding.tvDisplay.text = "Error"
                    onClear() // Reset calculator state
                    return BigDecimal.ZERO
                }
                op1.divide(op2, 10, RoundingMode.HALF_UP) // 10 decimal places for division
            }
            else -> BigDecimal.ZERO
        }
    }

    // Formats the result to remove unnecessary decimal points (e.g., 5.0 becomes 5)
    private fun formatResult(result: BigDecimal): String {
        return result.stripTrailingZeros().toPlainString()
    }
}
```

---

### `app/build.gradle.kts (Module: app)`

Ensure you have `viewBinding` enabled.

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.mycalculator" // Make sure this matches your package name
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.mycalculator" // Make sure this matches your package name
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    // Enable View Binding
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
```

---

### `app/src/main/res/values/colors.xml`

You might want to define some colors for the buttons.

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="purple_200">#FFBB86FC</color>
    <color name="purple_500">#FF6200EE</color>
    <color name="purple_700">#FF3700B3</color>
    <color name="teal_200">#FF03DAC5</color>
    <color name="teal_700">#FF018786</color>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
</resources>
```

---

**Explanation:**

1.  **`activity_main.xml`**:
    *   Uses a `ConstraintLayout` for the overall structure.
    *   `TextView` (`tvDisplay`) at the top to show numbers and results.
    *   `GridLayout` to arrange the calculator buttons in a 5x4 grid.
    *   Each `Button` has an `id`, `layout_width`, `layout_height`, `layout_columnWeight`, `layout_rowWeight` (to make them expand equally), and `text`.
    *   `btn0` uses `android:layout_columnSpan="2"` and `android:layout_columnWeight="2"` to span two columns.
    *   Colors are applied using `android:backgroundTint`.

2.  **`MainActivity.kt`**:
    *   **View Binding**: `ActivityMainBinding` is used to easily access views by their IDs without `findViewById`.
    *   **State Variables**:
        *   `currentNumber`: Stores the number currently being typed or displayed.
        *   `lastNumeric`: A boolean to track if the last input was a digit.
        *   `lastDot`: A boolean to track if a decimal point was the last input.
        *   `operator`: Stores the current arithmetic operator (+, -, *, /).
        *   `operand1`: Stores the first number in a calculation.
    *   **`onCreate()`**: Initializes view binding and sets up all button click listeners.
    *   **`onDigit(view: View)`**: Appends digits to `currentNumber`, updates `tvDisplay`, and manages `lastNumeric` and `lastDot` flags.
    *   **`onDecimalPoint()`**: Adds a decimal point if valid (not already present and not immediately after another operator).
    *   **`onOperator(view: View)`**:
        *   If `operand1` is null, the `currentNumber` becomes `operand1`.
        *   If `operand1` and an `operator` already exist, it calculates the intermediate result before setting the new operator.
        *   Resets `currentNumber` for the next operand.
    *   **`onEquals()`**: Performs the final calculation using `operand1`, `currentNumber` (as `operand2`), and the stored `operator`. Updates the display.
    *   **`onClear()`**: Resets all state variables and the display to "0".
    *   **`onPlusMinus()`**: Toggles the sign of the `currentNumber`.
    *   **`onPercent()`**: Divides the `currentNumber` by 100.
    *   **`calculate(op1: BigDecimal, op2: BigDecimal, op: String)`**: Performs the actual arithmetic operation using `BigDecimal` for precision. Handles division by zero.
    *   **`formatResult(result: BigDecimal)`**: A helper function to remove trailing zeros and `.0` from results (e.g., `5.0` becomes `5`).
    *   **`BigDecimal`**: Used for calculations to avoid floating-point inaccuracies common with `Double` or `Float`.

---

**To Run the App:**

1.  Sync your Gradle files (File -> Sync Project with Gradle Files).
2.  Click the "Run" button (green triangle) in Android Studio.
3.  Choose an emulator or a connected physical device.

You should now have a functional, basic calculator app!