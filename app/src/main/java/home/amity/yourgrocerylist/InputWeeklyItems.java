package home.amity.yourgrocerylist;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView ListView;
    ArrayList<String> list;
    Button ABCD;
    EditText editTextTextPersonName2;
    ArrayAdapter<String> arrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ListView = (ListView) findViewById(R.id.ListView);
        ABCD= (Button) findViewById(R.id.ABCD);
        editTextTextPersonName2 = (EditText) findViewById(R.id.editTextTextPersonName2);

        list = new ArrayList<String>();
        arrayAdapter = new ArrayAdapter<String>(getApplicationContext(),
                android.R.layout.simple_list_item_1, list);

        ABCD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String names = editTextTextPersonName2.getText().toString();
                list.add(names);
                ListView.setAdapter(arrayAdapter);
                arrayAdapter.notifyDataSetChanged();
            }


        });
    }
}