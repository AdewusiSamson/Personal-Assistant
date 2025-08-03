package Services.Meetings;

import Services.FileStorageService;
import com.example.Personal_Assistant.Contact;
import com.example.Personal_Assistant.Meeting;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;





    @Service
    public class CreateMeetingService {
        private final FileStorageService fileStorageService;

        public CreateMeetingService(FileStorageService fileStorageService) {
            this.fileStorageService = fileStorageService;
        }

        public ResponseEntity<Meeting> addMeeting(Meeting meeting ){
            List<Meeting> meetings= fileStorageService.readMeetings();
            meeting.setId(UUID.randomUUID().toString());
            meetings.add(meeting);
            fileStorageService.writeMeetings(meetings);
            return new ResponseEntity<>(meeting, HttpStatus.CREATED);
        }
    }


