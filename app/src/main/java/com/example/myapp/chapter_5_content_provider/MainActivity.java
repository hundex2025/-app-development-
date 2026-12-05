package com.example.myapp.chapter_5_content_provider;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.myapp.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Add a new student record
    public void onClickAddName(View view) {

        ContentValues values = new ContentValues();

        values.put(StudentsProvider.NAME,
                ((EditText) findViewById(R.id.editText2))
                        .getText().toString());

        values.put(StudentsProvider.GRADE,
                ((EditText) findViewById(R.id.editText3))
                        .getText().toString());

        Uri uri = getContentResolver().insert(
                StudentsProvider.CONTENT_URI, values);

        if (uri != null) {
            Toast.makeText(
                    getBaseContext(),
                    "Student inserted successfully: " + uri,
                    Toast.LENGTH_LONG
            ).show();
        } else {
            Toast.makeText(
                    getBaseContext(),
                    "Failed to insert student",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    // Retrieve student records
    public void onClickRetrieveStudents(View view) {

        Uri students = Uri.parse(
                "content://com.cybernetethiopia.lab5_content_provider.StudentsProvider"
        );

        Cursor c = getContentResolver().query(
                students,
                null,
                null,
                null,
                "name"
        );

        if (c != null) {

            if (c.moveToFirst()) {
                do {
                    String id = c.getString(
                            c.getColumnIndexOrThrow(StudentsProvider._ID));

                    String name = c.getString(
                            c.getColumnIndexOrThrow(StudentsProvider.NAME));

                    String grade = c.getString(
                            c.getColumnIndexOrThrow(StudentsProvider.GRADE));

                    Toast.makeText(
                            this,
                            id + ", " + name + ", " + grade,
                            Toast.LENGTH_SHORT
                    ).show();

                } while (c.moveToNext());

            } else {
                Toast.makeText(
                        this,
                        "No student records found",
                        Toast.LENGTH_SHORT
                ).show();
            }

            c.close();
        }
    }
}