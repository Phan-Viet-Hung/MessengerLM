package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class NewRowDots {
    static final String FILE = "hushmessenger_new_dots";
    static final String SEEN = "seen";
    private boolean dirty;
    private final boolean first;
    private final SharedPreferences store;
    private final Set<String> seen = new HashSet();
    private final Map<TextView, String> titles = new WeakHashMap();

    NewRowDots(Context context) {
        this.store = context.getApplicationContext().getSharedPreferences(FILE, 0);
        Set<String> stringSet = null;
        try {
            stringSet = this.store.getStringSet(SEEN, null);
        } catch (RuntimeException e) {
        }
        this.first = stringSet == null;
        if (stringSet != null) {
            this.seen.addAll(stringSet);
        }
        this.dirty = this.first;
    }

    static boolean counts(String str) {
        return (str == null || str.startsWith("quiet_call_chat_")) ? false : true;
    }

    boolean fresh(String str) {
        if (!counts(str)) {
            return false;
        }
        if (this.first) {
            if (this.seen.add(str)) {
                this.dirty = true;
            }
            return false;
        }
        return !this.seen.contains(str);
    }

    void mark(TextView textView, String str, int i) {
        paint(textView, ColorStateList.valueOf(i));
        this.titles.put(textView, str);
    }

    void markShown() {
        for (Map.Entry<TextView, String> entry : this.titles.entrySet()) {
            if (entry.getKey().isShown() && this.seen.add(entry.getValue())) {
                this.dirty = true;
            }
        }
    }

    void save() {
        if (this.dirty) {
            try {
                this.store.edit().putStringSet(SEEN, new HashSet(this.seen)).apply();
                this.dirty = false;
            } catch (RuntimeException e) {
            }
        }
    }

    static void paint(TextView textView, ColorStateList colorStateList) {
        try {
            float f = textView.getResources().getDisplayMetrics().density * 8.0f;
            int iRound = Math.round(f);
            Dot dot = new Dot();
            dot.setShape(1);
            dot.setColor(colorStateList);
            dot.setBounds(0, 0, iRound, iRound);
            textView.setCompoundDrawablesRelative(null, null, dot, null);
            textView.setCompoundDrawablePadding(Math.round(f));
        } catch (RuntimeException e) {
        }
    }

    static final class Dot extends GradientDrawable {
        Dot() {
        }
    }

    static boolean dotted(View view) {
        return (view instanceof TextView) && (((TextView) view).getCompoundDrawablesRelative()[2] instanceof Dot);
    }

    static boolean anyDot(View view) {
        if (dotted(view)) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (anyDot(viewGroup.getChildAt(i))) {
                return true;
            }
        }
        return false;
    }

    static NewRowDots create(Context context) {
        try {
            return new NewRowDots(context);
        } catch (RuntimeException e) {
            return null;
        }
    }
}
