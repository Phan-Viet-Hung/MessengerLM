package X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MrI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5525MrI implements 5yA {
    public Function0 A00;
    public Function0 A01;
    public float A02;
    public float A03;
    public int A04;
    public boolean A05;
    public boolean A06;

    private final void A00(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            this.A05 = false;
            if (this.A06) {
                this.A01.invoke();
                return;
            }
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.A05 = false;
                return;
            } else if (actionMasked != 5) {
                return;
            }
        } else if (ANR.A00(motionEvent.getX(), this.A02) <= this.A04 && ANR.A00(motionEvent.getY(), this.A03) <= this.A04) {
            return;
        }
        this.A06 = false;
    }

    public boolean Ejf(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean zA1Q = 18m.A1Q(recyclerView, motionEvent);
        if (motionEvent.getActionMasked() != 0) {
            if (!this.A05) {
                return false;
            }
            A00(motionEvent);
            return zA1Q;
        }
        this.A05 = 18m.A1b(this.A00);
        this.A06 = zA1Q;
        this.A02 = motionEvent.getX();
        this.A03 = motionEvent.getY();
        this.A04 = AbstractC1601L6u.A01(recyclerView.getContext());
        return this.A05;
    }

    public void F1E(boolean z) {
    }

    public void FCe(MotionEvent motionEvent, RecyclerView recyclerView) {
        csz.A0o(motionEvent);
        if (motionEvent.getActionMasked() != 0) {
            A00(motionEvent);
        }
    }
}
