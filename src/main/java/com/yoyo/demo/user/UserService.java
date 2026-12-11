package com.yoyo.demo.user;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        List<User> result = new ArrayList<>();
        for (UserEntity e : userRepository.findAll()) {
            result.add(toUser(e));
        }
        return result;
    }

    public long count() {
        return  userRepository.count();
    }

    public User create(User user) {

        if( userRepository.existsByName(user.name())  ){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "名字已經存在");
        }
        UserEntity entity = new UserEntity(user.name(), user.age());
        UserEntity saved = userRepository.save(entity);
        return toUser(saved);
    }
    public User findByName(String name) {
        UserEntity e = userRepository.findByName(name);
        if (e == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "找不到使用者：" + name);
        }
        return toUser(e);
    }



    private User toUser(UserEntity e) {
        return new User(e.getId(), e.getName(), e.getAge());
    }

    public User update(Long id, User user) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "找不到使用者id：" + id));
        if (!entity.getName().equals(user.name()) && userRepository.existsByName(user.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "名字已經存在");
        }

        entity.setName(user.name());
        entity.setAge(user.age());
        UserEntity saved = userRepository.save(entity);
        return toUser(saved);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "找不到使用者 id：" + id);
        }
        userRepository.deleteById(id);
    }

    public User findById(Long id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "找不到使用者id：" + id));
        return toUser(entity);
    }
}
