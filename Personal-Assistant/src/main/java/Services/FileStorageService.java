package Services;
import com.example.Personal_Assistant.Contact;
import com.example.Personal_Assistant.Meeting;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class FileStorageService {
    private final String DATA_DIR ="data";
    private final String CONTACTS_FILE= DATA_DIR + File.separator +"contacts.json";
    private final String MEETINGS_FILE = DATA_DIR + File.separator +"meetings.json";
    private final ObjectMapper objectMapper;

    public FileStorageService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.objectMapper.registerModule(new JavaTimeModule());
    }
    public void writeContacts(List<Contact> contacts) {
        try {
            objectMapper.writeValue(new File(CONTACTS_FILE), contacts);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to write contacts to file", e);
        }
    }
    public List<Contact> readContacts() {
        try {
            return
                    Arrays.asList(objectMapper.readValue(new File(CONTACTS_FILE), Contact[].class));
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public List<Meeting> readMeetings() {
        try {
            File file = new File(MEETINGS_FILE);
            if (file.exists()) {
                return Arrays.asList(objectMapper.readValue(file, Meeting[].class));
            } else {
                return new ArrayList<>();
            }        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void writeMeetings(List<Meeting>meetings) {
        try {
            objectMapper.writeValue(new File(MEETINGS_FILE), meetings);

        }
        catch (IOException e){
            e.printStackTrace();
        }
    }


    @PostConstruct
    public void init (){
        new File(DATA_DIR).mkdirs();
        if (!new File(CONTACTS_FILE).exists()){
            writeContacts(new ArrayList<>());
        }
        if (!new File(MEETINGS_FILE).exists()){
            writeMeetings(new ArrayList<>());
        }
    }
}

