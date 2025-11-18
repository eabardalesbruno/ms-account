package world.inclub.account.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserType;
import world.inclub.account.domain.port.service.UserTypeServicePort;

@RestController
@RequestMapping("/api/v2/user-types")
public class UserTypeController {
    @Autowired
    private UserTypeServicePort userTypeService;

    @GetMapping
    public Flux<UserType> getAll() {
        return userTypeService.findAll();
    }

    @GetMapping("/{userid}")
    public Mono<UserType> getByUserid(@PathVariable Long userid) {
        return userTypeService.findByUserid(userid);
    }

    @PostMapping
    public Mono<UserType> create(@RequestBody UserType userType) {
        return userTypeService.save(userType);
    }

    @PutMapping
    public Mono<UserType> update(@RequestBody UserType userType) {
        return userTypeService.update(userType);
    }

    @DeleteMapping("/{userid}")
    public Mono<Void> delete(@PathVariable Long userid) {
        return userTypeService.deleteByUserid(userid);
    }
}
