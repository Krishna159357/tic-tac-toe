package com.example.skillscraft_tic_tac_toe;

import android.os.Bundle;

import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


import com.google.android.material.textfield.TextInputEditText;

public class first extends AppCompatActivity {

    Button[] buttons = new Button[9];
    Button reset;
    TextInputEditText txtStatus;
    Boolean playerX = true;
    int moveCount = 0;
    TextView txtX, txt0, txtDraw;
    int xscore = 0;
    int oscore = 0;
    int drawscore = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_first);
        reset = findViewById(R.id.reset);
        txtStatus = findViewById(R.id.status);



        int[] ids = {
                R.id.button2, R.id.button3, R.id.button4, R.id.button5,
                R.id.button6, R.id.button7, R.id.button8, R.id.button9, R.id.button10
        };
        for (int i = 0; i < 9; i++) {
            buttons[i] = findViewById(ids[i]);

            buttons[i].setOnClickListener(v -> {
                Button b = (Button) v;

                if(!b.getText().toString().equals(""))
                    return;

                if(playerX) {
                    b.setText("X");
                    txtStatus.setText("Player O Turn");
                } else {
                    b.setText("O");
                    txtStatus.setText("Player X Turn");
                }

                moveCount++;

                if (checkWinner()) {
                    return;
                }

                if (moveCount == 9) {
                    drawscore++;
                    txtStatus.setText("Match Draw!");
                    disableBoard();

                }

                playerX = !playerX;
            });
        }

        reset.setOnClickListener(v -> resetBoard());
    }

    private boolean checkWinner() {

        int[][] winPos = {
                {0,1,2},
                {3,4,5},
                {6,7,8},
                {0,3,6},
                {1,4,7},
                {2,5,8},
                {0,4,8},
                {2,4,6}
        };

        for (int[] pos : winPos) {

            String a = buttons[pos[0]].getText().toString();
            String b = buttons[pos[1]].getText().toString();
            String c = buttons[pos[2]].getText().toString();

            if (!a.equals("") && a.equals(b) && b.equals(c)) {

                if (a.equals("X")) {
                    xscore++;
                } else {
                    oscore++;

                }

                txtStatus.setText(a + " Wins!");
                disableBoard();
                return true;
            }
        }

        return false;
    }

    private void disableBoard() {
        for (Button button : buttons) {
            button.setEnabled(false);
        }
    }

    private void resetBoard() {

        for (Button button : buttons) {
            button.setText("");
            button.setEnabled(true);
        }

        moveCount = 0;
        playerX = true;
        txtStatus.setText("Player X Turn");
    }
}