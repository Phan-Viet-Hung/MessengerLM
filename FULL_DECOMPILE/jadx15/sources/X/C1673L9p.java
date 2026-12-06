package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.L9p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1673L9p extends AnimatorListenerAdapter {
    public final /* synthetic */ float A00;
    public final /* synthetic */ 0J1 A01;
    public final /* synthetic */ 1PX A02;
    public final /* synthetic */ 1PX A03;
    public final /* synthetic */ 2np A04;
    public final /* synthetic */ 2np A05;
    public final /* synthetic */ 2Vu A06;
    public final /* synthetic */ 2Vu A07;
    public final /* synthetic */ C3241Lpt A08;

    public C1673L9p(0J1 r1, 1PX r2, 1PX r3, 2np r4, 2np r5, 2Vu r6, 2Vu r7, C3241Lpt c3241Lpt, float f) {
        this.A04 = r4;
        this.A05 = r5;
        this.A01 = r1;
        this.A02 = r2;
        this.A03 = r3;
        this.A00 = f;
        this.A06 = r6;
        this.A07 = r7;
        this.A08 = c3241Lpt;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        2Vu r1;
        int i;
        this.A04.A02();
        this.A05.A03(Long.valueOf(this.A01.now()));
        1PX r3 = this.A02;
        float fA05 = AbstractC1602L6v.A05(r3);
        1PX r2 = this.A03;
        float fA06 = AbstractC1602L6v.A05(r2);
        Float fValueOf = Float.valueOf(this.A00);
        if (fA05 < fA06) {
            r3.A00(fValueOf);
            r1 = this.A06;
            i = 114;
        } else {
            r2.A00(fValueOf);
            r1 = this.A07;
            i = 115;
        }
        L82.A02(r1, i);
        Function0 function0 = this.A08.A01;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
