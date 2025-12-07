# My Application

## 📱 Description

Application Android développée en Kotlin avec Jetpack Compose, contenant plusieurs exercices pratiques pour démontrer l'utilisation des composants Android modernes.

## 🚀 Fonctionnalités

L'application comprend les exercices suivants :

- **Exercice 1** : Démonstration de l'utilisation des CheckBox
- **Exercice 2** : Exercice de sélection d'images

## 🛠️ Technologies Utilisées

- **Langage** : Kotlin
- **UI Framework** : Jetpack Compose
- **Version compileSdk** : 36
- **Version minSdk** : 24 (Android 7.0 Nougat)
- **Version targetSdk** : 36
- **JVM Target** : Java 11

### Dépendances Principales

- AndroidX Core KTX
- Lifecycle Runtime KTX
- Activity Compose
- Compose BOM (Bill of Materials)
- Material Design 3
- UI Tooling & Preview

## 📋 Prérequis

- Android Studio (dernière version recommandée)
- JDK 11 ou supérieur
- Android SDK 36
- Gradle 8.x

## 🔧 Installation

1. **Cloner le projet**
   ```bash
   git clone <url-du-repository>
   cd MyApplication
   ```

2. **Ouvrir dans Android Studio**
   - Lancez Android Studio
   - Sélectionnez "Open an Existing Project"
   - Naviguez vers le dossier du projet et ouvrez-le

3. **Synchroniser le projet**
   - Android Studio synchronisera automatiquement les dépendances Gradle
   - Si ce n'est pas le cas, cliquez sur "Sync Project with Gradle Files"

4. **Compiler le projet**
   ```bash
   ./gradlew build
   ```

## ▶️ Exécution

### Via Android Studio

1. Connectez un appareil Android ou lancez un émulateur
2. Cliquez sur le bouton "Run" (▶️) ou utilisez `Shift + F10`
3. Sélectionnez l'appareil cible

### Via ligne de commande

```bash
# Installer sur un appareil/émulateur connecté
./gradlew installDebug

# Lancer l'application
adb shell am start -n com.example.myapplication/.MainActivity
```

## 📱 Structure du Projet

```
MyApplication/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/myapplication/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── Exercice1Activity.kt
│   │   │   │   ├── Exercice2Activity.kt
│   │   │   │   └── ui/theme/
│   │   │   ├── res/
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/
│   │   └── test/
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## 🧪 Tests

### Exécuter les tests unitaires

```bash
./gradlew test
```

### Exécuter les tests instrumentés

```bash
./gradlew connectedAndroidTest
```

## 🏗️ Build

### Build de Debug

```bash
./gradlew assembleDebug
```

### Build de Release

```bash
./gradlew assembleRelease
```

Le fichier APK sera généré dans : `app/build/outputs/apk/`

## 📝 Configuration

Le projet utilise :
- **Package Name** : `com.example.myapplication`
- **Application ID** : `com.example.myapplication`
- **Version Code** : 1
- **Version Name** : 1.0

## 🤝 Contribution

Les contributions sont les bienvenues ! N'hésitez pas à :

1. Fork le projet
2. Créer une branche pour votre fonctionnalité (`git checkout -b feature/AmazingFeature`)
3. Commit vos changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

## 📄 Licence

Ce projet est sous licence MIT - voir le fichier LICENSE pour plus de détails.

## 👤 Auteur

Développé avec ❤️ pour l'apprentissage du développement Android

## 📞 Support

Pour toute question ou problème, n'hésitez pas à ouvrir une issue sur le repository.

---

**Note** : Ce projet est à des fins éducatives et de démonstration.
