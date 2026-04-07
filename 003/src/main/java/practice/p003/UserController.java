package practice.p003;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody Map<String, Object> request) {
        String name = (String) request.get("name");
        String email = (String) request.get("email");
        int age = (int) request.get("age");

        // バリデーション
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "名前は必須です"));
        }
        if (email == null || !email.contains("@")) {
            return ResponseEntity.badRequest().body(Map.of("error", "有効なメールアドレスを入力してください"));
        }
        if (age < 0 || age > 150) {
            return ResponseEntity.badRequest().body(Map.of("error", "年齢が不正です"));
        }

        // メールアドレスの重複チェック
        boolean emailExists = userRepository.findAll().stream()
            .anyMatch(u -> u.getEmail().equals(email));
        if (emailExists) {
            return ResponseEntity.badRequest().body(Map.of("error", "このメールアドレスはすでに登録されています"));
        }

        // ユーザー作成
        String id = UUID.randomUUID().toString();
        User user = new User(id, name, email, age);
        userRepository.save(user);

        return ResponseEntity.ok(Map.of(
            "id", id,
            "name", name,
            "message", "ユーザーを登録しました"
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUser(@PathVariable String id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        User user = userOpt.get();

        // 年齢に応じてカテゴリを付与するビジネスロジック
        String ageCategory;
        if (user.getAge() < 18) {
            ageCategory = "未成年";
        } else if (user.getAge() < 65) {
            ageCategory = "成人";
        } else {
            ageCategory = "シニア";
        }

        return ResponseEntity.ok(Map.of(
            "id", user.getId(),
            "name", user.getName(),
            "email", user.getEmail(),
            "age", user.getAge(),
            "ageCategory", ageCategory
        ));
    }
}
