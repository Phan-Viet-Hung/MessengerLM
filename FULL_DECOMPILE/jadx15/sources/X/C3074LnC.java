package X;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LnC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3074LnC extends 1NX {
    public int A00;
    public int A01;
    public 1Rt A02;
    public List A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        r14.A09(-1172749110, 0);
        try {
            2Vu r7 = L75.A01(r14, 16);
            r14.A09(-1172749109, 0);
            fum fumVarA12 = Fv3.A12(r14, L7H.A02(r7, 13));
            r14.A09(-1172749108, 0);
            Function1 function1A02 = C6614NOl.A02(r14, r7, 74);
            r14.A09(-1172749107, 0);
            List listA15 = Fv6.A15(r14, C1629L7w.A03(this, 93), new Object[]{this.A03});
            r14.A09(-1172749106, 0);
            HashSet hashSet = (HashSet) C1629L7w.A01(r14, listA15, new Object[]{listA15}, 94);
            r14.A07();
            r14.A09(-1172749105, 0);
            java.util.Map map = (java.util.Map) 2Gp.A00(r14, C6569NMr.A03(r7, hashSet, 85), new Object[]{r7.getValue(), hashSet});
            r14.A07();
            Set setKeySet = map.keySet();
            r14.A09(-1172749104, 0);
            List listA16 = Fv6.A15(r14, C6569NMr.A03(map, listA15, 86), new Object[]{listA15, map});
            1Rt r3 = this.A02;
            1Rt r2 = 20Y.A0c(Fv7.A0X(1Rt.A02, this.A01), false);
            if (this.A07) {
                r2 = 3cq.A00(r2, new Fvj(59));
            }
            return new 2IM(r3.A00(r2), (2JS) null, (2JR) null, new L7Q(2, listA15, r7, listA16, function1A02, fumVarA12, hashSet, setKeySet, this));
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
