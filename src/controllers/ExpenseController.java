// REST Controller Skeleton
@RestController
public class ExpenseController {
    @PostMapping("/expenses")
    public ResponseEntity<?> addExpense() {
        return ResponseEntity.ok();
    }
}
