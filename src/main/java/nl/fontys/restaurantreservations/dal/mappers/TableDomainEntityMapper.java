package nl.fontys.restaurantreservations.dal.mappers;

import nl.fontys.restaurantreservations.bll.domains.TableDomain;
import nl.fontys.restaurantreservations.dal.entities.TableEntity;

import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class TableDomainEntityMapper {
    public TableDomain toDomain(TableEntity entity) {
        return new TableDomain(
                entity.getId(),
                entity.getTableNumber(),
                entity.getCapacity(),
                entity.getStatus()
        );
    }

    public List<TableDomain> listToDomain(List<TableEntity> entities) {
        List<TableDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (TableEntity entity : entities)
        {
            domains.add(toDomain(entity));
        }
        return domains;
    }

    public TableEntity toEntity(TableDomain domain) {
        TableEntity entity = new TableEntity();

        entity.setId(domain.getId());
        entity.setTableNumber(domain.getTableNumber());
        entity.setCapacity(domain.getCapacity());
        entity.setStatus(domain.getStatus());

        return entity;
    }

    public List<TableEntity> listToEntity(List<TableDomain> domains) {
        List<TableEntity> entities = new java.util.ArrayList<>(Collections.emptyList());
        for (TableDomain domain : domains)
        {
            entities.add(toEntity(domain));
        }
        return entities;
    }
}
