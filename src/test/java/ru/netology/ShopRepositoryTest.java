package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {

    @Test
    public void shouldRemoveExistingProduct() {
        ShopRepository repo = new ShopRepository();

        Product first = new Product(1, "Phone", 100);
        Product second = new Product(2, "Book", 200);
        Product third = new Product(3, "TV", 300);

        repo.add(first);
        repo.add(second);
        repo.add(third);

        repo.removeById(2);

        Product[] expected = {first, third};
        Product[] actual = repo.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionWhenRemovingMissingProduct() {
        ShopRepository repo = new ShopRepository();

        Product first = new Product(1, "Phone", 100);

        repo.add(first);

        Assertions.assertThrows(
                NotFoundException.class,
                () -> repo.removeById(999)
        );
    }
}