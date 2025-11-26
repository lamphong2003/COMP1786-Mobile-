package com.example.cwcontactdatabaselolamphong;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ContactAdapter extends ArrayAdapter<Contact> {

    public ContactAdapter(Context context, List<Contact> contacts) {
        super(context, 0, contacts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Lấy dữ liệu contact tại vị trí hiện tại
        Contact contact = getItem(position);

        // Kiểm tra xem view đã được tái sử dụng chưa, nếu chưa thì inflate view mới
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_contact_item, parent, false);
        }

        // Ánh xạ các view
        ImageView imgAvatar = convertView.findViewById(R.id.imgAvatarRow);
        TextView txtName = convertView.findViewById(R.id.txtNameRow);
        TextView txtDob = convertView.findViewById(R.id.txtDobRow);
        TextView txtEmail = convertView.findViewById(R.id.txtEmailRow);

        // Đổ dữ liệu vào view
        if (contact != null) {
            txtName.setText("Name: " + contact.getName());
            txtDob.setText("DoB: " + contact.getDob());
            txtEmail.setText("Email: " + contact.getEmail());

            // Set hình ảnh dựa trên ID đã lưu
            imgAvatar.setImageResource(contact.getAvatarResource());
        }

        return convertView;
    }
}