package X;

import java.util.List;

/* JADX INFO: renamed from: X.MRl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4486MRl {
    public static final void A00(WlN wlN) {
        if (((XcF) wlN).A08 instanceof Hkp) {
            M38 m38 = new M38(1);
            List listA0z = ((XcF) wlN).A0G;
            if (listA0z == null) {
                listA0z = 001.A0z();
                ((XcF) wlN).A0G = listA0z;
            }
            listA0z.add(m38);
        }
    }
}
