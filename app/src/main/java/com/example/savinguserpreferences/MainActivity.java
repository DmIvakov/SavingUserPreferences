package com.example.savinguserpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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



        SharedPreferences appPrefs = getPreferences(MODE_PRIVATE);

        String text = appPrefs.getString("text", "");
        EditText editText = findViewById(R.id.editText);
        editText.setText(text);

        boolean check = appPrefs.getBoolean("checkbox", false);
        CheckBox checkBox = findViewById(R.id.regulamin);
        checkBox.setChecked(check);
    }

    public void save(View view) {
        SharedPreferences sharedPreferences = getPreferences(MODE_PRIVATE);
        SharedPreferences.Editor prefsEditor = sharedPreferences.edit();

        EditText editText = findViewById(R.id.editText);
        String text = editText.getText().toString();
        prefsEditor.putString("text", text);

        CheckBox checkBox = findViewById(R.id.regulamin);
        boolean check = checkBox.isChecked();
        prefsEditor.putBoolean("checkbox", check);

        prefsEditor.commit();

        Toast toast = Toast.makeText(this, "Zapisano", Toast.LENGTH_SHORT);
        toast.show();
    }
}