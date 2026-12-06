package X;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRF implements VhA {
    public final /* synthetic */ I0d A00;
    public final /* synthetic */ boolean A01;

    public KRF(I0d i0d, boolean z) {
        this.A00 = i0d;
        this.A01 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void FAv(int i) throws 0S4 {
        KCM kcm = this.A00.A02;
        if (kcm == null) {
            Fv3.A19();
            throw 0S4.createAndThrow();
        }
        boolean z = this.A01;
        I0d i0d = kcm.A0A;
        ImmutableList immutableList = (ImmutableList) kcm.A0I.get(i == 0 ? 0 : 1);
        ImmutableList immutableList2 = kcm.A0F;
        csz.A0q(immutableList2, 1);
        I0d.A02(i0d, immutableList, immutableList2, i, z, true);
    }
}
