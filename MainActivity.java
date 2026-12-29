package com.example.weplaytestpro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {
    LinearLayout root, checks; EditText notes; TextView status;
    String[] items = {
        "Permission / scope confirmed with WePlay",
        "Coins balance checked only through official UI",
        "VIP status checked only through official UI",
        "No payment or purchase bypass attempted",
        "Unexpected balance/status changes documented",
        "Screenshots and timestamps saved for report"
    };
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        root = new LinearLayout(this); root.setOrientation(1); root.setPadding(28,28,28,28); root.setBackgroundColor(Color.rgb(14,18,32));
        ScrollView sc = new ScrollView(this); sc.addView(root); setContentView(sc);
        TextView title = new TextView(this); title.setText("WEPLAY TEST PRO"); title.setTextSize(25); title.setTextColor(Color.WHITE); title.setGravity(Gravity.CENTER); title.setPadding(0,10,0,8); root.addView(title);
        TextView sub = new TextView(this); sub.setText("Authorized security-test checklist • Offline companion tool"); sub.setTextColor(Color.rgb(170,190,220)); sub.setGravity(Gravity.CENTER); sub.setPadding(0,0,0,22); root.addView(sub);
        status = new TextView(this); status.setText("Tick checks as you complete them. This app does not connect to or modify WePlay."); status.setTextColor(Color.WHITE); status.setPadding(0,0,0,14); root.addView(status);
        checks = new LinearLayout(this); checks.setOrientation(1); root.addView(checks);
        for (String item : items) { CheckBox cb = new CheckBox(this); cb.setText(item); cb.setTextColor(Color.WHITE); cb.setButtonTintList(android.content.res.ColorStateList.valueOf(Color.rgb(90,180,255))); checks.addView(cb); }
        TextView label = new TextView(this); label.setText("Test notes / finding details"); label.setTextColor(Color.WHITE); label.setPadding(0,20,0,8); root.addView(label);
        notes = new EditText(this); notes.setHint("Date, app version, expected vs observed result…"); notes.setHintTextColor(Color.GRAY); notes.setTextColor(Color.BLACK); notes.setBackgroundColor(Color.WHITE); notes.setMinLines(4); notes.setGravity(Gravity.TOP); root.addView(notes);
        Button report = new Button(this); report.setText("Create report text"); root.addView(report);
        report.setOnClickListener(v -> { StringBuilder s = new StringBuilder("WePlay Test Pro - Manual Test Report\\n\\n"); for(int i=0;i<checks.getChildCount();i++){ CheckBox c=(CheckBox)checks.getChildAt(i); s.append(c.isChecked()?"[DONE] ":"[TODO] ").append(c.getText()).append("\\n"); } s.append("\\nNotes: ").append(notes.getText()); status.setText(s.toString()); });
        TextView foot = new TextView(this); foot.setText("Use only within written authorization and agreed test scope. No hacking, account access, balance edits, or network interception is performed by this app."); foot.setTextColor(Color.rgb(255,205,120)); foot.setPadding(0,20,0,20); root.addView(foot);
    }
}
