package com.learn.JournalApp.Controller;


import com.learn.JournalApp.Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")//helps add mapping to whole class
public class JournalEntryController
{

    private Map<Long,JournalEntry> journalEntries= new HashMap<>();
    @GetMapping
    public List<JournalEntry> getall()
    {
        return new ArrayList<JournalEntry>(journalEntries.values());
    }
    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry)
    {
        journalEntries.put(myEntry.getId(),myEntry);
        return true;
    }
    @GetMapping("id/{myId}")
    public JournalEntry getEntryById(@PathVariable Long myId)
    {
        return journalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public JournalEntry DeleteJournalEntryById(@PathVariable Long myId)
    {
        return journalEntries.remove(myId);
    }
    @PutMapping("/id/{id}")
    public JournalEntry updateJournalById(@PathVariable Long myId,@RequestBody JournalEntry myEntry)
    {
       return journalEntries.put(myEntry.getId(),myEntry);
    }

}
