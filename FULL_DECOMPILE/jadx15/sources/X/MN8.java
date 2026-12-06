package X;

import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN8 {
    public DialogInterface.OnClickListener A00;
    public CharSequence A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MN8) {
                MN8 mn8 = (MN8) obj;
                if (!csz.areEqual(this.A01, mn8.A01) || !csz.areEqual(this.A00, mn8.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", onClick=", 001.A0t(this.A01, "CdsDialogButton(label="));
    }
}
