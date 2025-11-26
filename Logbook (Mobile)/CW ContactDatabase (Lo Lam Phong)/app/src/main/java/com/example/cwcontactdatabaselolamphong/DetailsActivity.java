package com.example.cwcontactdatabaselolamphong;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        ListView listView = findViewById(R.id.listViewContacts);
        Button backButton = findViewById(R.id.btnBackToMain); // Ánh xạ nút Back

        DatabaseHelper dbHelper = new DatabaseHelper(getApplicationContext());

        // Lấy danh sách contact từ DB
        List<Contact> contactList = dbHelper.getAllContacts();

        if (contactList.isEmpty()) {
            Toast.makeText(this, "No contacts found!", Toast.LENGTH_SHORT).show();
        } else {
            // Gắn vào Adapter và hiển thị
            ContactAdapter adapter = new ContactAdapter(this, contactList);
            listView.setAdapter(adapter);
        }

        // Xử lý sự kiện click cho nút Back
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Tạo Intent để quay lại MainActivity
                Intent intent = new Intent(DetailsActivity.this, MainActivity.class);

                // Các cờ này giúp đảm bảo MainActivity được đưa lên trên cùng
                // và không tạo ra nhiều bản sao của MainActivity.
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

                startActivity(intent);

                // Kết thúc DetailsActivity để khi bấm Back (nút cứng của điện thoại)
                // từ MainActivity sẽ thoát ứng dụng chứ không quay lại DetailsActivity.
                finish();
            }
        });
    }
}