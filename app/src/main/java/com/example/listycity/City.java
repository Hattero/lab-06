package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * Creates a city
     * @param city of city name
     * @param province of province name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /** returtns city name. */
    String getCityName(){
        return this.city;
    }
    /** returns province name. Never had to use it but will keep anyways*/
    String getProvinceName(){
        return this.province;
    }

    /** Compares by city name. */
    public int compareTo(City other) {
        return this.getCityName().compareTo(other.getCityName());
    }

    /** Two cities are equal if city name and province match. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city)
                && Objects.equals(province, other.province);
    }

    /** @return hash code consistent with equals */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }


}

