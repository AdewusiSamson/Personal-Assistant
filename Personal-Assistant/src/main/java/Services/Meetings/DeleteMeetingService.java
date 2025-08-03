package Services.Meetings;

import Services.FileStorageService;

import com.example.Personal_Assistant.Meeting;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DeleteMeetingService {
    private final FileStorageService fileStorageService;
    public DeleteMeetingService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    public ResponseEntity<Void> deletemeeting(String id){
        List<Meeting> meetings= fileStorageService.readMeetings();
        List<Meeting>updatedMeeting = meetings.
                stream()
                . filter(meeting -> !meeting.getId().equals(id)).toList();
        if (updatedMeeting.size()< meetings.size()){
            fileStorageService.writeMeetings(updatedMeeting);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
