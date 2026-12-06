package X;

import android.view.View;

/* JADX INFO: renamed from: X.MsK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5588MsK implements Yak {
    public int A00;
    public Boolean A01;

    public int Ceh(View view, int i) {
        csz.A0n(view);
        Boolean boolValueOf = this.A01;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(ANS.A1R(view.getMeasuredHeight(), i - this.A00));
            this.A01 = boolValueOf;
        }
        return (boolValueOf.booleanValue() ? new C5591MsN(0.5625f) : iVH.A00).Ceh(view, i);
    }
}
