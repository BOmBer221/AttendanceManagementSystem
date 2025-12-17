package com.company.attendancemanagementsystem.view.subjects;

import com.company.attendancemanagementsystem.entity.Subjects;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "subjectses", layout = MainView.class)
@ViewController(id = "Subjects.list")
@ViewDescriptor(path = "subjects-list-view.xml")
@LookupComponent("subjectsesDataGrid")
@DialogMode(width = "64em")
public class SubjectsListView extends StandardListView<Subjects> {
}