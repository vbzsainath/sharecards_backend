package com.venturebiz.sharecards.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.web.multipart.MultipartFile;

import com.venturebiz.sharecards.dto.CreateBusinessCardDto;
import com.venturebiz.sharecards.model.BussinessCard;
public interface BussinessCardService {

	BussinessCard createCard(CreateBusinessCardDto dto,
            MultipartFile logo,
            MultipartFile physicalCard,
            Long userId);
}
