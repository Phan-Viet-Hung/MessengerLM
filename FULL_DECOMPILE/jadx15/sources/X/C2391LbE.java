package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2391LbE extends DataClassSuper {
    public Integer A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2391LbE) {
                C2391LbE c2391LbE = (C2391LbE) obj;
                if (this.A00 != c2391LbE.A00 || !csz.areEqual(this.A01, c2391LbE.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "ASK";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "NEW_QUIZ";
                break;
            case 3:
                str = "SHARE";
                break;
            default:
                str = "CLOSE";
                break;
        }
        return Dhk.A08(str, iIntValue) + 002.A04(this.A01);
    }
}
