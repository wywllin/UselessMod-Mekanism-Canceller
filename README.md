# UselessMod Mekanism Canceller

> 本模组由 AI 生成。

适用于 Minecraft **1.21.1 NeoForge** 的轻量补丁模组，通过内置的 **MixinSquared**（Jar-in-Jar）在启动早期取消 [SorrowMist/UselessMod](https://github.com/SorrowMist/UselessMod)（`useless_mod`）对 **Mekanism（通用机械）** 的全部 Mixin 修改，同时保留 `UselessMod` 的其它功能。

## 取消内容

自动拦截 `com.sorrowmist.useless.mixin.mek.` 包下的全部 Mixin（对应 `useless_mod.mekanism.mixins.json`）：

- 升级效率、能耗、电量上限计算及升级面板数值显示修改（`MekanismUtilsMixin`、`UpgradeUtilsMixin`）
- 速度/能量升级安装上限修改（`UpgradeMixin`）
- 负 tick 额外操作与机器/弹出零延迟修改（`CachedRecipeMixin`、`DigitalMinerMixin`、`ElectricPumpMixin`、`FluidicPlenisherMixin`、`FormulaicAssemblicatorMixin`、`TileComponentEjectorMixin`、`TileEntityDigitalMinerMixin`）
- 其它 Mekanism Mixin（`FuckingPrideHolidayMixin` 及后续同包新增项）

## 安装

- 将构建产物同时放入**客户端**和**服务端**的 `mods/` 目录。
- **无需额外前置**：MixinSquared 已打包在本模组内；`useless_mod` 与 `mekanism` 均为可选依赖。
- 进游戏后可在 `logs/latest.log` 搜索 `Cancelled UselessMod Mekanism mixin` 确认已生效。

## 构建

需要 **JDK 21**：

```powershell
# Windows
.\gradlew.bat test build
```

```bash
# Linux / macOS
./gradlew test build
```

构建产物位于 `build/libs/`。

## 协议

基于 [MIT License](LICENSE) 开源。
