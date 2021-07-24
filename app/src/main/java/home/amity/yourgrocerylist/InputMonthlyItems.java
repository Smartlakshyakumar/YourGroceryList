package home.amity.yourgrocerylist;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class InputMonthlyItems extends AppCompatActivity {

    ListView listView1;
    ArrayList<String> list1;
    Button btnAdd1;
    EditText editText1;
    ArrayAdapter<String> arrayAdapter1;
    String names1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_monthly_items);
        listView1 = (ListView) findViewById(R.id.ListView1);
        btnAdd1 = (Button) findViewById(R.id.ABCD2);
        editText1 = (EditText) findViewById(R.id.EditText1);

        list1 = new ArrayList<String>();
        arrayAdapter1 = new ArrayAdapter<String>(getApplicationContext(),android.R.layout.simple_list_item_1, list1);

        btnAdd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                names1 = editText1.getText().toString();
                list1.add(names1);
                listView1.setAdapter(arrayAdapter1);
                arrayAdapter1.notifyDataSetChanged();
            }
        });



    }
}