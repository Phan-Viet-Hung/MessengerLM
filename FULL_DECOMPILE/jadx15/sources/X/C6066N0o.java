package X;

import android.graphics.Typeface;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import android.util.TypedValue;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6066N0o implements 5uL {
    public final /* synthetic */ 5Zw A00;
    public final /* synthetic */ 2o3 A01;

    @NeverInline
    public C6066N0o(5Zw r1, 2o3 r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public final List AeJ(C5038Mfp c5038Mfp) {
        boolean z;
        int i;
        2o5 r4;
        7f3 r0;
        int i2;
        int i3;
        Object objA0J;
        5UW r1;
        5UW r2;
        csz.A0q(c5038Mfp, 0);
        5Zw r8 = this.A00;
        if (r8.A00 > 1) {
            z = true;
            CharSequence charSequenceSubSequence = c5038Mfp.A02.subSequence(c5038Mfp.A01, c5038Mfp.A00);
            int length = charSequenceSubSequence.length();
            i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (charSequenceSubSequence.charAt(i) != '#') {
                    break;
                }
                i++;
            }
        } else {
            z = false;
            i = 1;
        }
        if (z) {
            java.util.Map map = r8.A04;
            5UW[] r5 = 5UW.values();
            int length2 = r5.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    r1 = null;
                    break;
                }
                r1 = r5[i4];
                if (r1.level == i) {
                    break;
                }
                i4++;
            }
            r4 = (2o5) map.get(r1);
            if (r4 == null) {
                r4 = 2o3.A0R;
            }
            java.util.Map map2 = r8.A03;
            5UW[] r6 = 5UW.values();
            int length3 = r6.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length3) {
                    r2 = null;
                    break;
                }
                r2 = r6[i5];
                if (r2.level == i) {
                    break;
                }
                i5++;
            }
            r0 = (7f3) map2.get(r2);
        } else {
            r4 = null;
            r0 = null;
        }
        int i6 = r8.A02;
        int i7 = r8.A01;
        if (r0 != null) {
            i2 = r0.A01;
            i3 = r0.A00;
        } else {
            i2 = 0;
            i3 = 0;
        }
        boolean zA0o = 002.A0o(c5038Mfp.A01);
        boolean zA0q = 002.A0q(c5038Mfp.A00, c5038Mfp.A02.length());
        C5430Mpl c5430Mpl = new C5430Mpl();
        c5430Mpl.A07 = i6;
        c5430Mpl.A06 = i7;
        c5430Mpl.A05 = i2;
        c5430Mpl.A00 = i3;
        c5430Mpl.A0B = zA0o;
        c5430Mpl.A09 = zA0q;
        c5430Mpl.A0A = false;
        c5430Mpl.A08 = null;
        c5430Mpl.A01 = Integer.MAX_VALUE;
        c5430Mpl.A03 = Integer.MAX_VALUE;
        c5430Mpl.A04 = Integer.MAX_VALUE;
        c5430Mpl.A02 = Integer.MAX_VALUE;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            objA0J = new TypefaceSpan(Typeface.create(Typeface.DEFAULT, r4 != null ? r4.A01 : 700, false));
        } else {
            objA0J = AbstractC1600L6t.A0J(1);
        }
        ArrayList arrayListA0C = 3Bc.A0C(new Object[]{c5430Mpl, objA0J});
        if (z) {
            arrayListA0C.add(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, r4 != null ? r4.A00 : 16.0f, 7Bs.A0D(this.A01.A02))));
        }
        return arrayListA0C;
    }
}
