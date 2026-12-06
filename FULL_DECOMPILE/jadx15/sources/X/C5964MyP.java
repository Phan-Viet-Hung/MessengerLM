package X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: X.MyP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5964MyP implements 4Yc {
    public final /* synthetic */ C4681MZi A00;

    public C5964MyP(C4681MZi c4681MZi) {
        this.A00 = c4681MZi;
    }

    public final void FCW(ClickableSpan clickableSpan, MotionEvent motionEvent, View view) {
        csz.A0o(motionEvent);
        if (clickableSpan == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        this.A00.A01 = Long.valueOf(motionEvent.getDownTime());
    }
}
