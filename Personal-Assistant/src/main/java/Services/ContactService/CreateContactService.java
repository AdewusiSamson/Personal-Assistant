package Services.ContactService;

import Services.FileStorageService;
import com.example.Personal_Assistant.Contact;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CreateContactService {
    private final FileStorageService fileStorageService;

    public CreateContactService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    public ResponseEntity<Contact>addContact(Contact contact ){
        List<Contact>contacts= fileStorageService.readContacts();
        contact.setId(UUID.randomUUID().toString());
        contacts.add(contact);
        fileStorageService.writeContacts(contacts);
        return new ResponseEntity<>(contact, HttpStatus.CREATED);
    }
}
