package rakan.kersh.finalyapplicationrakan.model.ViewPkg;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import rakan.kersh.finalyapplicationrakan.R;
import rakan.kersh.finalyapplicationrakan.model.AppDatabase;
import rakan.kersh.finalyapplicationrakan.model.mySubjectTable.MySubject;
import rakan.kersh.finalyapplicationrakan.model.mySubjectTable.MySubjectQuery;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        // عرض الصفحة الرئيسية كصفحة افتراضية عند بدء التطبيق لأول مرة
        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }
        bottomNav.setOnItemSelectedListener(item -> { // معالج الحدث عند اختيار عنصر من عناصر الشريط السفلي
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                replaceFragment(new HomeFragment());
                return true;
            } else if (itemId == R.id.nav_dashboard) {
                replaceFragment(new DashboardFragment());
                return true;
            } else if (itemId == R.id.nav_settings) {
                replaceFragment(new SettingsFragment());
                return true;
            }
            return false;
        });
    }

    // دالة مساعدة لتبديل محتوى الـ FrameLayout
    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}