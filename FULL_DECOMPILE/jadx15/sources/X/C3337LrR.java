package X;

import android.graphics.PointF;
import android.net.Uri;
import android.text.Layout;
import android.view.ViewOutlineProvider;
import androidx.lifecycle.LiveData;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3337LrR extends 1NX {
    public static final ViewOutlineProvider A04 = new L7W(8);
    public static final CallerContext A05 = CallerContext.A0A("FbMuseHsdpZariSheet");
    public static final 2Qp A06;
    public Uri A00;
    public LiveData A01;
    public LiveData A02;
    public Function0 A03;

    static {
        2Qr r3 = new 2Qr(2Qp.A0i);
        r3.A08(2Qt.A0B);
        r3.A08 = new PointF(0.5f, 0.6f);
        int i = (int) (AbstractC1601L6u.A0E().density * 152.0f);
        r3.A0O = 8ve.A01(i, i);
        A06 = Fv3.A0I(r3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r114) throws 0S4, 0Up {
        Integer num;
        csz.A0q(r114, 0);
        r114.A09(1865786090, 0);
        try {
            String strA0f = AbstractC1604L6x.A0f(this.A02, r114);
            r114.A09(1865786091, 0);
            C2429Lbq c2429Lbq = (C2429Lbq) K22.A00(this.A01, r114);
            r114.A07();
            r114.A09(1865786092, 0);
            69D r0 = 69D.A0u;
            1PS r4 = r114.A0D;
            long jA0C = AbstractC5343Mmn.A0C(r0, r4, r114);
            r114.A09(1865786093, 0);
            long jA0C2 = AbstractC5343Mmn.A0C(69D.A0c, r4, r114);
            r114.A09(1865786094, 0);
            69D r11 = 69D.A1T;
            long jA0C3 = AbstractC5343Mmn.A0C(r11, r4, r114);
            r114.A09(1865786095, 0);
            long jA0C4 = AbstractC5343Mmn.A0C(69D.A0Z, r4, r114);
            r114.A09(1865786096, 0);
            69D r10 = 69D.A0b;
            long jA0C5 = AbstractC5343Mmn.A0C(r10, r4, r114);
            r114.A09(1865786097, 0);
            long jA0C6 = AbstractC5343Mmn.A0C(r11, r4, r114);
            r114.A09(1865786098, 0);
            long jA0C7 = AbstractC5343Mmn.A0C(r10, r4, r114);
            r114.A09(1865786099, 0);
            long jA0C8 = AbstractC5343Mmn.A0C(69D.A1Q, r4, r114);
            r114.A09(2004794021, 0);
            long jA0C9 = AbstractC5343Mmn.A0C(69D.A0M, r4, r114);
            r114.A09(2004794022, 0);
            long jA0C10 = AbstractC5343Mmn.A0C(69D.A1S, r4, r114);
            r114.A09(2004794023, 0);
            long jA0C11 = AbstractC5343Mmn.A0C(69D.A0X, r4, r114);
            r114.A09(2004794024, 0);
            int iA03 = AbstractC5343Mmn.A03(1js.A0v, r4, r114);
            r114.A09(2004794025, 0);
            1js r33 = 1js.A0M;
            int iA04 = AbstractC5343Mmn.A03(r33, r4, r114);
            20X r14 = 1Rt.A02;
            1Rt r81 = Fv6.A0S(2H1.A02(r14), jA0C2);
            ArrayList arrayListA0z = 001.A0z();
            Uri uri = this.A00;
            if (uri != null) {
                2JS r12 = 2JS.A04;
                2JR r42 = 2JR.A05;
                1Rt r37 = 20Y.A0d(20Y.A05(A04, 20Y.A0G(ANS.A0P(2QL.A0R(Fv8.A0P(r14, 130.0f), r12), jA0C4), iA03)), true);
                ArrayList arrayListA0z2 = 001.A0z();
                8f2 r3 = Fv4.A0D(uri, r4);
                r3.A26(A06);
                r3.A28(A05);
                r3.A0f(152.0f);
                r3.A0S(152.0f);
                r3.A0I();
                ANS.A1B(r3, arrayListA0z2);
                arrayListA0z.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r12, r42, (5tT) null, (String) null, arrayListA0z2, false));
            }
            String strA0I = 2ZT.A0I(r114, 2132025247);
            5Hc r39 = 5Hc.A0E;
            2Qs r61 = 2Qs.A02;
            Integer num2 = 0Rv.A0C;
            C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, r61, null, null, num2, 0, 514047, 0L, false, false);
            L79 l79 = L78.A00;
            arrayListA0z.add(new FDSText(1js.A1h, (L78) AbstractC1610L7d.A04(l79, jA0C3, jA0C2), r39, null, c2496Ld7, strA0I));
            if (strA0f != null) {
                arrayListA0z.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A04(l79, jA0C3, jA0C5), 5Hc.A06, null, new C2496Ld7(null, null, r61, null, null, null, 0, 516095, 0L, false, false), strA0f));
            }
            if (c2429Lbq == null) {
                2JS r21 = 2JS.A04;
                2JR r22 = 2JR.A03;
                1Rt r17 = ANS.A0P(Fv5.A0R(2H1.A02(r14), 197.0f), jA0C6);
                ArrayList arrayListA0z3 = 001.A0z();
                csz.A0n(r4);
                C1821LGn c1821LGn = new C1821LGn(r4);
                c1821LGn.A00 = gZ6.A02;
                LH3.A09(A05, c1821LGn, arrayListA0z3);
                arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z3, false));
            } else {
                1Rt r103 = Fv6.A0c(Fv6.A0O(2H1.A02(r14), jA0C), 1S9.A06(jA0C6), jA0C2);
                ArrayList arrayListA0z4 = 001.A0z();
                long jA06 = Fv5.A06(7Bs.A0D(r4.A0B).widthPixels - (r114.Fzs(jA0C) * 2));
                String strA0I2 = 2ZT.A0I(r114, 2132025246);
                2JS r75 = 2JS.A04;
                1Rt r70 = 2H1.A0w(2H1.A0E(r14, jA06), 1S9.A06(jA0C9), 1S9.A06(jA0C9), 1S9.A06(jA0C10), 1S9.A06(jA0C8));
                1Rz r28 = Fv3.A0a();
                Float fA0d = 7Bs.A0d();
                1Rt r93 = 2QL.A0Q(r14, (1S9) null, fA0d, fA0d, (Float) null);
                1Rz r8 = Fv3.A0a();
                List list = c2429Lbq.A04;
                if (list.size() > 1) {
                    List listA1S = QJb.A1S(list, 4);
                    long jA0C12 = 2J6.A0C();
                    long jA0d = 2J6.A0d(-2);
                    1Rt r34 = 2H1.A0q(r14, 1S9.A06(jA0d), 1S9.A06(jA0d), 1S9.A06(jA0d));
                    ArrayList arrayListA0z5 = 001.A0z();
                    csz.A0n(listA1S);
                    int i = 0;
                    for (Object obj : new SRQ(listA1S)) {
                        int i2 = i + 1;
                        if (i < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C2387LbA c2387LbA = (C2387LbA) obj;
                        1Rt r83 = Fv6.A0V(Fv4.A0S(r14, jA0C12), 002.A0q(i, 3Bc.A09(listA1S)) ? ANS.A07() : 2J6.A0d(-10));
                        ArrayList arrayListA0z6 = 001.A0z();
                        2ZX r6 = 2ZX.A02;
                        arrayListA0z6.add(new 2IP(AbstractC1601L6u.A0R(A04, 20Y.A0G(2QL.A0E(2QL.A0U(r14, r6), Fv8.A0o()), iA04)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        String str = c2387LbA.A01;
                        CallerContext callerContext = A05;
                        MI2 mi2 = MI2.SIZE_40;
                        EnumC4057MAc enumC4057MAc = EnumC4057MAc.ACTOR;
                        int iIntValue = c2387LbA.A00.intValue();
                        if (iIntValue == 0) {
                            num = 0Rv.A00;
                        } else if (iIntValue == 1) {
                            num = num2;
                        } else {
                            if (iIntValue != 2) {
                                throw 18k.A1A();
                            }
                            num = 0Rv.A0u;
                        }
                        C5630Mt0 c5630Mt0 = new C5630Mt0();
                        c5630Mt0.A00 = num;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC1610L7d abstractC1610L7dA0M = C1836LHj.A00.A0M(r6);
                        long jA07 = 2J6.A06();
                        arrayListA0z6.add(new FDSProfilePhoto(null, callerContext, r33, (C1836LHj) AbstractC1610L7d.A0D(abstractC1610L7dA0M, null, 1S9.A06(jA07), 1S9.A06(jA07), null, null), null, mi2, enumC4057MAc, c5630Mt0, null, str, "", null, false));
                        arrayListA0z5.add(new 2IP(r83, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                        i = i2;
                    }
                    r8.A00(new 2IP(Fv6.A0M(2QL.A03(r14), jA0C7), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, true)), false));
                } else {
                    String str2 = c2429Lbq.A03;
                    if (str2 != null) {
                        CallerContext callerContext2 = A05;
                        MI2 mi3 = MI2.SIZE_40;
                        EnumC4057MAc enumC4057MAc2 = EnumC4057MAc.ACTOR;
                        String str3 = c2429Lbq.A02;
                        if (str3 == null) {
                            str3 = "";
                        }
                        Integer num3 = 0Rv.A00;
                        C5630Mt0 c5630Mt1 = new C5630Mt0();
                        c5630Mt1.A00 = num3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8.A00(new FDSProfilePhoto(null, callerContext2, r33, (C1836LHj) AbstractC1610L7d.A08(C1836LHj.A00, 1S9.A06(jA0C7)), null, mi3, enumC4057MAc2, c5630Mt1, null, str2, str3, null, false));
                    }
                }
                String str4 = c2429Lbq.A01;
                r28.A00(new 2IP(r93, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, null, new C5072MgU(strA0I2, null), (str4 == null && (str4 = c2429Lbq.A02) == null) ? null : C5078Mgb.A00(str4, null, 0Rv.A00), null, MBF.ON_SURFACE, null, null, null, num2, 0Rv.A00, false, true), r8), false));
                2JV r69 = new 2JV(r70, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r75, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C1834LHb(ady.A5t, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE, 1js.A29, (L78) AbstractC1610L7d.A0A(l79, 1S9.A06(jA0C11)), false), r28), false);
                if (str4 != null) {
                    strA0I2 = Fv5.A0y(r114, strA0I2, str4, 2132025676);
                }
                9A6 r5 = 9A6.A00();
                r5.setColor(iA04);
                long jA0A = 2J6.A0A();
                r5.setCornerRadius(AbstractC1601L6u.A03(r4, 1, jA0A));
                2IP r32 = new 2IP(20Y.A02(r5, r14), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1601L6u.A0a(r69).A00, false);
                C5087Mgl c5087Mgl = new C5087Mgl(strA0I2, C6611NOi.A03(this, 157));
                C5621Msr c5621Msr = new C5621Msr(jA0A);
                C5622Mss c5622Mss = new C5622Mss();
                c5622Mss.A00 = jA0A;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(AbstractC4864Mcv.A00(null, null, c5087Mgl, c5621Msr, new C5022MfV(c5622Mss, null), r32, r114, "android.widget.Button", QJa.A00, null, false));
                arrayListA0z.add(new 2IP(r103, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                CharSequence charSequence = c2429Lbq.A00;
                if (charSequence != null) {
                    arrayListA0z.add(new FDSText(1js.A2C, L78.A01(l79, 1S9.A06(jA0C)), 5Hc.A0R, null, new C2496Ld7(null, null, r61, null, null, null, 0, 516095, 0L, false, false), charSequence));
                }
            }
            return new 2IP(r81, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r114.A07();
            throw th;
        }
    }
}
