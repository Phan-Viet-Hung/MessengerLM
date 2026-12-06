package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.ui.emoji.model.Emoji;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3559Lv2 extends 1NX {
    public final long A00;
    public final long A01;
    public final 1i4 A02;
    public final 1zw A03;
    public final 1Rt A04;
    public final 1S9 A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final Function0 A09;

    public C3559Lv2(1i4 r1, 1zw r2, 1Rt r3, 1S9 r4, String str, String str2, String str3, Function0 function0, long j, long j2) {
        this.A07 = str;
        this.A02 = r1;
        this.A03 = r2;
        this.A01 = j;
        this.A00 = j2;
        this.A05 = r4;
        this.A08 = str2;
        this.A06 = str3;
        this.A04 = r3;
        this.A09 = function0;
    }

    public 1Jx render(2Gk r10) {
        int iFzs;
        Drawable drawableBaN;
        csz.A0q(r10, 0);
        18v r7 = 18v.A00(98844);
        18v r6 = 18v.A00(98841);
        String str = this.A07;
        if (str != null && ((drawableBaN = ((4O7) r7.get()).BaN(str, (iFzs = r10.Fzs(this.A01)))) != null || (str.codePointCount(0, str.length()) <= 11 && (drawableBaN = ((4O7) r7.get()).BaN(Emoji.A05(str), iFzs)) != null))) {
            1Rt r1 = 2QL.A04(Fv5.A0W(1Rt.A02.A00(this.A04), this.A00));
            String str2 = this.A06;
            if (str2 == null) {
                str2 = str;
            }
            1Rt r2 = 2Jv.A07(r1, str2);
            Function0 function0 = this.A09;
            if (function0 != null) {
                r2 = 20Y.A0T(r2, new Fvs(function0, 35));
            }
            1S9 r0 = this.A05;
            if (r0 != null) {
                r2 = Fv6.A0R(r2, r0.A00);
            }
            String str3 = this.A08;
            if (str3 != null) {
                r2 = 4bK.A02(r10.A0D, r2, str3);
            }
            return 2ZU.A01(drawableBaN, r2);
        }
        1i4 r3 = this.A02;
        if (r3 == null) {
            return null;
        }
        Drawable drawableA0C = ((1zx) r6.get()).A0C(r3, this.A03, 2HT.A0G.C3v());
        1Rt r4 = 2QL.A04(Fv5.A0W(1Rt.A02.A00(this.A04), this.A01));
        ShapeDrawable shapeDrawableA0B = Fv7.A0B();
        shapeDrawableA0B.getPaint().setColor(1js.A0M.lightModeFallBackColorInt);
        1Rt r5 = 20Y.A0K(20Y.A02(shapeDrawableA0B, r4), 2J6.A0d(3));
        String str4 = this.A06;
        if (str4 == null) {
            str4 = "emoji icon";
        }
        1Rt r8 = 2Jv.A07(r5, str4);
        String str5 = this.A08;
        if (str5 != null) {
            r8 = 4bK.A02(r10.A0D, r8, str5);
        }
        Function0 function1 = this.A09;
        if (function1 != null) {
            r8 = 20Y.A0T(r8, new Fvs(function1, 34));
        }
        return 2ZU.A01(drawableA0C, r8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3559Lv2() {
        1i4 r1 = 1i4.A2u;
        1zw r2 = 1zw.A07;
        long jA0K = 2J6.A0K();
        this(r1, r2, null, null, null, null, null, null, jA0K, jA0K);
    }
}
