package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3509LuD extends 1NX {
    public static final Integer A03 = 0Rv.A01;
    public C6403NEb A00;
    public NEX A01;
    public Function1 A02;

    public static final boolean A03(C5157Mhw c5157Mhw, boolean z, boolean z2) {
        csz.A0q(c5157Mhw, 0);
        if (!z2 || z || c5157Mhw.A00 != EnumC4102MBw.PENDING || c5157Mhw.A05.length() == 0) {
            return false;
        }
        String str = c5157Mhw.A04;
        if (str == null || QJX.A19(str)) {
            str = c5157Mhw.A03;
        }
        return !QJX.A19(str);
    }

    public 1Jx render(2Gk r22) {
        boolean z;
        csz.A0q(r22, 0);
        r22.A09(47458181, 0);
        try {
            2Vu r6 = AbstractC1602L6v.A0X(r22, C6564NMm.A05(116));
            C6403NEb c6403NEb = this.A00;
            String str = c6403NEb.A0S;
            r22.A09(47458182, 0);
            NEX nex = this.A01;
            List listA15 = Fv6.A15(r22, C6563NMl.A03(this, 156), new Object[]{nex.A00});
            List list = nex.A04;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str2 = ((C5157Mhw) it.next()).A05;
                        if (AbstractC1602L6v.A1Y(r6, str2) || AbstractC4578MVd.A00.contains(str2)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
            }
            boolean z2 = this.A02 != null;
            r22.A09(47458183, 0);
            Function1 function1A0r = Fv4.A0r(r22, new NOO(r6, this, 4, z, z2));
            r22.A09(47458184, 0);
            List listA16 = Fv6.A15(r22, new NLI(9, function1A0r, this, listA15, z2, z), new Object[]{nex, c6403NEb, listA15, Boolean.valueOf(z), function1A0r});
            20X r3 = 1Rt.A02;
            1Rt r5 = 2QR.A04(2H1.A02(r3), C6607NOe.A02(35));
            ArrayList arrayListA0z = 001.A0z();
            csz.A0o(listA16);
            C2816Lj2 c2816Lj2 = new C2816Lj2();
            c2816Lj2.A01 = str;
            c2816Lj2.A02 = listA16;
            c2816Lj2.A00 = r3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2816Lj2);
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
