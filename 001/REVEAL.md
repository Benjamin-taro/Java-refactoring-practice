# 解説 001 — Extract Method（メソッドの抽出）

## このコードのコードスメル：Long Method（長すぎるメソッド）

`processOrder` メソッドは1つのメソッドの中に
「バリデーション」「金額計算」「メッセージ生成」という
3つの異なる責務が混在していました。

コメントで区切られているのはサインです。
「コメントで説明が必要な処理のかたまり」は、メソッドに切り出せることが多いです。

## リファクタリングパターン：Extract Method

処理のかたまりを独立したメソッドとして切り出す手法です。

### Before（抜粋）
```java
public OrderResult processOrder(Order order) {
    // バリデーション
    if (order.getCustomerId() == null || order.getCustomerId().isBlank()) {
        return new OrderResult(false, 0, "エラー: 顧客IDが指定されていません");
    }
    // ... さらに続く長いコード
}
```

### After（例）
```java
public OrderResult processOrder(Order order) {
    OrderResult validationError = validate(order);
    if (validationError != null) return validationError;

    double total = calculateTotal(order);
    String message = buildMessage(total, calculateDiscountRate(order));

    return new OrderResult(true, total, message);
}

private OrderResult validate(Order order) { ... }
private double calculateDiscountRate(Order order) { ... }
private double calculateTotal(Order order) { ... }
private String buildMessage(double total, double discountRate) { ... }
```

## ポイント

- メソッド名が「何をするか」を表すようになる
- 各メソッドが単独でテスト・再利用できる
- コメントがなくてもコードが読める

## 次に見るとよいパターン

- **Extract Class**：責務が大きくなったらクラスに切り出す
- **Replace Temp with Query**：一時変数を計算メソッドに置き換える
