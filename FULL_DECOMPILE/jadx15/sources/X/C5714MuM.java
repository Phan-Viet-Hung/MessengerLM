package X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MuM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5714MuM implements 5dU {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5714MuM(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public final void FF7(1PX r4) {
        if (this.$t != 0) {
            C5933Mxu.A00((View) this.A00, (1PX) this.A01);
        } else {
            csz.A0n(r4);
            ((1PX) Fv3.A0w(this.A00)).A00(((Function1) this.A01).invoke(r4.A00));
        }
    }
}
