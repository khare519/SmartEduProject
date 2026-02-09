package com.springproject.smartedu.service;

import com.springproject.smartedu.model.Contact;
import org.springframework.data.domain.Page;

public interface IContactService
{
     boolean saveMessageDetails(Contact contact);
     Page<Contact> findMsgsWithOpenStatus(int pageNum, String sortField, String sortDir);
     boolean updateMsgStatus(int contactId);
}
