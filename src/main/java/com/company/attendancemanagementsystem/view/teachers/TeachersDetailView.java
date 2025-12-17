package com.company.attendancemanagementsystem.view.teachers;

import com.company.attendancemanagementsystem.entity.Teachers;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "teacherses/:id", layout = MainView.class)
@ViewController(id = "Teachers.detail")
@ViewDescriptor(path = "teachers-detail-view.xml")
@EditedEntityContainer("teachersDc")
public class TeachersDetailView extends StandardDetailView<Teachers> {
}