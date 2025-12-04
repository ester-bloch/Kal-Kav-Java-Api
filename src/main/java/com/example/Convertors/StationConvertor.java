package com.example.Convertors;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.DTOs.StationDto;
import com.example.Models.Station;
@Component
public class StationConvertor {
    @Autowired
    private Station_LineConvertor station_LineConvertor;
       public  StationDto toDTO(Station Station) {
        StationDto StationDTO = new StationDto();
        StationDTO.setId(Station.getId());
        StationDTO.setName(Station.getName());
        StationDTO.setLineStations(station_LineConvertor.toDTOList(Station.getLineStations()));
        return StationDTO;
    }

    public  Station toModel(StationDto StationDTO) {
        Station newStation = new Station();
        newStation.setId(StationDTO.getId());
        newStation.setName(StationDTO.getName());
        newStation.setLineStations(station_LineConvertor.toModelList(StationDTO.getLineStations()));
        return newStation;
    }

    public  List<StationDto> toDTOList(List<Station> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public  List<Station> toModelList(List<StationDto> list) {
        return list.stream().map(this::toModel).collect(Collectors.toList());
    }
}
