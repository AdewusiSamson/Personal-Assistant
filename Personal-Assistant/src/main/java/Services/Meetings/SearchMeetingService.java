package Services.Meetings;

import Services.FileStorageService;
import com.example.Personal_Assistant.Meeting;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class SearchMeetingService {
    private final FileStorageService fileStorageService;

    public SearchMeetingService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }
    public List<Meeting> searchMeeting(
            LocalDate startDate,
            String title,
            String location,
            LocalTime timeRangeStart,
            LocalTime timeRangeEnd
    ) {
        return fileStorageService.readMeetings().stream()
                .filter(meeting ->
                        (startDate == null || meeting.getStartTime().toLocalDate().equals(startDate)) &&
                                (title == null || meeting.getTitle().toLowerCase().contains(title.toLowerCase())) &&
                                (location == null || meeting.getLocation().toLowerCase().contains(location.toLowerCase())) &&
                                (timeRangeStart == null || !meeting.getStartTime().toLocalTime().isBefore(timeRangeStart)) &&
                                (timeRangeEnd == null || !meeting.getEndTime().toLocalTime().isAfter(timeRangeEnd))
                )
                .collect(Collectors.toList());
    }



}
