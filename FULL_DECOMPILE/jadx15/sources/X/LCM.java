package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCM extends TextView {
    public boolean A00;
    public final LinkedList A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCM(Context context) {
        super(context, null);
        csz.A0q(context, 0);
        this.A01 = new LinkedList();
        this.A00 = true;
        setTypeface(Typeface.MONOSPACE);
        setBackgroundColor(Color.argb(20, 0, 0, 0));
    }

    public static final void A00(LCM lcm) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = lcm.A01.iterator();
        csz.A0a(it);
        while (it.hasNext()) {
            C4299MJw c4299MJw = (C4299MJw) 18l.A0d(it);
            String str = c4299MJw.A01;
            spannableStringBuilder.append((CharSequence) str);
            if (lcm.A00) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(c4299MJw.A00.A00), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) "\n");
        }
        if (spannableStringBuilder.length() == 0) {
            spannableStringBuilder.append(' ');
        }
        lcm.setText(spannableStringBuilder);
        lcm.setVisibility(0);
    }
}
