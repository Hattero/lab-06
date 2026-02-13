package com.example.listycity;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
    /**
     * This returns a bool based on if a city is in a given list
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }
    /**
     * This removes a given city from the list, no return
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }
    /**
     * @return
     * Returns the size of the list
     */
    public int countCities() {
        return cities.size();
    }


}

