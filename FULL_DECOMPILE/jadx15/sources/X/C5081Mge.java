package X;

import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedList;

/* JADX INFO: renamed from: X.Mge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5081Mge {
    public 5Jf A00;
    public final LinkedList A01;
    public final 5zU A02;
    public final Scg A03;
    public final Yoq A04;

    public C5081Mge(5zU r3) {
        this.A02 = r3;
        3Bf r0 = 3Bd.A00((Object) null);
        this.A04 = r0;
        this.A03 = Dhg.A10((5Jf) null, r0);
        this.A01 = new LinkedList();
    }

    public static final void A00(C5108Mh8 c5108Mh8, C5081Mge c5081Mge) {
        c5081Mge.A04.G16(c5108Mh8);
        5Bx r3 = Fv6.A16(c5081Mge.A00);
        c5081Mge.A00 = 1G9.A05(new NIF(c5081Mge, r3, 8), c5081Mge.A02);
    }

    @NeverInline
    public final void A01(C5108Mh8 c5108Mh8) {
        LinkedList linkedList = this.A01;
        boolean zIsEmpty = linkedList.isEmpty();
        linkedList.add(c5108Mh8);
        if (zIsEmpty) {
            A00(c5108Mh8, this);
        }
    }
}
