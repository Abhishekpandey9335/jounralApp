package com.ap.jounralApp.controller;

import com.ap.jounralApp.entity.jounralEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jounral")
public class jounralEntryController {

    private Map<Long , jounralEntry> jounralEntries = new HashMap<>();


    @GetMapping("/abc")
    public List<jounralEntry> getAll(){
        return new ArrayList<>(jounralEntries.values());

    }


    @PostMapping
    public boolean createEntry(@RequestBody jounralEntry myEntry){
        jounralEntries.put(myEntry.getId(), myEntry);
        return true;


    }
    @GetMapping("id/{myId}")
    public jounralEntry getjounralById(@PathVariable Long myId){
       return jounralEntries.get(myId);
    }
    @PutMapping("/id/{id}")
    public jounralEntry updatejounralById(@PathVariable Long id , @RequestBody jounralEntry myEntry){
        return jounralEntries.put(id, myEntry);
    }




}
