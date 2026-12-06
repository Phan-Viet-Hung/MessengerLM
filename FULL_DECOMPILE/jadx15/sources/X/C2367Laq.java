package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Laq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2367Laq extends DataClassSuper {
    public long A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2367Laq) {
                C2367Laq c2367Laq = (C2367Laq) obj;
                if (this.A01 != c2367Laq.A01 || this.A00 != c2367Laq.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "SUCCEEDED";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "FAILED";
                break;
            default:
                str = "IN_PROGRESS";
                break;
        }
        return Dhl.A02(this.A00, Dhk.A08(str, iIntValue));
    }
}
