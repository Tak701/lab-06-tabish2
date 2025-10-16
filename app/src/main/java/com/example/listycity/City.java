package com.example.listycity;
import java.util.Objects;
/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /**
     * The name of the city.
     */
    private String city;

    /**
     * The name of the province where the city is located.
     */
    private String province;

    /**
     * This is the constructor for the City class.
     * It initializes a city with its name and province.
     *
     * @param city
     * The name of the city.
     * @param province
     * The name of the province where the city is located.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city.
     *
     * @return
     * Returns the name of the city.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the name of the province.
     *
     * @return
     * Returns the name of the province.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by their names.
     * This method is used to sort city objects alphabetically
     * according to their city names.
     *
     * @param o
     * The city object to compare with.
     * @return
     * A negative integer, zero, or a positive integer as
     * this city's name is lexicographically less than, equal to,
     * or greater than the specified city's name.
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        City other = (City) obj;
        return city.equals(other.city) && province.equals(other.province);
    }

}
