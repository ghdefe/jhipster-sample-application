package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * 项目信息表
 */
@Entity
@Table(name = "project_info")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    /**
     * 项目编号
     */
    @NotNull
    @Size(max = 200)
    @Column(name = "project_code", length = 200, nullable = false)
    private String projectCode;

    /**
     * 项目名称
     */
    @NotNull
    @Size(max = 50)
    @Column(name = "project_name", length = 50, nullable = false)
    private String projectName;

    /**
     * 项目中文名
     */
    @Size(max = 200)
    @Column(name = "project_name_zh", length = 200)
    private String projectNameZh;

    /**
     * 项目描述
     */
    @Size(max = 2000)
    @Column(name = "project_describe", length = 2000)
    private String projectDescribe;

    /**
     * 所属租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;

    /**
     * 群组id
     */
    @Column(name = "group_id")
    private Long groupId;

    /**
     * 删除状态（0，正常，1已删除）
     */
    @Column(name = "del_flag")
    private Integer delFlag;

    /**
     * 创建人id
     */
    @Size(max = 40)
    @Column(name = "create_by_id", length = 40)
    private String createById;

    /**
     * 创建人
     */
    @Size(max = 40)
    @Column(name = "create_by_name", length = 40)
    private String createByName;

    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private ZonedDateTime createTime;

    /**
     * 最后更新人id
     */
    @Size(max = 40)
    @Column(name = "last_modifier_id", length = 40)
    private String lastModifierId;

    /**
     * 最后更新人
     */
    @Size(max = 40)
    @Column(name = "last_modifier_name", length = 40)
    private String lastModifierName;

    /**
     * 最后更新时间
     */
    @Column(name = "last_modify_time")
    private ZonedDateTime lastModifyTime;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "projectInfos")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "projectInfos", "operateEnvs" }, allowSetters = true)
    private Set<Resource> resources = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectInfo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public ProjectInfo projectCode(String projectCode) {
        this.setProjectCode(projectCode);
        return this;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public ProjectInfo projectName(String projectName) {
        this.setProjectName(projectName);
        return this;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectNameZh() {
        return this.projectNameZh;
    }

    public ProjectInfo projectNameZh(String projectNameZh) {
        this.setProjectNameZh(projectNameZh);
        return this;
    }

    public void setProjectNameZh(String projectNameZh) {
        this.projectNameZh = projectNameZh;
    }

    public String getProjectDescribe() {
        return this.projectDescribe;
    }

    public ProjectInfo projectDescribe(String projectDescribe) {
        this.setProjectDescribe(projectDescribe);
        return this;
    }

    public void setProjectDescribe(String projectDescribe) {
        this.projectDescribe = projectDescribe;
    }

    public Long getTenantId() {
        return this.tenantId;
    }

    public ProjectInfo tenantId(Long tenantId) {
        this.setTenantId(tenantId);
        return this;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public Long getGroupId() {
        return this.groupId;
    }

    public ProjectInfo groupId(Long groupId) {
        this.setGroupId(groupId);
        return this;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Integer getDelFlag() {
        return this.delFlag;
    }

    public ProjectInfo delFlag(Integer delFlag) {
        this.setDelFlag(delFlag);
        return this;
    }

    public void setDelFlag(Integer delFlag) {
        this.delFlag = delFlag;
    }

    public String getCreateById() {
        return this.createById;
    }

    public ProjectInfo createById(String createById) {
        this.setCreateById(createById);
        return this;
    }

    public void setCreateById(String createById) {
        this.createById = createById;
    }

    public String getCreateByName() {
        return this.createByName;
    }

    public ProjectInfo createByName(String createByName) {
        this.setCreateByName(createByName);
        return this;
    }

    public void setCreateByName(String createByName) {
        this.createByName = createByName;
    }

    public ZonedDateTime getCreateTime() {
        return this.createTime;
    }

    public ProjectInfo createTime(ZonedDateTime createTime) {
        this.setCreateTime(createTime);
        return this;
    }

    public void setCreateTime(ZonedDateTime createTime) {
        this.createTime = createTime;
    }

    public String getLastModifierId() {
        return this.lastModifierId;
    }

    public ProjectInfo lastModifierId(String lastModifierId) {
        this.setLastModifierId(lastModifierId);
        return this;
    }

    public void setLastModifierId(String lastModifierId) {
        this.lastModifierId = lastModifierId;
    }

    public String getLastModifierName() {
        return this.lastModifierName;
    }

    public ProjectInfo lastModifierName(String lastModifierName) {
        this.setLastModifierName(lastModifierName);
        return this;
    }

    public void setLastModifierName(String lastModifierName) {
        this.lastModifierName = lastModifierName;
    }

    public ZonedDateTime getLastModifyTime() {
        return this.lastModifyTime;
    }

    public ProjectInfo lastModifyTime(ZonedDateTime lastModifyTime) {
        this.setLastModifyTime(lastModifyTime);
        return this;
    }

    public void setLastModifyTime(ZonedDateTime lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public Set<Resource> getResources() {
        return this.resources;
    }

    public void setResources(Set<Resource> resources) {
        if (this.resources != null) {
            this.resources.forEach(i -> i.removeProjectInfo(this));
        }
        if (resources != null) {
            resources.forEach(i -> i.addProjectInfo(this));
        }
        this.resources = resources;
    }

    public ProjectInfo resources(Set<Resource> resources) {
        this.setResources(resources);
        return this;
    }

    public ProjectInfo addResource(Resource resource) {
        this.resources.add(resource);
        resource.getProjectInfos().add(this);
        return this;
    }

    public ProjectInfo removeResource(Resource resource) {
        this.resources.remove(resource);
        resource.getProjectInfos().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectInfo)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectInfo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectInfo{" +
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
            "}";
    }
}
