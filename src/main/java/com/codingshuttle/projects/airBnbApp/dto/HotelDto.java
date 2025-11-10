package com.codingshuttle.projects.airBnbApp.dto;

import com.codingshuttle.projects.airBnbApp.entity.HotelContactInfo;
import com.codingshuttle.projects.airBnbApp.entity.Room;
import lombok.Data;

import java.util.List;

@Data
public class HotelDto {
    private Long id;
    private String name;
    private String city;
    private String photos;
    private String amenities;
    private HotelContactInfo contactInfo;
    private Boolean active;
    private List<RoomDto> rooms;
}
