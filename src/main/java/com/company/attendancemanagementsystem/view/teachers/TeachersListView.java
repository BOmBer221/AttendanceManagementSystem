package com.company.attendancemanagementsystem.view.teachers;

import com.company.attendancemanagementsystem.entity.Teachers;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "teacherses", layout = MainView.class)
@ViewController(id = "Teachers.list")
@ViewDescriptor(path = "teachers-list-view.xml")
@LookupComponent("teachersesDataGrid")
@DialogMode(width = "64em")
public class TeachersListView extends StandardListView<Teachers> {
}