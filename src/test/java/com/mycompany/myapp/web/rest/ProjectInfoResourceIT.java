package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.ProjectInfoAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.ProjectInfo;
import com.mycompany.myapp.repository.ProjectInfoRepository;
import com.mycompany.myapp.service.dto.ProjectInfoDTO;
import com.mycompany.myapp.service.mapper.ProjectInfoMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link ProjectInfoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ProjectInfoResourceIT {

    private static final String DEFAULT_PROJECT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_PROJECT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PROJECT_NAME_ZH = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_NAME_ZH = "BBBBBBBBBB";

    private static final String DEFAULT_PROJECT_DESCRIBE = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_DESCRIBE = "BBBBBBBBBB";

    private static final Long DEFAULT_TENANT_ID = 1L;
    private static final Long UPDATED_TENANT_ID = 2L;

    private static final Long DEFAULT_GROUP_ID = 1L;
    private static final Long UPDATED_GROUP_ID = 2L;

    private static final Integer DEFAULT_DEL_FLAG = 1;
    private static final Integer UPDATED_DEL_FLAG = 2;

    private static final String DEFAULT_CREATE_BY_ID = "AAAAAAAAAA";
    private static final String UPDATED_CREATE_BY_ID = "BBBBBBBBBB";

    private static final String DEFAULT_CREATE_BY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_CREATE_BY_NAME = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_CREATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CREATE_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);

    private static final String DEFAULT_LAST_MODIFIER_ID = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIER_ID = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_MODIFIER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIER_NAME = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_LAST_MODIFY_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_MODIFY_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);

    private static final String ENTITY_API_URL = "/api/project-infos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectInfoRepository projectInfoRepository;

    @Autowired
    private ProjectInfoMapper projectInfoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectInfoMockMvc;

    private ProjectInfo projectInfo;

    private ProjectInfo insertedProjectInfo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectInfo createEntity() {
        return new ProjectInfo()
            .projectCode(DEFAULT_PROJECT_CODE)
            .projectName(DEFAULT_PROJECT_NAME)
            .projectNameZh(DEFAULT_PROJECT_NAME_ZH)
            .projectDescribe(DEFAULT_PROJECT_DESCRIBE)
            .tenantId(DEFAULT_TENANT_ID)
            .groupId(DEFAULT_GROUP_ID)
            .delFlag(DEFAULT_DEL_FLAG)
            .createById(DEFAULT_CREATE_BY_ID)
            .createByName(DEFAULT_CREATE_BY_NAME)
            .createTime(DEFAULT_CREATE_TIME)
            .lastModifierId(DEFAULT_LAST_MODIFIER_ID)
            .lastModifierName(DEFAULT_LAST_MODIFIER_NAME)
            .lastModifyTime(DEFAULT_LAST_MODIFY_TIME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectInfo createUpdatedEntity() {
        return new ProjectInfo()
            .projectCode(UPDATED_PROJECT_CODE)
            .projectName(UPDATED_PROJECT_NAME)
            .projectNameZh(UPDATED_PROJECT_NAME_ZH)
            .projectDescribe(UPDATED_PROJECT_DESCRIBE)
            .tenantId(UPDATED_TENANT_ID)
            .groupId(UPDATED_GROUP_ID)
            .delFlag(UPDATED_DEL_FLAG)
            .createById(UPDATED_CREATE_BY_ID)
            .createByName(UPDATED_CREATE_BY_NAME)
            .createTime(UPDATED_CREATE_TIME)
            .lastModifierId(UPDATED_LAST_MODIFIER_ID)
            .lastModifierName(UPDATED_LAST_MODIFIER_NAME)
            .lastModifyTime(UPDATED_LAST_MODIFY_TIME);
    }

    @BeforeEach
    void initTest() {
        projectInfo = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectInfo != null) {
            projectInfoRepository.delete(insertedProjectInfo);
            insertedProjectInfo = null;
        }
    }

    @Test
    @Transactional
    void createProjectInfo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);
        var returnedProjectInfoDTO = om.readValue(
            restProjectInfoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectInfoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectInfoDTO.class
        );

        // Validate the ProjectInfo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectInfo = projectInfoMapper.toEntity(returnedProjectInfoDTO);
        assertProjectInfoUpdatableFieldsEquals(returnedProjectInfo, getPersistedProjectInfo(returnedProjectInfo));

        insertedProjectInfo = returnedProjectInfo;
    }

    @Test
    @Transactional
    void createProjectInfoWithExistingId() throws Exception {
        // Create the ProjectInfo with an existing ID
        projectInfo.setId(1L);
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectInfoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectInfoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkProjectCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectInfo.setProjectCode(null);

        // Create the ProjectInfo, which fails.
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        restProjectInfoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectInfoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProjectNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectInfo.setProjectName(null);

        // Create the ProjectInfo, which fails.
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        restProjectInfoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectInfoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectInfos() throws Exception {
        // Initialize the database
        insertedProjectInfo = projectInfoRepository.saveAndFlush(projectInfo);

        // Get all the projectInfoList
        restProjectInfoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectInfo.getId().intValue())))
            .andExpect(jsonPath("$.[*].projectCode").value(hasItem(DEFAULT_PROJECT_CODE)))
            .andExpect(jsonPath("$.[*].projectName").value(hasItem(DEFAULT_PROJECT_NAME)))
            .andExpect(jsonPath("$.[*].projectNameZh").value(hasItem(DEFAULT_PROJECT_NAME_ZH)))
            .andExpect(jsonPath("$.[*].projectDescribe").value(hasItem(DEFAULT_PROJECT_DESCRIBE)))
            .andExpect(jsonPath("$.[*].tenantId").value(hasItem(DEFAULT_TENANT_ID.intValue())))
            .andExpect(jsonPath("$.[*].groupId").value(hasItem(DEFAULT_GROUP_ID.intValue())))
            .andExpect(jsonPath("$.[*].delFlag").value(hasItem(DEFAULT_DEL_FLAG)))
            .andExpect(jsonPath("$.[*].createById").value(hasItem(DEFAULT_CREATE_BY_ID)))
            .andExpect(jsonPath("$.[*].createByName").value(hasItem(DEFAULT_CREATE_BY_NAME)))
            .andExpect(jsonPath("$.[*].createTime").value(hasItem(sameInstant(DEFAULT_CREATE_TIME))))
            .andExpect(jsonPath("$.[*].lastModifierId").value(hasItem(DEFAULT_LAST_MODIFIER_ID)))
            .andExpect(jsonPath("$.[*].lastModifierName").value(hasItem(DEFAULT_LAST_MODIFIER_NAME)))
            .andExpect(jsonPath("$.[*].lastModifyTime").value(hasItem(sameInstant(DEFAULT_LAST_MODIFY_TIME))));
    }

    @Test
    @Transactional
    void getProjectInfo() throws Exception {
        // Initialize the database
        insertedProjectInfo = projectInfoRepository.saveAndFlush(projectInfo);

        // Get the projectInfo
        restProjectInfoMockMvc
            .perform(get(ENTITY_API_URL_ID, projectInfo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectInfo.getId().intValue()))
            .andExpect(jsonPath("$.projectCode").value(DEFAULT_PROJECT_CODE))
            .andExpect(jsonPath("$.projectName").value(DEFAULT_PROJECT_NAME))
            .andExpect(jsonPath("$.projectNameZh").value(DEFAULT_PROJECT_NAME_ZH))
            .andExpect(jsonPath("$.projectDescribe").value(DEFAULT_PROJECT_DESCRIBE))
            .andExpect(jsonPath("$.tenantId").value(DEFAULT_TENANT_ID.intValue()))
            .andExpect(jsonPath("$.groupId").value(DEFAULT_GROUP_ID.intValue()))
            .andExpect(jsonPath("$.delFlag").value(DEFAULT_DEL_FLAG))
            .andExpect(jsonPath("$.createById").value(DEFAULT_CREATE_BY_ID))
            .andExpect(jsonPath("$.createByName").value(DEFAULT_CREATE_BY_NAME))
            .andExpect(jsonPath("$.createTime").value(sameInstant(DEFAULT_CREATE_TIME)))
            .andExpect(jsonPath("$.lastModifierId").value(DEFAULT_LAST_MODIFIER_ID))
            .andExpect(jsonPath("$.lastModifierName").value(DEFAULT_LAST_MODIFIER_NAME))
            .andExpect(jsonPath("$.lastModifyTime").value(sameInstant(DEFAULT_LAST_MODIFY_TIME)));
    }

    @Test
    @Transactional
    void getNonExistingProjectInfo() throws Exception {
        // Get the projectInfo
        restProjectInfoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectInfo() throws Exception {
        // Initialize the database
        insertedProjectInfo = projectInfoRepository.saveAndFlush(projectInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectInfo
        ProjectInfo updatedProjectInfo = projectInfoRepository.findById(projectInfo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProjectInfo are not directly saved in db
        em.detach(updatedProjectInfo);
        updatedProjectInfo
            .projectCode(UPDATED_PROJECT_CODE)
            .projectName(UPDATED_PROJECT_NAME)
            .projectNameZh(UPDATED_PROJECT_NAME_ZH)
            .projectDescribe(UPDATED_PROJECT_DESCRIBE)
            .tenantId(UPDATED_TENANT_ID)
            .groupId(UPDATED_GROUP_ID)
            .delFlag(UPDATED_DEL_FLAG)
            .createById(UPDATED_CREATE_BY_ID)
            .createByName(UPDATED_CREATE_BY_NAME)
            .createTime(UPDATED_CREATE_TIME)
            .lastModifierId(UPDATED_LAST_MODIFIER_ID)
            .lastModifierName(UPDATED_LAST_MODIFIER_NAME)
            .lastModifyTime(UPDATED_LAST_MODIFY_TIME);
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(updatedProjectInfo);

        restProjectInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectInfoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectInfoDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectInfoToMatchAllProperties(updatedProjectInfo);
    }

    @Test
    @Transactional
    void putNonExistingProjectInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectInfo.setId(longCount.incrementAndGet());

        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectInfoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectInfo.setId(longCount.incrementAndGet());

        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectInfoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectInfo.setId(longCount.incrementAndGet());

        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectInfoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectInfoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectInfoWithPatch() throws Exception {
        // Initialize the database
        insertedProjectInfo = projectInfoRepository.saveAndFlush(projectInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectInfo using partial update
        ProjectInfo partialUpdatedProjectInfo = new ProjectInfo();
        partialUpdatedProjectInfo.setId(projectInfo.getId());

        partialUpdatedProjectInfo
            .projectNameZh(UPDATED_PROJECT_NAME_ZH)
            .tenantId(UPDATED_TENANT_ID)
            .delFlag(UPDATED_DEL_FLAG)
            .createById(UPDATED_CREATE_BY_ID)
            .createByName(UPDATED_CREATE_BY_NAME)
            .createTime(UPDATED_CREATE_TIME);

        restProjectInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectInfo))
            )
            .andExpect(status().isOk());

        // Validate the ProjectInfo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectInfoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectInfo, projectInfo),
            getPersistedProjectInfo(projectInfo)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectInfoWithPatch() throws Exception {
        // Initialize the database
        insertedProjectInfo = projectInfoRepository.saveAndFlush(projectInfo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectInfo using partial update
        ProjectInfo partialUpdatedProjectInfo = new ProjectInfo();
        partialUpdatedProjectInfo.setId(projectInfo.getId());

        partialUpdatedProjectInfo
            .projectCode(UPDATED_PROJECT_CODE)
            .projectName(UPDATED_PROJECT_NAME)
            .projectNameZh(UPDATED_PROJECT_NAME_ZH)
            .projectDescribe(UPDATED_PROJECT_DESCRIBE)
            .tenantId(UPDATED_TENANT_ID)
            .groupId(UPDATED_GROUP_ID)
            .delFlag(UPDATED_DEL_FLAG)
            .createById(UPDATED_CREATE_BY_ID)
            .createByName(UPDATED_CREATE_BY_NAME)
            .createTime(UPDATED_CREATE_TIME)
            .lastModifierId(UPDATED_LAST_MODIFIER_ID)
            .lastModifierName(UPDATED_LAST_MODIFIER_NAME)
            .lastModifyTime(UPDATED_LAST_MODIFY_TIME);

        restProjectInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectInfo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectInfo))
            )
            .andExpect(status().isOk());

        // Validate the ProjectInfo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectInfoUpdatableFieldsEquals(partialUpdatedProjectInfo, getPersistedProjectInfo(partialUpdatedProjectInfo));
    }

    @Test
    @Transactional
    void patchNonExistingProjectInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectInfo.setId(longCount.incrementAndGet());

        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectInfoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectInfo.setId(longCount.incrementAndGet());

        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectInfoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectInfoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectInfo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectInfo.setId(longCount.incrementAndGet());

        // Create the ProjectInfo
        ProjectInfoDTO projectInfoDTO = projectInfoMapper.toDto(projectInfo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectInfoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectInfoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectInfo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectInfo() throws Exception {
        // Initialize the database
        insertedProjectInfo = projectInfoRepository.saveAndFlush(projectInfo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectInfo
        restProjectInfoMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectInfo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectInfoRepository.count();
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

    protected ProjectInfo getPersistedProjectInfo(ProjectInfo projectInfo) {
        return projectInfoRepository.findById(projectInfo.getId()).orElseThrow();
    }

    protected void assertPersistedProjectInfoToMatchAllProperties(ProjectInfo expectedProjectInfo) {
        assertProjectInfoAllPropertiesEquals(expectedProjectInfo, getPersistedProjectInfo(expectedProjectInfo));
    }

    protected void assertPersistedProjectInfoToMatchUpdatableProperties(ProjectInfo expectedProjectInfo) {
        assertProjectInfoAllUpdatablePropertiesEquals(expectedProjectInfo, getPersistedProjectInfo(expectedProjectInfo));
    }
}
