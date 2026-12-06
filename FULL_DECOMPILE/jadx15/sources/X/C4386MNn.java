package X;

import java.util.List;

/* JADX INFO: renamed from: X.MNn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4386MNn {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4386MNn) {
                C4386MNn c4386MNn = (C4386MNn) obj;
                if (!csz.areEqual(this.A00, c4386MNn.A00) || !csz.areEqual(this.A01, c4386MNn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", apps=", 001.A0w("AccountLinkingBottomsheet(title=", this.A00));
    }
}
