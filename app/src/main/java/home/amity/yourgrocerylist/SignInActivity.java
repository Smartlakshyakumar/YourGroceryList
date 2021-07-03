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
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignInActivity extends AppCompatActivity {
    FirebaseDatabase rootNode;
    DatabaseReference reference;
    DatabaseReference reff;
    //lsowaodloewfrigherhgthrghtrr





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        GoogleSignInAccount signInAccount = GoogleSignIn.getLastSignedInAccount(this);


        String name = signInAccount.getDisplayName().toString();
        String email = signInAccount.getEmail().toString();
        String uid = signInAccount.getId();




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



            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


















    }










}

