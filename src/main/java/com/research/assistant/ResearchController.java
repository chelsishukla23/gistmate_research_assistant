//package com.research.assistant;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/research")
//@CrossOrigin(origins = "*")
//public class ResearchController {
//
//    @Autowired
//    private ResearchService researchService;
//
//    @PostMapping("/process")
//    public ResponseEntity<String> processContent(@RequestBody ResearchRequest request) {
//        String result = researchService.processContent(request);
//        return ResponseEntity.ok(result);
//    }
//
//    // Add a new endpoint to save notes
//    @PostMapping("/notes/save")
//    public ResponseEntity<String> saveNote(@RequestBody ResearchRequest request) {
//        researchService.saveNote(request.getContent());
//        return ResponseEntity.ok("Note saved successfully!");
//    }
//}
package com.research.assistant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/research")
@CrossOrigin(origins = "*")
public class ResearchController {

    @Autowired
    private ResearchService researchService;

    @PostMapping("/process")
    public ResponseEntity<String> processContent(@RequestBody ResearchRequest request) {
        String result = researchService.processContent(request);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/notes/save")
    public ResponseEntity<String> saveNote(@RequestBody ResearchRequest request) {
        researchService.saveNote(request.getContent());
        return ResponseEntity.ok("Note saved successfully!");
    }

    // This is the new endpoint to get all notes from the database
    @GetMapping("/notes")
    public ResponseEntity<List<Notes>> getNotes() {
        List<Notes> notes = researchService.getAllNotes();
        return ResponseEntity.ok(notes);
    }
}