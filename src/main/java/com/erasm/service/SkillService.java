package com.erasm.service;

import java.util.List;

import com.erasm.dto.SkillDTO;
import com.erasm.entity.Skill;

public interface SkillService {

    Skill addSkill(SkillDTO skillDTO);

    List<Skill> getAllSkills();

    Skill updateSkill(Long id, SkillDTO skillDTO);

    void deleteSkill(Long id);

}