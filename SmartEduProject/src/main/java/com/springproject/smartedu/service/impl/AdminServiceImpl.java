package com.springproject.smartedu.service.impl;

import com.springproject.smartedu.model.Courses;
import com.springproject.smartedu.model.Person;
import com.springproject.smartedu.model.SmartClass;
import com.springproject.smartedu.repository.CoursesRepository;
import com.springproject.smartedu.repository.PersonRepository;
import com.springproject.smartedu.repository.SmartClassRepository;
import com.springproject.smartedu.service.IAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements IAdminService
{
    @Autowired
    SmartClassRepository smartClassRepository;

    @Autowired
    PersonRepository personRepository;

    @Autowired
    CoursesRepository coursesRepository;


    public List<SmartClass> getAllClasses(){
        return smartClassRepository.findAll();
    }

    public SmartClass saveClass(SmartClass smartClass){
        return smartClassRepository.save(smartClass);
    }

    public void deleteClass(int id){
        Optional<SmartClass> eazyClass = smartClassRepository.findById(id);
        for(Person person : eazyClass.get().getPersons()){
            person.setSmartClass(null);
            personRepository.save(person);
        }
        smartClassRepository.deleteById(id);
    }

    public Optional<SmartClass> getClassById(int classId){
        return smartClassRepository.findById(classId);
    }

    public Person findPersonByEmail(String email){
        return personRepository.readByEmail(email);
    }

    public void savePerson(Person person){
        personRepository.save(person);
    }

    public List<Courses> getAllCourses(){
        return coursesRepository.findAll(Sort.by("name").descending());
    }

    public void saveCourse(Courses course){
        coursesRepository.save(course);
    }

    public Optional<Courses> getCourseById(int id){
        return coursesRepository.findById(id);
    }
    public Optional<Person> getPersonById(int personId){
        return personRepository.findById(personId);
    }
}
