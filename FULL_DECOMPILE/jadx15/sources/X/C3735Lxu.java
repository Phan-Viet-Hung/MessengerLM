package X;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: X.Lxu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3735Lxu extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A01;

    public C3735Lxu() {
        super("NTTextInputComponent");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020 A[RETURN] */
    public static final boolean A04(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (i == (textView.isSingleLine() ? textView.getImeOptions() & 255 : 0)) {
                return true;
            }
            return false;
        }
        if ((i & 255) != 0 || i == 0) {
            return true;
        }
        return false;
    }

    public 1Jx A0w(1PS r17) {
        int i;
        int i2;
        C3781Lye c3781Lye = (C3781Lye) Fv5.A0J(r17);
        Vln vln = this.A00;
        9Ae r6 = this.A01;
        String str = c3781Lye.A00;
        int iA02 = HqC.A02(vln, r6, 1);
        csz.A0q(str, 3);
        Object objA02 = 195.A02(98847);
        C3764LyN c3764LyN = new C3764LyN();
        C2596LfT c2596LfT = new C2596LfT(c3764LyN, r17, 0);
        c2596LfT.A01 = c3764LyN;
        c2596LfT.A00 = r17;
        c2596LfT.A01.A0T = vln.D9y(65, "");
        c2596LfT.A01.A0G = ((3DF) c2596LfT).A03.A04((int) vln.BlD(55, 13.0f));
        c2596LfT.A01.A0L = AbstractC5207Mjj.A01(vln.D9y(57, "START"));
        c2596LfT.A01.A0K = AbstractC5207Mjj.A00(vln, 56);
        c2596LfT.A01.A0B = vln.getInt(62, Integer.MAX_VALUE);
        c2596LfT.A01.A0A = vln.getInt(61, Integer.MAX_VALUE);
        boolean z = vln.getBoolean(52, true);
        C3764LyN c3764LyN2 = c2596LfT.A01;
        c3764LyN2.A0Y = z;
        c3764LyN2.A0U = str;
        c3764LyN2.A0V = 0Rv.A0N;
        5nA r0 = r17.A0C(C3735Lxu.class, "NTTextInputComponent", new Object[]{AbstractC1604L6x.A0O(vln, r6), Ssq.A04(vln, r6, 81)}, -612475342);
        C3764LyN c3764LyN3 = c2596LfT.A01;
        c3764LyN3.A0P = r0;
        if (objA02 != null) {
            List listA0z = c3764LyN3.A0X;
            if (listA0z == Collections.EMPTY_LIST) {
                listA0z = 001.A0z();
                c3764LyN3.A0X = listA0z;
            }
            listA0z.add(objA02);
        }
        String strD9y = vln.D9y(68, "TEXT");
        try {
            int iCharAt = (strD9y.charAt(0) * 31) + strD9y.charAt(strD9y.length() - 1);
            if (iCharAt == 2215) {
                i = 33;
            } else if (iCharAt == 2500) {
                i = 2;
            } else if (iCharAt != 2548) {
                i = 3;
                if (iCharAt != 2680) {
                    i = 1;
                }
            } else {
                i = 129;
            }
        } catch (Exception unused) {
        }
        c2596LfT.A01.A08 = i;
        c2596LfT.A1n(vln.getString(33));
        c2596LfT.A01.A0Z = vln.getInt(62, Integer.MAX_VALUE) == 1;
        String string = vln.getString(235);
        int i3 = 0;
        if (string != null) {
            try {
                int iCharAt2 = (string.charAt(0) * 31) + string.charAt(string.length() - 1);
                if (iCharAt2 == 2177) {
                    i3 = 6;
                } else if (iCharAt2 == 2280) {
                    i3 = 2;
                } else if (iCharAt2 == 2487) {
                    i3 = 1;
                } else if (iCharAt2 == 2502) {
                    i3 = 5;
                } else if (iCharAt2 == 2563) {
                    i3 = 7;
                } else if (iCharAt2 == 2641) {
                    i3 = 4;
                } else if (iCharAt2 == 2645) {
                    i3 = 3;
                }
            } catch (Exception unused2) {
            }
        }
        C3764LyN c3764LyN4 = c2596LfT.A01;
        c3764LyN4.A07 = i3;
        c3764LyN4.A0M = TextUtils.TruncateAt.END;
        String string2 = vln.getString(257);
        if (string2 != null) {
            try {
                char cCharAt = string2.charAt(0);
                if (cCharAt != 'B') {
                    i2 = 8388627;
                    if (cCharAt != 'C') {
                        i2 = 8388659;
                    }
                } else {
                    i2 = 8388691;
                }
            } catch (Exception unused3) {
            }
            c2596LfT.A01.A04 = i2;
        }
        c2596LfT.A01.A06 = vln.BI7(r6, 66, 278, Fv5.A01(1js.A1M, r17));
        c2596LfT.A01.A0F = vln.BI7(r6, 50, 271, Fv5.A01(1js.A1h, r17));
        c2596LfT.A01.A05 = Fv5.A01(1js.A2W, r17);
        if (vln.getBoolean(230, false)) {
            c2596LfT.A0v(0);
        }
        Vln vlnCIu = vln.CIu(234);
        if (vlnCIu != null) {
            c2596LfT.A01.A0N = new C5468MqN(r6, vlnCIu, iA02);
        }
        c2596LfT.A1J(r17.A0C(C3735Lxu.class, "NTTextInputComponent", new Object[]{r6, vln.CIu(76), vln.CIu(77)}, -1974694341));
        C2596LfT.A02(c2596LfT);
        c2596LfT.A0B();
        C3764LyN c3764LyN5 = c2596LfT.A01;
        csz.A0a(c3764LyN5);
        return c3764LyN5;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3781Lye();
    }

    public Object A11(5nA r9, Object obj) {
        Uut uutA03;
        int i = r9.A01;
        if (i == -1974694341) {
            1R5 r10 = (1R5) obj;
            Object[] objArr = r9.A03;
            9Ae r5 = (9Ae) objArr[0];
            boolean z = r10.A01;
            View view = r10.A00;
            Vln vln = (Vln) objArr[1];
            Vln vln2 = (Vln) objArr[2];
            csz.A0o(r5);
            csz.A0g(view);
            if (view.isAccessibilityFocused() && (view instanceof EditText)) {
                EditText editText = (EditText) view;
                editText.setSelection(editText.getText().length());
            }
            if (vln != null && !z) {
                uutA03 = Ssq.A03(vln, r5);
            } else if (vln2 != null && z) {
                uutA03 = Ssq.A03(vln2, r5);
            }
            uutA03.A05();
        } else {
            if (i == -1048037474) {
                1QF.A02(r9.A00.A00, (3hQ) obj);
                return null;
            }
            if (i == -612475342) {
                1PS r6 = r9.A00.A00;
                String str = ((Uic) obj).A01;
                Object[] objArr2 = r9.A03;
                UEE uee = (UEE) objArr2[0];
                uutA03 = (Uut) objArr2[1];
                18m.A0r(1, r6, str, uee);
                if (r6.A01 != null) {
                    r6.A0Q(AbstractC1602L6v.A0Y(str), C3735Lxu.class);
                }
                uee.A00[1] = str;
                if (uutA03 != null) {
                    uutA03.A05();
                }
            }
        }
        return null;
    }

    public void A14(1PS r5, 2vS r6) {
        C3781Lye c3781Lye = (C3781Lye) r6;
        Vln vln = this.A00;
        9Ae r2 = this.A01;
        csz.A0f(vln);
        csz.A0g(r2);
        try {
            Object obj = AbstractC1604L6x.A0O(vln, r2).A00[1];
            c3781Lye.A00 = obj == null ? vln.getString(69) : obj.toString();
        } catch (NullPointerException e) {
            UuL.A01(r2, e);
            throw e;
        }
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
