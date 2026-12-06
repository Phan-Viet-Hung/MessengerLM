package X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: X.MrH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5524MrH implements 5yA {
    public float A00;
    public float A01;
    public int A02;

    public boolean Ejf(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean zA1Q = 18m.A1Q(recyclerView, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
            this.A02 = AbstractC1601L6u.A01(recyclerView.getContext());
        } else if (actionMasked == 2) {
            float fA00 = ANR.A00(motionEvent.getX(), this.A00);
            float fA01 = ANR.A00(motionEvent.getY(), this.A01);
            float f = this.A02;
            if (fA00 > f || fA01 > f) {
                return zA1Q;
            }
        }
        return false;
    }

    public void F1E(boolean z) {
    }

    public void FCe(MotionEvent motionEvent, RecyclerView recyclerView) {
    }
}
