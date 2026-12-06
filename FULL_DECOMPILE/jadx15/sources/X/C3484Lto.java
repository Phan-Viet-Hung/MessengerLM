package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lto, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3484Lto extends 1NX {
    public final L9P A00;
    public final CharSequence A01;
    public final Function0 A02;
    public final Function0 A03;
    public final int A04;
    public final long A05;
    public final 1Rt A06;
    public final MGT A07;
    public final CharSequence A08;
    public final Function0 A09;
    public final Function0 A0A;
    public final Function0 A0B;
    public final Function0 A0C;
    public final Function1 A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C3484Lto(1Rt r2, L9P l9p, MGT mgt, CharSequence charSequence, CharSequence charSequence2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, int i, long j, boolean z, boolean z2, boolean z3) {
        18m.A1B(charSequence, charSequence2, function6);
        csz.A0i(l9p);
        this.A01 = charSequence;
        this.A08 = charSequence2;
        this.A0D = function6;
        this.A09 = function0;
        this.A00 = l9p;
        this.A05 = j;
        this.A0G = z;
        this.A02 = function1;
        this.A03 = function2;
        this.A0E = z2;
        this.A07 = mgt;
        this.A0F = z3;
        this.A0B = function3;
        this.A0C = function4;
        this.A0A = function5;
        this.A04 = i;
        this.A06 = r2;
    }

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        r32.A09(1033979900, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(46);
            Object[] objArr = 1OA.A00;
            2Vu r5 = Fv5.A0I(r32, c6564NMmA05, objArr);
            r32.A09(1033979901, 0);
            2Vu r19 = ANR.A0U(r32, C6558NMg.A02(this, 105), objArr);
            r32.A09(1033979902, 0);
            MEJ mej = (MEJ) 2Gp.A00(r32, C6558NMg.A02(this, 104), new Object[]{false});
            r32.A07();
            r32.A09(1033979903, 0);
            CharSequence charSequence = this.A01;
            2Vw.A00(r32, C6571NMt.A02(r19, r5, this, 119), new Object[]{charSequence});
            r32.A07();
            r32.A09(1033979904, 0);
            long jA07 = AbstractC1604L6x.A07(r32, C6558NMg.A02(r32, 106), new Object[0]);
            AbstractC5346Mmq.A03(r32, MGX.A2K);
            long jA08 = 4HX.A1X(r5) ? ANS.A07() : 2J6.A0E();
            boolean z = this.A0G;
            float f = z ? 1.0f : 0.5f;
            1Rt r11 = this.A06;
            if (this.A0F) {
                r11 = Fv6.A0W(r11, jA07);
            }
            C5073MgV c5073MgV = new C5073MgV(1S9.A06(this.A05), Integer.valueOf(AbstractC5346Mmq.A04(r32, mej, MGY.A2i)));
            1PS r0 = r32.A0D;
            9BM r13 = 1Oi.A01(r0);
            c5073MgV.A00(r13, r0.A0E, 2J8.A09);
            1Rt r20 = 2QL.A0Q(20Y.A0e(20Y.A0C(2QL.A00(r13.A01(), r11), f), z), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            CharSequence charSequence2 = this.A08;
            Function0 function0 = this.A09;
            Function1 function1 = this.A0D;
            L9P l9p = this.A00;
            20X r12 = 1Rt.A02;
            1Rt r16 = AbstractC1601L6u.A0R(new G2i(Fv5.A02(r32, AbstractC5346Mmq.A00(r32, this.A07))), 20Y.A0G(Fv6.A0O(Fv7.A0W(r12), jA08), AbstractC5346Mmq.A04(r32, mej, MGY.A0M)));
            r32.A08(1033979905);
            r32.A09(-1314840457, 0);
            try {
                Drawable drawableA01 = AbstractC5189MiZ.A01(r32, C6558NMg.A02(r32, 107), new Object[0]);
                r32.A07();
                C3678Lwy c3678Lwy = new C3678Lwy(drawableA01, ImageView.ScaleType.CENTER_INSIDE, Fv5.A0W(r12, 2J6.A0H()));
                r32.A07();
                boolean z2 = this.A0E;
                Function0 function2 = this.A0B;
                Function0 function3 = this.A0C;
                Function0 function4 = this.A0A;
                int i = this.A04;
                C6570NMs c6570NMs = new C6570NMs(r5, this, 108);
                C6558NMg c6558NMgA02 = C6558NMg.A02(r5, 103);
                C6570NMs c6570NMs2 = new C6570NMs(r19, this, 109);
                AbstractC1602L6v.A19(0, 1, charSequence, charSequence2, function1);
                csz.A0m(l9p);
                C3176Loq c3176Loq = new C3176Loq();
                c3176Loq.A05 = charSequence;
                c3176Loq.A04 = charSequence2;
                c3176Loq.A07 = c6570NMs;
                c3176Loq.A08 = c6558NMgA02;
                c3176Loq.A0D = function1;
                c3176Loq.A06 = function0;
                c3176Loq.A01 = c3678Lwy;
                c3176Loq.A0E = z2;
                c3176Loq.A03 = l9p;
                c3176Loq.A0C = c6570NMs2;
                c3176Loq.A0F = z;
                c3176Loq.A02 = r16;
                c3176Loq.A0A = function2;
                c3176Loq.A0B = function3;
                c3176Loq.A09 = function4;
                c3176Loq.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3176Loq);
                return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r32.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r32.A07();
            throw th2;
        }
    }
}
