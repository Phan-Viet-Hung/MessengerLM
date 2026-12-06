package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import com.facebook.rendercore.text.RCTextView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ml0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5274Ml0 {
    public static final 20V A02 = 20V.A07;
    public static final 2RF A00 = 2RF.A04;
    public static final 2RF A01 = 2RF.A03;

    public static final SpannableStringBuilder A00(Context context, 20V r6, CharSequence charSequence, boolean z) {
        Fv6.A1X(charSequence, r6, context);
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
        spannableStringBuilderA0A.setSpan(new RelativeSizeSpan(AbstractC1600L6t.A04(A02) / AbstractC1600L6t.A04(r6)), 0, spannableStringBuilderA0A.length(), 18);
        Typeface typefaceA00 = (z ? A01 : A00).A00(context);
        LB6 lb6 = new LB6();
        lb6.A00 = typefaceA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableStringBuilderA0A.setSpan(lb6, 0, spannableStringBuilderA0A.length(), 18);
        return spannableStringBuilderA0A;
    }

    public static final CharSequence A01(String str, List list, Function1 function1, int i, boolean z) {
        int i2;
        csz.A0n(str);
        csz.A0o(list);
        if (list.isEmpty() || function1 == null) {
            return str;
        }
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str);
        int i3 = 0;
        for (C2401LbO c2401LbO : NCK.A00(list, 2)) {
            int i4 = c2401LbO.A01;
            if (i4 >= i3 && i4 < spannableStringA0I.length() && (i2 = c2401LbO.A00) > 0 && i2 <= spannableStringA0I.length() - i4) {
                i3 = i4 + i2;
                spannableStringA0I.setSpan(new C3887M2a(c2401LbO, spannableStringA0I.subSequence(i4, i3).toString(), function1, i, z), i4, i3, 33);
            }
        }
        return spannableStringA0I;
    }

    public static final boolean A02(Object obj) {
        if (obj instanceof RCTextView) {
            RCTextView rCTextView = (RCTextView) obj;
            if (rCTextView.A0N || 1V0.A00(rCTextView.A0C) != -1) {
                return true;
            }
        } else if (obj instanceof 2bW) {
            2bW r6 = (2bW) obj;
            if (r6.A0L) {
                return true;
            }
            Layout layout = r6.A0C;
            if (layout != null) {
                int lineCount = layout.getLineCount();
                for (int i = 0; i < lineCount; i++) {
                    if (layout.getEllipsisCount(i) > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
