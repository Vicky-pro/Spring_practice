package net.engineeringdigest.journalApp.Contrllers;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

   private Map<Long, JournalEntry> journalEntries=new HashMap<>();

   @GetMapping
   public List<JournalEntry> getAll(){
       return new ArrayList<>(journalEntries.values());
   }

   @PostMapping
   public boolean createEntries(@RequestBody JournalEntry myEntry){
       journalEntries.put(myEntry.getId(), myEntry);
       return  true;
   }

   @GetMapping("id/{myId}")
   public JournalEntry getById(@PathVariable Long myId){
       return journalEntries.get(myId);
   }

   @DeleteMapping("delete/{myId}")
   public boolean deleteById(@PathVariable Long myId){
       journalEntries.remove(myId);
       return true;
   }

    @PutMapping("id/{myId}")
    public boolean updateById(@PathVariable Long myId, @RequestBody JournalEntry myEntry){
        journalEntries.put(myId, myEntry);
        return true;
    }
}
