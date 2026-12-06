package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.MaN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4711MaN {
    public long A00;
    public final java.util.Map A02 = 18k.A13();
    public Boolean A01 = 001.A0M();

    public BitSet A00() {
        return this instanceof LEc ? ((LEc) this).A00 : ((C1765LEb) this).A00;
    }

    public final void A01() {
        if (A00().nextClearBit(0) < 0) {
            throw 4HW.A0h();
        }
    }
}
