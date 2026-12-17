# Module Serbian Translit

Use [fm.apakabar.serbiantranslit.SRP] for Serbian and [fm.apakabar.serbiantranslit.CNR]
for Montenegrin. Call `toCyr` for Cyrillic output or `toLat` for Latin output.
Both functions take a string and return the converted text.

For speech comparison, [fm.apakabar.serbiantranslit.SRP.toLatForSpeech] converts
Serbian Cyrillic even inside quotes, links and mixed-case words.
