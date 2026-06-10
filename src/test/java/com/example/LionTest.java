package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LionTest {

    @Mock
    private Predator predator;

    @Test
    public void constructorThrowsExceptionForWrongSex() {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("Оно", predator, 1);
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }

    @Test
    public void getKittensReturnsCorrectCount() throws Exception {

        Lion lion = new Lion("Самец", predator, 3);
        assertEquals(3, lion.getKittens());
    }

    @Test
    public void getFoodReturnsPredatorFood() throws Exception {
        Lion lion = new Lion("Самка", predator, 1);
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");

        when(predator.eatMeat()).thenReturn(expectedFood);

        assertEquals(expectedFood, lion.getFood());
    }
}