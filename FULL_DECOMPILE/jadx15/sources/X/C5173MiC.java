package X;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MiC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5173MiC {
    public final MEJ A00;
    public final HAu A01;
    public final Integer A02;
    public final Function0 A03;

    public C5173MiC(MEJ mej, HAu hAu, Integer num, Function0 function0) {
        csz.A0f(mej);
        this.A01 = hAu;
        this.A02 = num;
        this.A00 = mej;
        this.A03 = function0;
    }

    public final Bundle A00() {
        Bundle bundleA06 = 001.A06();
        T0J.A00(bundleA06, this.A01, "navbar_data");
        Integer num = this.A02;
        bundleA06.putString("keyboard_mode", num != null ? UsJ.A02(num) : null);
        bundleA06.putString("dark_mode", this.A00.name());
        T0J.A00(bundleA06, this.A03, "dismiss_callback");
        return bundleA06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5173MiC) {
                C5173MiC c5173MiC = (C5173MiC) obj;
                if (!csz.areEqual(this.A01, c5173MiC.A01) || this.A02 != c5173MiC.A02 || this.A00 != c5173MiC.A00 || !csz.areEqual(this.A03, c5173MiC.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 002.A04(this.A01) * 31;
        Integer num = this.A02;
        return 002.A05(this.A00, (iA04 + (num == null ? 0 : 4HX.A06(num, UsJ.A02(num)))) * 31) + 18l.A04(this.A03);
    }

    public String toString() {
        HAu hAu = this.A01;
        Integer num = this.A02;
        MEJ mej = this.A00;
        Function0 function0 = this.A03;
        StringBuilder sbA0t = 001.A0t(hAu, "MdsFullScreenConfig(headerData=");
        sbA0t.append(", keyboardMode=");
        sbA0t.append(num != null ? UsJ.A02(num) : "null");
        sbA0t.append(", darkMode=");
        sbA0t.append(mej);
        return 18n.A0U(function0, ", dismissCallback=", sbA0t);
    }

    public C5173MiC() {
        this(MEJ.Default, null, null, null);
    }
}
