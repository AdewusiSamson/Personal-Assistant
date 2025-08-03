package Services.Meetings;

import Services.FileStorageService;

import com.example.Personal_Assistant.Meeting;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UpdateMeetingsService {
    private final FileStorageService fileStorageService;

    public UpdateMeetingsService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }
    public ResponseEntity<Meeting> updateMeeting(String id, Meeting updatedMeeting) {
        List<Meeting> meetings = fileStorageService.readMeetings();
        Optional<Meeting> existingMeeting = meetings.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (existingMeeting.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Meeting meetingToUpdate = existingMeeting.get();

        if (updatedMeeting.getStartTime() != null) meetingToUpdate.setStartTime(updatedMeeting.getStartTime());
        if (updatedMeeting.getEndTime() != null) meetingToUpdate.setEndTime(updatedMeeting.getEndTime());
        if (updatedMeeting.getLocation() != null) meetingToUpdate.setLocation(updatedMeeting.getLocation());
        if (updatedMeeting.getDescription() != null) meetingToUpdate.setDescription(updatedMeeting.getDescription());

        fileStorageService.writeMeetings(meetings);
        return new ResponseEntity<>(meetingToUpdate, HttpStatus.OK);
    }

}
