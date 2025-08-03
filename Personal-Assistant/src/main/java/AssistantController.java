import Services.ContactService.CreateContactService;
import Services.ContactService.DeleteContactService;

import Services.ContactService.GetRecordService;
import Services.ContactService.UpdateContactService;

import Services.Meetings.CreateMeetingService;
import Services.Meetings.DeleteMeetingService;
import Services.Meetings.SearchMeetingService;
import Services.Meetings.UpdateMeetingsService;
import Services.ReminderService;
import com.example.Personal_Assistant.Contact;
import com.example.Personal_Assistant.Meeting;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "http://localhost:3000")


public class AssistantController {
    private final CreateContactService createRecordService;

    public AssistantController(CreateContactService createRecordService,
                               DeleteContactService deleteRecordService,
                               GetRecordService getRecordService,
                               UpdateContactService updateRecordService,
                               CreateMeetingService createMeetingService,
                               DeleteMeetingService deleteMeetingService,
                               SearchMeetingService searchMeetingService,
                               UpdateMeetingsService updateMeetingsService, ReminderService reminderService) {
        this.createRecordService = createRecordService;
        this.deleteRecordService = deleteRecordService;
        this.getRecordService = getRecordService;
        this.updateRecordService = updateRecordService;
        this.createMeetingService = createMeetingService;
        this.deleteMeetingService = deleteMeetingService;
        this.searchMeetingService = searchMeetingService;
        this.updateMeetingsService = updateMeetingsService;
        this.reminderService = reminderService;
    }

    private final DeleteContactService deleteRecordService;
    private final GetRecordService getRecordService;
    private final UpdateContactService updateRecordService;
    private final CreateMeetingService createMeetingService;
    private final DeleteMeetingService deleteMeetingService;
    private final SearchMeetingService searchMeetingService;
    private final UpdateMeetingsService updateMeetingsService;
    private final ReminderService reminderService;
    @GetMapping("/contact")
    public List<Contact> getContact(String query){
        return getRecordService.SearchContacts(query);
    }


    @PostMapping("/{contact}")
    public ResponseEntity<Contact> CreateContact(@RequestBody Contact contact)  {
        return createRecordService.addContact(contact);
    }



    @PutMapping("/contact/{id}")
    public ResponseEntity<Contact>UpdateContact(@PathVariable String id ,@RequestBody Contact UpdatedContact)
    {
        return updateRecordService.updateContact(id, UpdatedContact);
    }



    @DeleteMapping("/contact/{id}")
public ResponseEntity<Void>deleteContact(@PathVariable String id){
        return deleteRecordService.deleteContact(id);
    }
    @GetMapping("/meetings/search")
    public List<Meeting> searchMeetings(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime timeRangeStart,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime timeRangeEnd
    ) {
      return searchMeetingService.searchMeeting(startDate,title,location,timeRangeStart,timeRangeEnd);
    }



    @PostMapping("/meetings")
    public ResponseEntity<Meeting> CreateMeeting(@RequestBody Meeting meeting) {
        return createMeetingService.addMeeting(meeting);
    }

    @PutMapping("/meetings/{id}")
    public ResponseEntity<Meeting>UpdateMeeting(@PathVariable String id ,@RequestBody Meeting UpdatedMeeting)
    {
        return updateMeetingsService.updateMeeting(id,UpdatedMeeting);
    }


    @DeleteMapping("/meetings/{id}")
    public ResponseEntity<Void>deleteMeeting(@PathVariable String id){
        return deleteMeetingService.deletemeeting(id);}


        @GetMapping("/reminders")
    public List<Meeting>getTodaysReminders() {
        return reminderService.getTodaysReminders();
    }


}

