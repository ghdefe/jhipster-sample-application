package com.mycompany.myapp.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.Resource} entity.
 */
@Schema(description = "资源表")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ResourceDTO implements Serializable {

    private Long id;

    @Size(max = 20)
    @Schema(description = "资源名称")
    private String name;

    @Size(max = 50)
    @Schema(description = "资源标签")
    private String label;

    @Schema(description = "资源类型 1-服务器节点")
    private Integer type;

    private Set<ProjectInfoDTO> projectInfos = new HashSet<>();

    private Set<OperateEnvDTO> operateEnvs = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Set<ProjectInfoDTO> getProjectInfos() {
        return projectInfos;
    }

    public void setProjectInfos(Set<ProjectInfoDTO> projectInfos) {
        this.projectInfos = projectInfos;
    }

    public Set<OperateEnvDTO> getOperateEnvs() {
        return operateEnvs;
    }

    public void setOperateEnvs(Set<OperateEnvDTO> operateEnvs) {
        this.operateEnvs = operateEnvs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ResourceDTO)) {
            return false;
        }

        ResourceDTO resourceDTO = (ResourceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, resourceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ResourceDTO{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", label='" + getLabel() + "'" +
            ", type=" + getType() +
            ", projectInfos=" + getProjectInfos() +
            ", operateEnvs=" + getOperateEnvs() +
            "}";
    }
}
