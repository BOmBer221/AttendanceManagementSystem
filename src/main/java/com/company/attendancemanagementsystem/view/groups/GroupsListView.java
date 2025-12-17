package com.company.attendancemanagementsystem.view.groups;

import com.company.attendancemanagementsystem.entity.Groups;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "groupses", layout = MainView.class)
@ViewController(id = "Groups.list")
@ViewDescriptor(path = "groups-list-view.xml")
@LookupComponent("groupsesDataGrid")
@DialogMode(width = "64em")
public class GroupsListView extends StandardListView<Groups> {
}