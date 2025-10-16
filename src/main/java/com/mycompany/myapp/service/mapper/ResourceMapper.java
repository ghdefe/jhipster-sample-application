package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.OperateEnv;
import com.mycompany.myapp.domain.ProjectInfo;
import com.mycompany.myapp.domain.Resource;
import com.mycompany.myapp.service.dto.OperateEnvDTO;
import com.mycompany.myapp.service.dto.ProjectInfoDTO;
import com.mycompany.myapp.service.dto.ResourceDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Resource} and its DTO {@link ResourceDTO}.
 */
@Mapper(componentModel = "spring")
public interface ResourceMapper extends EntityMapper<ResourceDTO, Resource> {
    @Mapping(target = "projectInfos", source = "projectInfos", qualifiedByName = "projectInfoIdSet")
    @Mapping(target = "operateEnvs", source = "operateEnvs", qualifiedByName = "operateEnvIdSet")
    ResourceDTO toDto(Resource s);

    @Mapping(target = "removeProjectInfo", ignore = true)
    @Mapping(target = "removeOperateEnv", ignore = true)
    Resource toEntity(ResourceDTO resourceDTO);

    @Named("projectInfoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProjectInfoDTO toDtoProjectInfoId(ProjectInfo projectInfo);

    @Named("projectInfoIdSet")
    default Set<ProjectInfoDTO> toDtoProjectInfoIdSet(Set<ProjectInfo> projectInfo) {
        return projectInfo.stream().map(this::toDtoProjectInfoId).collect(Collectors.toSet());
    }

    @Named("operateEnvId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OperateEnvDTO toDtoOperateEnvId(OperateEnv operateEnv);

    @Named("operateEnvIdSet")
    default Set<OperateEnvDTO> toDtoOperateEnvIdSet(Set<OperateEnv> operateEnv) {
        return operateEnv.stream().map(this::toDtoOperateEnvId).collect(Collectors.toSet());
    }
}
