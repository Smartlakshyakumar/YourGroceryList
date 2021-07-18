package home.amity.yourgrocerylist;

   import androidx.appcompat.app.AppCompatActivity;
   import android.os.Bundle;
   import android.view.View;
   import android.widget.ArrayAdapter;
   import android.widget.Button;
   import android.widget.EditText;
   import android.widget.ListView;

   import java.util.ArrayList;
   import java.util.List;

        public class MainActivity extends AppCompatActivity {
            ListView listView;
            ArrayList<String> list;
            Button btnAdd;
            EditText editText;
            ArrayAdapter<String> arrayAdapter;

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_input_daily_items);
                listView = (ListView) findViewById(R.id.listView);
                btnAdd = (Button) findViewById(R.id.btnADD);
                editText = (EditText) findViewById(R.id.etname);

                list = new ArrayList<String>();
                arrayAdapter = new ArrayAdapter<String>(getApplicationContext(),
                        android.R.layout.simple_list_item_1, list);

                btnAdd.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String names = editText.getText().toString();
                        list.add(names);
                        listView.setAdapter(arrayAdapter);
                        arrayAdapter.notifyDataSetChanged();
                    }


                });
            }
        }

