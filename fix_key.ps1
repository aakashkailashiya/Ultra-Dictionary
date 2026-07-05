$file = "app/src/main/java/com/ultra/dictionary/DictionaryViewModel.kt"
if (Test-Path $file) {
    $content = Get-Content $file -Raw
    $content = $content -replace 'val apiKey = "AIzaSyBdXb28m2xUyeADO5PfRYKl81QU4BjYGd4"', 'val apiKey = BuildConfig.YOUTUBE_API_KEY'
    Set-Content $file $content -NoNewline
}
