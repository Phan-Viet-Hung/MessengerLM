package X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: X.MyN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5962MyN implements 4Yc {
    /* JADX WARN: Multi-variable type inference failed */
    public void FCW(ClickableSpan clickableSpan, MotionEvent motionEvent, View view) {
        AbstractC3868M1a abstractC3868M1a;
        csz.A0o(motionEvent);
        csz.A0f(view);
        if (!(clickableSpan instanceof AbstractC3868M1a) || (abstractC3868M1a = (AbstractC3868M1a) clickableSpan) == null) {
            return;
        }
        abstractC3868M1a.A00(view, motionEvent);
    }
}
