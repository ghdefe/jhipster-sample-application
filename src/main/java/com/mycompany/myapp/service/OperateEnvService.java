package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.OperateEnv;
import com.mycompany.myapp.repository.OperateEnvRepository;
import com.mycompany.myapp.service.dto.OperateEnvDTO;
import com.mycompany.myapp.service.mapper.OperateEnvMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.OperateEnv}.
 */
@Service
@Transactional
public class OperateEnvService {

    private static final Logger LOG = LoggerFactory.getLogger(OperateEnvService.class);

    private final OperateEnvRepository operateEnvRepository;

    private final OperateEnvMapper operateEnvMapper;

    public OperateEnvService(OperateEnvRepository operateEnvRepository, OperateEnvMapper operateEnvMapper) {
        this.operateEnvRepository = operateEnvRepository;
        this.operateEnvMapper = operateEnvMapper;
    }

    /**
     * Save a operateEnv.
     *
     * @param operateEnvDTO the entity to save.
     * @return the persisted entity.
     */
    public OperateEnvDTO save(OperateEnvDTO operateEnvDTO) {
        LOG.debug("Request to save OperateEnv : {}", operateEnvDTO);
        OperateEnv operateEnv = operateEnvMapper.toEntity(operateEnvDTO);
        operateEnv = operateEnvRepository.save(operateEnv);
        return operateEnvMapper.toDto(operateEnv);
    }

    /**
     * Update a operateEnv.
     *
     * @param operateEnvDTO the entity to save.
     * @return the persisted entity.
     */
    public OperateEnvDTO update(OperateEnvDTO operateEnvDTO) {
        LOG.debug("Request to update OperateEnv : {}", operateEnvDTO);
        OperateEnv operateEnv = operateEnvMapper.toEntity(operateEnvDTO);
        operateEnv = operateEnvRepository.save(operateEnv);
        return operateEnvMapper.toDto(operateEnv);
    }

    /**
     * Partially update a operateEnv.
     *
     * @param operateEnvDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<OperateEnvDTO> partialUpdate(OperateEnvDTO operateEnvDTO) {
        LOG.debug("Request to partially update OperateEnv : {}", operateEnvDTO);

        return operateEnvRepository
            .findById(operateEnvDTO.getId())
            .map(existingOperateEnv -> {
                operateEnvMapper.partialUpdate(existingOperateEnv, operateEnvDTO);

                return existingOperateEnv;
            })
            .map(operateEnvRepository::save)
            .map(operateEnvMapper::toDto);
    }

    /**
     * Get all the operateEnvs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<OperateEnvDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all OperateEnvs");
        return operateEnvRepository.findAll(pageable).map(operateEnvMapper::toDto);
    }

    /**
     * Get one operateEnv by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<OperateEnvDTO> findOne(Long id) {
        LOG.debug("Request to get OperateEnv : {}", id);
        return operateEnvRepository.findById(id).map(operateEnvMapper::toDto);
    }

    /**
     * Delete the operateEnv by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete OperateEnv : {}", id);
        operateEnvRepository.deleteById(id);
    }
}
