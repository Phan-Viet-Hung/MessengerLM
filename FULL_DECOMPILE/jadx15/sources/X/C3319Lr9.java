package X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lr9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3319Lr9 extends 1NX {
    public List A00;
    public fum A01;
    public boolean A02;
    public boolean A03;

    public static final C3572LvF A03(65P r14, AbstractC4666MYo abstractC4666MYo, C3319Lr9 c3319Lr9, Function0 function0, long j) {
        String strA0I = abstractC4666MYo instanceof M5M ? abstractC4666MYo.A03 : 2ZT.A0I(r14, abstractC4666MYo.A00);
        boolean z = abstractC4666MYo.A06;
        20X r11 = 1Rt.A02;
        long jA0A = 2J6.A0A();
        1Rt r9 = 2H1.A0H(!z ? 2H1.A0D(2H1.A0C(r11, jA0A), jA0A) : 2H1.A0C(r11, jA0A), Fv5.A0r());
        String str = abstractC4666MYo.A02;
        if (str != null) {
            r9 = 20Y.A0R(r9, str);
        }
        C6556NMe c6556NMeA02 = C6556NMe.A02(abstractC4666MYo, 97);
        long jA09 = AbstractC5346Mmq.A09(r14, MGX.A16);
        long jA010 = AbstractC5346Mmq.A09(r14, MGX.A17);
        String str2 = z ? strA0I : null;
        7HS r13 = abstractC4666MYo.A01;
        MGY mgy = c3319Lr9.A02 ? MGY.A2O : MGY.A2H;
        1Rt r12 = Fv5.A0W(r11, j);
        long jA011 = AbstractC5346Mmq.A09(r14, MGX.A1Q);
        boolean z2 = abstractC4666MYo.A04;
        1Rt r10 = AbstractC1604L6x.A0K(r9, jA09, jA010);
        C6613NOk c6613NOkA04 = C6613NOk.A04(function0, 30);
        MGY mgy2 = MGY.A2I;
        Integer num = 0Rv.A00;
        C3572LvF c3572LvF = new C3572LvF();
        c3572LvF.A09 = str2;
        c3572LvF.A03 = r13;
        c3572LvF.A01 = r12;
        c3572LvF.A04 = mgy2;
        c3572LvF.A05 = mgy;
        c3572LvF.A00 = jA011;
        c3572LvF.A07 = strA0I;
        c3572LvF.A0C = z2;
        c3572LvF.A0B = c6613NOkA04;
        c3572LvF.A06 = num;
        c3572LvF.A0A = c6556NMeA02;
        c3572LvF.A08 = null;
        c3572LvF.A02 = r10;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3572LvF;
    }

    public 1Jx render(2Gk r38) {
        2JV r1;
        csz.A0q(r38, 0);
        r38.A09(-1259817377, 0);
        try {
            fum fumVarA12 = Fv3.A12(r38, L7H.A02(this, 94));
            r38.A09(-1259817376, 0);
            long jA07 = AbstractC1604L6x.A07(r38, C6556NMe.A02(r38, 98), new Object[0]);
            20X r4 = 1Rt.A02;
            1Rt r2 = 2H1.A09(r4, 2J6.A0D());
            long jA08 = 2J6.A07();
            1Rt r14 = 2H1.A0T(2H1.A0F(r2, 1S9.A06(jA08)), AbstractC5346Mmq.A0K(r38, MGX.A18));
            2JS r19 = 2JS.A04;
            2JR r20 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (this.A03) {
                Fv7.A1N(r38, r4, arrayListA0z, new NNB(3, jA07, fumVarA12, this));
            } else {
                for (AbstractC4666MYo abstractC4666MYo : this.A00) {
                    if (abstractC4666MYo instanceof M5R) {
                        GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                        AbstractC5346Mmq.A0O(gradientDrawableA08, r38, this.A02 ? MGY.A2O : MGY.A20);
                        Fv4.A0w(gradientDrawableA08, r38, 2J6.A0d(50));
                        1Rt r22 = Fv6.A0L(Fv5.A0L(gradientDrawableA08, Fv4.A0Q(r4, 90), 2J6.A0A()), jA08);
                        ArrayList arrayListA0z2 = 001.A0z();
                        arrayListA0z2.add(new C3673Lwt(new ed4((Uri) null, ImageView.ScaleType.FIT_CENTER, 20Y.A0C(AbstractC1602L6v.A0b(r4), 1.0f), 2131951884, (Integer) null, AbstractC5346Mmq.A0N(r38, MGY.A22, null))));
                        r1 = new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z2, false);
                    } else if (abstractC4666MYo.A05) {
                        C6615NOm c6615NOmA04 = C6615NOm.A04(abstractC4666MYo, fumVarA12, 66);
                        String str = abstractC4666MYo.A02;
                        if (str == null) {
                            throw 001.A0P();
                        }
                        C5110MhA c5110MhAA00 = C5110MhA.A00(str);
                        1Pz r3 = c5110MhAA00.A00;
                        r1 = A03(r38, abstractC4666MYo, this, C6570NMs.A00(c5110MhAA00, c6615NOmA04, 36), jA07);
                        ((1Jx) r1).mHandle = r3;
                    } else {
                        r1 = A03(r38, abstractC4666MYo, this, C6570NMs.A00(abstractC4666MYo, fumVarA12, 38), jA07);
                    }
                    arrayListA0z.add(r1);
                }
            }
            return new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
