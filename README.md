# RestaurantDiary – prva verzija (Jetpack Compose)

Android aplikacija napisana u Kotlinu. Korisničko sučelje izrađeno je u
Jetpack Composeu, po uzoru na priloženi ORWIMA projekt, bez XML layouta.
AndroidManifest.xml jedina je XML datoteka potrebna za Android aplikaciju.

## Pokretanje

1. Raspakiraj ZIP i u Android Studiju odaberi File → Open.
2. Otvori mapu RestaurantDiary i pričekaj Gradle Sync.
3. Koristi isti Gradle JDK kao u priloženom ORWIMA primjeru.
   Projekt koristi compileSdk 35 te verzije Gradlea i plugina iz primjera
   (Gradle 9.6.0, Android Gradle Plugin 9.4.1 i Kotlin 2.2.10).
   Gradle Wrapper (gradlew, gradlew.bat i JAR) već je uključen.
4. Odaberi emulator ili priključeni Android uređaj (Android 7.0 ili noviji)
   i klikni Run.

Za prvo preuzimanje ovisnosti i Gradle distribucije potreban je internet.
Ako Android SDK 35 nije instaliran, instaliraj ga u SDK Manageru.
Izgled početnog zaslona možeš pregledati i pomoću funkcije
HomeScreenPreview u datoteci HomeScreen.kt (Design/Split ili Compose Preview).

## Struktura

- MainActivity.kt – pokretanje aplikacije i obrada klika na gumb.
- HomeScreen.kt – cijeli početni zaslon i manji dijelovi korisničkog sučelja.
- ui/theme/Theme.kt – zajedničke boje aplikacije.

## Prva verzija

Prikazuje početni zaslon, brojače posjećenih i željenih restorana,
te prazan popis posljednjih posjeta. Gumb „Dodaj restoran” prikazuje obavijest.
Nema dodatnih zaslona, baze podataka, prijave ni izmišljenih recenzija.

Brojači i akcija gumba već su parametri funkcije HomeScreen, kako bi se
naknadno mogli povezati sa stvarnim podacima i navigacijom.

## Sljedeće verzije

Planirana baza podataka je Firebase Cloud Firestore. Naknadno se dodaju
Firebase Authentication, navigacija, unos restorana, ocjenjivanje,
recenzije drugih korisnika i lista želja. Za Firebase će trebati registrirati
aplikaciju hr.restaurantdiary u vlastitom Firebase projektu i dodati njegovu
konfiguraciju. U ovoj verziji Firebase još nije povezan.

Projekt je statički provjeren, ali nije kompiliran ni pokrenut na emulatoru
jer Android SDK i Gradle distribucija nisu bili dostupni u radnom okruženju.
Zasebna PNG slika je vizualni prikaz dizajna, a ne snimka emulatora.
