package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMF {
    public int A00;
    public int A01;
    public Long A02;
    public Function0 A03;
    public float A04;
    public float A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    public final boolean A00(MotionEvent motionEvent, View view, Function1 function1) {
        boolean z;
        boolean z2 = true;
        if (!view.canScrollVertically(-1)) {
            z = view.canScrollVertically(1);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A04 = motionEvent.getRawX();
            this.A05 = motionEvent.getRawY();
            this.A07 = false;
            this.A06 = false;
            Long l = this.A02;
            this.A08 = l == null || motionEvent.getEventTime() - l.longValue() > 100;
            if (z) {
                AbstractC1602L6v.A1D(view, true);
            }
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                float fA00 = ANR.A00(motionEvent.getRawX(), this.A04);
                float fA01 = ANR.A00(motionEvent.getRawY(), this.A05);
                if (!this.A07) {
                    float f = this.A01;
                    if (fA00 > f || fA01 > f) {
                        this.A07 = true;
                        if (z && fA00 <= fA01) {
                            z2 = false;
                        }
                        this.A06 = z2;
                        if (z2) {
                            AbstractC1602L6v.A1D(view, false);
                        } else {
                            Function0 function0 = this.A03;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    }
                }
            } else if (actionMasked == 5) {
                this.A08 = false;
                if (!this.A06) {
                    this.A07 = true;
                    this.A06 = true;
                    if (z) {
                        AbstractC1602L6v.A1D(view, false);
                    }
                }
            }
        } else if (this.A08 && !this.A07 && motionEvent.getEventTime() - motionEvent.getDownTime() < this.A00 && function1 != null) {
            function1.invoke(motionEvent);
        }
        return this.A06;
    }
}
