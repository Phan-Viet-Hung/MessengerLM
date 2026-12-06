package X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ltn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3483Ltn extends 1NX {
    public static final CallerContext A0G = CallerContext.A0A("ReactionListItemComponentSpec");
    public static final 2Qp A0H = AbstractC1601L6u.A0L(2Qt.A05, AbstractC1601L6u.A0K());
    public static final 2Qp A0I;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Typeface A06;
    public FbUserSession A07;
    public Reaction A08;
    public NTU A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;

    static {
        2Qr r1 = new 2Qr(2Qp.A0i);
        Fv3.A1M(r1, 8.0f);
        r1.A08(2Qt.A01);
        r1.A0O = 8ve.A01(36, 36);
        A0I = Fv3.A0I(r1);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public 1Jx render(2Gk r31) {
        boolean z;
        boolean z2;
        1Rt r6;
        1Rt r10;
        NTU ntu;
        csz.A0q(r31, 0);
        boolean z3 = this.A0F;
        if (z3 && (ntu = this.A09) != null) {
            z = ntu.AUM();
        }
        if (!z3 && this.A09 != null) {
            z2 = this.A0E;
        }
        if (z) {
            r10 = 1Rt.A02;
            r6 = C1612L7f.A00(r10, this, 22);
        } else {
            r6 = 1Rt.A02;
            r10 = r6;
            if (z2) {
                r6 = Fv7.A0a(C1612L7f.A00(r6, this, 23), Fv5.A0y(r31, this.A0B, this.A08.A01, 2132028627));
            }
        }
        02y[] r16 = Fv9.A1b();
        2JS r15 = 2JS.A04;
        1Rt r7 = 2H1.A0V(r10, AbstractC1600L6t.A0Z(this.A04)).A00(r6);
        Float fA0d = 7Bs.A0d();
        1Rt r18 = r7.A00(2QL.A0Q(r10, (1S9) null, fA0d, (Float) null, (Float) null));
        ArrayList arrayListA0z = 001.A0z();
        1PS r9 = r31.A0D;
        8f2 r11 = 8f0.A05(r9);
        CallerContext callerContext = A0G;
        r11.A28(callerContext);
        Fv4.A1B(r11, this.A0D, (java.util.Map) null);
        r11.A26(A0H);
        r11.A0w(2132607465);
        r11.A19(2132410389);
        r11.A10(2132410389);
        r11.A1A(2132410382);
        r11.A1o("android.view.View");
        ANS.A1B(r11, arrayListA0z);
        2JR r25 = 2JR.A08;
        1Rt r20 = 2QL.A0Q(r10, (1S9) null, fA0d, (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        2RU r1 = 1Rq.A04(r9, 0);
        r1.A2K(this.A0B);
        r1.A2F(this.A05);
        r1.A2C(this.A02);
        r1.A2H(this.A06);
        r1.A0D();
        r1.A2B(1);
        Fv3.A1S(r1, arrayListA0z2);
        if (z) {
            2RU r2 = 1Rq.A04(r9, 0);
            r2.A2E(2132028630);
            r2.A2C(this.A03);
            r2.A2G(2132410415);
            Fv3.A1S(r2, arrayListA0z2);
        }
        arrayListA0z.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r25, (5tT) null, (String) null, arrayListA0z2, false));
        String str = this.A0A;
        if (str != null) {
            1Rt r21 = Fv6.A0L(Fv8.A0P(r10, 36.0f), ((long) this.A01) | 9221401712017801216L);
            ArrayList arrayListA0z3 = 001.A0z();
            8f2 r3 = 8f0.A05(r9);
            r3.A28(callerContext);
            Fv4.A1B(r3, str, (java.util.Map) null);
            r3.A26(A0I);
            r3.A0f(36.0f);
            r3.A0S(36.0f);
            r3.A1o("android.widget.ImageView");
            ANS.A1B(r3, arrayListA0z3);
            FbUserSession fbUserSession = this.A07;
            Reaction reaction = this.A08;
            arrayListA0z3.add(new L7D(fbUserSession, Fv4.A0X(Fv4.A0S(Fv8.A0U(2QL.A06(r10), 2J6.A0c(-3.0f)), 2J6.A0X()), r31, reaction.A01, 2132028621), reaction, 255.0f));
            arrayListA0z.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        } else {
            FbUserSession fbUserSession2 = this.A07;
            Reaction reaction2 = this.A08;
            1Rt r12 = 2QL.A0R(r10, r15);
            int iA03 = this.A00;
            int iA04 = iA03;
            if (iA03 == -1) {
                iA04 = Fv5.A03(r31, 2132410394);
            }
            1Rt r4 = Fv3.A0W(r12, iA04);
            if (iA03 == -1) {
                iA03 = Fv5.A03(r31, 2132410394);
            }
            arrayListA0z.add(new L7D(fbUserSession2, Fv4.A0X(Fv6.A0L(Fv6.A0R(Fv4.A0R(r4, iA03), 9221401712017801216L), ((long) this.A01) | 9221401712017801216L), r31, reaction2.A01, 2132028621), reaction2, 255.0f));
        }
        return Fv3.A0Y(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r16);
    }
}
