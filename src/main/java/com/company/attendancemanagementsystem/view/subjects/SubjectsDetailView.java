package com.company.attendancemanagementsystem.view.subjects;

import com.company.attendancemanagementsystem.entity.Subjects;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "subjectses/:id", layout = MainView.class)
@ViewController(id = "Subjects.detail")
@ViewDescriptor(path = "subjects-detail-view.xml")
@EditedEntityContainer("subjectsDc")
public class SubjectsDetailView extends StandardDetailView<Subjects> {
}