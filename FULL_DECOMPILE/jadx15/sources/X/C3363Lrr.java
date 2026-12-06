package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lrr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3363Lrr extends 1NX {
    public static final long A05 = 2J6.A09();
    public C6403NEb A00;
    public List A01;
    public Function0 A02;
    public C5309Mm7 A03;
    public NTK A04;

    public 1Jx render(2Gk r37) {
        boolean z;
        5tT r32;
        csz.A0q(r37, 0);
        List list = this.A01;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
            r32 = 5tT.A03;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    InterfaceC6732NTa interfaceC6732NTaA00 = C5307Mm5.A00(it);
                    if ((interfaceC6732NTaA00 instanceof N69) || (interfaceC6732NTaA00 instanceof C6170N5a)) {
                        z = true;
                        r32 = 5tT.A02;
                    }
                } else {
                    z = false;
                    r32 = 5tT.A03;
                }
            }
        }
        long j = A05;
        1S9 r27 = 1S9.A06(j);
        1S9 r28 = 1S9.A06(j);
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            1Jx r5 = this.A04.Fzc(r37.A0D.A0B, this.A02, ((C5307Mm5) it2.next()).A00, this.A03, 0, 0, 0, false, false, true, false, false);
            if (r5 != null) {
                arrayListA0z.add(r5);
            }
        }
        if (z) {
            2JS r21 = 2JS.A04;
            2JR r22 = 2JR.A03;
            1Rt r6 = AbstractC5346Mmq.A0J(r37, r3, MGW.A23);
            MGY mgy = MGY.A3K;
            C6403NEb c6403NEb = this.A00;
            arrayListA0z.add(new 2JV(2QL.A0K(2QL.A06(AbstractC5346Mmq.A0H(r37, r6, mgy, c6403NEb != null ? c6403NEb.A0S : null)), 4HX.A0R((c6403NEb == null || !c6403NEb.A0l) ? 0.0d : AbstractC5346Mmq.A03(r37, MGX.A1B) * (-1.0f)), 1S9.A06(AbstractC5346Mmq.A09(r37, MGX.A0w)), (1S9) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, 001.A0z(), false));
        }
        return new 2JV(r3, (1S9) null, r27, r28, (2JS) null, (2JS) null, (2JR) null, r32, (String) null, arrayListA0z, false);
    }
}
