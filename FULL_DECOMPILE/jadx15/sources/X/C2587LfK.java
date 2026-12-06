package X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: X.LfK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2587LfK extends 3DF {
    public C3731Lxq A00;
    public 1PS A01;

    public /* bridge */ /* synthetic */ 1Jx A22() {
        A0B();
        return this.A00;
    }

    public void A23(1Jx r4) {
        C3731Lxq c3731Lxq = this.A00;
        List listA0z = c3731Lxq.A05;
        if (listA0z == Collections.EMPTY_LIST) {
            listA0z = 001.A0z();
            c3731Lxq.A05 = listA0z;
        }
        listA0z.add(r4);
    }
}
