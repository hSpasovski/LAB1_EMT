package mk.ukim.finki.wp.lab1.dto;

import mk.ukim.finki.wp.lab1.model.Category;
import mk.ukim.finki.wp.lab1.model.State;

public class AccommodationDto {
    private Long id;
    private String name;
    private Category category;
    private Long hostId;
    private Integer numRooms;
    private State state;
    private Boolean isRented;

    public AccommodationDto() {}

    public AccommodationDto(Long id, String name, Category category, Long hostId, Integer numRooms, State state, Boolean isRented) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.hostId = hostId;
        this.numRooms = numRooms;
        this.state = state;
        this.isRented = isRented;
    }

    // getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Long getHostId() {
        return hostId;
    }

    public void setHostId(Long hostId) {
        this.hostId = hostId;
    }

    public Integer getNumRooms() {
        return numRooms;
    }

    public void setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Boolean getRented() {
        return isRented;
    }

    public void setRented(Boolean rented) {
        isRented = rented;
    }
}
