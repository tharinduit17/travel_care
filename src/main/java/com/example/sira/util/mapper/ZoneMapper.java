package com.example.sira.util.mapper;

import com.example.sira.dto.request.zone.ZoneRequest;
import com.example.sira.dto.request.zone.ZoneUpdateRequest;
import com.example.sira.dto.request.zone.ZoneResponse;
import com.example.sira.entity.Zone;
import com.example.sira.enums.Deleted;
import com.example.sira.enums.Status;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public class ZoneMapper {

    public ZoneResponse toDTO(Zone obj) {
        if (obj == null) {
            return null;
        }
        return new ZoneResponse(obj.getId(), obj.getZoneName(), obj.getZoneDescription(),obj.getCreatedBy(),
                obj.getCreatedDate(), obj.getModifiedBy(),obj.getModifiedDate(), obj.getStatus(), obj.getInactiveReason(),obj.getIsDeleted());
    }

    public Zone updateEntityFromDTO(ZoneUpdateRequest updateRequest, Zone updateObj) {
        updateObj.setZoneName(updateRequest.getZoneName());
        updateObj.setZoneDescription(updateRequest.getZoneDescription());
        updateObj.setStatus(updateRequest.getStatus());
        updateObj.setInactiveReason(updateRequest.getInactiveReason());
        updateObj.setIsDeleted(Deleted.NO);

        return updateObj;
    }


    public Zone toEntitySave(ZoneRequest request) {
        Zone zone = new Zone();
        zone.setZoneName(request.getZoneName());
        zone.setZoneDescription(request.getZoneName());
        zone.setStatus(Status.ACTIVE);
        zone.setIsDeleted(Deleted.NO);

        return zone;
    }
}
