# Wordle (4-letter) - Android Studio Guide

This repo includes a simple, working Wordle-style app built with Kotlin,
ConstraintLayout, and EditText input. The `sample-code/` folder contains the
full Kotlin and XML you can copy into your Android Studio project.

## Step-by-step instructions (Android Studio)

1. Create a new Android Studio project
   - File > New > New Project
   - Choose "Empty Views Activity"
   - Language: Kotlin
   - Minimum SDK: use whatever your class requires (API 24 or higher is fine)
   - Finish

2. Replace the layout XML
   - Open `app/src/main/res/layout/activity_main.xml`
   - Replace it with the contents of `sample-code/activity_main.xml`

3. Add the word list helper
   - In Android Studio: right click your package in
     `app/src/main/java/...` > New > Kotlin Class/File
   - Name it `FourLetterWordList`
   - Replace the file with `sample-code/FourLetterWordList.kt`

4. Update `MainActivity.kt`
   - Open `app/src/main/java/.../MainActivity.kt`
   - Replace it with `sample-code/MainActivity.kt`
   - IMPORTANT: update the `package` line at the top of the file to match
     your project package name

5. Run the app
   - Click the Run button in Android Studio
   - Try 3 guesses; after the third, the Submit button disables and the
     answer is revealed

## What this implementation includes

- 3 total guesses (Submit disabled after guess 3)
- Input validation for exactly 4 letters
- Correctness string using O, +, X
- Answer revealed after all guesses
- Keyboard hidden and input cleared on submit
- Layout built with ConstraintLayout

## Required files in this repo

- `sample-code/MainActivity.kt`
- `sample-code/FourLetterWordList.kt`
- `sample-code/activity_main.xml`

If you use a different package name, update the `package` line at the top of
the Kotlin files so they match your project.
