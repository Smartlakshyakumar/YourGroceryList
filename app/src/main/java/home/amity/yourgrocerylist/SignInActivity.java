package home.amity.yourgrocerylist;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignInActivity extends AppCompatActivity {
    Button button;
    FirebaseDatabase rootNode;
    DatabaseReference reference;
    DatabaseReference reff;
    TextView name1 , email1;

 // Abhay please remove thre firebase code from activity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        button = findViewById(R.id.btn_submit);
        name1 = findViewById(R.id.name_lol);
        email1 = findViewById(R.id.email_lol);





        GoogleSignInAccount signInAccount = GoogleSignIn.getLastSignedInAccount(this);


        String name = signInAccount.getDisplayName().toString();
        String email = signInAccount.getEmail().toString();
        String uid = signInAccount.getId();


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                rootNode = FirebaseDatabase.getInstance();
                reference = rootNode.getReference("users");
                UserHelperClass userHelperClass = new UserHelperClass(name,email);

                reference.child(uid).setValue(userHelperClass);
                reff = FirebaseDatabase.getInstance().getReference("users").child(uid);
                reff.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        String name2 = snapshot.child("name").getValue().toString();
                        String email2 = snapshot.child("email").getValue().toString();
                        email1.setText(email2);
                        name1.setText(name2);

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

            }
        });







    }
}