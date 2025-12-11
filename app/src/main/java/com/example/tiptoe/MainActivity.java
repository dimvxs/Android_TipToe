package com.example.tiptoe;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageButton[][] cells = new ImageButton[3][3];
    private int[][] state = new int[3][3]; // 0 = empty, 1 = X, 2 = O
    private boolean nextIsX = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        cells[0][0] = findViewById(R.id.btn00);
        cells[0][1] = findViewById(R.id.btn01);
        cells[0][2] = findViewById(R.id.btn02);
        cells[1][0] = findViewById(R.id.btn10);
        cells[1][1] = findViewById(R.id.btn11);
        cells[1][2] = findViewById(R.id.btn12);
        cells[2][0] = findViewById(R.id.btn20);
        cells[2][1] = findViewById(R.id.btn21);
        cells[2][2] = findViewById(R.id.btn22);

        // инициализируем listener для каждой кнопки
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                final int fr = r;
                final int fc = c;
                cells[r][c].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        onCellClicked(fr, fc);
                    }
                });
            }
        }

        Button newGame = findViewById(R.id.btnNewGame);
        newGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });

        resetGame();
    }

    private void onCellClicked(int r, int c) {
        if (state[r][c] != 0) {
            // уже занята
            return;
        }

        if (nextIsX) {
            // ставим X
            cells[r][c].setImageResource(R.drawable.ic_x);
            state[r][c] = 1;
        } else {
            // ставим O
            cells[r][c].setImageResource(R.drawable.ic_o);
            state[r][c] = 2;
        }

        // меняем очередь
        nextIsX = !nextIsX;
    }

    private void resetGame() {
        nextIsX = true;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                state[r][c] = 0;
                cells[r][c].setImageDrawable(null); // очизаем картинку
            }
        }
    }
}
