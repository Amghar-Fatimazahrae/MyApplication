package ma.ensaf.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button login;
    EditText editName , editPassword ;
    Intent intent;

    Toast toast;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editName = findViewById(R.id.editName);
        editPassword = findViewById(R.id.editPassword);
        login = findViewById(R.id.nav_login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // ✅ On récupère le texte entré par l'utilisateur
                String name = editName.getText().toString().trim();
                String password = editPassword.getText().toString().trim();

                // ✅ Comparaison correcte avec equals()
                if(name.equals("Fatimazahrae") && password.equals("123")){

                    // ✅ Redirection vers une autre activity si tu veux (pas la même)
                    intent = new Intent(MainActivity.this, MaCalculatrice.class);
                    startActivity(intent);

                } else {
                    Toast.makeText(MainActivity.this, "LOGIN OU PASSWORD ERRONÉ", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}