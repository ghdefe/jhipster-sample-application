package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.Resource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

/**
 * Utility repository to load bag relationships based on https://vladmihalcea.com/hibernate-multiplebagfetchexception/
 */
public class ResourceRepositoryWithBagRelationshipsImpl implements ResourceRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String RESOURCES_PARAMETER = "resources";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Resource> fetchBagRelationships(Optional<Resource> resource) {
        return resource.map(this::fetchProjectInfos).map(this::fetchOperateEnvs);
    }

    @Override
    public Page<Resource> fetchBagRelationships(Page<Resource> resources) {
        return new PageImpl<>(fetchBagRelationships(resources.getContent()), resources.getPageable(), resources.getTotalElements());
    }

    @Override
    public List<Resource> fetchBagRelationships(List<Resource> resources) {
        return Optional.of(resources).map(this::fetchProjectInfos).map(this::fetchOperateEnvs).orElse(Collections.emptyList());
    }

    Resource fetchProjectInfos(Resource result) {
        return entityManager
            .createQuery(
                "select resource from Resource resource left join fetch resource.projectInfos where resource.id = :id",
                Resource.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<Resource> fetchProjectInfos(List<Resource> resources) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, resources.size()).forEach(index -> order.put(resources.get(index).getId(), index));
        List<Resource> result = entityManager
            .createQuery(
                "select resource from Resource resource left join fetch resource.projectInfos where resource in :resources",
                Resource.class
            )
            .setParameter(RESOURCES_PARAMETER, resources)
            .getResultList();
        Collections.sort(result, (o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    Resource fetchOperateEnvs(Resource result) {
        return entityManager
            .createQuery(
                "select resource from Resource resource left join fetch resource.operateEnvs where resource.id = :id",
                Resource.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<Resource> fetchOperateEnvs(List<Resource> resources) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, resources.size()).forEach(index -> order.put(resources.get(index).getId(), index));
        List<Resource> result = entityManager
            .createQuery(
                "select resource from Resource resource left join fetch resource.operateEnvs where resource in :resources",
                Resource.class
            )
            .setParameter(RESOURCES_PARAMETER, resources)
            .getResultList();
        Collections.sort(result, (o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
