package X;

import java.util.Iterator;

/* JADX INFO: renamed from: X.Mgk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5086Mgk {
    public static final C5086Mgk A00 = new C5086Mgk();

    public final int A00(InterfaceC6732NTa interfaceC6732NTa) {
        Iterator itA14 = AbstractC1601L6u.A14(238);
        while (itA14.hasNext()) {
            Integer numBFt = ((NTJ) itA14.next()).BFt(interfaceC6732NTa);
            if (numBFt != null) {
                return numBFt.intValue();
            }
        }
        return 0;
    }

    public final C5307Mm5 A01(C5146Mhl c5146Mhl) {
        Iterator itA14 = AbstractC1601L6u.A14(238);
        while (itA14.hasNext()) {
            C5307Mm5 c5307Mm5As4 = ((NTJ) itA14.next()).As4(c5146Mhl);
            if (c5307Mm5As4 != null) {
                return c5307Mm5As4;
            }
        }
        return null;
    }
}
