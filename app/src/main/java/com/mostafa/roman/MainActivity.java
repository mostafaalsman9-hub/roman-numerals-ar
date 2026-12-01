package com.mostafa.roman;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    final boolean ar = Locale.getDefault().getLanguage().equals("ar");
    static final int[] V = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    static final String[] S = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    EditText num, rom;
    TextView out;

    String t(String en, String a) { return ar ? a : en; }
    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle(t("Roman Numerals", "الأرقام الرومانية"));
        ScrollView sv = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        sv.addView(root);
        num = new EditText(this);
        num.setHint(t("Number (1 - 3999)", "رقم (من 1 لـ 3999)"));
        num.setInputType(InputType.TYPE_CLASS_NUMBER);
        root.addView(num, new LinearLayout.LayoutParams(-1, -2));
        Button b1 = new Button(this);
        b1.setText(t("To Roman", "حوّل لروماني"));
        b1.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { toRoman(); } });
        root.addView(b1, new LinearLayout.LayoutParams(-1, -2));
        rom = new EditText(this);
        rom.setHint(t("Roman numeral, e.g. MCMXCIV", "رقم روماني، مثلا MCMXCIV"));
        rom.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        root.addView(rom, new LinearLayout.LayoutParams(-1, -2));
        Button b2 = new Button(this);
        b2.setText(t("To number", "حوّل لرقم"));
        b2.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { toNumber(); } });
        root.addView(b2, new LinearLayout.LayoutParams(-1, -2));
        out = new TextView(this);
        out.setTextSize(24);
        out.setTextIsSelectable(true);
        out.setPadding(0, dp(16), 0, 0);
        root.addView(out, new LinearLayout.LayoutParams(-1, -2));
        setContentView(sv);
    }

    static String roman(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < V.length; i++) {
            while (n >= V[i]) { sb.append(S[i]); n -= V[i]; }
        }
        return sb.toString();
    }

    static int parse(String s) {
        int i = 0, total = 0;
        for (int k = 0; k < V.length; k++) {
            while (s.startsWith(S[k], i)) { total += V[k]; i += S[k].length(); }
        }
        if (i != s.length() || total < 1) return -1;
        return roman(total).equals(s) ? total : -1;
    }

    void toRoman() {
        int n;
        try {
            n = Integer.parseInt(num.getText().toString().trim());
        } catch (Exception e) {
            out.setText(t("Enter a whole number.", "اكتب رقم صحيح."));
            return;
        }
        if (n < 1 || n > 3999) {
            out.setText(t("The number must be between 1 and 3999.", "الرقم لازم يكون بين 1 و3999."));
            return;
        }
        out.setText(n + " = " + roman(n));
    }

    void toNumber() {
        String s = rom.getText().toString().trim().toUpperCase(Locale.ENGLISH);
        if (s.length() == 0) {
            out.setText(t("Enter a Roman numeral.", "اكتب رقم روماني."));
            return;
        }
        int n = parse(s);
        if (n < 0) out.setText(t("Not a valid Roman numeral.", "رقم روماني غير صحيح."));
        else out.setText(s + " = " + n);
    }
}
