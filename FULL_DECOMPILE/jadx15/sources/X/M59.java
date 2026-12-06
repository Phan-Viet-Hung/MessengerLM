package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M59 extends AbstractC4269MIs {
    public int A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M59) {
                M59 m59 = (M59) obj;
                if (!csz.areEqual(this.A01, m59.A01) || this.A00 != m59.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        List list = this.A01;
        return AbstractC1604L6x.A0j(", firstVScrollIndex=", 001.A0t(list, "Success(listItems="), this.A00);
    }
}
