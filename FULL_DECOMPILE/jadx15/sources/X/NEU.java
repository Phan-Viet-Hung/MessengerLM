package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEU implements InterfaceC6704NRy {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NEU) {
                NEU neu = (NEU) obj;
                if (!csz.areEqual(this.A00, neu.A00) || !csz.areEqual(this.A01, neu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18o.A03(this.A00) * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", tabs=", 001.A0w("TabbedContent(title=", this.A00));
    }
}
