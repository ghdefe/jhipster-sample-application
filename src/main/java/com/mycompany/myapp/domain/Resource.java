package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * 资源表
 */
@Entity
@Table(name = "resource")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Resource implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    /**
     * 资源名称
     */
    @Size(max = 20)
    @Column(name = "name", length = 20)
    private String name;

    /**
     * 资源标签
     */
    @Size(max = 50)
    @Column(name = "label", length = 50)
    private String label;

    /**
     * 资源类型 1-服务器节点
     */
    @Column(name = "type")
    private Integer type;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_resource__project_info",
        joinColumns = @JoinColumn(name = "resource_id"),
        inverseJoinColumns = @JoinColumn(name = "project_info_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "resources" }, allowSetters = true)
    private Set<ProjectInfo> projectInfos = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_resource__operate_env",
        joinColumns = @JoinColumn(name = "resource_id"),
        inverseJoinColumns = @JoinColumn(name = "operate_env_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "resources" }, allowSetters = true)
    private Set<OperateEnv> operateEnvs = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Resource id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public Resource name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return this.label;
    }

    public Resource label(String label) {
        this.setLabel(label);
        return this;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Integer getType() {
        return this.type;
    }

    public Resource type(Integer type) {
        this.setType(type);
        return this;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Set<ProjectInfo> getProjectInfos() {
        return this.projectInfos;
    }

    public void setProjectInfos(Set<ProjectInfo> projectInfos) {
        this.projectInfos = projectInfos;
    }

    public Resource projectInfos(Set<ProjectInfo> projectInfos) {
        this.setProjectInfos(projectInfos);
        return this;
    }

    public Resource addProjectInfo(ProjectInfo projectInfo) {
        this.projectInfos.add(projectInfo);
        return this;
    }

    public Resource removeProjectInfo(ProjectInfo projectInfo) {
        this.projectInfos.remove(projectInfo);
        return this;
    }

    public Set<OperateEnv> getOperateEnvs() {
        return this.operateEnvs;
    }

    public void setOperateEnvs(Set<OperateEnv> operateEnvs) {
        this.operateEnvs = operateEnvs;
    }

    public Resource operateEnvs(Set<OperateEnv> operateEnvs) {
        this.setOperateEnvs(operateEnvs);
        return this;
    }

    public Resource addOperateEnv(OperateEnv operateEnv) {
        this.operateEnvs.add(operateEnv);
        return this;
    }

    public Resource removeOperateEnv(OperateEnv operateEnv) {
        this.operateEnvs.remove(operateEnv);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Resource)) {
            return false;
        }
        return getId() != null && getId().equals(((Resource) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Resource{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", label='" + getLabel() + "'" +
            ", type=" + getType() +
            "}";
    }
}
