package ua.knu.chef.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.knu.chef.model.Salad;
import ua.knu.chef.model.Vegetable;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChefServiceTest {

    @InjectMocks
    private ChefService chefService;

    @Mock
    private Salad mockSalad;

    private Vegetable veg1;
    private Vegetable veg2;

    @BeforeEach
    void setUp() {
        // Створюємо моки для овочів
        veg1 = mock(Vegetable.class);
        veg2 = mock(Vegetable.class);
    }

    @Test
    void testCalculateTotalCalories() {
        when(veg1.getTotalCalories()).thenReturn(50.0);
        when(veg2.getTotalCalories()).thenReturn(100.0);
        
        when(mockSalad.getVegetables()).thenReturn(Arrays.asList(veg1, veg2));

        double total = chefService.calculateTotalCalories(mockSalad);
        
        assertEquals(150.0, total, 0.001);
    }

    @Test
    void testFindVegetablesByCalorieRange() {
        when(veg1.getCaloriesPer100g()).thenReturn(25.0);
        when(veg2.getCaloriesPer100g()).thenReturn(45.0);
        
        when(mockSalad.getVegetables()).thenReturn(Arrays.asList(veg1, veg2));

        List<Vegetable> result = chefService.findVegetablesByCalorieRange(mockSalad, 20.0, 30.0);
        
        assertEquals(1, result.size());
        assertEquals(veg1, result.get(0));
    }
}
