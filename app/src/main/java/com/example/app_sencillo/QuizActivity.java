package com.example.app_sencillo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion;
    private RadioGroup rgOptions;
    private RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    private Button btnNext;
    private TextView tvScore;

    private List<Question> questionList;
    private int currentQuestion = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Enlazar vistas
        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        rgOptions = findViewById(R.id.rgOptions);
        rbOption1 = findViewById(R.id.rbOption1);
        rbOption2 = findViewById(R.id.rbOption2);
        rbOption3 = findViewById(R.id.rbOption3);
        rbOption4 = findViewById(R.id.rbOption4);
        btnNext = findViewById(R.id.btnNext);

        // Crear las 5 preguntas basadas en tu texto
        questionList = new ArrayList<>();

        // Pregunta 1 - Generaciones móviles
        questionList.add(new Question(
                "¿Qué característica principal introdujo la tecnología 2G?",
                new String[]{
                        "Internet de alta velocidad",
                        "Voz digital y SMS",
                        "Videollamadas HD",
                        "Realidad aumentada"
                },
                1  // Correcta: Voz digital y SMS
        ));

        // Pregunta 2 - Sistemas operativos
        questionList.add(new Question(
                "¿Qué sistema operativo móvil es de código abierto?",
                new String[]{
                        "iOS",
                        "Windows Phone",
                        "Android",
                        "HarmonyOS"
                },
                2  // Correcta: Android
        ));

        // Pregunta 3 - Historia del smartphone
        questionList.add(new Question(
                "¿Qué dispositivo marcó el inicio del smartphone moderno en 2007?",
                new String[]{
                        "Nokia 3310",
                        "iPhone",
                        "BlackBerry",
                        "Samsung Galaxy S"
                },
                1  // Correcta: iPhone
        ));

        // Pregunta 4 - Tecnologías innovadoras
        questionList.add(new Question(
                "¿Qué función utiliza algoritmos de IA para mejorar fotos en condiciones de poca luz?",
                new String[]{
                        "Modo Retrato",
                        "Night Mode",
                        "Filtros AR",
                        "GPS"
                },
                1  // Correcta: Night Mode
        ));

        // Pregunta 5 - Impacto social
        questionList.add(new Question(
                "¿Qué problema social ha generado la mensajería instantánea 24/7?",
                new String[]{
                        "Mayor privacidad",
                        "Presión por disponibilidad inmediata",
                        "Menos comunicación",
                        "Internet más lento"
                },
                1  // Correcta: Presión por disponibilidad inmediata
        ));

        // Mostrar primera pregunta
        mostrarPregunta();

        btnNext.setOnClickListener(v -> {
            int selectedId = rgOptions.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "¡Selecciona una respuesta!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Verificar respuesta
            int selectedIndex = 0;
            if (selectedId == R.id.rbOption1) selectedIndex = 0;
            else if (selectedId == R.id.rbOption2) selectedIndex = 1;
            else if (selectedId == R.id.rbOption3) selectedIndex = 2;
            else if (selectedId == R.id.rbOption4) selectedIndex = 3;

            if (selectedIndex == questionList.get(currentQuestion).getCorrectAnswer()) {
                score++;
                tvScore.setText("Puntuación: " + score + "/5");
                Toast.makeText(this, "✅ ¡Correcto!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "❌ Incorrecto", Toast.LENGTH_SHORT).show();
            }

            currentQuestion++;

            if (currentQuestion < questionList.size()) {
                // Siguiente pregunta
                mostrarPregunta();
            } else {
                // Fin del quiz
                String resultado = "🎉 ¡Quiz completado!\nPuntuación final: " + score + "/5";
                Toast.makeText(this, resultado, Toast.LENGTH_LONG).show();

                // Esperar 2 segundos y volver al inicio
                btnNext.setEnabled(false);
                btnNext.setText("COMPLETADO");

                new android.os.Handler().postDelayed(() -> finish(), 2000);
            }
        });
    }

    private void mostrarPregunta() {
        Question q = questionList.get(currentQuestion);
        tvQuestion.setText("Pregunta " + (currentQuestion + 1) + ": " + q.getQuestion());
        rbOption1.setText("A) " + q.getOptions()[0]);
        rbOption2.setText("B) " + q.getOptions()[1]);
        rbOption3.setText("C) " + q.getOptions()[2]);
        rbOption4.setText("D) " + q.getOptions()[3]);
        rgOptions.clearCheck();
    }
}