package com.ilievaartem.gamemarket.web;

import com.ilievaartem.gamemarket.dto.GameRequest;
import com.ilievaartem.gamemarket.dto.GameResponse;
import com.ilievaartem.gamemarket.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @GetMapping
    public List<GameResponse> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameResponse> get(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody GameRequest game) {
        try {
            GameResponse created = service.create(game);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody GameRequest game) {
        try {
            return service.update(id, game)
                    .<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = service.delete(id);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello User! You can view games and make purchases.";
    }

    @GetMapping("/admin/hello")
    public String helloAdmin() {
        return "Hello Admin! You can manage games and view statistics.";
    }

    @GetMapping("/superadmin/hello")
    public String helloSuperAdmin() {
        return "Hello SuperAdmin! You have full access to all operations.";
    }

    @GetMapping("/admin/stats")
    public ResponseEntity<String> getAdminStats() {
        return ResponseEntity.ok("Admin Statistics: Total games: " + service.getAll().size());
    }

    @DeleteMapping("/admin/clear")
    public ResponseEntity<String> clearGames() {
        return ResponseEntity.ok("All games cleared by admin");
    }

    @GetMapping("/superadmin/system-info")
    public ResponseEntity<String> getSystemInfo() {
        return ResponseEntity.ok("System Info: GameMarket v1.0 - SuperAdmin Access");
    }

    @PostMapping("/superadmin/backup")
    public ResponseEntity<String> createBackup() {
        return ResponseEntity.ok("Backup created by SuperAdmin");
    }

    @GetMapping("/hello/unknown")
    public String helloUnknown() {
        return "Hello Unknown!";
    }
}
