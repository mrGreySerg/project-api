package org.serg.spring.sergkusapp.util;

import org.serg.spring.sergkusapp.dto.UniversityGroupDto;
import org.serg.spring.sergkusapp.entity.UniversityGroup;

public class UniversityGroupMapperToDto {

    public static UniversityGroupDto convertToDto(UniversityGroup universityGroup) {
        UniversityGroupDto universityGroupDto = new UniversityGroupDto(
                universityGroup.getGroupId(),
                universityGroup.getGroupNumber()
        );

        return universityGroupDto;

    }

}
