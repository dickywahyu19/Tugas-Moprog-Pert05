package com.ubl.studentlab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 ambil semua komponen (cukup 1x)
        CheckBox cbAgree = findViewById(R.id.cbAgree);
        RadioGroup rgSemester = findViewById(R.id.rgSemester);
        EditText txtFullName = findViewById(R.id.txt_fullname);
        EditText txtEmail = findViewById(R.id.txt_email);
        EditText txtPassword = findViewById(R.id.txt_password);
        EditText txtAddress = findViewById(R.id.txt_address);
        Button btnRegister = findViewById(R.id.btn_register);
        TextView tvOutput = findViewById(R.id.tv_output);
        Spinner spJurusan = findViewById(R.id.spJurusan);
        tvOutput.setText("Hasil akan muncul disini");

        // 🔥 SETUP SPINNER (di atas)
        String[] jurusan = {"Pilih Jurusan", "Teknik Informatika", "Sistem Informasi", "Ilmu Komputer"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                jurusan
        );

        spJurusan.setAdapter(adapter);

        // 🔘 BUTTON
        btnRegister.setOnClickListener(v -> {

            String fullName = txtFullName.getText().toString();
            String email = txtEmail.getText().toString();
            String address = txtAddress.getText().toString();
            String selectedJurusan = spJurusan.getSelectedItem().toString();

            if(fullName.isEmpty() || email.isEmpty() || address.isEmpty()){
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                tvOutput.setText("");
                return;
            }

            if(selectedJurusan.equals("Pilih Jurusan")) {
                Toast.makeText(this, "Pilih jurusan dulu", Toast.LENGTH_SHORT).show();
                return;
            }

            if(rgSemester.getCheckedRadioButtonId() == -1){
                Toast.makeText(this, "Select semester", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!cbAgree.isChecked()){
                Toast.makeText(this, "You must agree first", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgSemester.getCheckedRadioButtonId();
            RadioButton selectedRadio = findViewById(selectedId);
            String semester = selectedRadio.getText().toString();


            String hasil = "Full Name: " + fullName +
                    "\nEmail: " + email +
                    "\nAddress: " + address +
                    "\nJurusan: " + selectedJurusan +
                    "\nSemester: " + semester;

            tvOutput.setText(hasil);

            txtFullName.setText("");
            txtEmail.setText("");
            txtAddress.setText("");
            txtPassword.setText("");
        });
    }
}