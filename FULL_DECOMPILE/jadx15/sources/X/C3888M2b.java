package X;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: X.M2b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3888M2b extends U31 {
    public View A00;

    public void A03() {
        ClickableSpan[] clickableSpanArrA02;
        if (A02().length != 1 || (clickableSpanArrA02 = A02()) == null || clickableSpanArrA02.length <= 0 || clickableSpanArrA02[0] == null) {
            return;
        }
        ClickableSpan[] clickableSpanArrA03 = A02();
        ((clickableSpanArrA03 == null || clickableSpanArrA03.length <= 0) ? null : clickableSpanArrA03[0]).onClick(this.A00);
    }
}
