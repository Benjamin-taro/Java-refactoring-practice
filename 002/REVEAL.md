# 解説 002 — Replace Magic Number with Symbolic Constant（マジックナンバーの除去）

## このコードのコードスメル：Magic Number

コード中に `0.15`、`0.08`、`50`、`100000` などの数値が直接書かれていました。
これらは「マジックナンバー」と呼ばれます。

なぜ `0.15` なのか？なぜ `50` なのか？コードを読んだだけではわかりません。

## リファクタリングパターン：Replace Magic Number with Symbolic Constant

数値に名前をつけて定数（`static final`）または `enum` として定義します。

### Before（抜粋）
```java
if ("GOLD".equals(memberType)) {
    subtotal = subtotal * (1 - 0.15);
}
if (quantity >= 50) {
    subtotal = subtotal * (1 - 0.10);
}
```

### After（例）
```java
private static final double GOLD_MEMBER_DISCOUNT = 0.15;
private static final double BULK_DISCOUNT_LARGE = 0.10;
private static final int BULK_THRESHOLD_LARGE = 50;

if ("GOLD".equals(memberType)) {
    subtotal = subtotal * (1 - GOLD_MEMBER_DISCOUNT);
}
if (quantity >= BULK_THRESHOLD_LARGE) {
    subtotal = subtotal * (1 - BULK_DISCOUNT_LARGE);
}
```

さらに `enum` を使うとより表現力が上がります：
```java
public enum MemberType {
    GOLD(0.15), SILVER(0.08), BRONZE(0.03), NONE(0.0);

    private final double discountRate;
    MemberType(double discountRate) { this.discountRate = discountRate; }
    public double getDiscountRate() { return discountRate; }
}
```

## ポイント

- 数値の「意味」がコードから伝わる
- 割引率を変更するとき1箇所だけ直せばよい
- 定数名がドキュメントになる

## 次に見るとよいパターン

- **Replace Type Code with Enum**：文字列の種別コードを enum に置き換える
- **Introduce Parameter Object**：引数が増えてきたらオブジェクトにまとめる
