package com.company.attendancemanagementsystem.view.attendance;

import com.company.attendancemanagementsystem.entity.*;
import com.company.attendancemanagementsystem.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Focusable;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.editor.Editor;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.flowui.component.combobox.EntityComboBox;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.component.grid.editor.DataGridEditor;
import io.jmix.flowui.component.valuepicker.EntityPicker;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.view.*;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;


@Route(value = "attendances", layout = MainView.class)
@ViewController(id = "Attendance.list")
@ViewDescriptor(path = "attendance-list-view.xml")
@LookupComponent("attendancesDataGrid")
@DialogMode(width = "64em")
public class AttendanceListView extends StandardListView<Attendance> {
    @Autowired
    private DataManager dataManager;
    @ViewComponent
    private EntityComboBox<Lessons> lesson;
    @ViewComponent
    private JmixButton saveButton;

    private void loadStudents() {
        Lessons selectedLesson =lesson.getValue();
        if (selectedLesson != null) {
            // Загружаем студентов, которые принадлежат группе выбранного занятия
            List<Students> students = dataManager.load(Students.class)
                    .query("select s from Students s where s.group_id = :group")
                    .parameter("group", selectedLesson.getGroup_id())
                    .list();
        }
    }
    @ViewComponent
    private EntityPicker<Subjects> subjectField;

    @ViewComponent
    private EntityPicker<Lessons> lessonField;

    @ViewComponent
    private CollectionContainer<Attendance> attendancesDc;


    @Subscribe
    public void onInit(InitEvent event) {
        subjectField.addValueChangeListener(e -> reload());
        lessonField.addValueChangeListener(e -> reload());
    }

    private void reload() {
        Subjects subject = subjectField.getValue();
        Lessons lesson = lessonField.getValue();

        if (subject == null || lesson == null) {
            attendancesDc.setItems(List.of());
            return;
        }

        // Проверка соответствия предмета
        if (!lesson.getSubject_id().equals(subject)) {
            attendancesDc.setItems(List.of());
            return;
        }

        // Загружаем студентов группы занятия
        List<Students> students = dataManager.load(Students.class)
                .query("select s from Students s where s.group_id = :group")
                .parameter("group", lesson.getGroup_id())
                .list();

        // Проверяем, есть ли Attendance в БД
        List<Attendance> existing = dataManager.load(Attendance.class)
                .query("select a from Attendance a where a.lesson_id = :lesson")
                .parameter("lesson", lesson)
                .list();

        Map<UUID, Attendance> existingMap = existing.stream()
                .collect(Collectors.toMap(
                        a -> a.getStudent_id().getId(),
                        a -> a
                ));

        // Формируем итоговый список
        List<Attendance> result = new ArrayList<>();

        for (Students student : students) {
            Attendance attendance = existingMap.get(student.getId());
            if (attendance == null) {
                attendance = dataManager.create(Attendance.class);
                attendance.setLesson_id(lesson);
                attendance.setStudent_id(student);
                attendance.setAttendance_status(null);
            }
            result.add(attendance);
        }

        attendancesDc.setItems(result);
    }

    @ViewComponent
    private DataGrid<Attendance> attendancesDataGrid;

    @Subscribe
    public void ondoubleClick(InitEvent event) {
        DataGridEditor<Attendance> tableEditor = attendancesDataGrid.getEditor();
        attendancesDataGrid.addItemDoubleClickListener(e -> {
            tableEditor.editItem(e.getItem());
            Component editorComponent = e.getColumn().getEditorComponent();
            if (editorComponent instanceof Focusable) {
                ((Focusable) editorComponent).focus();
            }
        });
    }

    @Subscribe(id = "saveButton", subject = "clickListener")
    public void onSaveButtonClick(final ClickEvent<JmixButton> event) {
        saveButton.addClickListener(e ->
                dataManager.saveAll(attendancesDc.getMutableItems())
        );
    }
}