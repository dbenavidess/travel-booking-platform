package com.example.travelbooking.mapper;

import com.example.travelbooking.dto.BookingDTO;
import com.example.travelbooking.model.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);
    @Mapping(source = "id", target = "id")
    @Mapping(source = "type", target = "type")
    @Mapping(source = "itemId", target = "itemId")
    @Mapping(source = "bookingDate", target = "bookingDate")
    @Mapping(source = "totalAmount", target = "totalAmount")
    @Mapping(source = "currency", target = "currency")
    BookingDTO toDTO(Booking booking);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "type", target = "type")
    @Mapping(source = "itemId", target = "itemId")
    @Mapping(source = "bookingDate", target = "bookingDate")
    @Mapping(source = "totalAmount", target = "totalAmount")
    @Mapping(source = "currency", target = "currency")
    Booking toEntity(BookingDTO bookingDTO);
}