package com.example.accessvallejiano;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AcitvidadesdelUser extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_acitvidadesdel_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        /// VINCULAMOS
        Button mostraractividades=findViewById(R.id.btnactividades);
        Button salir=findViewById(R.id.btnsalir);
        mostraractividades.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /// para ka URL del black
                String url="https://ucv.blackboard.com/";
                Intent abrirpagina=new Intent(Intent.ACTION_VIEW, android.net.Uri.parse(url));
            startActivity(abrirpagina);
            }
        });
        /// boton funcones
        salir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });

    }
}