package X;

import android.view.Choreographer;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mpm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ChoreographerFrameCallbackC5431Mpm implements Choreographer.FrameCallback {
    public volatile C4730Mai A00;

    public ChoreographerFrameCallbackC5431Mpm() {
        QJa qJa = QJa.A00;
        C4730Mai c4730Mai = new C4730Mai();
        c4730Mai.A00 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c4730Mai;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
    }
}
