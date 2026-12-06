package X;

import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Liv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2809Liv extends 1NX {
    public C5305Mm2 A00;
    public ScheduleMessageViewModel A01;
    public C3246Lpy A02;

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    public 1Jx render(2Gk r28) {
        boolean z;
        boolean z2;
        6wt r12 = AbstractC1602L6v.A0x(Fv3.A0N(r28));
        r28.A09(-955643753, 0);
        try {
            C5331Mmb c5331Mmb = (C5331Mmb) 4a9.A01(r28, this.A01.A0A);
            r28.A07();
            List list = c5331Mmb.A04.A01;
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj : list) {
                Integer num = ((C5165Mi4) obj).A01;
                if (num == 0Rv.A00 || num == 0Rv.A01) {
                    arrayListA0z.add(obj);
                }
            }
            ArrayList arrayListA0z2 = 001.A0z();
            for (Object obj2 : list) {
                if (((C5165Mi4) obj2).A01 == 0Rv.A0N) {
                    arrayListA0z2.add(obj2);
                }
            }
            ArrayList arrayListA0z3 = 001.A0z();
            for (Object obj3 : list) {
                if (((C5165Mi4) obj3).A01 == 0Rv.A0C) {
                    arrayListA0z3.add(obj3);
                }
            }
            if (!c5331Mmb.A0A) {
                z = c5331Mmb.A0B;
            }
            boolean z3 = !arrayListA0z.isEmpty() || (c5331Mmb.A0I && !arrayListA0z2.isEmpty()) || (c5331Mmb.A0H && !arrayListA0z3.isEmpty());
            if (!z) {
                z2 = z3 ? false : true;
            }
            r28.A09(-955643752, 0);
            C6565NMn.A01(r28, this, new Object[]{Boolean.valueOf(z2)}, 45, z2);
            20X r10 = Fv3.A0R(r28);
            Float fA0d = 7Bs.A0d();
            1Rt r13 = AbstractC1604L6x.A0L(2H1.A0R(2QL.A0Q(r10, (1S9) null, fA0d, (Float) null, (Float) null), Fv5.A0o()), r12);
            ArrayList arrayListA0z4 = 001.A0z();
            C3246Lpy c3246Lpy = this.A02;
            if (c3246Lpy != null) {
                arrayListA0z4.add(c3246Lpy);
            }
            if (z2) {
                arrayListA0z4.add(new C3202LpG());
            } else {
                1Rt r21 = 2QL.A0Q(r10, (1S9) null, fA0d, fA0d, (Float) null);
                C6606NOd c6606NOd = new C6606NOd(18, arrayListA0z, arrayListA0z3, this, arrayListA0z2, c5331Mmb);
                long jA07 = ANS.A07();
                arrayListA0z4.add(AbstractC5327MmX.A04(r28, r21, c6606NOd, jA07, jA07));
            }
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
