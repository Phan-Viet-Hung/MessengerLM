package X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC1 implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$focusTextInputAfterLayout$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C1791LFi A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public NC1(C1791LFi c1791LFi, int i, int i2, int i3, boolean z, boolean z2) {
        this.A00 = i;
        this.A03 = c1791LFi;
        this.A02 = i2;
        this.A04 = z;
        this.A05 = z2;
        this.A01 = i3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[PHI: r7 r9
      0x0075: PHI (r7v2 int) = (r7v1 int), (r7v1 int), (r7v3 int) binds: [B:24:0x0054, B:28:0x0060, B:37:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r9v2 boolean) = (r9v1 boolean), (r9v1 boolean), (r9v0 boolean) binds: [B:24:0x0054, B:28:0x0060, B:37:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        int i;
        boolean z;
        LithoView lithoView;
        int i2 = this.A00;
        C1791LFi c1791LFi = this.A03;
        CallerContext callerContext = C1791LFi.A0x;
        MYX myx = c1791LFi.A0o;
        if (i2 == myx.A00) {
            int i3 = this.A02;
            boolean z2 = this.A04;
            1Pz r4 = C1791LFi.A02(c1791LFi);
            if (r4 != null) {
                LithoView lithoView2 = c1791LFi.A08;
                if (lithoView2 == null) {
                    csz.A0x("lithoView");
                    throw 0S4.createAndThrow();
                }
                View viewFindFocus = lithoView2.findFocus();
                LithoView lithoView3 = c1791LFi.A08;
                if (lithoView3 == null) {
                    csz.A0x("lithoView");
                    throw 0S4.createAndThrow();
                }
                APp.A09(lithoView3.A0B, r4);
                LithoView lithoView4 = c1791LFi.A08;
                if (lithoView4 == null) {
                    csz.A0x("lithoView");
                    throw 0S4.createAndThrow();
                }
                View viewFindFocus2 = lithoView4.findFocus();
                if (viewFindFocus2 == null || viewFindFocus2 == viewFindFocus) {
                    if (z2) {
                        i3++;
                        if (viewFindFocus2 == null) {
                            i3 = 0;
                            if (viewFindFocus2 != null) {
                            }
                        }
                    } else {
                        i3 = 0;
                        if (viewFindFocus2 != null) {
                        }
                    }
                    i = this.A01 + 1;
                    if (i < 12) {
                        z = this.A05;
                        lithoView = c1791LFi.A08;
                        if (lithoView == null) {
                            Fv3.A18();
                            throw 0S4.createAndThrow();
                        }
                        lithoView.postDelayed(new NC1(c1791LFi, i2, i3, i, z2, z), 50L);
                        return;
                    }
                } else {
                    i3 = 1;
                    z2 = true;
                }
                C1791LFi.A0W(c1791LFi);
                if (i3 >= 2) {
                    i = this.A01 + 1;
                    if (i < 12) {
                        z = this.A05;
                        lithoView = c1791LFi.A08;
                        if (lithoView == null) {
                            Fv3.A18();
                            throw 0S4.createAndThrow();
                        }
                        lithoView.postDelayed(new NC1(c1791LFi, i2, i3, i, z2, z), 50L);
                        return;
                    }
                } else {
                    i = this.A01 + 1;
                    if (i < 12) {
                        z = this.A05;
                        lithoView = c1791LFi.A08;
                        if (lithoView == null) {
                            Fv3.A18();
                            throw 0S4.createAndThrow();
                        }
                        lithoView.postDelayed(new NC1(c1791LFi, i2, i3, i, z2, z), 50L);
                        return;
                    }
                }
            } else if (i3 >= 2 || (this.A05 && !AbstractC1602L6v.A0j(c1791LFi).A0K)) {
                i = this.A01 + 1;
                if (i < 12) {
                    z = this.A05;
                    lithoView = c1791LFi.A08;
                    if (lithoView == null) {
                        Fv3.A18();
                        throw 0S4.createAndThrow();
                    }
                    lithoView.postDelayed(new NC1(c1791LFi, i2, i3, i, z2, z), 50L);
                    return;
                }
            }
            if (this.A05) {
                myx.A03 = 0Rv.A00;
            }
        }
    }
}
