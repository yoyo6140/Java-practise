package com.yoyo.demo.user;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;

@Tag(name = "使用者", description = "使用者的新增與查詢")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @Operation(summary = "取得所有使用者")
    @GetMapping
    public List<User> list() {
        return userService.findAll();
    }

    @Operation(summary = "新增使用者")
    @PostMapping
    public User create(@Valid @RequestBody User user) {
        return userService.create(user);
    }

    @Operation(summary = "用 id 取得使用者")
    @GetMapping("/{id}")
    public User findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @Operation(summary = "用名字查詢使用者")
    @GetMapping("/search")
    public User findByName(@PathVariable String name) {
        return userService.findByName(name);
    }

    @Operation(summary = "修改使用者")
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @Valid @RequestBody User user) {
        return userService.update(id, user);
    }

    @Operation(summary = "刪除使用者")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    @Operation(summary = "取得使用者總數")
    @GetMapping("/count")
    public long count() {
        return userService.count();
    }
}
