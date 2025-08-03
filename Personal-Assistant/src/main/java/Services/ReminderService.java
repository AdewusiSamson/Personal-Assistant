package Services;

import com.example.Personal_Assistant.Meeting;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class ReminderService {
    private final FileStorageService fileStorageService;

    public ReminderService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    public List<Meeting> getTodaysReminders() {
        List<Meeting> allMeetings = fileStorageService.readMeetings();
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();

        return allMeetings.stream()
                .filter(meeting ->
                         meeting.getStartTime().toLocalDate().equals(today) ||
                                meeting.getEndTime().toLocalDate().equals(today)
                )
                .filter(meeting -> meeting.getEndTime().isAfter(now))

                .collect(Collectors.toList());
    }}

