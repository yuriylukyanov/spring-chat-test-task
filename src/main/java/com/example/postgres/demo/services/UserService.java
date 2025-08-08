package com.example.postgres.demo.services;

import com.example.postgres.demo.dto.SetLocationDTO;
import com.example.postgres.demo.entities.User;
import com.example.postgres.demo.exceptions.BadRequestException;
import com.example.postgres.demo.repositories.UserRepository;

import org.springframework.stereotype.Service;

import org.springframework.util.ObjectUtils;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final OpenStreetMapService openStreetMapService;

    public UserService(
            UserRepository userRepository,
            OpenStreetMapService openStreetMapService) {
        this.userRepository = userRepository;
        this.openStreetMapService = openStreetMapService;
    }

    public void setLocation(SetLocationDTO dto, User user) throws BadRequestException {
        if (ObjectUtils.isEmpty(dto.getPlaceId()))
            throw new BadRequestException("empty placeId");

        var locationDetailInfo = openStreetMapService.getDetailInformation(dto.getPlaceId());

        user.setPlaceId(locationDetailInfo.getPlaceId());
        user.setPlaceName(locationDetailInfo.getLocalName());
        user.setPlaceLon(locationDetailInfo.getCentroid().getCoordinates().get(0));
        user.setPlaceLat(locationDetailInfo.getCentroid().getCoordinates().get(1));

        userRepository.save(user);
    }

}
