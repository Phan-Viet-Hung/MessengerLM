package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mam, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4734Mam {
    public int A00 = 4;

    public C4734Mam() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4734Mam) && this.A00 == ((C4734Mam) obj).A00);
    }

    public int hashCode() {
        return this.A00 * 31;
    }

    public String toString() {
        return 0SF.A0q("GlimmerUIConfig(numOfGlimmerRows=", ", numOfProfilePhotoGlimmerRows=", ")", this.A00, 0);
    }
}
