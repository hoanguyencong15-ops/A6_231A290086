
package vn.edu.vhu.ltdd.a6controls;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "A6_231A290086";
    public static final String EXTRA_TOM_TAT = "extra_tom_tat";

    private EditText edtHoTen, edtMssv;
    private Spinner spMonHoc;
    private RadioGroup rgHeDaoTao;
    private CheckBox cbSang, cbChieu, cbToi;
    private TextView tvDemBuoi;
    private MaterialSwitch swThongBao, swCheDoToi;
    private ToggleButton tgUuTien;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            bars.left,
                            bars.top,
                            bars.right,
                            bars.bottom
                    );

                    return insets;
                }
        );

        edtHoTen = findViewById(R.id.edtHoTen);
        edtMssv = findViewById(R.id.edtMssv);
        spMonHoc = findViewById(R.id.spMonHoc);

        rgHeDaoTao = findViewById(R.id.rgHeDaoTao);

        cbSang = findViewById(R.id.cbSang);
        cbChieu = findViewById(R.id.cbChieu);
        cbToi = findViewById(R.id.cbToi);

        tvDemBuoi = findViewById(R.id.tvDemBuoi);

        swThongBao = findViewById(R.id.swThongBao);
        swCheDoToi = findViewById(R.id.swCheDoToi);

        tgUuTien = findViewById(R.id.tgUuTien);

        Button btnXacNhan = findViewById(R.id.btnXacNhan);
        Button btnLamLai = findViewById(R.id.btnLamLai);

        // Spinner môn học
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.mon_hoc,
                        android.R.layout.simple_spinner_item
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spMonHoc.setAdapter(adapter);

        spMonHoc.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        Log.d(
                                TAG,
                                "Đã chọn học phần: "
                                        + parent.getItemAtPosition(position)
                        );
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        // Đếm số buổi học
        cbSang.setOnCheckedChangeListener(
                (buttonView, isChecked) -> capNhatDemBuoi()
        );

        cbChieu.setOnCheckedChangeListener(
                (buttonView, isChecked) -> capNhatDemBuoi()
        );

        cbToi.setOnCheckedChangeListener(
                (buttonView, isChecked) -> capNhatDemBuoi()
        );

        capNhatDemBuoi();

        // RadioButton hệ đào tạo
        rgHeDaoTao.setOnCheckedChangeListener(
                (group, checkedId) -> {
                    if (checkedId != -1) {
                        String he =
                                (checkedId == R.id.rbChinhQuy)
                                        ? getString(R.string.he_chinh_quy)
                                        : getString(R.string.he_vlvh);

                        Log.d(TAG, "Hệ đào tạo: " + he);
                    }
                }
        );

        // Switch nhận thông báo
        swThongBao.setOnCheckedChangeListener(
                (buttonView, isChecked) ->
                        Log.d(TAG, "Nhận thông báo: " + isChecked)
        );

        // Switch chế độ tối
        swCheDoToi.setOnCheckedChangeListener(
                (buttonView, isChecked) -> apDungCheDoToi(isChecked)
        );

        btnXacNhan.setOnClickListener(v -> xacNhan());

        btnLamLai.setOnClickListener(v -> lamLai());
    }

    // Chức năng đếm số buổi học
    private void capNhatDemBuoi() {
        int dem = 0;

        if (cbSang.isChecked()) dem++;
        if (cbChieu.isChecked()) dem++;
        if (cbToi.isChecked()) dem++;

        tvDemBuoi.setText("Số buổi đã chọn: " + dem);
    }

    // Chức năng bật/tắt giao diện tối
    private void apDungCheDoToi(boolean bat) {

        View root = findViewById(R.id.main);

        int nen = bat
                ? Color.rgb(30, 30, 30)
                : Color.WHITE;

        root.setBackgroundColor(nen);

        doiMauChu(root, bat);
    }

    // Đổi màu chữ của các thành phần trong giao diện
    private void doiMauChu(View view, boolean cheDoToi) {

        int mauChu = cheDoToi
                ? Color.WHITE
                : Color.BLACK;

        int mauGach = cheDoToi
                ? Color.LTGRAY
                : Color.DKGRAY;

        if (view instanceof TextView) {
            ((TextView) view).setTextColor(mauChu);
        }

        if (view instanceof EditText) {
            EditText editText = (EditText) view;

            editText.setHintTextColor(mauGach);

            editText.setBackgroundTintList(
                    ColorStateList.valueOf(mauGach)
            );
        }

        if (view instanceof Spinner) {
            view.setBackgroundTintList(
                    ColorStateList.valueOf(mauGach)
            );
        }

        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;

            for (int i = 0; i < group.getChildCount(); i++) {
                doiMauChu(group.getChildAt(i), cheDoToi);
            }
        }
    }

    private void xacNhan() {

        String hoTen = edtHoTen.getText().toString().trim();
        String mssv = edtMssv.getText().toString().trim();

        if (hoTen.isEmpty()) {
            edtHoTen.setError(getString(R.string.err_empty));
            edtHoTen.requestFocus();
            return;
        }

        if (mssv.length() != 10) {
            edtMssv.setError(getString(R.string.err_mssv));
            edtMssv.requestFocus();
            return;
        }

        if (rgHeDaoTao.getCheckedRadioButtonId() == -1) {
            Toast.makeText(
                    this,
                    R.string.err_he,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        List<String> buoiHoc = new ArrayList<>();

        if (cbSang.isChecked()) {
            buoiHoc.add(getString(R.string.buoi_sang));
        }

        if (cbChieu.isChecked()) {
            buoiHoc.add(getString(R.string.buoi_chieu));
        }

        if (cbToi.isChecked()) {
            buoiHoc.add(getString(R.string.buoi_toi));
        }

        if (buoiHoc.isEmpty()) {
            Toast.makeText(
                    this,
                    R.string.err_buoi,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String he =
                (rgHeDaoTao.getCheckedRadioButtonId() == R.id.rbChinhQuy)
                        ? getString(R.string.he_chinh_quy)
                        : getString(R.string.he_vlvh);

        String tomTat = getString(
                R.string.tom_tat_format,
                hoTen,
                mssv,
                spMonHoc.getSelectedItem().toString(),
                he,
                TextUtils.join(", ", buoiHoc),
                swThongBao.isChecked()
                        ? getString(R.string.co)
                        : getString(R.string.khong),
                tgUuTien.isChecked()
                        ? getString(R.string.bat)
                        : getString(R.string.tat)
        );

        Intent intent = new Intent(this, ConfirmActivity.class);
        intent.putExtra(EXTRA_TOM_TAT, tomTat);

        startActivity(intent);
    }

    private void lamLai() {

        edtHoTen.setText("");
        edtMssv.setText("");

        edtHoTen.setError(null);
        edtMssv.setError(null);

        spMonHoc.setSelection(0);
        rgHeDaoTao.clearCheck();

        cbSang.setChecked(false);
        cbChieu.setChecked(false);
        cbToi.setChecked(false);

        swThongBao.setChecked(true);
        tgUuTien.setChecked(false);

        edtHoTen.requestFocus();

        capNhatDemBuoi();
    }
}
