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

public class InputWeeklyItems extends AppCompatActivity {
    ListView ListView2;
    ArrayList<String> list2;
    Button ABCD2;
    EditText editTextTextPersonName2;
    ArrayAdapter<String> arrayAdapter2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_weekly_items);
        ListView2 = (ListView)findViewById(R.id.ListView);
        ABCD2= (Button) findViewById(R.id.ABCD);
        editTextTextPersonName2 = (EditText)findViewById(R.id.editTextTextPersonName2);

        list2 = new ArrayList<String>();
        arrayAdapter2 = new ArrayAdapter<String>(getApplicationContext(),
                android.R.layout.simple_list_item_1, list2);

        ABCD2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String names = editTextTextPersonName2.getText().toString();
                list2.add(names);
                ListView2.setAdapter(arrayAdapter2);
                arrayAdapter2.notifyDataSetChanged();
            }


        });
    }
}