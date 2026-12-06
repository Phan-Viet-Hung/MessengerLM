package X;

/* JADX INFO: renamed from: X.Mh7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5107Mh7 {
    public final Yod A00;
    public final EnumC4147MDq A01;

    public C5107Mh7(EnumC4147MDq enumC4147MDq, Yod yod) {
        csz.A0n(yod);
        this.A00 = yod;
        this.A01 = enumC4147MDq;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5107Mh7) {
                C5107Mh7 c5107Mh7 = (C5107Mh7) obj;
                if (!this.A00.equals(c5107Mh7.A00) || this.A01 != c5107Mh7.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", selectedPermission=", 001.A0t(this.A00, "ImagineMEmuResponse(extendedCaptureImages="));
    }

    public C5107Mh7() {
        this(null, EyS.A02(QJa.A00));
    }
}
