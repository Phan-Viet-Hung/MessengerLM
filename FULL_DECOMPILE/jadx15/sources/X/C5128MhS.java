package X;

/* JADX INFO: renamed from: X.MhS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5128MhS {
    public final Boolean A00;
    public final Yod A01;
    public final Yod A02;
    public final boolean A03;

    public C5128MhS(Boolean bool, Yod yod, Yod yod2, boolean z) {
        this.A03 = z;
        this.A01 = yod;
        this.A02 = yod2;
        this.A00 = bool;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5128MhS) {
                C5128MhS c5128MhS = (C5128MhS) obj;
                if (this.A03 != c5128MhS.A03 || !this.A01.equals(c5128MhS.A01) || !this.A02.equals(c5128MhS.A02) || !csz.areEqual(this.A00, c5128MhS.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 002.A05(this.A01, 4HW.A0A(this.A03))) + 002.A04(this.A00);
    }

    public String toString() {
        boolean z = this.A03;
        Yod yod = this.A01;
        Yod yod2 = this.A02;
        Boolean bool = this.A00;
        StringBuilder sbA0u = 18l.A0u("MEmuUpdateProfileResponse(createdMEmuProfile=", z);
        sbA0u.append(", extendedCaptureImages=");
        sbA0u.append(yod);
        sbA0u.append(", photoVerificationResults=");
        sbA0u.append(yod2);
        return 18n.A0U(bool, ", voiceCloneResult=", sbA0u);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5128MhS() {
        huj hujVar = huj.A01;
        this(null, hujVar, hujVar, false);
    }
}
