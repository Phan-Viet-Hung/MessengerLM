package X;

import android.app.Activity;
import android.view.View;

/* JADX INFO: renamed from: X.Mre, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5546Mre implements Vfq {
    public final /* synthetic */ Integer A00;

    public C5546Mre(Integer num) {
        this.A00 = num;
    }

    public final void FW2(Activity activity) {
        int i;
        View viewA04 = HqA.A04(activity);
        if (viewA04 == null || !viewA04.isAttachedToWindow()) {
            return;
        }
        int iIntValue = this.A00.intValue();
        if (iIntValue != 0) {
            i = 2132019480;
            if (iIntValue != 1) {
                i = 2132019478;
            }
        } else {
            i = 2132019479;
        }
        try {
            new MZE().A00(null, viewA04, new NOZ(activity.getString(i), (iIntValue == 0 || iIntValue == 1) ? null : EnumC4097MBr.Error, 4));
        } catch (Throwable th) {
            04M.A00(th);
        }
    }
}
