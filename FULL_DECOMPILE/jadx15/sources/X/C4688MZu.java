package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MZu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4688MZu {
    public NR3 A00;
    public String A01;
    public Function1 A02;
    public boolean A03 = false;

    public C4688MZu() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A00(String str) {
        if (str.equals(this.A01)) {
            return;
        }
        this.A01 = str;
        Function1 function1 = this.A02;
        if (function1 != null) {
            function1.invoke(str);
        }
    }
}
