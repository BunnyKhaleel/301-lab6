package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * class keeps track of list city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();
    /**
     * add city to list if dne
     * @param city name
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }
    /**
     * return sorted cities
     * @return
     * return lsit
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * city in list?
     * @param city
     * @return true if in list, false if not
     */
    public boolean hasCity(City city) {
        return citis.contains(city);
    }

    /**
     * delete city from list
     * @param city
     * @throws IllegalArgumentException if city not in list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * number of cities in list
     * @return list size
     */
    public int countCities() {
        return cities.size();
    }
}


/**
 * Used Gemini AI to help me walk through some issues when generating Javadoc
 */