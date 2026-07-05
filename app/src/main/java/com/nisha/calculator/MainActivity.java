package com.nisha.calculator;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextView expressionView;
    private TextView resultView;
    private String expression = "";
    private boolean resultShown = false;
    private final DecimalFormat formatter = new DecimalFormat("0.##########", DecimalFormatSymbols.getInstance(Locale.US));

    private final int bgStart = Color.rgb(10, 12, 28);
    private final int bgEnd = Color.rgb(34, 18, 74);
    private final int card = Color.rgb(24, 28, 55);
    private final int numberButton = Color.rgb(39, 45, 81);
    private final int functionButton = Color.rgb(75, 83, 128);
    private final int operatorButton = Color.rgb(255, 183, 3);
    private final int equalButton = Color.rgb(108, 99, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(bgStart);
        window.setNavigationBarColor(Color.rgb(8, 10, 23));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(24), dp(18), dp(18));
        root.setBackground(makeGradient(bgStart, bgEnd));
        setContentView(root);

        TextView title = new TextView(this);
        title.setText("آلة حاسبة");
        title.setTextColor(Color.WHITE);
        title.setTextSize(24);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.END);
        root.addView(title, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(44)));

        LinearLayout displayCard = new LinearLayout(this);
        displayCard.setOrientation(LinearLayout.VERTICAL);
        displayCard.setGravity(Gravity.BOTTOM | Gravity.END);
        displayCard.setPadding(dp(20), dp(18), dp(20), dp(18));
        displayCard.setBackground(roundDrawable(card, dp(28), Color.argb(35, 255, 255, 255), dp(1)));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1.15f);
        cardParams.setMargins(0, dp(10), 0, dp(18));
        root.addView(displayCard, cardParams);

        expressionView = new TextView(this);
        expressionView.setText("0");
        expressionView.setTextColor(Color.rgb(175, 181, 220));
        expressionView.setTextSize(26);
        expressionView.setSingleLine(true);
        expressionView.setGravity(Gravity.END);
        displayCard.addView(expressionView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(44)));

        resultView = new TextView(this);
        resultView.setText("0");
        resultView.setTextColor(Color.WHITE);
        resultView.setTextSize(48);
        resultView.setTypeface(Typeface.DEFAULT_BOLD);
        resultView.setSingleLine(true);
        resultView.setGravity(Gravity.END);
        displayCard.addView(resultView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(70)));

        Space space = new Space(this);
        root.addView(space, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(4)));

        String[][] keys = {
                {"AC", "⌫", "%", "÷"},
                {"7", "8", "9", "×"},
                {"4", "5", "6", "−"},
                {"1", "2", "3", "+"},
                {"0", ".", "="}
        };

        for (String[] rowKeys : keys) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
            rowParams.setMargins(0, dp(5), 0, dp(5));
            root.addView(row, rowParams);

            for (String key : rowKeys) {
                Button btn = makeButton(key);
                LinearLayout.LayoutParams bp;
                if (key.equals("0")) {
                    bp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 2f);
                } else {
                    bp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);
                }
                bp.setMargins(dp(5), 0, dp(5), 0);
                row.addView(btn, bp);
            }
        }
        updateDisplay();
    }

    private Button makeButton(final String key) {
        Button b = new Button(this);
        b.setText(key);
        b.setAllCaps(false);
        b.setTextSize(24);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setGravity(Gravity.CENTER);
        b.setPadding(0, 0, 0, 0);
        int baseColor;
        int textColor = Color.WHITE;
        if (key.equals("AC") || key.equals("⌫") || key.equals("%")) {
            baseColor = functionButton;
        } else if (isOperator(key)) {
            baseColor = operatorButton;
            textColor = Color.rgb(35, 25, 0);
        } else if (key.equals("=")) {
            baseColor = equalButton;
        } else {
            baseColor = numberButton;
        }
        b.setTextColor(textColor);
        b.setBackground(ripple(roundDrawable(baseColor, dp(22), Color.argb(18, 255, 255, 255), dp(1))));
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleKey(key);
            }
        });
        return b;
    }

    private void handleKey(String key) {
        if (key.equals("AC")) {
            expression = "";
            resultShown = false;
        } else if (key.equals("⌫")) {
            if (resultShown) {
                expression = "";
                resultShown = false;
            } else if (expression.length() > 0) {
                expression = expression.substring(0, expression.length() - 1);
            }
        } else if (key.equals("=")) {
            calculateNow();
            return;
        } else if (isOperator(key)) {
            addOperator(key);
        } else if (key.equals("%")) {
            addPercent();
        } else if (key.equals(".")) {
            addDecimal();
        } else {
            addDigit(key);
        }
        updateDisplay();
    }

    private void addDigit(String digit) {
        if (resultShown) {
            expression = "";
            resultShown = false;
        }
        if (currentNumberIsZero() && !digit.equals("0")) {
            expression = expression.substring(0, expression.length() - 1) + digit;
        } else {
            expression += digit;
        }
    }

    private boolean currentNumberIsZero() {
        if (expression.length() == 0) return false;
        int i = expression.length() - 1;
        while (i >= 0 && !isOperator(String.valueOf(expression.charAt(i)))) i--;
        String number = expression.substring(i + 1);
        return number.equals("0");
    }

    private void addOperator(String op) {
        if (expression.length() == 0) {
            if (op.equals("−")) expression = "−";
            resultShown = false;
            return;
        }
        if (resultShown) resultShown = false;
        String last = expression.substring(expression.length() - 1);
        if (isOperator(last)) {
            expression = expression.substring(0, expression.length() - 1) + op;
        } else if (last.equals(".")) {
            expression = expression.substring(0, expression.length() - 1) + op;
        } else {
            expression += op;
        }
    }

    private void addPercent() {
        if (expression.length() == 0 || resultShown) return;
        String last = expression.substring(expression.length() - 1);
        if (!isOperator(last) && !last.equals(".") && !last.equals("%")) expression += "%";
    }

    private void addDecimal() {
        if (resultShown) {
            expression = "0";
            resultShown = false;
        }
        if (expression.length() == 0 || isOperator(expression.substring(expression.length() - 1))) {
            expression += "0.";
            return;
        }
        int i = expression.length() - 1;
        while (i >= 0 && !isOperator(String.valueOf(expression.charAt(i)))) {
            if (expression.charAt(i) == '.') return;
            i--;
        }
        expression += ".";
    }

    private void calculateNow() {
        try {
            if (expression.length() == 0) return;
            double value = evaluate(expression);
            if (Double.isInfinite(value) || Double.isNaN(value)) throw new ArithmeticException();
            expression = format(value);
            resultShown = true;
            updateDisplay();
        } catch (Exception e) {
            Toast.makeText(this, "تأكد من العملية الحسابية", Toast.LENGTH_SHORT).show();
            resultView.setText("خطأ");
        }
    }

    private void updateDisplay() {
        expressionView.setText(expression.length() == 0 ? "0" : expression);
        if (expression.length() == 0 || isOperator(expression.substring(expression.length() - 1)) || expression.endsWith(".")) {
            resultView.setText(expression.length() == 0 ? "0" : "—");
            return;
        }
        try {
            double value = evaluate(expression);
            if (Double.isInfinite(value) || Double.isNaN(value)) throw new ArithmeticException();
            resultView.setText(format(value));
        } catch (Exception e) {
            resultView.setText("—");
        }
    }

    private String format(double value) {
        if (Math.abs(value) < 0.0000000001) value = 0;
        return formatter.format(value);
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("−") || s.equals("×") || s.equals("÷");
    }

    private double evaluate(String raw) {
        String s = raw.replace('×', '*').replace('÷', '/').replace('−', '-');
        return new Parser(s).parse();
    }

    private static class Parser {
        private final String s;
        private int pos = -1;
        private int ch;

        Parser(String s) {
            this.s = s;
            nextChar();
        }

        private void nextChar() {
            ch = (++pos < s.length()) ? s.charAt(pos) : -1;
        }

        private boolean eat(int charToEat) {
            while (ch == ' ') nextChar();
            if (ch == charToEat) {
                nextChar();
                return true;
            }
            return false;
        }

        double parse() {
            double x = parseExpression();
            if (pos < s.length()) throw new RuntimeException("Unexpected: " + (char) ch);
            return x;
        }

        private double parseExpression() {
            double x = parseTerm();
            while (true) {
                if (eat('+')) x += parseTerm();
                else if (eat('-')) x -= parseTerm();
                else return x;
            }
        }

        private double parseTerm() {
            double x = parseFactor();
            while (true) {
                if (eat('*')) x *= parseFactor();
                else if (eat('/')) x /= parseFactor();
                else return x;
            }
        }

        private double parseFactor() {
            if (eat('+')) return parseFactor();
            if (eat('-')) return -parseFactor();
            double x;
            int startPos = this.pos;
            if (eat('(')) {
                x = parseExpression();
                if (!eat(')')) throw new RuntimeException("Missing )");
            } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                x = Double.parseDouble(s.substring(startPos, this.pos));
            } else {
                throw new RuntimeException("Unexpected: " + (char) ch);
            }
            while (eat('%')) x = x / 100.0;
            return x;
        }
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable makeGradient(int start, int end) {
        return new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{start, end});
    }

    private GradientDrawable roundDrawable(int color, int radius, int strokeColor, int strokeWidth) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        if (strokeWidth > 0) drawable.setStroke(strokeWidth, strokeColor);
        return drawable;
    }

    private RippleDrawable ripple(GradientDrawable content) {
        return new RippleDrawable(ColorStateList.valueOf(Color.argb(55, 255, 255, 255)), content, null);
    }
}
