package com.example.listycity;

/**
 * Class that defines city
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     *
     * constructor for City class
     * @param city name of city
     * @param province name of province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * get city name
     * @return The city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * get province name
     * @return The province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * sorting city
     * @param o o city object
     * @return neg if before, 0 if equal, pos if after
     */
    @Override
    public int compareTo(Object o) {
        return this.city.compareTo(((City) o).getCity());
    }
}

/**
 * Used Gemini AI to help me walk through some issues when generating Javadoc
 */