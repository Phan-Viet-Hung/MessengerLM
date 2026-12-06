package X;

/* JADX INFO: renamed from: X.M4p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3925M4p extends AbstractC4263MIm {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3925M4p) && csz.areEqual(this.A00, ((C3925M4p) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failure(error=", this.A00);
    }
}
