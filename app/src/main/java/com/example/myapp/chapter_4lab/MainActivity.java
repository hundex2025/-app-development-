package com.example.myapp.chapter_4lab;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import com.example.myapp.R;

public class MainActivity extends AppCompatActivity {
    Button autosave, textview, update,deletebutton;
    EditText name,phonenumber,contactid;
    TextView txtview;
    ArrayAdapter adapter;
    ListView listView;
    List<Contact> contacts ;
    List<String> myarraylist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        DatabaseHandler db = new DatabaseHandler(this);
        autosave =(Button)findViewById(R.id.save);
        textview =(Button)findViewById(R.id.view);
        update =(Button)findViewById(R.id.update);
        deletebutton=(Button)findViewById(R.id.deletebutton);
        name=(EditText) findViewById(R.id.name);
        phonenumber=(EditText) findViewById(R.id.phonenumber);
        contactid=(EditText) findViewById(R.id.contactid);

        name.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        txtview=(TextView) findViewById(R.id.textv);

        listView = (ListView) findViewById(R.id.mobile_list);

        // Inserting Contacts
      /*  Log.d("Insert: ", "Inserting ..");
        db.addContact(new Contact("paschal", "0916021638"));
        db.addContact(new Contact("holo", "0916157392"));
        db.addContact(new Contact("same", "0916023807"));*/
        autosave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!name.getText().equals("") && !phonenumber.getText().equals(""))
                {
                    db.addContact(new Contact(name.getText().toString(), phonenumber.getText().toString()));
                    Toast.makeText(getApplicationContext(),"Insert successful",Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(getApplicationContext(),"Please fill empty fields!",Toast.LENGTH_LONG).show();
                }
            }
        });
        textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contacts = db.getAllContacts();
                myarraylist = new ArrayList<String>();
                for (Contact cn : contacts) {
                    myarraylist.add("Id: " + cn.getID() + " ,Name: " + cn.getName() + " ,Phone: " +
                            cn.getPhoneNumber());
                }
                ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                        getApplicationContext(),
                        android.R.layout.simple_list_item_1,
                        myarraylist);
                listView.setAdapter(arrayAdapter);
            }
        });
        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(validate(name) || validate(phonenumber)|| validate(contactid))
                {
                    db.addContact(new Contact(name.getText().toString(), phonenumber.getText().toString()));
                    db.updatedata(contactid.getText().toString(),
                            name.getText().toString(),phonenumber.getText().toString());
                    Toast.makeText(getApplicationContext(),"Update successful",Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(getApplicationContext(),"Please fill empty fields!",Toast.LENGTH_LONG).show();
                }
            }
        });
        deletebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(contactid.getText().toString().trim().length() > 0)
                {
                    db.deletedata(contactid.getText().toString());
                    Toast.makeText(getApplicationContext(),"Delete successful",Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(getApplicationContext(),"Please fill ID field!",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    boolean validate(EditText text)
    {
        if(text.getText().toString().trim().length() > 0)
            return true;
        else
            return  false;
    }
}
