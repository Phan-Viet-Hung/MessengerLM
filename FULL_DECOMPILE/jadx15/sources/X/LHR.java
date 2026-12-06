package X;

import android.content.Context;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHR extends AbstractC3495Ltz {
    public List A00;
    public List A01;
    public Set A02;
    public Function0 A03;

    public static final 2IP A03(4MF r33, 2Gk r34, String str, Function0 function0, float f) {
        20X r0 = 1Rt.A02;
        1Rt r4 = AbstractC1601L6u.A0T(r0, r33.A03(5vf.A0N));
        69D r3 = 69D.A10;
        1Rt r21 = 2H1.A0U(r4, AbstractC1603L6w.A0W(r33, r3));
        2JS r26 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        5Hc r30 = 5Hc.A0H;
        1js r28 = 1js.A1h;
        C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, null, null, null, null, 1, 524223, 0L, false, false);
        L79 l79 = L78.A00;
        arrayListA0z.add(new FDSText(r28, (L78) L78.A03(l79, 7Bs.A0d(), null).A0K(), r30, null, c2496Ld7, str));
        arrayListA0z.add(new C1834LHb(ady.A5p, EnumC4248MHx.SIZE_24, EnumC4250MHz.OUTLINE, 1js.A29, (L78) ((AbstractC1610L7d) AbstractC1610L7d.A0A(l79, AbstractC1603L6w.A0W(r33, r3)).A0F(null, 20Y.A0D(r0, f)).A0F(null, 4bK.A01(r34.A0D, r0, "fds_context_menu_expandable_chevron"))), MCA.ON_SURFACE, false));
        2JV r5 = new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1Rt r6 = 2H1.A0U(r0, AbstractC1603L6w.A0W(r33, 69D.A1R));
        2JS r10 = 2JS.A0C;
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(C5208Mjk.A00(new C5087Mgl(str, C6610NOh.A03(function0, 91)), r5, r34, AbstractC1602L6v.A0F(r33, 4MH.A0V)));
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }

    public static final List A04(Context context, List list, Function0 function0) {
        if (!4nZ.A00(context)) {
            return list;
        }
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C2463LcX) it.next()).A00 != null) {
                    z = true;
                    break;
                }
            }
        }
        return QJb.A1E(new C2463LcX(z ? ady.A76 : null, context.getString(2132020704), function0), list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r38, MM5 mm5) throws 0S4 {
        1Rt r17;
        List listA10;
        boolean zA1Q = 18m.A1Q(r38, mm5);
        4MF r5 = mm5.A00();
        r38.A09(388223146, 0);
        try {
            2Vu r25 = AbstractC1602L6v.A0X(r38, C6557NMf.A02(this, 77));
            r38.A09(388223147, 0);
            2np r24 = Fv3.A0Q(r38, C6557NMf.A02(this, 79));
            r38.A09(388223148, 0);
            4MH r3 = 4MH.A0U;
            1PS r10 = r38.A0D;
            int iA06 = AbstractC5343Mmn.A06(r3, r10, r38);
            r38.A07();
            r38.A09(388223149, 0);
            int iA04 = AbstractC5343Mmn.A04(1js.A0M, r10, r38);
            r38.A09(388223150, 0);
            C1661L9c c1661L9cA0D = AbstractC5343Mmn.A0D(mm5, 5LO.A02, r38);
            r38.A07();
            r38.A09(388223151, 0);
            int iA05 = AbstractC5343Mmn.A04((1js) c1661L9cA0D.A01, r10, r38);
            r38.A09(388223152, 0);
            ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) 2Gp.A00(r38, L7X.A00(this, iA06, 6), new Object[]{Integer.valueOf(iA06)});
            r38.A07();
            float fA08 = r5.A08(r3);
            r38.A09(388223153, 0);
            int i = 280;
            int i2 = 200;
            int i3 = 100;
            if (Fv8.A1X(r38, C6557NMf.A02(r38, 78), new Object[0])) {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            Interpolator interpolator = 7YF.A04.value;
            Interpolator interpolator2 = 1QY.A00;
            5lx r4 = new 2mZ(interpolator, i);
            5lx r1 = new 2mZ(7YF.A05.value, i2);
            2mZ r12 = new 2mZ(7YF.A06.value, i3);
            2mZ r9 = new 2mZ(7YF.A07.value, i3);
            5lx r2 = new 2mZ(7YF.A08.value, i);
            5lx r16 = new 2mZ(7YF.A0C.value, i2);
            2mH r13 = 1QY.A04;
            2mN r14 = 1QY.A05(r13, "fds_context_menu_expandable_container");
            r14.A04(2ae.A01);
            if (4HX.A1X(r25)) {
                r1 = r4;
            }
            ((3DM) r14).A02 = r1;
            2mN r15 = 1QY.A05(r13, "fds_context_menu_expandable_primary");
            61W r6 = 2ae.A00;
            float fA01 = Fv6.A01(r15, r6);
            ((3DM) r15).A02 = r12;
            r15.A02(fA01);
            ((3DM) r15).A02 = r9;
            2mN r7 = AbstractC1603L6w.A0P(r13, r6, "fds_context_menu_expandable_secondary");
            r7.A01(fA01);
            ((3DM) r7).A02 = r12;
            r7.A02(fA01);
            ((3DM) r7).A02 = r9;
            2mN r11 = 1QY.A05(r13, "fds_context_menu_expandable_chevron");
            r11.A04(2ae.A02);
            if (!4HX.A1X(r25)) {
                r2 = r16;
            }
            ((3DM) r11).A02 = r2;
            r38.A09(388223154, 0);
            2mc.A00(r38, r14);
            r38.A07();
            r38.A09(388223155, 0);
            2mc.A00(r38, r15);
            r38.A07();
            r38.A09(-849984283, 0);
            2mc.A00(r38, r7);
            r38.A07();
            r38.A09(-849984282, 0);
            2mc.A00(r38, r11);
            r38.A07();
            Context context = r10.A0B;
            List list = this.A00;
            Function0 function0 = this.A03;
            List listA04 = A04(context, list, function0);
            List list2 = this.A01;
            List listA05 = A04(context, list2, function0);
            L89 l89A00 = L89.A00(r25, this, r24, 4);
            C6557NMf c6557NMfA02 = C6557NMf.A02(l89A00, 81);
            C6557NMf c6557NMfA03 = C6557NMf.A02(l89A00, 80);
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
            20X r8 = 1Rt.A02;
            1Rt r27 = 4bK.A01(r10, AbstractC5181MiQ.A01(5eT.A03, r10, 20Y.A05(viewOutlineProvider, 20Y.A0d(2QL.A00(MR9.A00(r38, new C5073MgV(Fv7.A0w(c1661L9cA0D.A00), Integer.valueOf(iA05)), ANT.A0U(iA06)), 20Y.A0G(2QL.A0Q(2H1.A0V(2H1.A0B(2H1.A0D(r8, Fv3.A03(AbstractC4467MQs.A00(r10, 4))), Fv3.A03(AbstractC4467MQs.A00(r10, 8))), AbstractC1603L6w.A0W(r5, 69D.A1R)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), iA04)), zA1Q)), fA08), "fds_context_menu_expandable_container");
            2JS r21 = 2JS.A0C;
            1Rz r18 = Fv3.A0a();
            if (4HX.A1X(r25)) {
                r17 = 4bK.A01(r10, r8, "fds_context_menu_expandable_secondary");
                1Rz r19 = Fv3.A0a();
                String strA0I = 2ZT.A0I(r38, 2132023739);
                listA05.size();
                r19.A00(A03(r5, r38, strA0I, c6557NMfA03, 180.0f));
                int i4 = 0;
                for (Object obj : listA05) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C2463LcX c2463LcX = (C2463LcX) obj;
                    r19.A00(new LHS(c2463LcX, i5, listA05.size() + 1, this.A02.contains(c2463LcX)));
                    i4 = i5;
                }
                listA10 = r19.A00;
                return new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, listA10, false), r18), false);
            }
            r17 = 4bK.A01(r10, r8, "fds_context_menu_expandable_primary");
            1Rz r110 = Fv3.A0a();
            int i6 = 0;
            for (Object obj2 : listA04) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C2463LcX c2463LcX2 = (C2463LcX) obj2;
                r110.A00(new LHS(c2463LcX2, i6, listA04.size() + 1, this.A02.contains(c2463LcX2)));
                i6 = i7;
            }
            String strA0I2 = 2ZT.A0I(r38, 2132023738);
            listA04.size();
            listA04.size();
            listA10 = Fv3.A10(A03(r5, r38, strA0I2, c6557NMfA02, fA01), r110);
            return new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, listA10, false), r18), false);
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
