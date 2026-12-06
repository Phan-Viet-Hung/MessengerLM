package X;

import com.facebook.dsp.core.ColorData;

/* JADX INFO: renamed from: X.Mkc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5250Mkc {
    public static final float A00(MGQ mgq, NS1 ns1) {
        csz.A0n(ns1);
        1f1 r0 = A03(ns1);
        csz.A0n(r0);
        return AbstractC1652L8t.A00(r0).FvC(mgq);
    }

    public static final int A01(3IL r1, NS1 ns1) {
        csz.A0n(ns1);
        csz.A0o(r1);
        1f1 r0 = A03(ns1);
        csz.A0n(r0);
        ColorData colorDataAYT = AbstractC1652L8t.A00(r0).AYT(r1);
        if (colorDataAYT != null) {
            return ns1.DwR() ? colorDataAYT.A00 : colorDataAYT.A01;
        }
        return -1;
    }

    public static final int A02(NS1 ns1, Integer num) {
        1f1 r0 = A03(ns1);
        csz.A0n(r0);
        return AbstractC1652L8t.A00(r0).Aao(num);
    }

    public static final 1f1 A03(NS1 ns1) {
        1f1 r0;
        return (!(ns1 instanceof C2526LeA) || (r0 = ((C2526LeA) ns1).A00) == null) ? 1f1.A02 : r0;
    }
}
