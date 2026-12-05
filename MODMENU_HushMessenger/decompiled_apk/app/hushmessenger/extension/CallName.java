package app.hushmessenger.extension;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CallName {
    static final int LONGEST = 60;

    private CallName() {
    }

    static String of(View view) {
        String strOnScreen = onScreen(view);
        return strOnScreen != null ? strOnScreen : QuietCalls.lastCallerName();
    }

    static String onScreen(View view) {
        if (view == null) {
            return null;
        }
        ArrayList<TextView> arrayList = new ArrayList();
        collect(view, arrayList);
        TextView textView = null;
        for (TextView textView2 : arrayList) {
            if (nameIn(textView2.getText()) != null && (textView == null || textView2.getTextSize() > textView.getTextSize())) {
                textView = textView2;
            }
        }
        if (textView == null) {
            return null;
        }
        return nameIn(textView.getText());
    }

    private static void collect(View view, List<TextView> list) {
        if (view.getVisibility() != 0) {
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            String str = (String) tag;
            if (str.startsWith("call_recording") || str.startsWith("call_captions")) {
                return;
            }
        }
        if (view instanceof TextView) {
            list.add((TextView) view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                collect(viewGroup.getChildAt(i), list);
            }
        }
    }

    static String nameIn(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        String strTrim = charSequence.toString().replace('\n', ' ').replace('\r', ' ').trim();
        while (strTrim.contains("  ")) {
            strTrim = strTrim.replace("  ", " ");
        }
        if (!strTrim.isEmpty()) {
            int iCharCount = 0;
            if (strTrim.codePointCount(0, strTrim.length()) <= LONGEST) {
                boolean z = false;
                while (iCharCount < strTrim.length()) {
                    int iCodePointAt = strTrim.codePointAt(iCharCount);
                    iCharCount += Character.charCount(iCodePointAt);
                    if (Character.isLetter(iCodePointAt)) {
                        z = true;
                    }
                }
                if (z) {
                    return strTrim;
                }
                return null;
            }
        }
        return null;
    }
}
