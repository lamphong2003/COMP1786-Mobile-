package com.example.cwcalculatorlolamphong;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvInput; // <--- THÊM MỚI: Dòng hiển thị số đang nhập/phép tính
    private TextView tvResult;
    private String current = ""; // Số đang được nhập hoặc kết quả sau cùng
    private String operator = "";
    private double num1 = 0;
    private String history = ""; // <--- THÊM MỚI: Chuỗi lịch sử phép tính

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInput = findViewById(R.id.tvInput); // <--- Ánh xạ tvInput
        tvResult = findViewById(R.id.tvResult);

        // ... (Phần ánh xạ các nút bấm giữ nguyên) ...
        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numClick);
        }

        findViewById(R.id.btnDot).setOnClickListener(numClick);
        findViewById(R.id.btnBackspace).setOnClickListener(v -> backspace());
        findViewById(R.id.btnPlusMinus).setOnClickListener(v -> switchSign());
        findViewById(R.id.btnPercent).setOnClickListener(v -> percent());
        findViewById(R.id.btnAC).setOnClickListener(v -> clear());

        findViewById(R.id.btnPlus).setOnClickListener(opClick);
        findViewById(R.id.btnMinus).setOnClickListener(opClick);
        findViewById(R.id.btnMultiply).setOnClickListener(opClick);
        findViewById(R.id.btnDivide).setOnClickListener(opClick);

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
    }

    private void backspace() {
        if (!current.isEmpty()) {
            current = current.substring(0, current.length() - 1);
            if (current.isEmpty()) {
                tvResult.setText("0"); // If all characters are gone, display '0'
            } else {
                tvResult.setText(current);
            }
        }
    }

    private View.OnClickListener numClick = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Button b = (Button) v;
            // Xóa "0" mặc định nếu bắt đầu nhập
            if (current.equals("0")) {
                current = "";
            }
            current += b.getText().toString();
            tvResult.setText(current);
        }
    };

    private View.OnClickListener opClick = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            if (current.isEmpty()) return; // Không làm gì nếu chưa có số nào

            Button b = (Button) v;
            operator = b.getText().toString();
            num1 = Double.parseDouble(current);

            // Cập nhật history và hiển thị lên tvInput
            history = current + " " + operator;
            tvInput.setText(history);

            current = ""; // Reset current để nhập số thứ hai
            tvResult.setText("0"); // Đặt lại dòng kết quả về 0
        }
    };

    private void calculate() {
        if (operator.isEmpty() || current.isEmpty()) return;

        double num2 = Double.parseDouble(current);
        double result = 0;

        // Cập nhật lịch sử phép tính hoàn chỉnh trước khi tính
        tvInput.setText(history + " " + current + " =");

        switch (operator) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "X": result = num1 * num2; break;
            case "/":
                if (num2 == 0) {
                    tvResult.setText("Error");
                    // Reset trạng thái sau lỗi
                    current = "";
                    operator = "";
                    num1 = 0;
                    history = "";
                    tvInput.setText("");
                    return;
                }
                result = num1 / num2;
                break;
        }

        // Hiện kết quả dưới tvResult
        current = formatResult(result); // Dùng hàm format để làm đẹp kết quả
        tvResult.setText(current);

        // Reset trạng thái để chuẩn bị cho phép tính mới
        num1 = result;
        operator = "";
        history = "";
    }

    // Hàm phụ trợ để loại bỏ ".0" nếu kết quả là số nguyên
    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }

    private void percent() {
        if (!current.isEmpty()) {
            double value = Double.parseDouble(current) / 100;
            current = formatResult(value);
            tvResult.setText(current);
        }
    }

    private void switchSign() {
        if (!current.isEmpty() && !current.equals("0")) {
            double value = Double.parseDouble(current) * -1;
            current = formatResult(value);
            tvResult.setText(current);
        }
    }

    private void clear() {
        current = "";
        operator = "";
        num1 = 0;
        history = ""; // <--- Cập nhật: Reset history
        tvResult.setText("0");
        tvInput.setText(""); // <--- Cập nhật: Xóa dòng input
    }
}