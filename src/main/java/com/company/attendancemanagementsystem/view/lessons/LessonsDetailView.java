package com.company.attendancemanagementsystem.view.lessons;

import com.company.attendancemanagementsystem.entity.Lessons;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "lessonses/:id", layout = MainView.class)
@ViewController(id = "Lessons.detail")
@ViewDescriptor(path = "lessons-detail-view.xml")
@EditedEntityContainer("lessonsDc")
public class LessonsDetailView extends StandardDetailView<Lessons> {
}