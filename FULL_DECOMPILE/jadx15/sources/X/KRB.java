package X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRB implements Q9h, 5Vb {
    public final int $t;
    public final Object A00;

    public KRB(Function1 function1, int i) {
        this.$t = i;
        if (i != 0) {
            csz.A0n(function1);
        }
        this.A00 = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Q9h) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, this.A00);
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        return (0V4) this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }

    public final /* synthetic */ void onClick(View view) {
        ANR.A1M(this.A00, view);
    }
}
