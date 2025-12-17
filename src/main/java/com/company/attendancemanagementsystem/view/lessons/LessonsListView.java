package com.company.attendancemanagementsystem.view.lessons;

import com.company.attendancemanagementsystem.entity.Lessons;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "lessonses", layout = MainView.class)
@ViewController(id = "Lessons.list")
@ViewDescriptor(path = "lessons-list-view.xml")
@LookupComponent("lessonsesDataGrid")
@DialogMode(width = "64em")
public class LessonsListView extends StandardListView<Lessons> {
}