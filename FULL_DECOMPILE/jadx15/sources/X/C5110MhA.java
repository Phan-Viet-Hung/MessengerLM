package X;

/* JADX INFO: renamed from: X.MhA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5110MhA {
    public final 1Pz A00;
    public final String A01;

    public C5110MhA(1Pz r1, String str) {
        this.A00 = r1;
        this.A01 = str;
    }

    public static C5110MhA A00(String str) {
        return new C5110MhA(new 1Pz(), str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5110MhA) {
                C5110MhA c5110MhA = (C5110MhA) obj;
                if (!this.A00.equals(c5110MhA.A00) || !csz.areEqual(this.A01, c5110MhA.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 4HX.A0l(", viewTag=", this.A01, 001.A0t(this.A00, "AnchorHandle(handle="));
    }
}
