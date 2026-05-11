package com.example.listviewapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etSubjectName;
    Button btnAdd, btnDeleteAll;
    ListView lvSubjects;
    ArrayList<String> subjectList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ các view
        etSubjectName = findViewById(R.id.etSubjectName);
        btnAdd = findViewById(R.id.btnAdd);
        btnDeleteAll = findViewById(R.id.btnDeleteAll);
        lvSubjects = findViewById(R.id.lvSubjects);

        // Khởi tạo danh sách và adapter
        subjectList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                subjectList
        );

        lvSubjects.setAdapter(adapter);

        // Thêm môn học
        btnAdd.setOnClickListener(v -> {
            String name = etSubjectName.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Vui lòng nhập tên môn học hợp lệ",
                        Toast.LENGTH_SHORT).show();
            } else {
                subjectList.add(name);
                adapter.notifyDataSetChanged();
                etSubjectName.setText("");
            }
        });

        // Xóa tất cả
        btnDeleteAll.setOnClickListener(v -> {
            subjectList.clear();
            adapter.notifyDataSetChanged();

            Toast.makeText(MainActivity.this,
                    "Đã xóa tất cả môn học",
                    Toast.LENGTH_SHORT).show();
        });

        // Click item
        lvSubjects.setOnItemClickListener((parent, view, position, id) -> {
            String selectedSubject = subjectList.get(position);

            Toast.makeText(MainActivity.this,
                    "Bạn đã chọn: " + selectedSubject,
                    Toast.LENGTH_SHORT).show();
        });
    }
}
