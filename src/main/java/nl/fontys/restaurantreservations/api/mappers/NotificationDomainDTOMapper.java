package nl.fontys.restaurantreservations.api.mappers;

import nl.fontys.restaurantreservations.api.dtos.NotificationDTO;
import nl.fontys.restaurantreservations.bll.domains.NotificationDomain;

import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class NotificationDomainDTOMapper {
    public NotificationDomain toDomain(NotificationDTO dto) {
        return new NotificationDomain(
                dto.id(),
                dto.senderId(),
                dto.senderName(),
                dto.recipientId(),
                dto.recipientRole(),
                dto.message(),
                dto.createdAt()
        );
    }

    public List<NotificationDomain> listToDomain(List<NotificationDTO> dtos) {
        List<NotificationDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (NotificationDTO dto : dtos)
        {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public NotificationDTO toDTO(NotificationDomain domain) {
        return new NotificationDTO(
                domain.getId(),
                domain.getSenderId(),
                domain.getSenderName(),
                domain.getRecipientId(),
                domain.getRecipientRole(),
                domain.getMessage(),
                domain.getCreatedAt()
        );
    }

    public List<NotificationDTO> listToDTO(List<NotificationDomain> domains) {
        List<NotificationDTO> dtos = new java.util.ArrayList<>(Collections.emptyList());
        for (NotificationDomain domain : domains)
        {
            dtos.add(toDTO(domain));
        }
        return dtos;
    }
}
