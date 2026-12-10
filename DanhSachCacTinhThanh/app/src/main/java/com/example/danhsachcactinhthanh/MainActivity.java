
package com.example.danhsachcactinhthanh;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // B1. Khai báo và tạo danh sách tên tỉnh thành Việt Nam
        ArrayList<String> dsTenTinhThanhVN;
        dsTenTinhThanhVN = new ArrayList<String>();

        // Thêm dữ liệu vào danh sách
        dsTenTinhThanhVN.add("Hà Nội");
        dsTenTinhThanhVN.add("Thành phố Hồ Chí Minh");
        dsTenTinhThanhVN.add("Đồng Nai");
        dsTenTinhThanhVN.add("Bình Thuận");
        dsTenTinhThanhVN.add("Ninh Thuận");
        dsTenTinhThanhVN.add("Nha Trang");

        // B2. Tạo adapter
        ArrayAdapter<String> adapterTinhThanh;

        adapterTinhThanh = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                dsTenTinhThanhVN
        );

        // B3. Gắn vào điều khiển hiển thị ListView
        // 3.1. Tìm ListView
        ListView lvTenTinhThanh = findViewById(R.id.lvDanhSacTT);

        // 3.2. Gắn Adapter
        lvTenTinhThanh.setAdapter(adapterTinhThanh);

        // 3.3. Lắng nghe và xử lý sự kiện user tương tác
        // Để sau
    }
}
