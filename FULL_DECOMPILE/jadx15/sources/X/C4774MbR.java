package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4774MbR {
    public String A01 = null;
    public int A00 = 0;
    public Function0 A02 = null;

    public C4774MbR() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4774MbR) {
                C4774MbR c4774MbR = (C4774MbR) obj;
                if (!csz.areEqual(this.A01, c4774MbR.A01) || this.A00 != c4774MbR.A00 || !csz.areEqual(this.A02, c4774MbR.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A01) * 31) + this.A00) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A01;
        int i = this.A00;
        Function0 function0 = this.A02;
        StringBuilder sbA0w = 001.A0w("TitleBarButton(contentDescription=", str);
        sbA0w.append(", drawableRes=");
        sbA0w.append(i);
        return 18n.A0U(function0, ", clickListener=", sbA0w);
    }
}
