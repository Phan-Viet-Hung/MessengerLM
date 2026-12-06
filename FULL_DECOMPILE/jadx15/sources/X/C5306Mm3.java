package X;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mm3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5306Mm3 {
    public float A00;
    public float A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public Long A06;
    public Long A07;
    public Long A08;
    public Function0 A09;
    public Function0 A0A;
    public boolean A0B;
    public final int A0C;
    public final 1Qj A0D;
    public final C4681MZi A0E;
    public final Long A0F;
    public final boolean A0G;
    public final Handler A0H;
    public final Runnable A0I;
    public final Function0 A0J;

    public C5306Mm3(Context context, C4681MZi c4681MZi, Long l, Function0 function0, boolean z) {
        this.A0E = c4681MZi;
        this.A0F = l;
        this.A0G = z;
        this.A0J = function0;
        this.A0H = 001.A07();
        int iA01 = AbstractC1601L6u.A01(context);
        this.A0C = iA01 * iA01;
        this.A02 = 3;
        this.A0I = new N8Q(this);
        this.A0D = new 1Qj(context, new W12(this, 3));
    }

    public static final void A00(C5306Mm3 c5306Mm3) {
        c5306Mm3.A0H.removeCallbacks(c5306Mm3.A0I);
        c5306Mm3.A07 = null;
        c5306Mm3.A08 = null;
        Function0 function0 = c5306Mm3.A0A;
        c5306Mm3.A09 = null;
        c5306Mm3.A0A = null;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void A01(C5306Mm3 c5306Mm3, long j) {
        Long l;
        if (c5306Mm3.A0F == null || ((l = c5306Mm3.A07) != null && l.longValue() == j)) {
            c5306Mm3.A0H.removeCallbacks(c5306Mm3.A0I);
            c5306Mm3.A07 = null;
            c5306Mm3.A08 = null;
            Function0 function0 = c5306Mm3.A09;
            Function0 function1 = c5306Mm3.A0A;
            c5306Mm3.A09 = null;
            c5306Mm3.A0A = null;
            if (c5306Mm3.A0E.A00(j)) {
                if (function1 != null) {
                    function1.invoke();
                }
            } else {
                if (function0 == null && (function0 = c5306Mm3.A0J) == null) {
                    return;
                }
                function0.invoke();
            }
        }
    }

    public static final void A02(C5306Mm3 c5306Mm3, long j, long j2) {
        Long l = c5306Mm3.A0F;
        if (l == null) {
            A01(c5306Mm3, j);
            return;
        }
        Handler handler = c5306Mm3.A0H;
        Runnable runnable = c5306Mm3.A0I;
        handler.removeCallbacks(runnable);
        c5306Mm3.A07 = Long.valueOf(j);
        c5306Mm3.A08 = Long.valueOf(j2);
        handler.postDelayed(runnable, l.longValue());
    }

    public final void A03() {
        this.A0B = false;
        this.A06 = null;
        A00(this);
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        this.A0D.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public final boolean A04(MotionEvent motionEvent) {
        boolean z;
        if (this.A0B && this.A03 == motionEvent.getDownTime() && this.A04 == motionEvent.getEventTime()) {
            z = this.A02 == motionEvent.getAction();
        }
        this.A0B = false;
        if (!z) {
            if (motionEvent.getActionMasked() == 0) {
                long downTime = motionEvent.getDownTime();
                this.A05 = downTime;
                if (this.A0G) {
                    this.A0E.A01 = Long.valueOf(downTime);
                }
            }
            this.A0D.onTouchEvent(motionEvent);
        }
        return true;
    }

    public C5306Mm3(Context context, C4681MZi c4681MZi, Function0 function0) {
        this(context, c4681MZi, null, function0, 18m.A1U(context, c4681MZi));
    }
}
