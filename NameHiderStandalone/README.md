# B4 Name Hider 独立 Mod

适用于 Minecraft **1.8.9 Forge**。独立运行，不需要 Raven B4 的聊天命令模块。原始功能来自 OpenB4：绘制文字时，将自己当前的真实游戏名替换成设置的名称。

## 使用方法

1. 将 `B4-NameHider-1.0.0.jar` 放入当前 Minecraft 1.8.9 Forge 实例的 `mods` 文件夹，然后启动游戏。
2. 在游戏**聊天框**输入 `.cname 国服身法玩家_`。命令会被本 Mod 拦截；聊天中出现“隐藏名称已设为”后生效。
3. 只输入 `.cname` 可以查看当前名称。名称可以包含中文、空格和 B4 原有的 `&` 颜色代码，并保存在 `config/b4namehider.properties`，下次启动会自动恢复。

该功能只改变本机显示的文字，不改变服务器记录的游戏名。与 B4 同时安装时，请关闭 B4 自带的 Name Hider，避免两个模块重复替换。

## 构建

使用 JDK 17 运行 Gradle，安装 JDK 8 供 Java 8 工具链使用：

```powershell
./gradlew.bat build -Porg.gradle.java.installations.paths=C:/path/to/jdk8
```

成品位于 `build/libs/B4-NameHider-1.0.0.jar`。
