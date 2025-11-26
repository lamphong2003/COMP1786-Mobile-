package com.example.cwcontactdatabaselolamphong;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // THAY ĐỔI: Giá trị mặc định và cách xác định ID hình ảnh
    private int selectedAvatarId = R.drawable.avatar1; // Mặc định là hình đầu tiên của bạn
    private ImageView img1, img2, img3, img4, img5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        Button saveBtn = findViewById(R.id.btnSave);
        Button viewBtn = findViewById(R.id.btnView);

        img1 = findViewById(R.id.avatar1);
        img2 = findViewById(R.id.avatar2);
        img3 = findViewById(R.id.avatar3);
        img4 = findViewById(R.id.avatar4);
        img5 = findViewById(R.id.avatar5);

        // Set highlight ban đầu cho avatar mặc định
        img1.setBackgroundColor(Color.LTGRAY);

        // Xử lý chọn Avatar
        View.OnClickListener avatarClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAvatarSelection(); // Xóa chọn cũ
                v.setBackgroundColor(Color.LTGRAY); // Highlight hình được chọn

                // Lưu ID hình ảnh tương ứng - THAY ĐỔI Ở ĐÂY
                if (v.getId() == R.id.avatar1) selectedAvatarId = R.drawable.avatar1;
                else if (v.getId() == R.id.avatar2) selectedAvatarId = R.drawable.avatar2;
                else if (v.getId() == R.id.avatar3) selectedAvatarId = R.drawable.avatar3;
                else if (v.getId() == R.id.avatar4) selectedAvatarId = R.drawable.avatar4;
                else if (v.getId() == R.id.avatar5) selectedAvatarId = R.drawable.avatar5;
            }
        };

        img1.setOnClickListener(avatarClickListener);
        img2.setOnClickListener(avatarClickListener);
        img3.setOnClickListener(avatarClickListener);
        img4.setOnClickListener(avatarClickListener);
        img5.setOnClickListener(avatarClickListener);

        // Nút Save
        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { saveDetails(); }
        });

        // Nút View Details (Chuyển trang)
        viewBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, DetailsActivity.class);
                startActivity(i);
            }
        });
    }

    private void resetAvatarSelection() {
        img1.setBackgroundColor(Color.TRANSPARENT);
        img2.setBackgroundColor(Color.TRANSPARENT);
        img3.setBackgroundColor(Color.TRANSPARENT);
        img4.setBackgroundColor(Color.TRANSPARENT);
        img5.setBackgroundColor(Color.TRANSPARENT);
    }

    private void saveDetails() {
        DatabaseHelper dbHelper = new DatabaseHelper(getApplicationContext());
        EditText nameTxt = findViewById(R.id.edtName);
        EditText dobTxt = findViewById(R.id.edtDob);
        EditText emailTxt = findViewById(R.id.edtEmail);

        String name = nameTxt.getText().toString();
        String dob = dobTxt.getText().toString();
        String email = emailTxt.getText().toString();

        if(name.isEmpty()) {
            Toast.makeText(this, "Please enter name", Toast.LENGTH_SHORT).show();
            return;
        }

        long personId = dbHelper.insertDetails(name, dob, email, selectedAvatarId);
        Toast.makeText(this, "Person has been created with id: " + personId, Toast.LENGTH_LONG).show();

        // Xóa trắng form sau khi lưu
        nameTxt.setText("");
        dobTxt.setText("");
        emailTxt.setText("");

        // Reset lựa chọn avatar về mặc định và highlight lại
        selectedAvatarId = R.drawable.avatar1;
        resetAvatarSelection();
        img1.setBackgroundColor(Color.LTGRAY);
    }
}