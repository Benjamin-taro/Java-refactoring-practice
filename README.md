# Java Refactoring Practice

Spring Boot のリファクタリングを実践で学ぶ練習環境です。

## 始め方（GitHub Codespaces）

1. このリポジトリを GitHub に push する
2. GitHub 上で「Code」→「Codespaces」→「Create codespace on main」
3. ブラウザ上で VS Code が起動する
4. `001/` フォルダの `README.md` を開いて問題を確認する

## 問題の解き方

1. 問題フォルダ（`001/`, `002/` ...）の `README.md` を読む
2. `src/main/java/` の問題コードを読んでリファクタリングする
3. テストを実行して全パスを確認する：
   ```bash
   ./gradlew :001:test
   ```
4. テストが通ったら `REVEAL.md` を開いて解説を読む

## 新しい問題を追加するには

`DESIGN.md` の「問題作成ガイド」セクションを参照してください。
