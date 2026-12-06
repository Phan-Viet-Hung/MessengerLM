package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NCY implements 5Vb, 9B0 {
    public final /* synthetic */ fum A00;

    public NCY(fum fumVar) {
        this.A00 = fumVar;
    }

    public final /* synthetic */ void F3j(View view, int i) {
        Dhg.A1N(view, this.A00, i);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof 9B0) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, this.A00);
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        return this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
