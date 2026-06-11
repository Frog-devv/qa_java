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
    private Feline feline;

    @Test
    public void getFoodReturnsPredatorFood() throws Exception {
        List<String> food = List.of("Животные", "Птицы", "Рыба");


        when(feline.getFood("Хищник")).thenReturn(food);

        Lion lion = new Lion("Самец", feline);
        List<String> actual = lion.getFood();

        assertEquals(food, actual);
    }

    @Test
    public void getKittensReturnsOne() throws Exception {

        when(feline.getKittens()).thenReturn(1);

        Lion lion = new Lion("Самец", feline);
        int actual = lion.getKittens();

        assertEquals(1, actual);
    }

    @Test
    public void constructorThrowsExceptionForWrongSex() {
        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion("Неизвестно", feline)
        );


        assertEquals(
                "Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage()
        );
    }
}