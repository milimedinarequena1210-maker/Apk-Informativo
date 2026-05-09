package com.example.accessvallejiano;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Perfil extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_perfil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        /// vincular componentes
        ImageView docente = findViewById(R.id.imagprofe);
        TextView informacion = findViewById(R.id.txtinfo);
        Button continuar = findViewById(R.id.btnconitnuar);
        /// Ingresamos la foto del profe
        docente.setImageResource(R.mipmap.profe);
        informacion.setText("luis Alberto Arroyo Abanto, Líder estratégico con amplia trayectoria en infraestructura crítica, seguridad industrial y transformación digital. Especialista en el desarrollo de negocios digitales y aplicaciones móviles, cuenta con una sólida experiencia formando talento en ISIL y universidades de prestigio");
        /// funciones del boton
        continuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent pantalla2 = new Intent(Perfil.this, AcitvidadesdelUser.class);
                startActivity(pantalla2);
            }
        });
    }
}