package com.company.attendancemanagementsystem.view.groups;

import com.company.attendancemanagementsystem.entity.Groups;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "groupses/:id", layout = MainView.class)
@ViewController(id = "Groups.detail")
@ViewDescriptor(path = "groups-detail-view.xml")
@EditedEntityContainer("groupsDc")
public class GroupsDetailView extends StandardDetailView<Groups> {
}