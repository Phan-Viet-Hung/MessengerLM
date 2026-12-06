package X;

import android.content.Context;
import android.view.ViewOutlineProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH7 extends AbstractC3495Ltz {
    public List A00;
    public Set A01;
    public Function0 A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r22, MM5 mm5) throws 0S4 {
        List listA1E;
        boolean zA1Q = 18m.A1Q(r22, mm5);
        4MF r12 = mm5.A00();
        r22.A09(304292862, 0);
        try {
            4MH r14 = 4MH.A0U;
            1PS r10 = r22.A0D;
            int iA06 = AbstractC5343Mmn.A06(r14, r10, r22);
            r22.A07();
            r22.A09(304292863, 0);
            int iA04 = AbstractC5343Mmn.A04(1js.A0O, r10, r22);
            r22.A09(304292864, 0);
            C1661L9c c1661L9cA0D = AbstractC5343Mmn.A0D(mm5, 5LO.A02, r22);
            r22.A07();
            r22.A09(304292865, 0);
            int iA05 = AbstractC5343Mmn.A04((1js) c1661L9cA0D.A01, r10, r22);
            r22.A09(304292866, 0);
            ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) 2Gp.A00(r22, L7X.A00(this, iA06, 5), new Object[]{Integer.valueOf(iA06)});
            r22.A07();
            r22.A09(304292867, 0);
            List list = this.A00;
            List listA15 = Fv6.A15(r22, C6557NMf.A02(this, 76), new Object[]{list});
            float fA08 = r12.A08(r14);
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            Context context = r10.A0B;
            Function0 function0 = this.A02;
            if (4nZ.A00(context)) {
                boolean z = false;
                if (!(listA15 instanceof Collection) || !listA15.isEmpty()) {
                    Iterator it2 = listA15.iterator();
                    while (it2.hasNext()) {
                        if (((C2463LcX) it2.next()).A00 != null) {
                            z = true;
                            break;
                        }
                    }
                }
                listA1E = QJb.A1E(new C2463LcX(z ? ady.A76 : null, context.getString(2132020704), function0), listA15);
            } else {
                listA1E = listA15;
            }
            if (listA1E.isEmpty()) {
                return null;
            }
            if (!(listA15 instanceof Collection) || !listA15.isEmpty()) {
                Iterator it3 = listA15.iterator();
                while (it3.hasNext()) {
                    it3.next();
                }
            }
            1Rt r11 = 4bK.A01(r10, AbstractC5181MiQ.A01(5eT.A03, r10, 20Y.A05(viewOutlineProvider, 20Y.A0d(2QL.A00(MR9.A00(r22, new C5073MgV(Fv7.A0w(c1661L9cA0D.A00), Integer.valueOf(iA05)), ANT.A0U(iA06)), 20Y.A0G(2QL.A0Q(2H1.A0V(2H1.A0B(2H1.A0D(1Rt.A02, Fv3.A03(AbstractC4467MQs.A00(r10, 4))), Fv3.A03(AbstractC4467MQs.A00(r10, 8))), AbstractC1603L6w.A0W(r12, 69D.A1R)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), iA04)), zA1Q)), fA08), "fds_context_menu_transition_key");
            2JS r15 = 2JS.A0C;
            1Rz r13 = Fv3.A0a();
            int i = 0;
            for (Object obj : listA1E) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C2463LcX c2463LcX = (C2463LcX) obj;
                r13.A00(new LHS(c2463LcX, i, listA1E.size(), this.A01.contains(c2463LcX)));
                i = i2;
            }
            return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, r13.A00, false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
