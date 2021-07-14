package home.amity.yourgrocerylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignInActivity extends AppCompatActivity {FirebaseDatabase rootNode;
    DatabaseReference reference;
    DatabaseReference reff;
    TextView text_lol;
    Button Move_Daily, Move_Weekly, Move_Monthly, Move_OrderSuggestions;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        GoogleSignInAccount signInAccount = GoogleSignIn.getLastSignedInAccount(this);
        String name = signInAccount.getDisplayName().toString();
        String email = signInAccount.getEmail().toString();
        String uid = signInAccount.getId();
        text_lol = findViewById(R.id.Input_item);

        Move_Daily = findViewById(R.id.MoveToDaily);
        Move_Weekly = findViewById(R.id.MoveToWeekly);
        Move_Monthly = findViewById(R.id.MoveToMonthly);
        Move_OrderSuggestions = findViewById(R.id.MoveToOrderSuggestions);

        Move_Daily.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(v.getContext(), InputDailyItems.class);
                startActivity(intent1);
            }
        });

        Move_Weekly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent2 = new Intent(v.getContext(), InputWeeklyItems.class);
                startActivity(intent2);
            }
        });

        Move_Monthly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent3 = new Intent(v.getContext(), InputMonthlyItems.class);
                startActivity(intent3);
            }
        });

        Move_OrderSuggestions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent4 = new Intent(v.getContext(), GetOrderSuggestions.class);
                startActivity(intent4);
            }
        });

        rootNode = FirebaseDatabase.getInstance();
        reference = rootNode.getReference("users");
        UserHelperClass userHelperClass = new UserHelperClass(name,email);

        reference.child(uid).setValue(userHelperClass);
        reff = FirebaseDatabase.getInstance().getReference("users").child(uid);


        reff.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                //String name2 = snapshot.child("name").getValue().toString();
                //String email2 = snapshot.child("email").getValue().toString();
             //   String text = snapshot.child("hello").getValue().toString();
               // text_lol.setText(text);

 //i am done with my code




            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }










}

