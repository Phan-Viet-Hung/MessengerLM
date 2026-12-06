package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lcd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2469Lcd extends DataClassSuper {
    public final Integer A00;
    public final String A01;
    public final Function1 A02;

    public C2469Lcd(Integer num, String str, Function1 function1) {
        csz.A0n(str);
        this.A01 = str;
        this.A00 = num;
        this.A02 = function1;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2469Lcd) {
                C2469Lcd c2469Lcd = (C2469Lcd) obj;
                if (!csz.areEqual(this.A01, c2469Lcd.A01) || this.A00 != c2469Lcd.A00 || !csz.areEqual(this.A02, c2469Lcd.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A01);
        int iIntValue = this.A00.intValue();
        return 18k.A08(this.A02, Dhl.A0I(1 != iIntValue ? "Primary" : "Secondary", iIntValue, iA0A));
    }
}
