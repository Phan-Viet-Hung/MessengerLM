package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MqG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC5461MqG implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C1791LFi A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public ViewTreeObserverOnGlobalLayoutListenerC5461MqG(View view, C1791LFi c1791LFi, boolean z, boolean z2) {
        this.A00 = view;
        this.A01 = c1791LFi;
        this.A03 = z;
        this.A02 = z2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0030  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z;
        View view = this.A00;
        C1791LFi c1791LFi = this.A01;
        CallerContext callerContext = C1791LFi.A0x;
        Rect rect = c1791LFi.A0X;
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getHeight();
        boolean z2 = true;
        boolean zA0p = 002.A0p(((height - rect.bottom) > (((double) height) * 0.15d) ? 1 : ((height - rect.bottom) == (((double) height) * 0.15d) ? 0 : -1)));
        StatusComposerViewModel statusComposerViewModelA06 = C1791LFi.A06(c1791LFi);
        boolean z3 = statusComposerViewModelA06.A0V;
        if (!z3) {
            z = zA0p;
        }
        if (statusComposerViewModelA06.A0Z != zA0p || z3 != z) {
            statusComposerViewModelA06.A0Z = zA0p;
            statusComposerViewModelA06.A0V = z;
            Yoq yoq = statusComposerViewModelA06.A0u;
            C2519LdU c2519LdU = (C2519LdU) yoq.getValue();
            boolean z4 = c2519LdU.A0T;
            boolean z5 = c2519LdU.A0P;
            String str = c2519LdU.A06;
            boolean z6 = c2519LdU.A0M;
            boolean z7 = c2519LdU.A0e;
            boolean z8 = c2519LdU.A0S;
            boolean z9 = c2519LdU.A0Q;
            boolean z10 = c2519LdU.A0U;
            boolean z11 = c2519LdU.A0I;
            boolean z12 = c2519LdU.A0N;
            boolean z13 = c2519LdU.A0V;
            boolean z14 = c2519LdU.A0R;
            boolean z15 = c2519LdU.A0L;
            boolean z16 = c2519LdU.A0D;
            boolean z17 = c2519LdU.A0H;
            boolean z18 = c2519LdU.A0F;
            boolean z19 = c2519LdU.A0G;
            boolean z20 = c2519LdU.A0B;
            boolean z21 = c2519LdU.A0O;
            boolean z22 = c2519LdU.A0C;
            Integer num = c2519LdU.A05;
            boolean z23 = c2519LdU.A0W;
            List list = c2519LdU.A09;
            List list2 = c2519LdU.A08;
            int i = c2519LdU.A00;
            int i2 = c2519LdU.A01;
            int i3 = c2519LdU.A02;
            boolean z24 = c2519LdU.A0J;
            boolean z25 = c2519LdU.A0b;
            boolean z26 = c2519LdU.A0a;
            boolean z27 = c2519LdU.A0c;
            boolean z28 = c2519LdU.A0f;
            boolean z29 = c2519LdU.A0g;
            boolean z30 = c2519LdU.A0h;
            boolean z31 = c2519LdU.A0d;
            boolean z32 = c2519LdU.A0Y;
            boolean z33 = c2519LdU.A0X;
            AudienceType audienceType = c2519LdU.A03;
            C2379Lb2 c2379Lb2 = c2519LdU.A04;
            String str2 = c2519LdU.A07;
            boolean z34 = c2519LdU.A0Z;
            List list3 = c2519LdU.A0A;
            csz.A0f(str);
            AbstractC1603L6w.A1Q(num, list, list2, audienceType, list3);
            Dhg.A1K(yoq, (Object) null, new C2519LdU(audienceType, c2379Lb2, num, str, str2, list, list2, list3, i, i2, i3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, zA0p, z, z16, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, z30, z31, z32, z33, z34));
            if (zA0p) {
                5Jf r0 = statusComposerViewModelA06.A0N;
                if (r0 != null) {
                    r0.AUe((CancellationException) null);
                }
                StatusComposerViewModel.A07(statusComposerViewModelA06);
            }
        }
        MYX myx = c1791LFi.A0o;
        if (zA0p) {
            MLB mlb = myx.A02;
            if (mlb != null) {
                Runnable runnable = mlb.A00;
                if (runnable != null) {
                    19I.A06(c1791LFi.A0Z).A04(runnable);
                }
                mlb.A00 = null;
            }
        } else {
            MLB mlb2 = myx.A02;
            if (mlb2 != null && mlb2.A00 == null) {
                NAZ naz = new NAZ(mlb2, c1791LFi);
                mlb2.A00 = naz;
                19I.A06(c1791LFi.A0Z).A07(naz, 350L);
            }
        }
        if (C1791LFi.A06(c1791LFi).A0r.getValue() == MBL.IDLE && myx.A03 != 0Rv.A01) {
            z2 = false;
        }
        if (this.A03) {
            if (!z2 && c1791LFi.A0P && !zA0p) {
                boolean z35 = this.A02;
                C1791LFi.A0N(c1791LFi);
                RunnableC6299NAa runnableC6299NAa = new RunnableC6299NAa(c1791LFi, z35);
                c1791LFi.A0E = runnableC6299NAa;
                19I.A06(c1791LFi.A0Z).A07(runnableC6299NAa, 350L);
            } else if (!c1791LFi.A0P && zA0p) {
                c1791LFi.A0M = false;
                C1791LFi.A0N(c1791LFi);
            }
        }
        c1791LFi.A0P = zA0p;
    }
}
