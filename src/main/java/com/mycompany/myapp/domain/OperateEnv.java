package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * 环境表
 */
@Entity
@Table(name = "operate_env")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OperateEnv implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    /**
     * 环境名称
     */
    @Column(name = "name")
    private String name;

    /**
     * 环境类型
     */
    @Column(name = "type")
    private String type;

    /**
     * 环境描述
     */
    @Column(name = "describe")
    private String describe;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "operateEnvs")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "projectInfos", "operateEnvs" }, allowSetters = true)
    private Set<Resource> resources = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OperateEnv id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public OperateEnv name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return this.type;
    }

    public OperateEnv type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescribe() {
        return this.describe;
    }

    public OperateEnv describe(String describe) {
        this.setDescribe(describe);
        return this;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public Set<Resource> getResources() {
        return this.resources;
    }

    public void setResources(Set<Resource> resources) {
        if (this.resources != null) {
            this.resources.forEach(i -> i.removeOperateEnv(this));
        }
        if (resources != null) {
            resources.forEach(i -> i.addOperateEnv(this));
        }
        this.resources = resources;
    }

    public OperateEnv resources(Set<Resource> resources) {
        this.setResources(resources);
        return this;
    }

    public OperateEnv addResource(Resource resource) {
        this.resources.add(resource);
        resource.getOperateEnvs().add(this);
        return this;
    }

    public OperateEnv removeResource(Resource resource) {
        this.resources.remove(resource);
        resource.getOperateEnvs().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OperateEnv)) {
            return false;
        }
        return getId() != null && getId().equals(((OperateEnv) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OperateEnv{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", type='" + getType() + "'" +
            ", describe='" + getDescribe() + "'" +
            "}";
    }
}
