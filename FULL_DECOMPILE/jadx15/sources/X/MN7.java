package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN7 {
    public CharSequence A00;
    public Function0 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MN7) {
                MN7 mn7 = (MN7) obj;
                if (!csz.areEqual(this.A00, mn7.A00) || !csz.areEqual(this.A01, mn7.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", onClick=", 001.A0t(this.A00, "ReviewAction(label="));
    }
}
