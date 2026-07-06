package com.erasm.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.SkillDTO;
import com.erasm.entity.Skill;
import com.erasm.repository.SkillRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.SkillService;

@Service
public class SkillServiceImpl implements SkillService {

    @Autowired
    private SkillRepository skillRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    private static final Logger logger =
            LoggerFactory.getLogger(SkillServiceImpl.class);

    @Override
    public Skill addSkill(SkillDTO skillDTO) {

        if(skillRepository.findBySkillName(skillDTO.getSkillName()).isPresent()) {
            throw new RuntimeException("Skill already exists");
        }

        logger.info("Creating Skill : {}", skillDTO.getSkillName());
        Skill skill = new Skill();

        skill.setSkillName(skillDTO.getSkillName());
        skill.setSkillCategory(skillDTO.getSkillCategory());
        skill.setDescription(skillDTO.getDescription());
        skill.setStatus(skillDTO.getStatus());

       
        
        Skill savedSkill = skillRepository.save(skill);

        logger.info("Skill Created Successfully : {}", savedSkill.getSkillName());

        auditLogService.logAction(
                "CREATE_SKILL",
                "Admin",
                "Created Skill " + savedSkill.getSkillName()
        );

        return savedSkill;
    }

    @Override
    public List<Skill> getAllSkills() {

        return skillRepository.findAll();

    }

    @Override
    public Skill updateSkill(Long id, SkillDTO skillDTO) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill Not Found"));

        skill.setSkillName(skillDTO.getSkillName());
        skill.setSkillCategory(skillDTO.getSkillCategory());
        skill.setDescription(skillDTO.getDescription());
        skill.setStatus(skillDTO.getStatus());

        logger.info("Updating Skill : {}", skill.getSkillName());

        Skill updatedSkill = skillRepository.save(skill);

        logger.info("Skill Updated Successfully : {}", updatedSkill.getSkillName());

        auditLogService.logAction(
                "UPDATE_SKILL",
                "Admin",
                "Updated Skill " + updatedSkill.getSkillName()
        );

        return updatedSkill;

    }

    @Override
    public void deleteSkill(Long id) {

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill Not Found"));

        logger.warn("Deleting Skill : {}", skill.getSkillName());

        skillRepository.delete(skill);

        logger.info("Skill Deleted Successfully");

        auditLogService.logAction(
                "DELETE_SKILL",
                "Admin",
                "Deleted Skill " + skill.getSkillName()
        );

    }

}