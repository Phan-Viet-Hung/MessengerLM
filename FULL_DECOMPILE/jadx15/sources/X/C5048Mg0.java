package X;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.util.Collection;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5048Mg0 {
    public static final boolean A00(Vln vln) {
        int iDAb = vln.DAb();
        if (iDAb != 40) {
            return iDAb == 49834;
        }
        List<Vln> listBGS = vln.BGS(32);
        csz.A0a(listBGS);
        if ((listBGS instanceof Collection) && listBGS.isEmpty()) {
            return false;
        }
        for (Vln vln2 : listBGS) {
            if (vln2 == null || !A00(vln2)) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    public final void A01(SpannableStringBuilder spannableStringBuilder, Vln vln, 9Ae r15, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z) {
        int length;
        int i15;
        boolean z2;
        String string;
        Object u2z;
        int iA00;
        csz.A0o(r15);
        try {
            MN6 mn6A00 = UOJ.A00(charSequence, i, i2);
            i15 = mn6A00.A01;
            length = i15 + mn6A00.A00;
        } catch (UBN unused) {
            length = spannableStringBuilder.length();
            i15 = 0;
        }
        if (vln.getString(i3) != null || vln.getString(i4) != null) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(vln.BI7(r15, i3, i4, Fv3.A01(r15.A00, 1js.A08))), i15, length, 0);
        }
        if (vln.getString(i5) != null || vln.getString(i6) != null) {
            AbstractC1601L6u.A1G(spannableStringBuilder, vln.BI7(r15, i5, i6, Fv3.A01(r15.A00, 1js.A1h)), i15, length, 0);
        }
        float fBlD = vln.BlD(i7, 0.0f);
        DisplayMetrics displayMetrics = AbstractC4978Mem.A00;
        if (fBlD != 0.0f) {
            float fApplyDimension = TypedValue.applyDimension(2, fBlD, AbstractC4978Mem.A00);
            if (fApplyDimension <= 0.0f || fApplyDimension >= 1.0f) {
                iA00 = 1Ok.A00(fApplyDimension);
                if (iA00 != 0) {
                }
            } else {
                iA00 = 1;
            }
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iA00), i15, length, 0);
        }
        if (vln.DOH(i8) != null) {
            spannableStringBuilder.setSpan(new W0s(AbstractC5207Mjj.A00(vln, i8), "roboto"), i15, length, 0);
        }
        if (vln.getBoolean(i9, false)) {
            spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(2), i15, length, 0);
        }
        if (vln.getBoolean(i10, false)) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i15, length, 0);
        }
        if (vln.getBoolean(i11, false)) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i15, length, 0);
        }
        if (vln.getBoolean(58, false)) {
            int iBI7 = vln.BI7(r15, 59, 63, Fv3.A01(r15.A00, 1js.A1h));
            W0m w0m = new W0m();
            w0m.A00 = iBI7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(w0m, i15, length, 0);
        }
        Vln vlnCIu = vln.CIu(i12);
        if (vlnCIu != null) {
            String strD9y = vln.D9y(i13, (String) null);
            String strD9y2 = vln.D9y(i14, (String) null);
            boolean zA0q = 002.A0q(vln.DAb(), 49848);
            if (z) {
                return;
            }
            Uut uutA03 = Ssq.A03(vlnCIu, r15);
            if (zA0q && strD9y2 == null) {
                z2 = A00(vlnCIu);
            }
            if (strD9y == null && strD9y2 == null) {
                if (!z2) {
                    u2z = new C1706LAw(uutA03, 0);
                }
                spannableStringBuilder.setSpan(u2z, i15, length, 0);
            } else {
                if (!z2) {
                    string = null;
                }
                u2z = new U2z(uutA03, strD9y, strD9y2, string);
                spannableStringBuilder.setSpan(u2z, i15, length, 0);
            }
            strD9y2 = "android.view.View";
            string = r15.A00.getString(2132017896);
            u2z = new U2z(uutA03, strD9y, strD9y2, string);
            spannableStringBuilder.setSpan(u2z, i15, length, 0);
        }
    }
}
