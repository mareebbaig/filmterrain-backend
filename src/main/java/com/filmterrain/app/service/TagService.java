package com.filmterrain.app.service;

import com.filmterrain.app.dto.TagDto;
import com.filmterrain.app.model.Tag;
import com.filmterrain.app.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> getAllTags(){
        return tagRepository.findAll();
    }

    @Transactional
    public Tag createNewTag(TagDto tagDto){
        Tag tag = new Tag();
        tag.setName(tagDto.getName());

        return tagRepository.save(tag);
    }

}
