package com.mycompany.myapp.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.OperateEnv} entity.
 */
@Schema(description = "环境表")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OperateEnvDTO implements Serializable {

    private Long id;

    @Schema(description = "环境名称")
    private String name;

    @Schema(description = "环境类型")
    private String type;

    @Schema(description = "环境描述")
    private String describe;

    private Set<ResourceDTO> resources = new HashSet<>();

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescribe() {
        return describe;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public Set<ResourceDTO> getResources() {
        return resources;
    }

    public void setResources(Set<ResourceDTO> resources) {
        this.resources = resources;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OperateEnvDTO)) {
            return false;
        }

        OperateEnvDTO operateEnvDTO = (OperateEnvDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, operateEnvDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OperateEnvDTO{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", type='" + getType() + "'" +
            ", describe='" + getDescribe() + "'" +
            ", resources=" + getResources() +
            "}";
    }
}
