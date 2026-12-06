package X;

import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedList;

/* JADX INFO: renamed from: X.Ma0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4693Ma0 {
    public 5Jf A00;
    public final LinkedList A01;
    public final 5zU A02;
    public final Scg A03;
    public final Yoq A04;

    public C4693Ma0(5zU r3) {
        this.A02 = r3;
        3Bf r0 = 3Bd.A00((Object) null);
        this.A04 = r0;
        this.A03 = Dhg.A10((5Jf) null, r0);
        this.A01 = new LinkedList();
    }

    @NeverInline
    public final void A00(C5105Mh5 c5105Mh5) {
        LinkedList linkedList = this.A01;
        boolean zIsEmpty = linkedList.isEmpty();
        linkedList.add(c5105Mh5);
        if (zIsEmpty) {
            this.A04.G16(c5105Mh5);
            5Bx r2 = Fv6.A16(this.A00);
            this.A00 = 1G9.A05(NIE.A04(this, r2, 43), this.A02);
        }
    }
}
