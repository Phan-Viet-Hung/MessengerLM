package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mk7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5228Mk7 {
    public View A00;
    public boolean A01;
    public final int A02;
    public final 1Qj A03;
    public final C4681MZi A04;
    public final Long A05;

    public C5228Mk7(Context context, C4681MZi c4681MZi, Function1 function1, long j) {
        18m.A1B(context, c4681MZi, function1);
        Long lValueOf = Long.valueOf(j);
        this.A04 = c4681MZi;
        this.A05 = lValueOf;
        int iA01 = AbstractC1601L6u.A01(context);
        this.A02 = iA01 * iA01;
        this.A03 = new 1Qj(context, new LBP(this, function1));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public static final void A00(MotionEvent motionEvent, View view, C5228Mk7 c5228Mk7) {
        boolean z;
        if (motionEvent.getActionMasked() == 1) {
            C4681MZi c4681MZi = c5228Mk7.A04;
            long downTime = motionEvent.getDownTime();
            Long l = c4681MZi.A01;
            z = l != null && l.longValue() == downTime;
        }
        c5228Mk7.A00 = view;
        try {
            1Qj r1 = c5228Mk7.A03;
            r1.onTouchEvent(motionEvent);
            c5228Mk7.A00 = null;
            if (z) {
                MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                r1.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        } catch (Throwable th) {
            c5228Mk7.A00 = null;
            throw th;
        }
    }

    @NeverInline
    public final boolean A01(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && this.A01) {
            this.A01 = false;
            return true;
        }
        A00(motionEvent, view, this);
        return true;
    }

    public C5228Mk7(Context context, C4681MZi c4681MZi, Function1 function1) {
        18m.A1A(context, c4681MZi, function1);
        this.A04 = c4681MZi;
        this.A05 = null;
        int iA01 = AbstractC1601L6u.A01(context);
        this.A02 = iA01 * iA01;
        this.A03 = new 1Qj(context, new LBP(this, function1));
    }
}
