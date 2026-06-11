package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CatTest {

    @Mock
    private Predator predator; // Мокаем чистый интерфейс

    private Cat cat;

    @BeforeEach
    public void init() {
        cat = new Cat(predator);
    }

    @Test
    public void getSoundReturnsMeow() {
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFoodReturnsPredatorFood() throws Exception {
        List<String> food = List.of("Животные", "Птицы", "Рыба");
        when(predator.eatMeat()).thenReturn(food);

        assertEquals(food, cat.getFood());
    }
}