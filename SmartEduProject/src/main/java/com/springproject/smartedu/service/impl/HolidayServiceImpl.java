package com.springproject.smartedu.service.impl;

import com.springproject.smartedu.model.Holiday;
import com.springproject.smartedu.repository.HolidaysRepository;
import com.springproject.smartedu.service.IHolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class HolidayServiceImpl implements IHolidayService
{
    @Autowired
    private HolidaysRepository holidaysRepository;

    public List<Holiday> getAllHolidays() {
        Iterable<Holiday> holidays = holidaysRepository.findAll();
        return StreamSupport
                .stream(holidays.spliterator(), false)
                .collect(Collectors.toList());
    }
}
