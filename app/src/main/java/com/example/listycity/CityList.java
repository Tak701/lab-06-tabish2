package com.example.listycity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * This is a class that keeps track of a list of city objects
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
     * This checks if a City exists in the list.
     * @param city
     * The City to check.
     * @return
     * It returns true if the City exists in the list and false if it doesn't
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This removes a City from the list if it exists.
     * @param city
     * The City to remove.
     * @throws IllegalArgumentException
     * If the City does not exist in the list.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("No City exists in the list.");
        }
        cities.remove(city);
    }

    /**
     * This returns the total number of Cities in the list.
     * @return
     * The number of cities currently stored in the list.
     */
    public int countCities() {
        return cities.size();
    }


}