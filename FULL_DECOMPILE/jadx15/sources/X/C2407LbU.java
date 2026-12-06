package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2407LbU extends DataClassSuper {
    public int A00;
    public int A01;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2407LbU) {
                C2407LbU c2407LbU = (C2407LbU) obj;
                if (this.A01 != c2407LbU.A01 || this.A00 != c2407LbU.A00 || this.A02 != c2407LbU.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        int i = ((this.A01 * 31) + this.A00) * 31;
        Integer num = this.A02;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "SWIPE";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "TAP";
                    break;
                default:
                    str = "OPEN";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue);
        }
        return i + iA08;
    }
}
