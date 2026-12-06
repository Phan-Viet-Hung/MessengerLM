package X;

/* JADX INFO: renamed from: X.MhD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5113MhD {
    public final boolean A00;
    public final boolean A01;

    public C5113MhD(boolean z, boolean z2) {
        this.A01 = z;
        this.A00 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5113MhD) {
                C5113MhD c5113MhD = (C5113MhD) obj;
                if (this.A01 != c5113MhD.A01 || this.A00 != c5113MhD.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A00, 4HW.A0A(this.A01));
    }

    public String toString() {
        return 0SF.A1P("InputComposerState(isVisible=", ", isDisabled=", ")", this.A01, this.A00);
    }

    public C5113MhD() {
        this(true, true);
    }
}
