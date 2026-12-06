package X;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N0r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6069N0r implements 5uL {
    public final /* synthetic */ C4819McB A00;
    public final /* synthetic */ C5303Mly A01;
    public final /* synthetic */ String A02;

    public C6069N0r(C4819McB c4819McB, C5303Mly c5303Mly, String str) {
        this.A00 = c4819McB;
        this.A01 = c5303Mly;
        this.A02 = str;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    public final List AeJ(C5038Mfp c5038Mfp) {
        boolean z;
        C5119MhJ c5119MhJ;
        C4752Mb4 c4752Mb4;
        int iIntValue;
        boolean z2;
        Object objA0J;
        MDU mdu;
        MDU mdu2;
        csz.A0q(c5038Mfp, 0);
        C4819McB c4819McB = this.A00;
        if (c4819McB.A00 > 1) {
            z = true;
            CharSequence charSequenceSubSequence = c5038Mfp.A02.subSequence(c5038Mfp.A01, c5038Mfp.A00);
            int length = charSequenceSubSequence.length();
            int i = 0;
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
            java.util.Map map = c4819McB.A05;
            MDU[] mduArrValues = MDU.values();
            int length2 = mduArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    mdu = null;
                    break;
                }
                mdu = mduArrValues[i2];
                if (mdu.level == i) {
                    break;
                }
                i2++;
            }
            c5119MhJ = (C5119MhJ) map.get(mdu);
            if (c5119MhJ == null) {
                c5119MhJ = C5303Mly.A0j;
            }
            java.util.Map map2 = c4819McB.A04;
            MDU[] mduArrValues2 = MDU.values();
            int length3 = mduArrValues2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    mdu2 = null;
                    break;
                }
                mdu2 = mduArrValues2[i3];
                if (mdu2.level == i) {
                    break;
                }
                i3++;
            }
            c4752Mb4 = (C4752Mb4) map2.get(mdu2);
        } else {
            z = false;
            c5119MhJ = null;
            c4752Mb4 = null;
        }
        int i4 = c4819McB.A02;
        int i5 = c4819McB.A01;
        int iIntValue2 = c4752Mb4 != null ? Integer.valueOf(c4752Mb4.A01).intValue() : 0;
        Integer num = c4819McB.A03;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = c4752Mb4 != null ? c4752Mb4.A00 : 0;
        }
        int i6 = c5038Mfp.A01;
        boolean zA0o = 002.A0o(i6);
        int i7 = c5038Mfp.A00;
        Editable editable = c5038Mfp.A02;
        boolean zA0q = 002.A0q(i7, editable.length());
        if (z) {
            C5303Mly c5303Mly = this.A01;
            String strA12 = AbstractC1601L6u.A12(editable, i6, editable.length());
            String str = this.A02;
            int iA0O = QJX.A0O(strA12, '\n', 0);
            if (iA0O != -1) {
                int length4 = strA12.length();
                if (iA0O != length4 - 1) {
                    int i8 = iA0O + 1;
                    int iA0O2 = QJX.A0O(strA12, '\n', i8);
                    if (iA0O2 == -1) {
                        iA0O2 = length4;
                    }
                    z2 = 18m.A1N(strA12.subSequence(i8, iA0O2).toString(), AbstractC1601L6u.A17(c5303Mly, 0SF.A0o("(^", str, "\\s\\S.*$)")));
                }
            }
        }
        Integer num2 = c5119MhJ != null ? c5119MhJ.A02 : null;
        C5430Mpl c5430Mpl = new C5430Mpl();
        c5430Mpl.A07 = i4;
        c5430Mpl.A06 = i5;
        c5430Mpl.A05 = iIntValue2;
        c5430Mpl.A00 = iIntValue;
        c5430Mpl.A0B = zA0o;
        c5430Mpl.A09 = zA0q;
        c5430Mpl.A0A = z2;
        c5430Mpl.A08 = num2;
        c5430Mpl.A01 = Integer.MAX_VALUE;
        c5430Mpl.A03 = Integer.MAX_VALUE;
        c5430Mpl.A04 = Integer.MAX_VALUE;
        c5430Mpl.A02 = Integer.MAX_VALUE;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            objA0J = new TypefaceSpan(Typeface.create(Typeface.DEFAULT, c5119MhJ != null ? c5119MhJ.A01 : 700, false));
        } else {
            objA0J = AbstractC1600L6t.A0J(1);
        }
        ArrayList arrayListA0C = 3Bc.A0C(new Object[]{c5430Mpl, objA0J});
        if (z) {
            arrayListA0C.add(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, c5119MhJ != null ? c5119MhJ.A00 : 16.0f, 7Bs.A0D(this.A01.A02))));
        }
        return arrayListA0C;
    }
}
