package home.amity.yourgrocerylist;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class InputWeeklyItems extends AppCompatActivity {

    Button BackFromWeekly;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_weekly_items);


        BackFromWeekly = findViewById(R.id.Back_fromDaily);
        BackFromWeekly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent5 = new Intent(v.getContext(), SignInActivity.class);
                startActivity(intent5);
            }
        });
    }
}