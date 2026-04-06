package com.venturebiz.sharecards.serviceImp;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.venturebiz.sharecards.dto.CreateBusinessCardDto;
import com.venturebiz.sharecards.model.BussinessCard;
import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.respositoy.BusinessCategoryRespository;
import com.venturebiz.sharecards.respositoy.BussinessCardRespository;
import com.venturebiz.sharecards.respositoy.SubBusinessCategoryRespository;
import com.venturebiz.sharecards.respositoy.UserRepository;
import com.venturebiz.sharecards.service.BussinessCardService;
import com.venturebiz.sharecards.util.S3Service;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class BussinessCardServiceImp implements BussinessCardService {

    private final UserRepository userRepository;
    private final BussinessCardRespository repo;
    private final S3Service s3Service;

    @Override
    public BussinessCard createCard(CreateBusinessCardDto dto,
                                    MultipartFile logo,
                                    MultipartFile physicalCard,
                                    Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BussinessCard card = new BussinessCard();

        // ✅ Map DTO → Entity
        card.setUser(user);
        card.setCompanyName(dto.getCompanyName());
        card.setDesignation(dto.getDesignation());
        card.setAddress(dto.getAddress());
        card.setBusinessDescription(dto.getBusinessDescription());
        card.setKeywords(dto.getKeywords());
        card.setCompanyWebsite(dto.getCompanyWebsite());

        card.setWhatsApp(dto.getWhatsApp());
        card.setLinkedIn(dto.getLinkedIn());
        card.setInstagram(dto.getInstagram());
        card.setFacebook(dto.getFacebook());
        card.setYouTube(dto.getYouTube());
        card.setTwitter(dto.getTwitter());

        card.setTemplateName(dto.getTemplateName());
        card.setTemplateId(dto.getTemplateId());
        if (logo != null && !logo.isEmpty()) {
            String logoPath = s3Service.uploadFile(logo, "company-logo", userId);
            card.setCompanyLogoPath(logoPath);
        }
        if (physicalCard != null && !physicalCard.isEmpty()) {
            String path = s3Service.uploadFile(physicalCard, "upload-physical-card", userId);
            card.setUploadPhysicalCardPath(path);
        }

        return repo.save(card);
    }
}