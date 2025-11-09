package ma.ensaf.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MaCalculatrice extends AppCompatActivity  {

    EditText eT;
    TextView tV;


    Button zeroBTN, oneBTN, twoBTN, threeBTN, fourBTN, fiveBTN, sixBTN, sevenBTN, eightBTN, nineBTN;
    Button multiplyBTN, addBTN, substructBTN, diviseBTN, modBTN, equalBTN;
    Button clearBTN, openParen, closeParen, camaBTN;
    ImageButton deleteBTN;
    LinearLayout linearLayout;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ma_calculatrice);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        zeroBTN = findViewById(R.id.zeroBTN);
        oneBTN = findViewById(R.id.oneBTN);
        twoBTN = findViewById(R.id.twoBTN);
        threeBTN = findViewById(R.id.threeBTN);
        fourBTN = findViewById(R.id.fourBTN);
        fiveBTN = findViewById(R.id.fiveBTN);
        sixBTN = findViewById(R.id.sixBTN);
        sevenBTN = findViewById(R.id.sevenBTN);
        eightBTN = findViewById(R.id.eightBTN);
        nineBTN = findViewById(R.id.nineBTN);

        addBTN = findViewById(R.id.addBTN);
        equalBTN = findViewById(R.id.equalBTN);
        multiplyBTN = findViewById(R.id.multiplyBTN);
        substructBTN = findViewById(R.id.substructBTN);
        diviseBTN = findViewById(R.id.diviseBTN);
        modBTN = findViewById(R.id.modBTN);

        clearBTN = findViewById(R.id.clearBTN);
        closeParen = findViewById(R.id.closeParen);
        openParen = findViewById(R.id.openParen);
        camaBTN = findViewById(R.id.camaBTN);
        deleteBTN = findViewById(R.id.deleteBTN);

        eT = findViewById(R.id.eT);
        tV = findViewById(R.id.tV);

        linearLayout = findViewById(R.id.main);



        // ===== Chiffres =====
        ajouterChiffre(zeroBTN, "0");
        ajouterChiffre(oneBTN, "1");
        ajouterChiffre(twoBTN, "2");
        ajouterChiffre(threeBTN, "3");
        ajouterChiffre(fourBTN, "4");
        ajouterChiffre(fiveBTN, "5");
        ajouterChiffre(sixBTN, "6");
        ajouterChiffre(sevenBTN, "7");
        ajouterChiffre(eightBTN, "8");
        ajouterChiffre(nineBTN, "9");

        // ===== Opérations =====
        ajouterOperation(addBTN, "+");
        ajouterOperation(substructBTN, "-");
        ajouterOperation(multiplyBTN, "*");
        ajouterOperation(diviseBTN, "/");
        ajouterOperation(modBTN, "%");

        // ===== Parenthèses =====
        openParen.setOnClickListener(v -> eT.append("("));
        closeParen.setOnClickListener(v -> eT.append(")"));

        // ===== Virgule =====
        camaBTN.setOnClickListener(v -> {
            String tmp = eT.getText().toString();
            if (!tmp.contains(".")) eT.append(".");
        });

        // ===== Delete =====
        deleteBTN.setOnClickListener(v -> {
            String text = eT.getText().toString();
            if (!text.isEmpty()) eT.setText(text.substring(0, text.length() - 1));
        });

        // ===== Clear =====
        clearBTN.setOnClickListener(v -> {
            eT.setText("");
            tV.setText("");
        });

        // ===== Égal =====
        equalBTN.setOnClickListener(v -> {
            String expr = tV.getText().toString() + eT.getText().toString();
            try {
                Expression expression = new ExpressionBuilder(expr).build();
                double result = expression.evaluate();
                tV.setText(expr + " = " + result);
                eT.setText(String.valueOf(result));
            } catch (Exception e) {
                eT.setText("Erreur");
            }
        });
    }

    // ===== Méthode pour ajouter les chiffres =====
    private void ajouterChiffre(Button bouton, String chiffre) {
        bouton.setOnClickListener(v -> {
            String texte = eT.getText().toString();
            if (texte.equals("0")) {
                eT.setText(chiffre);
            } else {
                eT.append(chiffre);
            }
        });
    }

    // ===== Méthode pour ajouter les opérations =====
    private void ajouterOperation(Button bouton, String op) {
        bouton.setOnClickListener(v -> {
            String nombreActuel = eT.getText().toString();
            if (!nombreActuel.isEmpty()) {
                tV.setText(tV.getText().toString() + nombreActuel + " " + op + " ");
                eT.setText("");
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.calc_standard) {
            Snackbar snackbar = Snackbar.make(linearLayout, "standard", Snackbar.LENGTH_LONG)
                    .setBackgroundTint(Color.BLACK)
                    .setTextColor(Color.WHITE)
                    .setAction("ANNULER", new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Snackbar.make(linearLayout, "Operation annulee", Snackbar.LENGTH_LONG).show();
                                }
                            }
                    );

            snackbar.show();
        }
        return true;
    }
}

