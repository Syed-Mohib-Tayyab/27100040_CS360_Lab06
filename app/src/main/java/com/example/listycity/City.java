package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {
    /**
     * Name of the city.
     */
    private String city;

    /**
     * Name of the province.
     */
    private String province;

    /**
     * Creates a City object.
     *
     * @param city city name
     * @param province province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns city name.
     *
     * @return city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns province name.
     *
     * @return province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by city name.
     *
     * @param o other city object
     * @return compare result based on city name
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Checks whether two city objects are equal by city and province.
     *
     * @param o object to compare
     * @return true if both city and province match
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof City)) {
            return false;
        }
        City city1 = (City) o;
        return Objects.equals(city, city1.city) && Objects.equals(province, city1.province);
    }

    /**
     * Returns hash code consistent with equals().
     *
     * @return hash code for city and province
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
