package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.OperateEnvRepository;
import com.mycompany.myapp.service.OperateEnvService;
import com.mycompany.myapp.service.dto.OperateEnvDTO;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.OperateEnv}.
 */
@RestController
@RequestMapping("/api/operate-envs")
public class OperateEnvResource {

    private static final Logger LOG = LoggerFactory.getLogger(OperateEnvResource.class);

    private static final String ENTITY_NAME = "operateEnv";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final OperateEnvService operateEnvService;

    private final OperateEnvRepository operateEnvRepository;

    public OperateEnvResource(OperateEnvService operateEnvService, OperateEnvRepository operateEnvRepository) {
        this.operateEnvService = operateEnvService;
        this.operateEnvRepository = operateEnvRepository;
    }

    /**
     * {@code POST  /operate-envs} : Create a new operateEnv.
     *
     * @param operateEnvDTO the operateEnvDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new operateEnvDTO, or with status {@code 400 (Bad Request)} if the operateEnv has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OperateEnvDTO> createOperateEnv(@RequestBody OperateEnvDTO operateEnvDTO) throws URISyntaxException {
        LOG.debug("REST request to save OperateEnv : {}", operateEnvDTO);
        if (operateEnvDTO.getId() != null) {
            throw new BadRequestAlertException("A new operateEnv cannot already have an ID", ENTITY_NAME, "idexists");
        }
        operateEnvDTO = operateEnvService.save(operateEnvDTO);
        return ResponseEntity.created(new URI("/api/operate-envs/" + operateEnvDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, operateEnvDTO.getId().toString()))
            .body(operateEnvDTO);
    }

    /**
     * {@code PUT  /operate-envs/:id} : Updates an existing operateEnv.
     *
     * @param id the id of the operateEnvDTO to save.
     * @param operateEnvDTO the operateEnvDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated operateEnvDTO,
     * or with status {@code 400 (Bad Request)} if the operateEnvDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the operateEnvDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OperateEnvDTO> updateOperateEnv(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OperateEnvDTO operateEnvDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OperateEnv : {}, {}", id, operateEnvDTO);
        if (operateEnvDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, operateEnvDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!operateEnvRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        operateEnvDTO = operateEnvService.update(operateEnvDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, operateEnvDTO.getId().toString()))
            .body(operateEnvDTO);
    }

    /**
     * {@code PATCH  /operate-envs/:id} : Partial updates given fields of an existing operateEnv, field will ignore if it is null
     *
     * @param id the id of the operateEnvDTO to save.
     * @param operateEnvDTO the operateEnvDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated operateEnvDTO,
     * or with status {@code 400 (Bad Request)} if the operateEnvDTO is not valid,
     * or with status {@code 404 (Not Found)} if the operateEnvDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the operateEnvDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OperateEnvDTO> partialUpdateOperateEnv(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OperateEnvDTO operateEnvDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update OperateEnv partially : {}, {}", id, operateEnvDTO);
        if (operateEnvDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, operateEnvDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!operateEnvRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OperateEnvDTO> result = operateEnvService.partialUpdate(operateEnvDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, operateEnvDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /operate-envs} : get all the operateEnvs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of operateEnvs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OperateEnvDTO>> getAllOperateEnvs(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of OperateEnvs");
        Page<OperateEnvDTO> page = operateEnvService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /operate-envs/:id} : get the "id" operateEnv.
     *
     * @param id the id of the operateEnvDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the operateEnvDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OperateEnvDTO> getOperateEnv(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OperateEnv : {}", id);
        Optional<OperateEnvDTO> operateEnvDTO = operateEnvService.findOne(id);
        return ResponseUtil.wrapOrNotFound(operateEnvDTO);
    }

    /**
     * {@code DELETE  /operate-envs/:id} : delete the "id" operateEnv.
     *
     * @param id the id of the operateEnvDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOperateEnv(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OperateEnv : {}", id);
        operateEnvService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
