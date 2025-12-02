# <img src="icon.png" width="32px"> DDClapback

![GitHub release](https://img.shields.io/github/v/release/pipo-github/DDClapback?style=flat-square)

Automatically put the "polite language" back.

## ✨ Features

- **Automatic detection** of insults in chat and **automatic comeback generation**
  (via extensible InsultDetector interface)

- **Extensible API** for third-party mods to register their own detectors & generators

- **Configurable settings** with Cloth Config

- **Lightweight and non-intrusive, and usually doesn't set your client on fire**

## 📦 Requirements

- Fabric API
- Cloth Config API
- Mod Menu (For access to config GUI)

## 🚀 Installation

1. Drop this mod and any extension into your `mods` folder.
2. Make sure you have the required dependencies installed.
3. Launch the game. Open the mod config GUI from Mod Menu.
4. Select insult detectors and generators you want to use.
5. Enjoy comebacks for polite languages in your chat!

## 🔌 Extending DDClapback (Optional)

For developers who want to add their own modules:

Registering a Custom **Insult Detector** or **Insult Generator** is easy! Just follow these steps:

1. Implement the `InsultDetector` or `InsultGenerator` interface:
    ```java
    public class MyDetector implements InsultDetector
   {
        @Override
        public boolean isInsult(String message)
        {
            return message.contains("baka") 
                    || message.contains("zako");
        }
    }
    ```
    ```java
    public class MyGenerator implements InsultGenerator 
    {
        @Override
        public boolean generate(String playerName, String message)
        {
            return "Iie, " + playerName + "-san ga zako desu!";
        }
    }
    ```

2. Create a file at: `META-INF/services/` named `moe.pipo.ddclapback.api.InsultDetector` or
   `moe.pipo.ddclapback.api.InsultGenerator`.
3. And add the fully qualified class name of your Detector or Generator: `com.example.mymod.MyDetector`

## 🚀 Build Instructions

Just run the following command in the project root:

```
./gradlew build
```

Jar file will be located at `build/libs/`.

## 📣 Contributing

Contributions are welcome!

You may submit:

- New insult detectors
- New (clever or ridiculous) comeback generators
- Bug fixes or performance improvements

Before submitting a PR, please ensure:

- It compiles

## 📜 License

GNU LESSER GENERAL PUBLIC LICENSE Version 2.1

## 🌟 Acknowledgments

- Fabric
- Cloth Config
- Mod Menu
- Everyone who has ever sent an insult (1% of the training data)