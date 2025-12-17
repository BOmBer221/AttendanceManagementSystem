package com.company.attendancemanagementsystem.view.attendance;

import com.company.attendancemanagementsystem.entity.Attendance;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "attendances/:id", layout = MainView.class)
@ViewController(id = "Attendance.detail")
@ViewDescriptor(path = "attendance-detail-view.xml")
@EditedEntityContainer("attendanceDc")
public class AttendanceDetailView extends StandardDetailView<Attendance> {
}