package com.example.pz16_moldovanov;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText editTextInput;
    private TextView textViewOutput;
    private Button btnSave, btnLoad;
    private SharedPreferences sharedPreferences;

    private static final String PREFS_FILE = "MyPrefs";
    private static final String SAVED_TEXT_KEY = "saved_text";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextInput = findViewById(R.id.editTextInput);
        textViewOutput = findViewById(R.id.textViewOutput);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        btnSave.setOnClickListener(this);
        btnLoad.setOnClickListener(this);
        sharedPreferences = getSharedPreferences(PREFS_FILE, MODE_PRIVATE);
        loadText();
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btnSave) {
            saveText();
        } else if (id == R.id.btnLoad) {
            loadText();
        }
    }

    private void saveText() {
        String textToSave = editTextInput.getText().toString();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(SAVED_TEXT_KEY, textToSave);
        editor.apply();
        Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show();
    }

    private void loadText() {
        String savedText = sharedPreferences.getString(SAVED_TEXT_KEY, "");
        textViewOutput.setText(savedText);
        Toast.makeText(this, "Загружено", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        saveText();
    }
}