package Services.ContactService;

import Services.FileStorageService;
import com.example.Personal_Assistant.Contact;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeleteContactService {
    private final FileStorageService fileStorageService;

    public DeleteContactService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    public ResponseEntity<Void>deleteContact(String id){
        List<Contact>contacts= fileStorageService.readContacts();
        List<Contact>updatedContacts = contacts.
                stream()
                . filter(contact -> !contact.getId().equals(id)).toList();
                if (updatedContacts.size()<contacts.size()){
                    fileStorageService.writeContacts(updatedContacts);
                    return new ResponseEntity<>(HttpStatus.NO_CONTENT);

                }
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
