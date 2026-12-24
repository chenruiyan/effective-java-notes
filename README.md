# Effective Java 学习笔记

[在线阅读](https://chenruiyan.github.io/effective-java-notes/) · [从 Item 1 开始](https://chenruiyan.github.io/effective-java-notes/#item-01)

根据 Joshua Bloch 的《Effective Java》第三版整理的个人读书笔记。每篇结合 Java 示例、英文精读、日语面试练习和自测题。

## 目录

### 第 2 章　创建和销毁对象

- [Item 1　静态工厂方法与构造器](https://chenruiyan.github.io/effective-java-notes/#item-01)　[广告出价示例](examples/Bid.java)

## 离线阅读与练习

用浏览器直接打开 `docs/index.html`。按 `/` 搜索笔记，点击自测题展开答案。页面内嵌了样式、脚本和示例源码。

安装 JDK 11 或更高版本后，在仓库根目录运行以下命令，检查金额换算、实例复用和边界条件。

```sh
java examples/Bid.java
```

## 更新笔记

GitHub Pages 的发布目录为 `main` 分支的 `/docs`。新增条目时，在 `docs/index.html` 中更新正文、目录和篇数，并在此处补上对应链接。每篇使用固定的锚点，例如 `#item-01`。修改示例时，同时更新网页内嵌的下载内容和 `examples/` 下的源文件。
