package com.example.a;

import android.os.Bundle;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.a.domain.Employee;

public class EmployeeTest extends AppCompatActivity {

    // Тэг для логирования
    private static final String TAG = "EmployeeTest";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Создание объекта Employee и заполнение полей
        Employee emp = new Employee();
        emp.setEmpId(101);
        emp.setName("Jane Smith");
        emp.setSalary(120_345.27);
        emp.setSsn("012-34-5678");

        // Отображение данных объекта Employee (в Android используем Log вместо System.out)
        Log.d(TAG, "Employee ID: " + emp.getEmpId());
        Log.d(TAG, "Employee Name: " + emp.getName());
        Log.d(TAG, "Employee Soc Sec # " + emp.getSsn());
        Log.d(TAG, "Employee salary: " + emp.getSalary());
    }
}