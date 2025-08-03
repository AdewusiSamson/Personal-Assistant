package Services.ContactService;

import Services.FileStorageService;
import com.example.Personal_Assistant.Contact;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UpdateContactService {
  private final FileStorageService fileStorageService;

    public UpdateContactService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }
    public ResponseEntity<Contact> updateContact(String id, Contact updatedContact) {
        List<Contact> contacts = fileStorageService.readContacts();
        Optional<Contact> existingContact = contacts.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (existingContact.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Contact contactToUpdate = existingContact.get();

        // Update fields (only non-null values)
        if (updatedContact.getName() != null) contactToUpdate.setName(updatedContact.getName());
        if (updatedContact.getEmail() != null) contactToUpdate.setEmail(updatedContact.getEmail());
        if (updatedContact.getPhone() != null) contactToUpdate.setPhone(updatedContact.getPhone());
        if (updatedContact.getAddress() != null) contactToUpdate.setAddress(updatedContact.getAddress());

        fileStorageService.writeContacts(contacts);
        return new ResponseEntity<>(contactToUpdate, HttpStatus.OK);
    }
}





