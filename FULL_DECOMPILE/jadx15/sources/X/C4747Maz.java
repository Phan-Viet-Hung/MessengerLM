package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Maz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4747Maz {
    public MEJ A00 = MEJ.Default;
    public Function0 A01 = null;

    public C4747Maz() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4747Maz) {
                C4747Maz c4747Maz = (C4747Maz) obj;
                if (!csz.A11() || this.A00 != c4747Maz.A00 || !csz.areEqual(this.A01, c4747Maz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 18l.A04(this.A01);
    }

    public String toString() {
        MEJ mej = this.A00;
        Function0 function0 = this.A01;
        StringBuilder sbA0t = 001.A0t((Object) null, "Open(headerData=");
        sbA0t.append(", keyboardMode=");
        sbA0t.append("null");
        sbA0t.append(", darkMode=");
        sbA0t.append(mej);
        return 18n.A0U(function0, ", dismissCallback=", sbA0t);
    }
}
