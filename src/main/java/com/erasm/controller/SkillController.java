package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.SkillDTO;
import com.erasm.entity.Skill;
import com.erasm.service.SkillService;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public Skill addSkill(@RequestBody SkillDTO skillDTO){

        return skillService.addSkill(skillDTO);

    }

    @GetMapping
    public List<Skill> getAllSkills(){

        return skillService.getAllSkills();

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public Skill updateSkill(@PathVariable Long id,
                             @RequestBody SkillDTO skillDTO){

        return skillService.updateSkill(id, skillDTO);

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSkill(@PathVariable Long id){

        skillService.deleteSkill(id);

        return ResponseEntity.ok("Skill Deleted Successfully");

    }

}