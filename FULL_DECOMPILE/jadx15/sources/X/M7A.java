package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7A extends MJ3 {
    public Throwable A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M7A) && csz.areEqual(this.A00, ((M7A) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failure(error=", this.A00);
    }
}
