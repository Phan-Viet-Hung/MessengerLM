package X;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.primitive.textinput.TextInputViewForMeasure;
import java.text.BreakIterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9K implements 4He {
    public final L9M A00;
    public final CharSequence A01;

    public L9K(L9M l9m, CharSequence charSequence) {
        this.A00 = l9m;
        this.A01 = charSequence;
    }

    public /* bridge */ boolean BqV() {
        return false;
    }

    public /* bridge */ boolean Dxs(4He r2) {
        return 18m.A1R(r2, this);
    }

    public 1RW E95(1RU r15, long j) {
        TextView textInputViewForMeasure;
        int iIntValue;
        csz.A0q(r15, 0);
        int iA03 = 2Zd.A03(j);
        int iA02 = 2Zd.A02(j);
        CharSequence charSequence = this.A01;
        CharSequence charSequence2 = charSequence;
        2Zi r9 = r15.A00;
        Context context = r9.A05;
        try {
            textInputViewForMeasure = new TextInputViewForMeasure(context, (AttributeSet) null);
            textInputViewForMeasure.setBackgroundResource(R.color.transparent);
        } catch (NullPointerException e) {
            String message = e.getMessage();
            if (message == null || !QJX.A1K(message, "ConstantState.newDrawable", false)) {
                throw e;
            }
            View viewInflate = LayoutInflater.from(context).inflate(2132804027, (ViewGroup) null, false);
            csz.A0t(viewInflate, "null cannot be cast to non-null type com.facebook.primitive.textinput.TextInputViewForMeasure");
            textInputViewForMeasure = (TextView) viewInflate;
        }
        L9M l9m = this.A00;
        Integer num = l9m.A0K;
        if (num != null && (iIntValue = num.intValue()) > -1) {
            textInputViewForMeasure.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(iIntValue)});
        }
        if (charSequence == null) {
            charSequence2 = l9m.A09;
        }
        textInputViewForMeasure.setText(charSequence2);
        try {
            textInputViewForMeasure.setHint(l9m.A08);
        } catch (AndroidRuntimeException e2) {
            if (!QJX.A1K(001.A0e(e2), "CalledFromWrongThreadException", false)) {
                throw e2;
            }
        }
        Integer num2 = l9m.A0F;
        if (num2 != null) {
            textInputViewForMeasure.setGravity(num2.intValue());
        }
        Rect rect = l9m.A00;
        if (rect != null) {
            textInputViewForMeasure.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        L9L l9l = l9m.A07;
        if (l9l != null) {
            textInputViewForMeasure.setTextSize(l9l.A01, l9l.A00);
        }
        Float f = l9m.A0B;
        Float f2 = l9m.A0A;
        float lineSpacingExtra = textInputViewForMeasure.getLineSpacingExtra();
        float lineSpacingMultiplier = textInputViewForMeasure.getLineSpacingMultiplier();
        if (f != null) {
            float fFloatValue = f.floatValue();
            float fontMetrics = textInputViewForMeasure.getPaint().getFontMetrics(null);
            lineSpacingExtra = fFloatValue == fontMetrics ? 0.0f : fFloatValue - fontMetrics;
        }
        if (f2 != null) {
            lineSpacingMultiplier = f2.floatValue();
        }
        textInputViewForMeasure.setLineSpacing(lineSpacingExtra, lineSpacingMultiplier);
        Float f3 = l9m.A0C;
        if (f3 != null) {
            textInputViewForMeasure.setLetterSpacing(f3.floatValue());
        }
        L9N l9n = l9m.A05;
        Integer numValueOf = l9n != null ? Integer.valueOf(l9n.A00()) : null;
        T1E t1e = l9m.A03;
        boolean z = l9m.A0T;
        int iA00 = L9I.A00(t1e, numValueOf, z);
        textInputViewForMeasure.setInputType(iA00);
        Integer num3 = l9m.A0I;
        if (num3 != null) {
            textInputViewForMeasure.setMaxLines(num3.intValue());
        }
        if (z && !L9H.A02(iA00)) {
            textInputViewForMeasure.setSingleLine(true);
        }
        Typeface typeface = l9m.A01;
        if (typeface != null) {
            textInputViewForMeasure.setTypeface(typeface);
        }
        if (r9.A03) {
            int mode = View.MeasureSpec.getMode(iA03);
            int size = View.MeasureSpec.getSize(iA03);
            if (mode != 0 && size == 0) {
                if (charSequence == null) {
                    charSequence = l9m.A09;
                }
                TextPaint paint = textInputViewForMeasure.getPaint();
                BreakIterator wordInstance = BreakIterator.getWordInstance();
                wordInstance.setText(charSequence.toString());
                int iFirst = wordInstance.first();
                int next = wordInstance.next();
                float fMax = 0.0f;
                while (true) {
                    int i = iFirst;
                    iFirst = next;
                    if (next == -1) {
                        break;
                    }
                    fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, i, next, paint));
                    next = wordInstance.next();
                }
                iA03 = View.MeasureSpec.makeMeasureSpec((int) Math.ceil(fMax), Integer.MIN_VALUE);
            }
            int mode2 = View.MeasureSpec.getMode(iA02);
            int size2 = View.MeasureSpec.getSize(iA02);
            if (mode2 != 0 && size2 == 0) {
                iA02 = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
        }
        textInputViewForMeasure.measure(iA03, iA02);
        return new 1RW((Object) null, 2a1.A00(View.MeasureSpec.getMode(iA03) == Integer.MIN_VALUE ? View.MeasureSpec.getSize(iA03) : textInputViewForMeasure.getMeasuredWidth(), textInputViewForMeasure.getMeasuredHeight()));
    }

    public /* bridge */ int EIl(1RU r2, long j) {
        return 98G.A00(this, r2, j);
    }

    public /* bridge */ int EIp(1RU r2, long j) {
        return 98G.A01(this, r2, j);
    }

    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return 18m.A1R(obj, this);
    }
}
