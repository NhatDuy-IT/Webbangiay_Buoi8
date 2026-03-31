package ShopBanGiay.example.ShopBanGiay.service;

import ShopBanGiay.example.ShopBanGiay.model.Category;
import ShopBanGiay.example.ShopBanGiay.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
