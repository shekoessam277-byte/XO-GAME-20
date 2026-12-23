package com.example.xogame;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. المتغيرات الأساسية للعبة
    Button[] buttons = new Button[9]; // مصفوفة فيها الـ 9 أزرار
    TextView statusText;              // نص عرض الدور أو الفائز
    Button resetBtn;                  // زر إعادة اللعبة

    String currentPlayer = "X";       // اللاعب الحالي (يبدأ بـ X)
    int moves = 0;                    // عدد الحركات لمعرفة التعادل
    boolean gameActive = true;        // هل اللعبة شغالة ولا انتهت

    // كل احتمالات الفوز (3 صفوف، 3 أعمدة، 2 قطر)
    int[][] winPositions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. ربط عناصر الواجهة بالكود
        statusText = findViewById(R.id.statusText);
        resetBtn = findViewById(R.id.resetBtn);

        buttons[0] = findViewById(R.id.btn0);
        buttons[1] = findViewById(R.id.btn1);
        buttons[2] = findViewById(R.id.btn2);
        buttons[3] = findViewById(R.id.btn3);
        buttons[4] = findViewById(R.id.btn4);
        buttons[5] = findViewById(R.id.btn5);
        buttons[6] = findViewById(R.id.btn6);
        buttons[7] = findViewById(R.id.btn7);
        buttons[8] = findViewById(R.id.btn8);

        // 3. تشغيل نفس الحدث عند الضغط على أي زر في الشبكة
        for (int i = 0; i < 9; i++) {
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    handleMove((Button) v);
                }
            });
        }

        // 4. حدث زر إعادة اللعبة
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });
    }

    // 5. دالة تنفيذ الحركة عند الضغط على مربع
    void handleMove(Button clickedBtn) {
        // لو اللعبة خلصت أو المربع مش فاضي نوقف التنفيذ
        if (!gameActive || !clickedBtn.getText().toString().equals("")) {
            return;
        }

        // كتابة X أو O في الزر وزيادة عدّاد الحركات
        clickedBtn.setText(currentPlayer);
        moves++;

        // فحص هل في فائز بعد الحركة دي
        if (checkWinner()) {
            statusText.setText("Player " + currentPlayer + " Wins!");
            gameActive = false;
            return;
        }

        // فحص التعادل لو الـ 9 مربعات اتملوا ومفيش فائز
        if (moves == 9) {
            statusText.setText("It's a Draw!");
            gameActive = false;
            return;
        }

        // تبديل الدور بين X و O
        if (currentPlayer.equals("X")) {
            currentPlayer = "O";
        } else {
            currentPlayer = "X";
        }

        statusText.setText("Player " + currentPlayer + " Turn");
    }

    // 6. دالة فحص احتمالات الفوز
    boolean checkWinner() {
        for (int i = 0; i < winPositions.length; i++) {
            String a = buttons[winPositions[i][0]].getText().toString();
            String b = buttons[winPositions[i][1]].getText().toString();
            String c = buttons[winPositions[i][2]].getText().toString();

            // لو الـ 3 مربعات مش فاضيين ومتطابقين يبقى فيه فائز
            if (!a.equals("") && a.equals(b) && b.equals(c)) {
                return true;
            }
        }
        return false;
    }

    // 7. دالة إعادة اللعبة من البداية وتفريغ الأزرار
    void resetGame() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
        }
        currentPlayer = "X";
        moves = 0;
        gameActive = true;
        statusText.setText("Player X Turn");
    }
}