package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.OperateEnvAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.OperateEnv;
import com.mycompany.myapp.repository.OperateEnvRepository;
import com.mycompany.myapp.service.dto.OperateEnvDTO;
import com.mycompany.myapp.service.mapper.OperateEnvMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link OperateEnvResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class OperateEnvResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIBE = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIBE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/operate-envs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OperateEnvRepository operateEnvRepository;

    @Autowired
    private OperateEnvMapper operateEnvMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOperateEnvMockMvc;

    private OperateEnv operateEnv;

    private OperateEnv insertedOperateEnv;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OperateEnv createEntity() {
        return new OperateEnv().name(DEFAULT_NAME).type(DEFAULT_TYPE).describe(DEFAULT_DESCRIBE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OperateEnv createUpdatedEntity() {
        return new OperateEnv().name(UPDATED_NAME).type(UPDATED_TYPE).describe(UPDATED_DESCRIBE);
    }

    @BeforeEach
    void initTest() {
        operateEnv = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOperateEnv != null) {
            operateEnvRepository.delete(insertedOperateEnv);
            insertedOperateEnv = null;
        }
    }

    @Test
    @Transactional
    void createOperateEnv() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);
        var returnedOperateEnvDTO = om.readValue(
            restOperateEnvMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(operateEnvDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OperateEnvDTO.class
        );

        // Validate the OperateEnv in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOperateEnv = operateEnvMapper.toEntity(returnedOperateEnvDTO);
        assertOperateEnvUpdatableFieldsEquals(returnedOperateEnv, getPersistedOperateEnv(returnedOperateEnv));

        insertedOperateEnv = returnedOperateEnv;
    }

    @Test
    @Transactional
    void createOperateEnvWithExistingId() throws Exception {
        // Create the OperateEnv with an existing ID
        operateEnv.setId(1L);
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOperateEnvMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(operateEnvDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOperateEnvs() throws Exception {
        // Initialize the database
        insertedOperateEnv = operateEnvRepository.saveAndFlush(operateEnv);

        // Get all the operateEnvList
        restOperateEnvMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(operateEnv.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)))
            .andExpect(jsonPath("$.[*].describe").value(hasItem(DEFAULT_DESCRIBE)));
    }

    @Test
    @Transactional
    void getOperateEnv() throws Exception {
        // Initialize the database
        insertedOperateEnv = operateEnvRepository.saveAndFlush(operateEnv);

        // Get the operateEnv
        restOperateEnvMockMvc
            .perform(get(ENTITY_API_URL_ID, operateEnv.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(operateEnv.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE))
            .andExpect(jsonPath("$.describe").value(DEFAULT_DESCRIBE));
    }

    @Test
    @Transactional
    void getNonExistingOperateEnv() throws Exception {
        // Get the operateEnv
        restOperateEnvMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOperateEnv() throws Exception {
        // Initialize the database
        insertedOperateEnv = operateEnvRepository.saveAndFlush(operateEnv);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the operateEnv
        OperateEnv updatedOperateEnv = operateEnvRepository.findById(operateEnv.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOperateEnv are not directly saved in db
        em.detach(updatedOperateEnv);
        updatedOperateEnv.name(UPDATED_NAME).type(UPDATED_TYPE).describe(UPDATED_DESCRIBE);
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(updatedOperateEnv);

        restOperateEnvMockMvc
            .perform(
                put(ENTITY_API_URL_ID, operateEnvDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(operateEnvDTO))
            )
            .andExpect(status().isOk());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOperateEnvToMatchAllProperties(updatedOperateEnv);
    }

    @Test
    @Transactional
    void putNonExistingOperateEnv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        operateEnv.setId(longCount.incrementAndGet());

        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOperateEnvMockMvc
            .perform(
                put(ENTITY_API_URL_ID, operateEnvDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(operateEnvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOperateEnv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        operateEnv.setId(longCount.incrementAndGet());

        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOperateEnvMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(operateEnvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOperateEnv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        operateEnv.setId(longCount.incrementAndGet());

        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOperateEnvMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(operateEnvDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOperateEnvWithPatch() throws Exception {
        // Initialize the database
        insertedOperateEnv = operateEnvRepository.saveAndFlush(operateEnv);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the operateEnv using partial update
        OperateEnv partialUpdatedOperateEnv = new OperateEnv();
        partialUpdatedOperateEnv.setId(operateEnv.getId());

        partialUpdatedOperateEnv.type(UPDATED_TYPE).describe(UPDATED_DESCRIBE);

        restOperateEnvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOperateEnv.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOperateEnv))
            )
            .andExpect(status().isOk());

        // Validate the OperateEnv in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOperateEnvUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOperateEnv, operateEnv),
            getPersistedOperateEnv(operateEnv)
        );
    }

    @Test
    @Transactional
    void fullUpdateOperateEnvWithPatch() throws Exception {
        // Initialize the database
        insertedOperateEnv = operateEnvRepository.saveAndFlush(operateEnv);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the operateEnv using partial update
        OperateEnv partialUpdatedOperateEnv = new OperateEnv();
        partialUpdatedOperateEnv.setId(operateEnv.getId());

        partialUpdatedOperateEnv.name(UPDATED_NAME).type(UPDATED_TYPE).describe(UPDATED_DESCRIBE);

        restOperateEnvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOperateEnv.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOperateEnv))
            )
            .andExpect(status().isOk());

        // Validate the OperateEnv in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOperateEnvUpdatableFieldsEquals(partialUpdatedOperateEnv, getPersistedOperateEnv(partialUpdatedOperateEnv));
    }

    @Test
    @Transactional
    void patchNonExistingOperateEnv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        operateEnv.setId(longCount.incrementAndGet());

        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOperateEnvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, operateEnvDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(operateEnvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOperateEnv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        operateEnv.setId(longCount.incrementAndGet());

        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOperateEnvMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(operateEnvDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOperateEnv() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        operateEnv.setId(longCount.incrementAndGet());

        // Create the OperateEnv
        OperateEnvDTO operateEnvDTO = operateEnvMapper.toDto(operateEnv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOperateEnvMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(operateEnvDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OperateEnv in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOperateEnv() throws Exception {
        // Initialize the database
        insertedOperateEnv = operateEnvRepository.saveAndFlush(operateEnv);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the operateEnv
        restOperateEnvMockMvc
            .perform(delete(ENTITY_API_URL_ID, operateEnv.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return operateEnvRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected OperateEnv getPersistedOperateEnv(OperateEnv operateEnv) {
        return operateEnvRepository.findById(operateEnv.getId()).orElseThrow();
    }

    protected void assertPersistedOperateEnvToMatchAllProperties(OperateEnv expectedOperateEnv) {
        assertOperateEnvAllPropertiesEquals(expectedOperateEnv, getPersistedOperateEnv(expectedOperateEnv));
    }

    protected void assertPersistedOperateEnvToMatchUpdatableProperties(OperateEnv expectedOperateEnv) {
        assertOperateEnvAllUpdatablePropertiesEquals(expectedOperateEnv, getPersistedOperateEnv(expectedOperateEnv));
    }
}
