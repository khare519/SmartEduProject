package com.springproject.smartedu.service;

import com.springproject.smartedu.model.Courses;
import com.springproject.smartedu.model.Person;
import com.springproject.smartedu.model.SmartClass;

import java.util.List;
import java.util.Optional;

public interface IAdminService
{
    List<SmartClass> getAllClasses();
    SmartClass saveClass(SmartClass smartClass);
    void deleteClass(int id);
    Optional<SmartClass> getClassById(int classId);
    Person findPersonByEmail(String email);
    void savePerson(Person person);
    List<Courses> getAllCourses();
    void saveCourse(Courses course);
    Optional<Courses> getCourseById(int id);
    Optional<Person> getPersonById(int personId);
}
