# <img src="icon.png" width="32px"> DD骂人

![GitHub release](https://img.shields.io/github/v/release/pipo-github/DDClapback?style=flat-square)

自动反弹收到的“文明用语”

## ✨ 功能

- **自动检测** 聊天中的骂人话语并 **自动生成回击** 
  (通过可扩展的 InsultDetector 接口)

- **可扩展的 API** 供第三方模组注册自己的检测器和生成器

- **可自定义的设置** 使用 Cloth Config

- **轻量且不侵入**，通常不会整崩你的客户端

## 📦 依赖

- Fabric API
- Cloth Config API
- Mod Menu (用于访问配置 GUI)

## 🚀 安装

1. 将此模组和任意扩展模组放入你的 `mods` 文件夹。
2. 确保你已安装所需的依赖。
3. 启动游戏。从 Mod Menu 打开模组配置 GUI。
4. 选择你想使用的骂人检测器和生成器。
5. 在聊天中享受对文明用语的回击！

## 🔌 扩展 DD骂人（可选）

对于想要添加自己模块的开发者：

注册自定义的 **骂人检测器** 或 **骂人生成器** 很简单！只需按照以下步骤操作：

1. 实现 `InsultDetector` 或 `InsultGenerator` 接口：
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

2. 在 `META-INF/services/` 下创建一个文件，命名为 `moe.pipo.ddclapback.api.InsultDetector` 或 `moe.pipo.ddclapback.api.InsultGenerator`。
3. 在其中写入你的实现类的全名： `com.example.mymod.MyDetector`

## 🚀 编译说明

仅需在项目根目录运行以下命令：

```
./gradlew build
```

Jar文件会生成在 `build/libs/` 中.

## 📣 贡献

欢迎为 DD骂人 贡献代码！

你可以贡献：

- 新的骂人检测器
- 新的巧妙的或荒谬的反击生成器
- 修复 bug 或改进性能

在提交PR之前，请确保：

- 代码可以编译通过

## 📜 协议

GNU LESSER GENERAL PUBLIC LICENSE Version 2.1

## 🌟 鸣谢

- Fabric
- Cloth Config
- Mod Menu
- 任何发送过骂人话的人（提供了 1% 的训练数据）
