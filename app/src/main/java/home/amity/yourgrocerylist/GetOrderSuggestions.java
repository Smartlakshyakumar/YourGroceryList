package home.amity.yourgrocerylist;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;

public class GetOrderSuggestions extends AppCompatActivity {

    ArrayList list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_order_suggestions);

        list = new ArrayList();
        generateData();
        RecyclerView recyclerview = findViewById(R.id.myRecyclerVIew);
        CustomAdapter adapter = new CustomAdapter(list);
        recyclerview.setAdapter(adapter);
        recyclerview.setLayoutManager(new LinearLayoutManager(this));


    }

    void generateData() {

        for ( int count = 0; count <= 100; count++){
            list.add("Value" + (count+1));}

        // this brings data from firebase according to time frequency
        //  https://developer.android.com/reference/java/util/Date
        //  https://developer.android.com/reference/java/sql/Time
    }
}