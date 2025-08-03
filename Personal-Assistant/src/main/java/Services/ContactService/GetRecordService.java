package Services.ContactService;

import Services.FileStorageService;
import com.example.Personal_Assistant.Contact;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GetRecordService {
    private final FileStorageService fileStorageService;

    public GetRecordService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }


    public List<Contact> SearchContacts(String query){
        List<Contact>allContacts = fileStorageService.readContacts();
        if (query == null||query.isEmpty()) {

        }
           return  allContacts.stream()
                   .filter(contact ->
                           (contact.getName() != null && contact.getName().contains(query)) ||
                                   (contact.getEmail() != null && contact.getEmail().contains(query)))
                .collect(Collectors.toList());

    }


}
