package X;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: renamed from: X.MUb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4550MUb {
    public static void A00(AbstractCollection abstractCollection, Iterator it, C5146Mhl c5146Mhl) {
        L76 l76 = (L76) it.next();
        C5307Mm5 c5307Mm5A01 = C5086Mgk.A00.A01(new C5146Mhl(c5146Mhl.A02, null, c5146Mhl.A03, new NQE(new LM3(l76.A00)), c5146Mhl.A05, 0L, c5146Mhl.A06));
        if (c5307Mm5A01 != null) {
            abstractCollection.add(c5307Mm5A01);
        }
    }
}
