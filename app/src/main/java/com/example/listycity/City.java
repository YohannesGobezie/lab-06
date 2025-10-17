package com.example.listycity;

/**
 * This is a class that defines a City.
 * A City object contains a city name and province.
 * */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * Constructs a new City object with a specified city name and province name.
     * @param city the name of the city
     * @param province the name of the province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city
     * @return
     *      Return city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the name of the province
     * @return
     *      Return province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares the current objects city with another object's city
     * Cities are compared alphabetically
     * @param o the object to be compared
     * @return
     *      Return negative integer, 0, or positive integer depending on
     *      if the current city is less than, equal to, or greater than
     *      the object being compared
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Compares the current objects city to another city
     * Two objects are equal if they have the same city name
     * @param o the object to compare with
     * @return
     *      Return true if the two cities have the same name, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City otherCity = (City) o;
        return city.equals(otherCity.city) && province.equals(otherCity.province);
    }

    /**
     * Get a hash code value for the city
     * @return
     *      Return a hash code value for the city
     */
    @Override
    public int hashCode() {
        return city.hashCode();
    }
}
