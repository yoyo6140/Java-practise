package com.yoyo.demo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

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

    @Operation(summary = "用名字查詢使用者")
    @GetMapping("/{name}")
    public User findByName(@PathVariable String name) {
        return userService.findByName(name);
    }
}
