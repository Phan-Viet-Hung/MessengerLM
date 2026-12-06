package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0R extends MIP {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M0R) && csz.areEqual(this.A00, ((M0R) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
