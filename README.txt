Survival Fly & Creative Inventory (Minecraft 1.20.1 - Forge 47.4.0+)
=======================================================================

Features:
1. Survival Flight: Automatically enables flying (mayfly) in Survival mode without changing your gamemode.
2. Creative Inventory in Survival: Pressing inventory key (E) in Survival opens the full Creative inventory (with Survival tab included), and allows taking/dropping any item.

How to build the .jar file on your PC:
1. Install Java 17 (JDK 17) and Gradle (or copy gradlew/gradlew.bat from the official Forge 1.20.1-47.4.0 MDK into this folder).
2. Open a terminal inside this folder and run:
   gradle build
   (or ./gradlew build if using the Forge MDK wrapper)
3. Find the compiled mod .jar inside:
   build/libs/survivalflycreative-1.0.0.jar
4. Copy survivalflycreative-1.0.0.jar into your Minecraft "mods" folder.
   (No external library mods are required.)
