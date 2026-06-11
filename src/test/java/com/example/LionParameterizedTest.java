package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LionParameterizedTest {




    public static Stream<Object[]> getTestData() {
        return Stream.of(
                new Object[]{"Самец", true},
                new Object[]{"Самка", false}
        );
    }

    @ParameterizedTest
    @MethodSource("getTestData")
    public void shouldCheckHasMane(String sex, boolean expectedHasMane) throws Exception {

        Feline feline = Mockito.mock(Feline.class);


        Lion lion = new Lion(sex, feline);

        boolean actualHasMane = lion.doesHaveMane();

        assertEquals(expectedHasMane, actualHasMane);
    }
}