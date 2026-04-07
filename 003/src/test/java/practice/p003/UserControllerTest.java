package practice.p003;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import static org.assertj.core.api.Assertions.*;

class UserControllerTest {

    private UserController userController;

    @BeforeEach
    void setUp() {
        UserRepository repo = new UserRepository();
        userController = new UserController(repo);
    }

    @Test
    void 正常なユーザーが登録できる() {
        var request = Map.<String, Object>of("name", "山田太郎", "email", "taro@example.com", "age", 30);
        ResponseEntity<Map<String, Object>> response = userController.createUser(request);
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).containsKey("id");
    }

    @Test
    void 名前なしは400エラー() {
        var request = Map.<String, Object>of("name", "", "email", "taro@example.com", "age", 30);
        ResponseEntity<Map<String, Object>> response = userController.createUser(request);
        assertThat(response.getStatusCode().value()).isEqualTo(400);
        assertThat(response.getBody().get("error").toString()).contains("名前");
    }

    @Test
    void 不正なメールアドレスは400エラー() {
        var request = Map.<String, Object>of("name", "山田太郎", "email", "invalid-email", "age", 30);
        ResponseEntity<Map<String, Object>> response = userController.createUser(request);
        assertThat(response.getStatusCode().value()).isEqualTo(400);
    }

    @Test
    void 不正な年齢は400エラー() {
        var request = Map.<String, Object>of("name", "山田太郎", "email", "taro@example.com", "age", -1);
        ResponseEntity<Map<String, Object>> response = userController.createUser(request);
        assertThat(response.getStatusCode().value()).isEqualTo(400);
    }

    @Test
    void メールアドレス重複は400エラー() {
        var request = Map.<String, Object>of("name", "山田太郎", "email", "dup@example.com", "age", 30);
        userController.createUser(request);
        var request2 = Map.<String, Object>of("name", "鈴木花子", "email", "dup@example.com", "age", 25);
        ResponseEntity<Map<String, Object>> response = userController.createUser(request2);
        assertThat(response.getStatusCode().value()).isEqualTo(400);
        assertThat(response.getBody().get("error").toString()).contains("メールアドレス");
    }

    @Test
    void 存在しないユーザーは404() {
        ResponseEntity<Map<String, Object>> response = userController.getUser("nonexistent");
        assertThat(response.getStatusCode().value()).isEqualTo(404);
    }

    @Test
    void ユーザー取得で年齢カテゴリが返る() {
        var request = Map.<String, Object>of("name", "山田太郎", "email", "taro@example.com", "age", 30);
        var created = userController.createUser(request);
        String id = created.getBody().get("id").toString();

        ResponseEntity<Map<String, Object>> response = userController.getUser(id);
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody().get("ageCategory")).isEqualTo("成人");
    }

    @Test
    void 未成年カテゴリの判定() {
        var request = Map.<String, Object>of("name", "子供", "email", "child@example.com", "age", 15);
        var created = userController.createUser(request);
        String id = created.getBody().get("id").toString();
        ResponseEntity<Map<String, Object>> response = userController.getUser(id);
        assertThat(response.getBody().get("ageCategory")).isEqualTo("未成年");
    }

    @Test
    void シニアカテゴリの判定() {
        var request = Map.<String, Object>of("name", "高齢者", "email", "senior@example.com", "age", 70);
        var created = userController.createUser(request);
        String id = created.getBody().get("id").toString();
        ResponseEntity<Map<String, Object>> response = userController.getUser(id);
        assertThat(response.getBody().get("ageCategory")).isEqualTo("シニア");
    }
}
