package com.example;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class Controller {

    @GetMapping("/solve")
    public ResponseEntity<?> runSolve(@RequestParam String[][] data) {
        int[][] sol = Solver.getSolution(data);
        if (sol == null) {
            return ResponseEntity.unprocessableEntity().body("no solution");
        }
        return ResponseEntity.ok(sol);
    }
}
