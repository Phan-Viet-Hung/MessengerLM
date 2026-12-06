package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3092LnU extends 1NX {
    public CreatorAttribution A00;
    public MC4 A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r79) {
        MGV mgv;
        MGV mgv2;
        if (Fv3.A0N(r79).A0L(InterfaceC6707NSb.class) == null) {
            throw 001.A0P();
        }
        C3916M4g c3916M4g = C3916M4g.A00;
        r79.A09(-1128326104, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r79, C6570NMs.A00(r79, this, 64), new Object[0]);
            r79.A09(-1128326103, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r79, C6556NMe.A02(r79, 137), new Object[0]);
            CreatorAttribution creatorAttribution = this.A00;
            String str = creatorAttribution != null ? creatorAttribution.A01 : null;
            boolean z = this.A07;
            long jA0H = z ? 2J6.A0H() : 2J6.A0G();
            2JR r63 = 2JR.A05;
            20X r4 = 1Rt.A02;
            1Rt r68 = 2H1.A02(r4);
            ArrayList arrayListA0z = 001.A0z();
            boolean z2 = this.A06;
            if (z2 && !z && !this.A05) {
                1Rt r1 = 2H1.A0H(Fv4.A0S(r4, 2J6.A0D()), Fv5.A0m());
                C2643LgF c2643LgF = new C2643LgF();
                c2643LgF.A00 = r1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2643LgF);
            }
            1Rt r52 = 20Y.A02(drawableA07, 2H1.A0w(2H1.A03(2H1.A02(r4), 75.0f), 1S9.A06(jA0H), 1S9.A06(z2 ? 2J6.A0G() : 2J6.A0K()), 1S9.A06(jA0H), 1S9.A06(jA0H)));
            ArrayList arrayListA0z2 = 001.A0z();
            if (r79.BMg().A0L(InterfaceC6707NSb.class) == null) {
                throw 001.A0P();
            }
            ArrayList arrayListA0z3 = 001.A0z();
            boolean z3 = this.A07;
            if (z3 && !this.A05) {
                1Rt r2 = 2H1.A0L(Fv4.A0S(r4, 2J6.A0D()), Fv5.A0t());
                C2643LgF c2643LgF2 = new C2643LgF();
                c2643LgF2.A00 = r2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c2643LgF2);
            }
            String str2 = this.A03;
            if (str2 != null && !QJX.A19(str2)) {
                if (z3) {
                    mgv2 = MGV.A1Z;
                } else {
                    mgv2 = this.A05 ? MGV.A02 : MGV.A1c;
                }
                MGY mgy = MGY.A2X;
                long jA07 = 2J6.A07();
                arrayListA0z3.add(new C3489Ltt(null, null, 20Y.A0C(Fv6.A0M(r4, jA07), AbstractC5346Mmq.A01(r79, MCQ.SuggestionsOverlayImagineText)), 1QN.A07, null, 1RT.A03, mgy, mgv2, C4035M9g.A00(jA07), str2, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            }
            boolean z4 = this.A07;
            if (z4) {
                mgv = MGV.A0b;
            } else {
                mgv = this.A05 ? MGV.A04 : MGV.A1d;
            }
            1Rt r21 = z4 ? 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null) : 2H1.A0B(r4, 2J6.A0d(160));
            long jA0d = 2J6.A0d(2);
            1Rt r41 = 2H1.A02(ANS.A0P(r4, jA0d));
            ArrayList arrayListA0z4 = 001.A0z();
            String str3 = this.A02;
            MGY mgy2 = MGY.A2X;
            long jA08 = 2J6.A07();
            C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
            1QN r22 = 1QN.A07;
            1RT r24 = 1RT.A03;
            arrayListA0z4.add(new C3489Ltt(null, null, r21, r22, null, r24, mgy2, mgv, c4035M9gA00, str3, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            arrayListA0z3.add(new 2JV(r41, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            if (this.A05 && str != null && str.length() != 0) {
                String strA0J = 2ZT.A0J(r79, str, 2132029390);
                1Rt r42 = ANS.A0P(2H1.A02(r4), 2J6.A08());
                2JS r46 = 2JS.A04;
                ArrayList arrayListA0z5 = 001.A0z();
                arrayListA0z5.add(new C3489Ltt(null, null, 2H1.A0B(r4, 2J6.A0d(140)), r22, null, r24, MGY.A2r, MGV.A0v, C4035M9g.A00(jA0d), strA0J, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                CreatorAttribution creatorAttribution2 = this.A00;
                if (creatorAttribution2 != null && creatorAttribution2.A03) {
                    AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_CROP, Fv6.A0V(2H1.A0F(Fv4.A0S(r4, 2J6.A0M()), Fv6.A0u(3)), jA08), arrayListA0z5);
                }
                arrayListA0z3.add(new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            }
            arrayListA0z2.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r63, (5tT) null, (String) null, arrayListA0z3, false));
            if (z) {
                2JS r6 = 2JS.A06;
                long jA0G = 2J6.A0G();
                long jA09 = ANS.A07();
                String strA0I = this.A04;
                if (strA0I == null || strA0I.length() == 0) {
                    strA0I = 2ZT.A0I(r79, 2132029804);
                }
                2JS r47 = 2JS.A04;
                2JR r48 = 2JR.A03;
                1Rt r3 = 2H1.A0U(2H1.A09(2QL.A0R(Fv6.A0f(r4, 1S9.A06(jA0G), jA09), r6), 2J6.A0K()), Fv5.A0l());
                Float fA0i = ANR.A0i();
                1Rt r5 = 2QL.A0Q(r3, (1S9) null, fA0i, fA0i, (Float) null);
                GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r79, MGY.A3u);
                gradientDrawableA08.setCornerRadius(r79.Fzs(2J6.A0H()));
                1Rt r43 = 20Y.A02(gradientDrawableA08, r5);
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new C3489Ltt(null, null, null, r22, null, r24, MGY.A2e, MGV.A09, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z2.add(new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r47, r48, (5tT) null, (String) null, arrayListA0z6, false));
            }
            arrayListA0z.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r68, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r63, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r79.A07();
            throw th;
        }
    }
}
