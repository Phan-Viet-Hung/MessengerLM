package X;

/* JADX INFO: renamed from: X.MkN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5241MkN {
    public final MEK A00;
    public final C5138Mhd A01;
    public final Yog A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C5241MkN(MEK mek, C5138Mhd c5138Mhd, int i) {
        C5138Mhd c5138Mhd2 = c5138Mhd;
        this((i & 1) != 0 ? MEK.Initial : mek, (i & 4) != 0 ? new C5138Mhd(null, null, false, false, null, null) : c5138Mhd2, (Yog) 8Ub.A00());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5241MkN) {
                C5241MkN c5241MkN = (C5241MkN) obj;
                if (this.A00 != c5241MkN.A00 || !this.A02.equals(c5241MkN.A02) || !this.A01.equals(c5241MkN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 002.A05(this.A02, 18k.A07(this.A00)));
    }

    public String toString() {
        MEK mek = this.A00;
        Yog yog = this.A02;
        C5138Mhd c5138Mhd = this.A01;
        StringBuilder sbA0t = 001.A0t(mek, "HomeData(loadingState=");
        sbA0t.append(", allSections=");
        sbA0t.append(yog);
        return 18n.A0U(c5138Mhd, ", pageInfo=", sbA0t);
    }

    public C5241MkN(MEK mek, C5138Mhd c5138Mhd, Yog yog) {
        csz.A0n(mek);
        csz.A0f(c5138Mhd);
        this.A00 = mek;
        this.A02 = yog;
        this.A01 = c5138Mhd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5241MkN() {
        this((MEK) null, (C5138Mhd) (0 == true ? 1 : 0), 7);
    }
}
