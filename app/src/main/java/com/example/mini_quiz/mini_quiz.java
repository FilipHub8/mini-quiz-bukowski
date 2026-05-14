package com.example.mini_quiz;



import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class mini_quiz extends AppCompatActivity {

    private TextView tvQuestion, tvScore;
    private Button btnStart, btnReset, btnAnswerA, btnAnswerB, btnAnswerC;

    private List<QuestionModel> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        btnStart = findViewById(R.id.btnStart);
        btnReset = findViewById(R.id.btnReset);
        btnAnswerA = findViewById(R.id.btnAnsA);
        btnAnswerB = findViewById(R.id.btnAnsB);
        btnAnswerC = findViewById(R.id.btnAnsC);

        setupQuestions();


        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz();
            }
        });


        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetQuiz();
            }
        });


        View.OnClickListener answerClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button clickedButton = (Button) v;
                checkAnswer(clickedButton.getText().toString());
            }
        };

        btnAnswerA.setOnClickListener(answerClickListener);
        btnAnswerB.setOnClickListener(answerClickListener);
        btnAnswerC.setOnClickListener(answerClickListener);
    }

    private void setupQuestions() {
        questionList = new ArrayList<>();
        questionList.add(new QuestionModel("Stolica Włoch to:", "Rzym", "Paryż", "Madryt", "Rzym"));
        questionList.add(new QuestionModel("Największy ocean to:", "Indyjski", "Atlantycki", "Spokojny", "Spokojny"));
        questionList.add(new QuestionModel("Który kraj ma kształt buta?", "Grecja", "Włochy", "Polska", "Włochy"));
        questionList.add(new QuestionModel("Najwyższa góra świata to:", "K2", "Rysy", "Mount Everest", "Mount Everest"));
        questionList.add(new QuestionModel("Przez jakie miasto płynie Wisła?", "Warszawa", "Londyn", "Berlin", "Warszawa"));

        questionList.add(new QuestionModel("Która planeta jest czerwona?", "Ziemia", "Mars", "Jowisz", "Mars"));
        questionList.add(new QuestionModel("Symbol chemiczny wody to:", "H2O", "CO2", "O2", "H2O"));
        questionList.add(new QuestionModel("Ile nóg ma pająk?", "6", "8", "10", "8"));
        questionList.add(new QuestionModel("Słońce to:", "Planeta", "Gwiazda", "Księżyc", "Gwiazda"));
        questionList.add(new QuestionModel("Gaz niezbędny do oddychania to:", "Azot", "Tlen", "Wodór", "Tlen"));

        questionList.add(new QuestionModel("Ile to 2 + 2 * 2?", "6", "8", "4", "6"));
        questionList.add(new QuestionModel("Który rok ma 366 dni?", "Zwykły", "Przestępny", "Księżycowy", "Przestępny"));
        questionList.add(new QuestionModel("Pierwiastek z 16 to:", "2", "4", "8", "4"));
        questionList.add(new QuestionModel("Ile to 100 / 4?", "20", "25", "50", "25"));
        questionList.add(new QuestionModel("Największy ssak na świecie to:", "Słońce", "Płetwal błękitny", "Żyrafa", "Płetwal błękitny"));
    }

    private void startQuiz() {
        score = 0;
        currentQuestionIndex = 0;
        updateScoreText();
        Collections.shuffle(questionList);

        btnStart.setVisibility(View.GONE);
        setAnswersVisibility(View.VISIBLE);
        showNextQuestion();
    }

    private void showNextQuestion() {
        if (currentQuestionIndex < 5) {
            QuestionModel q = questionList.get(currentQuestionIndex);
            tvQuestion.setText(q.questionText);
            btnAnswerA.setText(q.optionA);
            btnAnswerB.setText(q.optionB);
            btnAnswerC.setText(q.optionC);
            tvQuestion.setVisibility(View.VISIBLE);
        } else {
            finishQuiz();
        }
    }

    private void checkAnswer(String selectedAnswer) {
        if (selectedAnswer.equals(questionList.get(currentQuestionIndex).correctAnswer)) {
            score++;
        }
        currentQuestionIndex++;
        updateScoreText();
        showNextQuestion();
    }

    private void finishQuiz() {
        Toast.makeText(this, "Koniec quizu! Twój wynik: " + score + " / 5", Toast.LENGTH_LONG).show();
        setAnswersVisibility(View.GONE);
        tvQuestion.setText("Quiz zakończony!");
        btnStart.setVisibility(View.VISIBLE);
    }

    private void resetQuiz() {
        score = 0;
        currentQuestionIndex = 0;
        updateScoreText();
        setAnswersVisibility(View.GONE);
        tvQuestion.setVisibility(View.GONE);
        btnStart.setVisibility(View.VISIBLE);
    }

    private void updateScoreText() {
        tvScore.setText("Wynik: " + score);
    }

    private void setAnswersVisibility(int visibility) {
        btnAnswerA.setVisibility(visibility);
        btnAnswerB.setVisibility(visibility);
        btnAnswerC.setVisibility(visibility);
    }

    public static class QuestionModel {
        public String questionText;
        public String optionA;
        public String optionB;
        public String optionC;
        public String correctAnswer;

        public QuestionModel(String q, String a, String b, String c, String correct) {
            this.questionText = q;
            this.optionA = a;
            this.optionB = b;
            this.optionC = c;
            this.correctAnswer = correct;
        }
    }
}