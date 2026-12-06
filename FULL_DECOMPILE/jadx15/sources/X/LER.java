package X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LER extends AbstractC5522MrF {
    public int A00;
    public int A01;
    public final /* synthetic */ C5737Muj A02;

    public LER(C5737Muj c5737Muj) {
        this.A02 = c5737Muj;
    }

    public boolean Ejf(MotionEvent motionEvent, RecyclerView recyclerView) {
        csz.A0q(motionEvent, 1);
        if (motionEvent.getAction() == 1) {
            C5737Muj c5737Muj = this.A02;
            int iFindPointerIndex = motionEvent.findPointerIndex(c5737Muj.A02);
            if (iFindPointerIndex >= 0) {
                this.A00 = c5737Muj.A00 - 1Ok.A00(motionEvent.getX(iFindPointerIndex));
                this.A01 = c5737Muj.A01 - 1Ok.A00(motionEvent.getY(iFindPointerIndex));
            }
        }
        return false;
    }
}
