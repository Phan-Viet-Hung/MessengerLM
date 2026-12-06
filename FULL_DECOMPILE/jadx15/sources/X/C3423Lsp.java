package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import com.facebook.fds.FDSListCell;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lsp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3423Lsp extends 1NX {
    public static final CallerContext A08 = CallerContext.A0A("QuicksilverFDSError");
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public GraphQLTextWithEntities A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public 1Jx render(2Gk r55) {
        String strA0F;
        String strA0F2;
        20X r3 = Fv3.A0S(r55, 0);
        Float fValueOf = Float.valueOf(1.0f);
        long jA0c = 2J6.A0c(1.0f);
        1Rt r1 = 2QL.A0Q(r3, 1S9.A06(jA0c), fValueOf, fValueOf, (Float) null);
        1PS r11 = r55.A0D;
        1js r19 = 1js.A2N;
        1Rt r44 = AbstractC5343Mmn.A0F(r19, r11, r1);
        ArrayList arrayListA0z = 001.A0z();
        C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r11);
        2JS r27 = 2JS.A04;
        2JR r28 = 2JR.A03;
        1Rt r22 = 2H1.A0W(r3, Fv5.A0t());
        ArrayList arrayListA0z2 = 001.A0z();
        C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r11);
        c1843LHwA0F.A0X(1tf.A01(r11.A0B) ? ady.A2r : ady.A2o);
        c1843LHwA0F.A0V();
        c1843LHwA0F.A0Y(EnumC4248MHx.SIZE_24);
        c1843LHwA0F.A0a(1js.A1e);
        CallerContext callerContext = A08;
        LH3.A09(callerContext, c1843LHwA0F, arrayListA0z2);
        AbstractC1820LGm abstractC1820LGmA0V = c1839LHrA00.A0V(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z2, false));
        abstractC1820LGmA0V.A06 = new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 130));
        abstractC1820LGmA0V.A0A = 2ZT.A0I(r55, 2132024436);
        LGO lgoA0E = AbstractC5347Mmr.A0E(r11);
        lgoA0E.A01 = EnumC4056MAb.CIRCULAR;
        abstractC1820LGmA0V.A0X(lgoA0E);
        abstractC1820LGmA0V.A0D = "android.widget.Button";
        CallerContext callerContext2 = CallerContext.A08;
        1Jx r2 = abstractC1820LGmA0V.A0D(callerContext2);
        long jA0d = 2J6.A0d(52);
        1Rt r33 = 2H1.A09(r3, jA0d);
        ArrayList arrayListA0v = ANS.A0v(r2);
        1Rt r23 = AbstractC1602L6v.A0e(2H1.A0O(ANS.A0P(r3, 2J6.A0I()), 1S9.A06(jA0d)), fValueOf, jA0c);
        ArrayList arrayListA0z3 = 001.A0z();
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r11);
        c1826LGsA0I.A06 = 2ZT.A0I(r55, 2132024443);
        c1826LGsA0I.A03 = MEL.HEADLINE3_EMPHASIZED;
        c1826LGsA0I.A0T(true);
        LH3.A09(callerContext, c1826LGsA0I, arrayListA0z3);
        arrayListA0v.add(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r28, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0v, false));
        L79 l79 = L78.A00;
        69D r5 = 69D.A0f;
        L78 l78 = (L78) AbstractC1610L7d.A05(l79, 1S9.A06(AbstractC1602L6v.A0G(4MF.A01(r11), r5)));
        EnumC4112MCh enumC4112MCh = EnumC4112MCh.A02;
        Integer num = 0Rv.A00;
        arrayListA0z.add(new LHT(l78, enumC4112MCh, num, 0, false));
        String str = this.A06;
        String str2 = this.A05;
        String str3 = this.A07;
        C2527LeB c2527LeBA00 = null;
        if (str != null && str.length() != 0) {
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(str, null, num);
            C5072MgU c5072MgU = (str2 == null || str2.length() == 0) ? null : new C5072MgU(str2, null);
            if (str3 != null && str3.length() != 0) {
                EnumC4057MAc enumC4057MAc = EnumC4057MAc.NON_ACTOR;
                MI2 mi2 = MI2.SIZE_60;
                MLS mls = new MLS();
                mls.A05 = str3;
                mls.A02 = mi2;
                c2527LeBA00 = C2527LeB.A00(null, callerContext, enumC4057MAc, mls, "FDS_PROFILE_PHOTO_AX_LABEL_FIX_ME");
            }
            arrayListA0z.add(new FDSListCell(callerContext2, null, EnumC4107MCb.A02, c2527LeBA00, null, r19, null, c5072MgU, c5078MgbA00, null, null, null, num, num, num, num, num, null, null, true));
        }
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r11);
        GraphQLTextWithEntities graphQLTextWithEntities = this.A03;
        0BZ r10 = Fv6.A0F(r11);
        if (graphQLTextWithEntities != null && (strA0F = graphQLTextWithEntities.A0F(3556653)) != null && strA0F.length() != 0) {
            r10.A02(strA0F);
            DPY dpyA0V = 18l.A0V(graphQLTextWithEntities.A0B(-938283306, gA1.class, 1048000913));
            while (dpyA0V.hasNext()) {
                gA1 ga1 = (gA1) dpyA0V.next();
                int iA06 = ga1.A06(-1019779949);
                String strSubstring = strA0F.substring(iA06, ga1.A06(-1106363674) + iA06);
                GraphQLEntity graphQLEntityA0J = ga1.A0J();
                if (graphQLEntityA0J != null && (strA0F2 = graphQLEntityA0J.A0F(116079)) != null) {
                    G2U g2u = new G2U(strA0F2);
                    g2u.A03 = false;
                    g2u.A00 = Fv5.A01(1js.A0E, r11);
                    r10.A06(strSubstring, strSubstring, 33, g2u);
                }
            }
        }
        c1826LGsA0I2.A06 = 4HW.A0H(r10);
        AbstractC5347Mmr.A0W(1js.A2C, c1826LGsA0I2, AbstractC5347Mmr.A0K(c1826LGsA0I2, MEL.BODY2));
        c1826LGsA0I2.A0Y(2J8.A02, 16.0f);
        c1826LGsA0I2.A0X(2J8.A05, 4MF.A01(r11).A04(r5));
        LH3.A09(callerContext2, c1826LGsA0I2, arrayListA0z);
        String str4 = this.A04;
        if (this.A01 != null && str4 != null && str4.length() != 0) {
            2JR r29 = 2JR.A05;
            1Rt r24 = AbstractC1602L6v.A0e(2H1.A0l(r3, Fv5.A0l(), Fv5.A0n()), fValueOf, jA0c);
            ArrayList arrayListA0z4 = 001.A0z();
            arrayListA0z4.add(new FDSButton(null, null, 0Rv.A01, num, num, str4, C6611NOi.A03(this, 129), false, true, false));
            arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r29, (5tT) null, (String) null, arrayListA0z4, false));
        }
        return new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
