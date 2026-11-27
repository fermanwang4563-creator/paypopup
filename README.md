Can someone help on this .zip mod and make it into a .jar mod? (fabric 26.3) made by claude
# Pay Popup (Fabric, client-side)

When someone `/pay`s you on DonutSMP, a popup appears in the top-right:

    bro wasting money on eldorado again
    Steve paid you $2.5K

Client-side only: install it on your own game, the server needs nothing.

## Build

You need JDK 25 and Gradle 9.5 or newer (or copy the `gradlew`, `gradlew.bat` and `gradle/` folder from the official fabric-example-mod).

    gradle wrapper --gradle-version 9.5.1
    ./gradlew build

The mod jar is `build/libs/paypopup-1.0.0.jar` (not the `-sources` one).

## Install

Put `paypopup-1.0.0.jar` and Fabric API 0.165.0+26.3 (or newer for your version) in your `mods` folder, with Fabric Loader 0.19.5 or newer.

## If no popup shows

The message format was taken from other DonutSMP mods, not checked against the live server. Make a small /pay to yourself from an alt, copy the exact chat line, and edit the regex in `PaymentParser.java` to match, then rebuild.

If two payments arrive at once, the second popup replaces the first (vanilla toast behavior).
