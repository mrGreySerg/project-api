package org.serg.spring.sergkusapp.repository;

import org.serg.spring.sergkusapp.entity.UniversityGroup;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UniversityGroupRepository extends JpaRepository<UniversityGroup, Long> {
    UniversityGroup findUniversityGroupsByGroupId(Long groupId);
}
