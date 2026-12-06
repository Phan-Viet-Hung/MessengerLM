package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N7L implements InterfaceC6696NRq {
    public Long A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N7L) && csz.areEqual(this.A00, ((N7L) obj).A00));
    }

    public int hashCode() {
        Long l = this.A00;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        return 18n.A0V("ShowDateTimePicker(currentDateTime=", this.A00);
    }
}
