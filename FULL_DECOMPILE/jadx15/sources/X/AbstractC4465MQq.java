package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MQq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4465MQq {
    public static final C5077MgZ A00(1PS r1, String str) {
        V68 v68 = (InterfaceC6752NTz) 19I.A0F(new C5036Mfn(r1).A02);
        if (v68 == null || str == null) {
            return null;
        }
        V68 v69 = v68;
        if (str.length() == 0) {
            v69.A00.get();
            return C5077MgZ.A02;
        }
        C5077MgZ c5077MgZ = new C5077MgZ();
        c5077MgZ.A00 = null;
        c5077MgZ.A01 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5077MgZ;
    }
}
