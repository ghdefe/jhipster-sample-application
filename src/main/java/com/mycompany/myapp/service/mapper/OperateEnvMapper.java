package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.OperateEnv;
import com.mycompany.myapp.domain.Resource;
import com.mycompany.myapp.service.dto.OperateEnvDTO;
import com.mycompany.myapp.service.dto.ResourceDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OperateEnv} and its DTO {@link OperateEnvDTO}.
 */
@Mapper(componentModel = "spring")
public interface OperateEnvMapper extends EntityMapper<OperateEnvDTO, OperateEnv> {
    @Mapping(target = "resources", source = "resources", qualifiedByName = "resourceIdSet")
    OperateEnvDTO toDto(OperateEnv s);

    @Mapping(target = "resources", ignore = true)
    @Mapping(target = "removeResource", ignore = true)
    OperateEnv toEntity(OperateEnvDTO operateEnvDTO);

    @Named("resourceId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ResourceDTO toDtoResourceId(Resource resource);

    @Named("resourceIdSet")
    default Set<ResourceDTO> toDtoResourceIdSet(Set<Resource> resource) {
        return resource.stream().map(this::toDtoResourceId).collect(Collectors.toSet());
    }
}
