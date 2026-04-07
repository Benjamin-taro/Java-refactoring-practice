# 解説 003 — Separate Concerns（関心の分離）/ Move Method to Service

## このコードのコードスメル：Controller に入り込んだビジネスロジック

`UserController` の中に次のものが混在していました：
- HTTPリクエストのパース（本来のController責務 ✅）
- バリデーションロジック（ビジネスルール → Serviceへ）
- メールアドレス重複チェック（ビジネスルール → Serviceへ）
- 年齢カテゴリの判定（ビジネスルール → Serviceへ）
- HTTPレスポンスの構築（本来のController責務 ✅）

## リファクタリングパターン：Move Method to Service Layer

Spring Boot では Controller / Service / Repository の3層に責務を分けるのが基本です。

| 層 | 責務 |
|---|---|
| Controller | HTTPの入出力のみ |
| Service | ビジネスロジック、バリデーション |
| Repository | データの永続化 |

### After（例）
```java
@Service
public class UserService {
    private final UserRepository userRepository;

    public User createUser(String name, String email, int age) {
        validateUser(name, email, age);
        checkEmailDuplicate(email);
        String id = UUID.randomUUID().toString();
        User user = new User(id, name, email, age);
        userRepository.save(user);
        return user;
    }

    public String getAgeCategory(int age) {
        if (age < 18) return "未成年";
        if (age < 65) return "成人";
        return "シニア";
    }

    private void validateUser(String name, String email, int age) { ... }
    private void checkEmailDuplicate(String email) { ... }
}
```

## ポイント

- Controllerが薄くなり、HTTPの責務に集中できる
- Serviceはテストしやすい（HTTPなしでビジネスロジックをテストできる）
- 複数のControllerから同じServiceを再利用できる

## 次に見るとよいパターン

- **DTO パターン**：リクエスト・レスポンスの型を専用クラスで表現する
- **Exception Handler**：例外で制御フローを整理する（`@ControllerAdvice`）
