package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LqD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3261LqD extends 1NX {
    public static final long A02 = 2J6.A0G();
    public Function1 A00;
    public Fuk A01;

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        r14.A09(-1635719352, 0);
        try {
            C4763MbF c4763MbF = (C4763MbF) 4a9.A01(r14, this.A01);
            r14.A07();
            r14.A09(-1635719351, 0);
            long jA07 = AbstractC1604L6x.A07(r14, C6562NMk.A04(r14, 80), new Object[]{Unit.INSTANCE});
            1Rt r7 = Fv5.A0V(1Rt.A02, 112);
            NNB nnb = new NNB(5, jA07, c4763MbF, this);
            long jA08 = ANS.A07();
            return AbstractC5327MmX.A04(r14, r7, nnb, jA08, jA08);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
