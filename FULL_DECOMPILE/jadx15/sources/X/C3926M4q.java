package X;

/* JADX INFO: renamed from: X.M4q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3926M4q extends AbstractC4263MIm {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3926M4q) && csz.areEqual(this.A00, ((C3926M4q) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return 18n.A0V("Success(value=", this.A00);
    }
}
