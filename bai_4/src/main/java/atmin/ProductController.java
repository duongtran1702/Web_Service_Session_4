package atmin;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/atmin/v1/products")
public class ProductController {

    private static final List<Product> products = new ArrayList<>();
    static {
        products.add(new Product("P001", "Laptop Dell", 1500.0, 10));
        products.add(new Product("P002", "Mouse Logistics", 25.0, 50));
    }

    // 1. PUT API
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updateData) {

        Optional<Product> existingProductOpt = products.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Cập nhật thất bại: Sản phẩm có ID " + productId + " không tồn tại.");
        }

        Product targetProduct = existingProductOpt.get();
        targetProduct.setProductName(updateData.getProductName());
        targetProduct.setPrice(updateData.getPrice());
        targetProduct.setQuantity(updateData.getQuantity());


        return ResponseEntity.ok(targetProduct);
    }

    // 2. DELETE API
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {

        Optional<Product> targetProductOpt = products.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (targetProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Xóa thất bại: Sản phẩm có ID " + productId + " không tồn tại.");
        }

        products.remove(targetProductOpt.get());

        return ResponseEntity.ok("Xóa thành công sản phẩm có ID: " + productId);
    }
}