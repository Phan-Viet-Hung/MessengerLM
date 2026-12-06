package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ltq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3486Ltq extends 1NX {
    public final 1Pz A00;
    public final String A01;
    public final Function0 A02;
    public final boolean A03;
    public final boolean A04;
    public final int A05;
    public final int A06;
    public final InputFilter A07;
    public final TextWatcher A08;
    public final emx A09;
    public final 1S9 A0A;
    public final Integer A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final Function1 A0F;
    public final Function1 A0G;
    public final boolean A0H;

    public C3486Ltq(InputFilter inputFilter, TextWatcher textWatcher, emx emxVar, 1Pz r5, 1S9 r6, Integer num, String str, String str2, String str3, String str4, Function0 function0, Function1 function1, Function1 function2, int i, int i2, boolean z, boolean z2, boolean z3) {
        csz.A0n(emxVar);
        csz.A0f(str2);
        csz.A0l(function1);
        csz.A0d(r5);
        this.A09 = emxVar;
        this.A0E = str;
        this.A01 = str2;
        this.A06 = i;
        this.A0D = str3;
        this.A0C = str4;
        this.A0B = num;
        this.A0A = r6;
        this.A0G = function1;
        this.A0H = z;
        this.A00 = r5;
        this.A04 = z2;
        this.A03 = z3;
        this.A02 = function0;
        this.A05 = i2;
        this.A07 = inputFilter;
        this.A0F = function2;
        this.A08 = textWatcher;
    }

    public 1Jx render(2Gk r50) {
        1Rq r17;
        1P0 r10;
        1Rq r7;
        String str;
        csz.A0q(r50, 0);
        r50.A09(-18000332, 0);
        try {
            2Vw.A00(r50, C6569NMr.A03(r50, this, 6), new Object[]{Unit.INSTANCE});
            r50.A07();
            String str2 = this.A01;
            if (str2.length() == 0) {
                r17 = null;
            } else {
                r17 = 8hY.A0i(r50, this.A0E, C4850Mch.A00(this.A09.A0O, this.A0H ? 1js.A18 : 1js.A2X), 2J6.A02());
            }
            String str3 = this.A0E;
            long jA05 = 2J6.A05();
            emx emxVar = this.A09;
            C4850Mch c4850Mch = emxVar.A0O;
            1js r8 = 1js.A1h;
            int iA00 = C4850Mch.A00(c4850Mch, r8);
            Function1 function1 = this.A0G;
            InputFilter lengthFilter = this.A07;
            if (lengthFilter == null) {
                lengthFilter = new InputFilter.LengthFilter(this.A06);
            }
            20X r9 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r26 = 2QL.A0Q(r9, (1S9) null, fA0d, (Float) null, (Float) null);
            1Pz r6 = this.A00;
            int i = this.A05;
            boolean z = this.A03;
            Function1 function2 = this.A0F;
            TextWatcher textWatcher = this.A08;
            C6610NOh c6610NOhA03 = C6610NOh.A03(this, 60);
            Typeface typeface = Typeface.DEFAULT;
            csz.A0b(typeface);
            APp aPpA00 = CvR.A00(typeface, (Drawable) null, lengthFilter, (TextUtils.TruncateAt) null, textWatcher, r6, r50, r26, str2, str3, (List) null, function1, (Function1) null, function2, (Function1) null, (Function1) null, c6610NOhA03, iA00, -3355444, 8388627, 1, 1, i, 0, 6, jA05, z, false, true);
            boolean z2 = this.A0H;
            if (z2) {
                1PS r4 = r50.A0D;
                int iA03 = 1k7.A02.A03(c4850Mch.A00);
                long jA0J = 2J6.A0J();
                r10 = C5329MmZ.A05(emxVar, r4, Integer.valueOf(iA03), 2132476307, jA0J, jA0J);
            } else {
                r10 = null;
            }
            String str4 = this.A0C;
            if (str4 != null) {
                long jA02 = 2J6.A02();
                Integer num = this.A0B;
                r7 = 8hY.A0i(r50, str4, num != null ? num.intValue() : C4850Mch.A00(c4850Mch, r8), jA02);
            } else {
                r7 = (!z2 || (str = this.A0D) == null) ? null : 8hY.A0i(r50, str, 1k7.A02.A03(c4850Mch.A00), 2J6.A02());
            }
            1Rt r38 = 2QL.A0Q(r9, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            2JR r27 = 2JR.A08;
            2JS r25 = 2JS.A04;
            Context context = c4850Mch.A00;
            1k9 r12 = 1k7.A02;
            1Rt r5 = 2H1.A0W(2QL.A0Q(20Y.A02(C5329MmZ.A00(Integer.valueOf(z2 ? r12.A03(c4850Mch.A00) : r12.A04(c4850Mch.A00, 1js.A0l)), Fv3.A00(r50, 2J6.A09()), r12.A02(context), 1), r9), (1S9) null, fA0d, (Float) null, (Float) null), Fv5.A0l());
            1S9 r3 = this.A0A;
            1Rt r20 = C6616NOn.A00(20Y.A0b(2H1.A0C(r5, r3 != null ? r3.A00 : 2J6.A0d(70)), true), r50, this, 6);
            ArrayList arrayListA0z2 = 001.A0z();
            2JR r33 = 2JR.A03;
            1Rt r28 = 2QL.A0Q(r9, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0v = ANS.A0v(r17);
            arrayListA0v.add(aPpA00);
            Fv6.A1a(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r33, (5tT) null, (String) null, arrayListA0v, false), r10, arrayListA0z2);
            Fv6.A1a(new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, r27, (5tT) null, (String) null, arrayListA0z2, false), r7, arrayListA0z);
            return new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
