package com.dimas.tugas.model;

public class RecentsData {
    String placeName;
    String countryName;
    String price;
    int imageUrl;
    String description; // Menampung deskripsi unikx
    public RecentsData(String placeName, String countryName, String price, int imageUrl, String description) {
        this.placeName = placeName;
        this.countryName = countryName;
        this.price = price;
        this.imageUrl = imageUrl;
        this.description = description;
    }
    public String getPlaceName() { return placeName; }
    public String getCountryName() { return countryName; }
    public String getPrice() { return price; }
    public int getImageUrl() { return imageUrl; }
    public String getDescription() { return description; }
}