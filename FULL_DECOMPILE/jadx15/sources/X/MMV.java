package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMV {
    public cKR A00;
    public String A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof MMV)) {
            return false;
        }
        MMV mmv = (MMV) obj;
        return this.A00 == mmv.A00 && csz.areEqual(this.A01, mmv.A01);
    }

    public int hashCode() {
        return 4HW.A08(this.A01, System.identityHashCode(this.A00) * 31);
    }
}
