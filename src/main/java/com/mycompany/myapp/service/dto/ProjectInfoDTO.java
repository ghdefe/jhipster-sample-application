package com.mycompany.myapp.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.ProjectInfo} entity.
 */
@Schema(description = "项目信息表")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectInfoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 200)
    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String projectCode;

    @NotNull
    @Size(max = 50)
    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String projectName;

    @Size(max = 200)
    @Schema(description = "项目中文名")
    private String projectNameZh;

    @Size(max = 2000)
    @Schema(description = "项目描述")
    private String projectDescribe;

    @Schema(description = "所属租户id")
    private Long tenantId;

    @Schema(description = "群组id")
    private Long groupId;

    @Schema(description = "删除状态（0，正常，1已删除）")
    private Integer delFlag;

    @Size(max = 40)
    @Schema(description = "创建人id")
    private String createById;

    @Size(max = 40)
    @Schema(description = "创建人")
    private String createByName;

    @Schema(description = "创建时间")
    private ZonedDateTime createTime;

    @Size(max = 40)
    @Schema(description = "最后更新人id")
    private String lastModifierId;

    @Size(max = 40)
    @Schema(description = "最后更新人")
    private String lastModifierName;

    @Schema(description = "最后更新时间")
    private ZonedDateTime lastModifyTime;

    private Set<ResourceDTO> resources = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectNameZh() {
        return projectNameZh;
    }

    public void setProjectNameZh(String projectNameZh) {
        this.projectNameZh = projectNameZh;
    }

    public String getProjectDescribe() {
        return projectDescribe;
    }

    public void setProjectDescribe(String projectDescribe) {
        this.projectDescribe = projectDescribe;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Integer getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(Integer delFlag) {
        this.delFlag = delFlag;
    }

    public String getCreateById() {
        return createById;
    }

    public void setCreateById(String createById) {
        this.createById = createById;
    }

    public String getCreateByName() {
        return createByName;
    }

    public void setCreateByName(String createByName) {
        this.createByName = createByName;
    }

    public ZonedDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(ZonedDateTime createTime) {
        this.createTime = createTime;
    }

    public String getLastModifierId() {
        return lastModifierId;
    }

    public void setLastModifierId(String lastModifierId) {
        this.lastModifierId = lastModifierId;
    }

    public String getLastModifierName() {
        return lastModifierName;
    }

    public void setLastModifierName(String lastModifierName) {
        this.lastModifierName = lastModifierName;
    }

    public ZonedDateTime getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(ZonedDateTime lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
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
        if (!(o instanceof ProjectInfoDTO)) {
            return false;
        }

        ProjectInfoDTO projectInfoDTO = (ProjectInfoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectInfoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectInfoDTO{" +
            "id=" + getId() +
            ", projectCode='" + getProjectCode() + "'" +
            ", projectName='" + getProjectName() + "'" +
            ", projectNameZh='" + getProjectNameZh() + "'" +
            ", projectDescribe='" + getProjectDescribe() + "'" +
            ", tenantId=" + getTenantId() +
            ", groupId=" + getGroupId() +
            ", delFlag=" + getDelFlag() +
            ", createById='" + getCreateById() + "'" +
            ", createByName='" + getCreateByName() + "'" +
            ", createTime='" + getCreateTime() + "'" +
            ", lastModifierId='" + getLastModifierId() + "'" +
            ", lastModifierName='" + getLastModifierName() + "'" +
            ", lastModifyTime='" + getLastModifyTime() + "'" +
            ", resources=" + getResources() +
            "}";
    }
}
