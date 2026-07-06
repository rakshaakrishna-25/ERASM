package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.SkillDTO;
import com.erasm.entity.Skill;
import com.erasm.repository.SkillRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.impl.SkillServiceImpl;

@ExtendWith(MockitoExtension.class)
class SkillServiceImplTest {

    @Mock
    private SkillRepository skillRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private SkillServiceImpl skillService;

    @Test
    void addSkill_ShouldSaveSkill() {

        SkillDTO dto = new SkillDTO();

        dto.setSkillName("Java");
        dto.setSkillCategory("Programming");
        dto.setDescription("Java Programming");
        dto.setStatus("ACTIVE");

        when(skillRepository.findBySkillName("Java"))
                .thenReturn(Optional.empty());

        when(skillRepository.save(any(Skill.class)))
                .thenAnswer(i -> i.getArgument(0));

        Skill savedSkill = skillService.addSkill(dto);

        assertNotNull(savedSkill);
        assertEquals("Java", savedSkill.getSkillName());

        verify(skillRepository).save(any(Skill.class));
    }

    @Test
    void updateSkill_ShouldUpdateSkill() {

        Skill skill = new Skill();

        skill.setSkillId(1L);
        skill.setSkillName("Java");

        SkillDTO dto = new SkillDTO();

        dto.setSkillName("Python");
        dto.setSkillCategory("Programming");
        dto.setDescription("Python Programming");
        dto.setStatus("ACTIVE");

        when(skillRepository.findById(1L))
                .thenReturn(Optional.of(skill));

        when(skillRepository.save(any(Skill.class)))
                .thenAnswer(i -> i.getArgument(0));

        Skill updatedSkill = skillService.updateSkill(1L, dto);

        assertEquals("Python", updatedSkill.getSkillName());

        verify(skillRepository).save(any(Skill.class));
    }

    @Test
    void deleteSkill_ShouldDeleteSkill() {

        Skill skill = new Skill();

        skill.setSkillId(1L);
        skill.setSkillName("Java");

        when(skillRepository.findById(1L))
                .thenReturn(Optional.of(skill));

        skillService.deleteSkill(1L);

        verify(skillRepository).delete(skill);
    }

}