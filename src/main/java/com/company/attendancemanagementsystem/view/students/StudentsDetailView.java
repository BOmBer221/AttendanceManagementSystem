package com.company.attendancemanagementsystem.view.students;

import com.company.attendancemanagementsystem.entity.Students;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "studentses/:id", layout = MainView.class)
@ViewController(id = "Students.detail")
@ViewDescriptor(path = "students-detail-view.xml")
@EditedEntityContainer("studentsDc")
public class StudentsDetailView extends StandardDetailView<Students> {
}