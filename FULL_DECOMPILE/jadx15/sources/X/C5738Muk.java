package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: X.Muk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5738Muk implements 5pK {
    public final /* synthetic */ 2Gk A00;
    public final /* synthetic */ L9P A01;

    public C5738Muk(2Gk r1, L9P l9p) {
        this.A00 = r1;
        this.A01 = l9p;
    }

    public B5E Eje(MotionEvent motionEvent, RecyclerView recyclerView) {
        View viewA06 = this.A00.A0D.A06("CanvasPromptInput");
        if (viewA06 == null || !viewA06.hasFocus()) {
            return B5E.A02;
        }
        this.A01.A06();
        return B5E.A04;
    }
}
