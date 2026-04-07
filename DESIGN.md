# Java Spring Boot リファクタリング練習プロジェクト 設計書

---

## 1. プロジェクト概要

このプロジェクトは、GitHub Codespaces を使ってブラウザだけで完結する Spring Boot リファクタリング練習環境です。

### コンセプト

- **問題番号だけを提示**：問題を解くまでテーマ名（リファクタリングパターン名）は一切見せない
- **自力発見を促す**：「なんか変だな」と感じる力を養うことを目的とする
- **テストで動作保証**：テストが通れば振る舞いを壊していない証明になる
- **REVEAL.md で答え合わせ**：テストがグリーンになって初めて `REVEAL.md` でパターン名・解説を確認する

### 技術スタック

| 項目 | 内容 |
|------|------|
| フレームワーク | Spring Boot 3.2.0 |
| ビルドツール | Gradle（multi-module構成） |
| 言語バージョン | Java 17 |
| テストフレームワーク | JUnit 5（Spring Boot Starter Test） |
| 開発環境 | GitHub Codespaces（devcontainer） |

---

## 2. フォルダ構成

```
Java-refactoring-practice/
├── DESIGN.md                         ← この設計書
├── README.md                         ← Codespacesの起動方法・プロジェクト説明
├── settings.gradle                   ← 全問題をinclude
├── .devcontainer/
│   └── devcontainer.json             ← Java 17 + Gradle環境の定義
├── 001/
│   ├── build.gradle                  ← 問題ごとのビルド設定
│   ├── README.md                     ← 問題文（テーマ名なし）
│   ├── src/
│   │   ├── main/java/practice/p001/ ← 問題コード（リファクタリング対象）
│   │   └── test/java/practice/p001/ ← テストコード
│   └── REVEAL.md                     ← 正解後に開く解説（パターン名・Before/After）
├── 002/
│   └── ...
└── ...
```

### 設計方針

- 各問題は独立したGradleサブモジュールとして管理する
- パッケージ名は `practice.p001`、`practice.p002` のように問題番号に対応させる
- `REVEAL.md` は問題フォルダ直下に置き、テスト成功前に開かないよう学習者の自制心に委ねる

---

## 3. 問題を解くワークフロー（学習者向け）

### Step 1: Codespaces の起動

1. GitHubリポジトリを開く
2. `Code` ボタン → `Codespaces` タブ → `Create codespace on main` をクリック
3. devcontainer が自動的にセットアップされるまで待つ（初回は数分かかる）
4. VS Code がブラウザで開いたら準備完了

### Step 2: 問題を確認する

1. 解きたい問題（例：`001/`）の `README.md` を開いて問題文を読む
2. `src/main/java/practice/p001/` のコードを読む
3. **「何か変だな」と感じる箇所を探す**（この段階でテーマを調べないこと）

### Step 3: リファクタリングする

1. 気になる箇所をリファクタリングする
2. 途中でテストを実行して振る舞いが壊れていないか確認する
3. 「これで良い」と思ったら最終テストを実行する

### Step 4: テストを実行する

```bash
# 特定の問題のテストだけ実行
./gradlew :001:test

# 全問題のテストを一括実行
./gradlew test
```

テストが全てグリーンになったら成功です。

### Step 5: 答え合わせ

テスト成功後、`001/REVEAL.md` を開いてリファクタリングパターンの名前と解説を確認する。

> ⚠️ テスト成功前に `REVEAL.md` を開かないこと！自力で気づく体験が学習効果の核心です。

---

## 4. 新規問題作成ガイド（問題作成者向け）

> **このセクションが設計書の核心部分です。**
> 新しい問題を追加する際は、このガイドに沿って作成してください。

---

### 4-1. 問題作成の心構え

#### テーマを先に決めてからコードを書く

問題を作るときは「どのリファクタリングパターンを練習させたいか」を先に決めます。ただし、**問題文（README.md）にはテーマ名を書きません**。テーマはコードの「におい（コードスメル）」として表現します。

#### テーマ例一覧

| カテゴリ | テーマ例 |
|----------|----------|
| メソッド | Extract Method、メソッドの長さ削減 |
| 変数・定数 | Magic Number 除去、説明変数の導入 |
| クラス設計 | Extract Class、Single Responsibility Principle |
| Spring MVC | Controller/Service 分離、薄いController |
| データ転送 | DTO パターン、エンティティの露出防止 |
| エラー処理 | 例外ハンドリング整理、@ControllerAdvice |
| デザインパターン | Strategy Pattern、Builder Pattern、Null Object Pattern |
| コード品質 | 過度なコメント除去、重複コード除去（DRY原則） |
| 条件分岐 | ガード節によるネスト解消、早期リターン |

#### 良い問題の3条件

1. **「なんか変」と感じられる**：コードを読んだときに違和感を覚えるが、すぐにパターン名は思い浮かばない
2. **テストで動作保証できる**：振る舞いをテストで表現でき、リファクタリング前後で同じ結果になる
3. **1問で1テーマに絞る**：複数の問題を混在させない。欲張って詰め込まない

---

### 4-2. ステップバイステップの作成手順

#### Step 1: 番号を決める

既存の問題の最大番号 + 1 を新しい番号にします。

```bash
ls -d [0-9]*/  # 既存の問題一覧を確認
```

以下の手順では新しい問題番号を `00X` と表記します。

#### Step 2: フォルダをコピーして雛形を作る

```bash
cp -r 001 00X
```

#### Step 3: `settings.gradle` に追記する

```groovy
// settings.gradle
include '001'
include '002'
include '00X'  // ← 追記
```

#### Step 4: 問題コード（汚いバージョン）を書く

`src/main/java/practice/p00X/` 配下にコードを書きます。

- **パッケージ名**は `practice.p00X` に変更する
- わざと「コードスメル」を入れた、動くが読みにくいコードにする
- コメントでヒントを入れすぎない

#### Step 5: テストを書く

`src/test/java/practice/p00X/` 配下にテストを書きます。

テスト作成のポイント（詳細は [4-4. テストの書き方指針](#4-4-テストの書き方指針) 参照）：

- 振る舞い（inputに対するoutput）だけを検証する
- クラス名・メソッド名の変更に耐えられる設計にする

#### Step 6: README.md を書く

[README.md テンプレート](#readmemd-テンプレート) を使って問題文を書きます。

**絶対に守ること**：テーマ名・パターン名を書かない

#### Step 7: REVEAL.md を書く

[REVEAL.md テンプレート](#revealmd-テンプレート) を使って解説を書きます。

- コードスメルの説明
- パターン名と概念の説明
- Before/After のコード例
- 関連パターン・参考リンク

#### Step 8: 初期状態のテスト確認

**問題コードのまま**（リファクタリング前）の状態でテストを実行します。

```bash
./gradlew :00X:test
```

> ⚠️ **この時点でテストがパスしていなければなりません。**
> 問題コードは「動いているが汚い」コードです。テストが落ちていたら問題コードのバグです。

#### Step 9: リファクタリング後のテスト確認

自分でリファクタリングして、テストが引き続きパスすることを確認します。

```bash
./gradlew :00X:test
```

> ✅ リファクタリング後もテストがパスすれば、問題として成立しています。
> 確認後、**問題コードを元の汚い状態に戻す**ことを忘れずに。

---

### 4-3. 各ファイルのテンプレート

#### README.md テンプレート

```markdown
# 問題 00X

## コード

`src/main/java/practice/p00X/` を確認してください。

## 課題

このコードは正しく動いていますが、何か気になる点がありませんか？
気になった部分をリファクタリングしてください。

## 確認方法

\`\`\`bash
./gradlew :00X:test
\`\`\`

テストが全てパスしたら `REVEAL.md` を開いてください。
```

#### REVEAL.md テンプレート

```markdown
# 解説 00X — [パターン名]

## このコードのコードスメル

（何が問題だったかを具体的に説明する。「〇〇が〇〇になっていて読みにくい」など）

## リファクタリングパターン：[パターン名]

（パターンの目的・概念・適用する状況を説明する）

## Before / After

**Before（問題コード）:**

\`\`\`java
// リファクタリング前のコード
\`\`\`

**After（リファクタリング後）:**

\`\`\`java
// リファクタリング後のコード
\`\`\`

## 関連するパターン・参考

- 次に学ぶとよいパターン：〇〇
- 参考：[Refactoring Guru - パターン名](https://refactoring.guru/ja/...)
```

#### build.gradle テンプレート

```groovy
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.2.0'
    id 'io.spring.dependency-management' version '1.1.4'
}

group = 'practice'
version = '0.0.1'
sourceCompatibility = '17'

repositories {
    mavenCentral()
}

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}

test {
    useJUnitPlatform()
}
```

---

### 4-4. テストの書き方指針

#### 振る舞いだけをテストする

テストはコードの**外から観察できる振る舞い**だけを検証します。内部実装の詳細（クラス名、private メソッドの存在など）はテストしません。

```java
// ❌ 悪い例：実装の詳細に依存している
OrderService service = new OrderService(new OrderRepository());
assertNotNull(service.getOrderRepository()); // フィールドの存在を確認するテスト

// ✅ 良い例：振る舞いだけを確認
OrderService service = new OrderService(...);
Order result = service.findById(1L);
assertEquals("expected-value", result.getSomeField());
```

#### クラス名・メソッド名の変更に耐えられるテストを書く

リファクタリング後にクラスが分割されたりメソッド名が変わっても、テストが壊れないように書きます。Spring の DI を活用する場合は、インターフェースや Spring コンテキスト経由でテストするのが効果的です。

#### 初期コードでテストがパスすること

リファクタリング前の「汚いコード」でテストがパスすることを確認します。これはリファクタリングの定義（**外から見た振る舞いを変えずに内部構造を改善する**）に対応しています。

#### モックは使いすぎない

Spring Boot の `@SpringBootTest` や `@WebMvcTest` などを活用して、できるだけ実際の動作に近い状態でテストします。モックは I/O（DB、外部API）など本当に必要な箇所だけに限定します。

---

### 4-5. チェックリスト

問題を追加したら、以下を確認してください。

```
□ 番号は連番になっているか（抜け番がないか）
□ settings.gradle に include '00X' を追記したか
□ build.gradle のパッケージ・設定を更新したか
□ README.md にテーマ名・パターン名が入っていないか
□ 問題コードの状態でテストがパスするか確認したか（./gradlew :00X:test）
□ 自分でリファクタリングしてテストがパスするか確認したか
□ 確認後、問題コードを汚い状態に戻したか
□ REVEAL.md に Before/After と十分な解説が書いてあるか
□ REVEAL.md の解説はテーマ名を知らない人にもわかる内容か
```

---

## 5. `settings.gradle` の管理方法

`settings.gradle` はプロジェクトルートに置き、全問題のサブモジュールを列挙します。

```groovy
// settings.gradle
rootProject.name = 'java-refactoring-practice'

include '001'
include '002'
include '003'
// 新しい問題を追加するたびにここに追記する
```

### 追記ルール

- 必ず番号順に並べる
- コメントで区切りを入れない（シンプルに保つ）
- 番号は0埋め3桁（`001`, `002`, ... `010`, `011`, ...）

### 問題一覧の確認

```bash
# 登録済みの問題を確認
grep "include" settings.gradle
```

---

## 6. Codespaces の devcontainer 設定

`.devcontainer/devcontainer.json` の内容と各設定の説明です。

```json
{
  "name": "Java Refactoring Practice",
  "image": "mcr.microsoft.com/devcontainers/java:17",
  "features": {
    "ghcr.io/devcontainers/features/java:1": {
      "version": "17",
      "installGradle": "true",
      "gradleVersion": "8.5"
    }
  },
  "customizations": {
    "vscode": {
      "extensions": [
        "vmware.vscode-spring-boot",
        "vscjava.vscode-java-pack",
        "vscjava.vscode-gradle",
        "vscjava.vscode-spring-initializr",
        "GabrielBB.vscode-lombok"
      ],
      "settings": {
        "java.configuration.updateBuildConfiguration": "automatic",
        "editor.formatOnSave": true,
        "java.compile.nullAnalysis.mode": "automatic"
      }
    }
  },
  "postCreateCommand": "./gradlew dependencies --quiet",
  "remoteUser": "vscode"
}
```

### 各設定の説明

| 設定 | 説明 |
|------|------|
| `image` | Microsoft 公式の Java devcontainer イメージ（Java 17 ベース） |
| `features.java` | Java 17 と Gradle 8.5 をインストール |
| `extensions` | Spring Boot サポート、Java 開発パック、Gradle サポートなど |
| `updateBuildConfiguration: automatic` | `build.gradle` 変更時に自動でクラスパスを更新 |
| `formatOnSave` | 保存時に自動フォーマット（コードスタイルの統一） |
| `postCreateCommand` | コンテナ起動後に依存関係を事前ダウンロード（初回テスト実行を高速化） |

### 推奨 VS Code 拡張機能の役割

- **vscode-spring-boot**：Spring Boot の設定ファイル補完、Bean の可視化
- **vscode-java-pack**：Java 言語サポート、デバッガ、テストランナー
- **vscode-gradle**：GradleタスクのGUI実行（`./gradlew` コマンドの代替）
- **vscode-spring-initializr**：Spring Initializr との連携（今回は不要だが将来のため）
- **vscode-lombok**：Lombokアノテーションのサポート（問題によっては使用）

---

## 付録：よくある質問

**Q. テストが最初からパスしないのはなぜ？**
A. 問題コードにバグが混入しています。問題コードは「汚いが動く」状態でなければなりません。`REVEAL.md` で想定するリファクタリングを実施し、テストが通るよう問題コードを修正してください。

**Q. どのくらいの難易度の問題が良い？**
A. 「コードを3分読んで違和感を感じ、30分〜1時間でリファクタリングが完了する」レベルを目安にしてください。最初は簡単な Extract Method や Magic Number 除去から始めると良いです。

**Q. Spring Boot の機能を使わない問題を作っても良い？**
A. はい。`@Service`、`@Component` などの Spring アノテーションを使うだけで Spring らしくなります。Web（`@RestController`）を使う問題も作れますが、`@WebMvcTest` でテストを書く必要があり難易度が上がります。

**Q. 同じパターンを複数の問題で使っても良い？**
A. 問題数が増えてきたら同じパターンの応用問題を入れるのはOKです。ただし最初の数問は被らないように多様性を持たせてください。

---

*最終更新: 2026-04-07*
