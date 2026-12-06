package X;

import com.facebook.messaging.gadget.data.model.Meters;
import com.facebook.messaging.gadget.data.model.PetAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ls0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3372Ls0 extends 1NX {
    public final Function1 A00;
    public final 1Rt A01;
    public final Meters A02;
    public final MigColorScheme A03;
    public final String A04;
    public final java.util.Map A05;

    public C3372Ls0(1Rt r1, Meters meters, MigColorScheme migColorScheme, String str, java.util.Map map, Function1 function1) {
        HqD.A1P(str, meters, map, function1);
        this.A04 = str;
        this.A02 = meters;
        this.A05 = map;
        this.A03 = migColorScheme;
        this.A00 = function1;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        2JS r18 = 2JS.A07;
        1S9 r14 = 1S9.A07(2QH.A04);
        20X r13 = this.A01;
        if (r13 == null) {
            r13 = 1Rt.A02;
        }
        ArrayList arrayListA0z = 001.A0z();
        Meters meters = this.A02;
        java.util.Map map = this.A05;
        List<PetAction> list = RqO.A00;
        csz.A0q(meters, 0);
        csz.A0o(map);
        ArrayList<C2452LcJ> arrayListA02 = 39B.A02(list);
        for (PetAction petAction : list) {
            Qm1 qm1 = (Qm1) map.get(petAction);
            csz.A0q(petAction, 0);
            int iA00 = RqO.A00(meters, petAction);
            if (iA00 < 0) {
                iA00 = 0;
            } else if (iA00 > 100) {
                iA00 = 100;
            }
            boolean zA1U = 001.A1U(qm1);
            Integer numA04 = RqO.A04(qm1);
            boolean zA1W = 001.A1W(qm1 != null ? qm1.A01 : null, 0Rv.A00);
            C2452LcJ c2452LcJ = new C2452LcJ();
            c2452LcJ.A01 = petAction;
            c2452LcJ.A00 = iA00;
            c2452LcJ.A03 = zA1U;
            c2452LcJ.A02 = numA04;
            c2452LcJ.A04 = zA1W;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(c2452LcJ);
        }
        for (C2452LcJ c2452LcJ2 : arrayListA02) {
            String str = this.A04;
            MigColorScheme migColorScheme = this.A03;
            C6569NMr c6569NMrA03 = C6569NMr.A03(c2452LcJ2, this, 98);
            20X r3 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r0 = 2QL.A0Q(r3, Fv8.A0o(), fA0d, fA0d, (Float) null);
            Fv6.A1X(c2452LcJ2, str, migColorScheme);
            C2923Lkl c2923Lkl = new C2923Lkl();
            c2923Lkl.A01 = c2452LcJ2;
            c2923Lkl.A03 = str;
            c2923Lkl.A02 = migColorScheme;
            c2923Lkl.A04 = c6569NMrA03;
            c2923Lkl.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2923Lkl);
        }
        return new 2JV(r13, r14, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
