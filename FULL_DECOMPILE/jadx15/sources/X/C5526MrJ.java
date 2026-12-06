package X;

import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MrJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5526MrJ implements 5yA {
    public static final DecelerateInterpolator A0B = new DecelerateInterpolator();
    public float A00;
    public float A01;
    public int A02;
    public RecyclerView A03;
    public Gww A04;
    public Float A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    private final void A00(MotionEvent motionEvent, RecyclerView recyclerView, boolean z) {
        boolean z2;
        Float f = this.A05;
        if (f != null) {
            A01(recyclerView, f.floatValue() - motionEvent.getRawY(), z);
        }
        if (z && this.A0A) {
            z2 = this.A04.A0C;
        }
        if (recyclerView.getTranslationY() != 0.0f) {
            recyclerView.animate().translationY(0.0f).setDuration(300L).setInterpolator(A0B).start();
        }
        this.A05 = null;
        this.A09 = false;
        this.A02 = 0;
        this.A03 = null;
        A02(false);
        if (z2) {
            this.A07.invoke();
        }
        this.A04.A00();
    }

    private final void A01(RecyclerView recyclerView, float f, boolean z) {
        float f2;
        Gww gww = this.A04;
        gww.A04.A00(new AYV(f < 0.0f ? 4 : 0));
        float f3 = f;
        if (f < 0.0f) {
            f3 = 0.0f;
        }
        float f4 = this.A01;
        float f5 = this.A00;
        if (f4 <= 0.0f) {
            f2 = 0.0f;
        } else {
            float f6 = f3 - (16.0f * f4);
            if (f6 < 0.0f) {
                f6 = 0.0f;
            }
            if (f5 < 1.0f) {
                f5 = 1.0f;
            }
            f2 = f6 / (f5 * f4);
        }
        gww.A01(recyclerView, MD8.A02, f2, z);
        recyclerView.setTranslationY(-(0.4f * f3));
        A02(002.A0p((f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))));
        float f7 = -f;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        int iA01 = 20T.A01(f7);
        int i = iA01 - this.A02;
        if (i != 0) {
            recyclerView.scrollBy(0, -i);
        }
        this.A02 = iA01;
    }

    private final void A02(boolean z) {
        if (this.A0A != z) {
            this.A0A = z;
            18l.A1V(z, this.A08);
        }
    }

    public boolean Ejf(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean zA1Q = 18m.A1Q(recyclerView, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        Float fValueOf = null;
        if (actionMasked == 0) {
            this.A03 = recyclerView;
            AbstractC1600L6t.A1O(recyclerView);
            recyclerView.setTranslationY(0.0f);
            this.A05 = 18m.A1b(this.A06) ? Float.valueOf(motionEvent.getRawY()) : null;
            this.A09 = false;
            this.A02 = 0;
            A02(false);
            this.A04.A00();
            return false;
        }
        if (actionMasked != zA1Q) {
            if (actionMasked == 2) {
                if (this.A09 || 18m.A1b(this.A06)) {
                    Float f = this.A05;
                    if (f != null) {
                        float fFloatValue = f.floatValue() - motionEvent.getRawY();
                        if (!this.A09 && fFloatValue <= 0.0f) {
                            return false;
                        }
                        this.A09 = zA1Q;
                        A01(recyclerView, fFloatValue, zA1Q);
                        return zA1Q;
                    }
                    fValueOf = Float.valueOf(motionEvent.getRawY());
                }
                this.A05 = fValueOf;
                return false;
            }
            if (actionMasked != 3) {
                return this.A09;
            }
        }
        this.A05 = null;
        this.A09 = false;
        this.A02 = 0;
        this.A03 = null;
        A02(false);
        return false;
    }

    public void F1E(boolean z) {
        if (z) {
            RecyclerView recyclerView = this.A03;
            if (recyclerView != null && recyclerView.getTranslationY() != 0.0f) {
                recyclerView.animate().translationY(0.0f).setDuration(300L).setInterpolator(A0B).start();
            }
            this.A04.A00();
            this.A05 = null;
            this.A09 = false;
            this.A02 = 0;
            this.A03 = null;
            A02(false);
        }
    }

    public void FCe(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean zA1Q = 18m.A1Q(recyclerView, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == zA1Q) {
            A00(motionEvent, recyclerView, zA1Q);
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                A00(motionEvent, recyclerView, false);
            }
        } else {
            Float f = this.A05;
            if (f != null) {
                A01(recyclerView, f.floatValue() - motionEvent.getRawY(), zA1Q);
            }
        }
    }
}
