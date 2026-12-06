package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MNe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4377MNe {
    public Integer A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4377MNe) {
                C4377MNe c4377MNe = (C4377MNe) obj;
                if (!csz.areEqual(this.A01, c4377MNe.A01) || this.A00 != c4377MNe.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA0A = 18k.A0A(this.A01);
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "Contextual";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "EventReminder";
                break;
            default:
                str = "Birthday";
                break;
        }
        return 4HW.A09(str, iIntValue, iA0A);
    }

    public String toString() {
        String str;
        String str2 = this.A01;
        Integer num = this.A00;
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "Contextual";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "EventReminder";
                    break;
                default:
                    str = "Birthday";
                    break;
            }
        } else {
            str = "null";
        }
        return AbstractC1600L6t.A12("SuggestionInfo(id=", str2, ", type=", str);
    }
}
