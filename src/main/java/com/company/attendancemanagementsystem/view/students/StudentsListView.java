package com.company.attendancemanagementsystem.view.students;

import com.company.attendancemanagementsystem.entity.Students;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "studentses", layout = MainView.class)
@ViewController(id = "Students.list")
@ViewDescriptor(path = "students-list-view.xml")
@LookupComponent("studentsesDataGrid")
@DialogMode(width = "64em")
public class StudentsListView extends StandardListView<Students> {
}