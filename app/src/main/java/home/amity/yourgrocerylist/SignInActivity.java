package home.amity.yourgrocerylist;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SignInActivity extends AppCompatActivity {
    Button button;
    FirebaseDatabase rootNode;
    DatabaseReference reference;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        button = findViewById(R.id.btn_submit);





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

            }
        });







    }
}