package X;

import android.content.DialogInterface;

/* JADX INFO: renamed from: X.May, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4746May {
    public final DialogInterface.OnClickListener A00;
    public final CharSequence A01;

    public C4746May(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        csz.A0n(charSequence);
        this.A01 = charSequence;
        this.A00 = onClickListener;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4746May) {
                C4746May c4746May = (C4746May) obj;
                if (!this.A01.equals(c4746May.A01) || !csz.A11() || !this.A00.equals(c4746May.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, AbstractC1600L6t.A06(18k.A07(this.A01), -1085510111));
    }

    public String toString() {
        CharSequence charSequence = this.A01;
        DialogInterface.OnClickListener onClickListener = this.A00;
        StringBuilder sbA0t = 001.A0t(charSequence, "Button(label=");
        sbA0t.append(", style=");
        sbA0t.append("Default");
        sbA0t.append(", labelColorOverride=");
        sbA0t.append((Object) null);
        return 18n.A0U(onClickListener, ", onClick=", sbA0t);
    }
}
