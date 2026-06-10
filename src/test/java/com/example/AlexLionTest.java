package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AlexLionTest {

    @Mock
    private Predator predator;

    private AlexLion alexLion;

    @BeforeEach
    public void setUp() throws Exception {
        alexLion = new AlexLion(predator);
    }

    @Test
    public void getKittensReturnsAlwaysZero() {
        assertEquals(0, alexLion.getKittens());
    }

    @Test
    public void getFriendsReturnsAlexFriendsList() {
        List<String> expectedFriends = List.of("Марти", "Глория", "Мелман");
        assertEquals(expectedFriends, alexLion.getFriends());
    }

    @Test
    public void getPlaceOfLivingReturnsNewYorkZoo() {
        assertEquals("Нью-Йоркский зоопарк", alexLion.getPlaceOfLiving());
    }

    @Test
    public void alexLionAlwaysHasMane() {
        assertTrue(alexLion.doesHaveMane());
    }
}