package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.ProjectInfo;
import com.mycompany.myapp.domain.Resource;
import com.mycompany.myapp.service.dto.ProjectInfoDTO;
import com.mycompany.myapp.service.dto.ResourceDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProjectInfo} and its DTO {@link ProjectInfoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectInfoMapper extends EntityMapper<ProjectInfoDTO, ProjectInfo> {
    @Mapping(target = "resources", source = "resources", qualifiedByName = "resourceIdSet")
    ProjectInfoDTO toDto(ProjectInfo s);

    @Mapping(target = "resources", ignore = true)
    @Mapping(target = "removeResource", ignore = true)
    ProjectInfo toEntity(ProjectInfoDTO projectInfoDTO);

    @Named("resourceId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ResourceDTO toDtoResourceId(Resource resource);

    @Named("resourceIdSet")
    default Set<ResourceDTO> toDtoResourceIdSet(Set<Resource> resource) {
        return resource.stream().map(this::toDtoResourceId).collect(Collectors.toSet());
    }
}
