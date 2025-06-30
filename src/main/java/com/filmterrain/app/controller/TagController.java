package com.filmterrain.app.controller;

import com.filmterrain.app.dto.TagDto;
import com.filmterrain.app.model.Tag;
import com.filmterrain.app.service.TagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags(){
        return ResponseEntity.ok(tagService.getAllTags());
    }

    @PostMapping
    public ResponseEntity<Tag> createTag(@RequestBody TagDto tagDTO) {
        Tag savedTag = tagService.createNewTag(tagDTO);
        return ResponseEntity.ok(savedTag);
    }

}
