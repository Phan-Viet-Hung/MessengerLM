package X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lqo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3298Lqo extends 1NX {
    public static final long A03 = 2J6.A07();
    public InterfaceC6707NSb A00;
    public DeterministicThreadAIViewModel A01;
    public fum A02;

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    public 1Jx render(2Gk r48) {
        boolean z;
        String strA0I;
        5yS r13;
        long j;
        C3489Ltt c3489Ltt;
        int i;
        String str;
        csz.A0q(r48, 0);
        r48.A09(-533722117, 0);
        try {
            DeterministicThreadAIViewModel deterministicThreadAIViewModel = this.A01;
            C4376MNd c4376MNd = (C4376MNd) 4a9.A01(r48, deterministicThreadAIViewModel.A0F);
            r48.A07();
            r48.A09(-533722116, 0);
            2Vu r4 = C6564NMm.A01(r48, 87);
            r48.A09(-533722115, 0);
            Function1 function1A02 = C6612NOj.A02(r48, r4, 44);
            if (c4376MNd != null && (str = c4376MNd.A00) != null) {
                z = str.length() > 0;
            }
            r48.A09(-533722114, 0);
            C6565NMn.A01(r48, this, new Object[]{Boolean.valueOf(z)}, 42, z);
            20X r10 = Fv3.A0R(r48);
            1Rt r37 = Fv5.A0V(2H1.A0H(r10, Fv5.A0m()), 130);
            ArrayList arrayListA0z = 001.A0z();
            if (c4376MNd == null || !c4376MNd.A01) {
                InterfaceC6707NSb interfaceC6707NSb = this.A00;
                strA0I = 2ZT.A0I(r48, 2132029229);
                r13 = AbstractC1603L6w.A0T(interfaceC6707NSb);
                j = 1225825353231302968L;
            } else {
                InterfaceC6707NSb interfaceC6707NSb2 = this.A00;
                strA0I = 2ZT.A0I(r48, 2132029230);
                r13 = AbstractC1603L6w.A0T(interfaceC6707NSb2);
                j = 1225825353231630652L;
            }
            AbstractC1604L6x.A1I(MobileConfigUnsafeContext.A02(r13, strA0I, j), arrayListA0z, this.A02);
            if (c4376MNd != null) {
                String str2 = c4376MNd.A00;
                MGV mgv = MGV.A0l;
                MGY mgy = MGY.A2d;
                boolean z2 = deterministicThreadAIViewModel.A0S;
                if (!z2) {
                    i = 4HX.A1X(r4) ? 3 : 0;
                }
                long j2 = A03;
                C4035M9g c4035M9gA00 = C4035M9g.A00(j2);
                1Rt r17 = 2QR.A01(2Jv.A03(r10), C6612NOj.A03(this, 43));
                1QN r18 = 1QN.A07;
                1RT r20 = 1RT.A03;
                arrayListA0z.add(new C3489Ltt(null, null, r17, r18, null, r20, mgy, mgv, c4035M9gA00, str2, null, null, null, null, null, i, 0, 0, false, false, false, false));
                if (!z2) {
                    c3489Ltt = new C3489Ltt(null, null, 20Y.A0T(ANS.A0P(20Y.A0b(2Jv.A03(r10), true), 2J6.A07()), function1A02), r18, null, r20, MGY.A2p, MGV.A09, C4035M9g.A00(j2), 4HX.A1X(r4) ? 2ZT.A0I(r48, 2132029232) : 2ZT.A0I(r48, 2132029231), null, null, null, null, null, 0, 0, 0, false, false, false, false);
                }
                return new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            ArrayList arrayListA0z2 = 001.A0z();
            Integer num = 0Rv.A00;
            long j3 = AbstractC4598MVx.A01;
            1S9 r19 = 1S9.A06(j3);
            long jA0E = 2J6.A0E();
            1S9 r21 = 1S9.A06(jA0E);
            Float fValueOf = Float.valueOf(100.0f);
            long jA0M = 2J6.A0M();
            arrayListA0z2.add(new C3432Lsy(AbstractC5321MmQ.A00(jA0M), AbstractC1601L6u.A0i(new C3432Lsy(AbstractC5321MmQ.A00(jA0M), AbstractC1601L6u.A0i(new C3432Lsy(AbstractC5321MmQ.A00(jA0M), r19, null, r21, null, fValueOf, null, num, 0), arrayListA0z2, j3), null, 1S9.A06(jA0E), null, fValueOf, null, num, 0), arrayListA0z2, j3), null, 1S9.A06(jA0E), null, Float.valueOf(80.0f), null, num, 0));
            c3489Ltt = new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            arrayListA0z.add(c3489Ltt);
            return new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r48.A07();
            throw th;
        }
    }
}
