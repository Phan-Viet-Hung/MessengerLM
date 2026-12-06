package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Msy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5628Msy implements NS9 {
    public final int $t;
    public final Object A00;

    public C5628Msy(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.NS9
    public final void F5q() {
        if (this.$t != 0) {
            NS9 ns9 = ((C4839McW) this.A00).A02;
            if (ns9 != null) {
                ns9.F5q();
                return;
            }
            return;
        }
        Function0 function0 = (Function0) this.A00;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
