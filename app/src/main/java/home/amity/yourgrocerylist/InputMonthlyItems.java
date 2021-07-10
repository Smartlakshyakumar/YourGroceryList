package home.amity.yourgrocerylist;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class InputMonthlyItems extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_monthly_items);


        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    @Override
    public boolean onNavigateUp() {
        finish();
        return false;
    }
}