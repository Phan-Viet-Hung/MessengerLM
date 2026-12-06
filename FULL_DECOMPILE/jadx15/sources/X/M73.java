package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M73 extends MJ1 {
    public M7C A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M73) && csz.areEqual(this.A00, ((M73) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Data(prompt=", this.A00);
    }
}
