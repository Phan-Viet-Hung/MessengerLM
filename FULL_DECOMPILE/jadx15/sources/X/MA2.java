package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MA2 extends MJL {
    public AbstractC4520MSx A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MA2) && csz.areEqual(this.A00, ((MA2) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ConnectionState(connectionState=", this.A00);
    }
}
