package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City newCity = new City("Calgary", "Alberta");

        assertFalse(cityList.hasCity(newCity));

        cityList.add(newCity);
        assertTrue(cityList.hasCity(newCity));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.hasCity(city));

        cityList.delete(city);

        assertEquals(1, cityList.getCities().size());
        assertFalse(cityList.hasCity(city));
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());

        City city1 = new City("Halifax", "NS");
        cityList.add(city1);
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Toronto", "ON"));
        assertEquals(2, cityList.countCities());

        cityList.delete(city1);
        assertEquals(1, cityList.countCities());
    }
}