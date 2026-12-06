package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N7N implements InterfaceC6696NRq {
    public Long A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N7N) && csz.areEqual(this.A00, ((N7N) obj).A00));
    }

    public int hashCode() {
        Long l = this.A00;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        return 18n.A0V("ShowTimePicker(currentTime=", this.A00);
    }
}
