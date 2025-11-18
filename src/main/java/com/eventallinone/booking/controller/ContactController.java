package com.eventallinone.booking.controller;

import com.eventallinone.booking.entity.Contact;
import com.eventallinone.booking.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    // SAVE CONTACT MESSAGE
    @PostMapping
    public ResponseEntity<?> saveMessage(@RequestBody Contact contact) {
        contactRepository.save(contact);
        return ResponseEntity.ok("Message sent successfully!");
    }

    // GET ALL MESSAGES
    @GetMapping
    public List<Contact> getAllMessages() {
        return contactRepository.findAll();
    }
}
