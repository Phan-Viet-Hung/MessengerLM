package X;

import android.view.Choreographer;
import android.view.View;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* JADX INFO: renamed from: X.Mpn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ChoreographerFrameCallbackC5432Mpn implements Choreographer.FrameCallback {
    public int A00;
    public final /* synthetic */ Choreographer A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ S5Q A03;
    public final /* synthetic */ RFM A04;
    public final /* synthetic */ PlayerOrigin A05;
    public final /* synthetic */ String A06;

    public ChoreographerFrameCallbackC5432Mpn(Choreographer choreographer, 19I r2, S5Q s5q, RFM rfm, PlayerOrigin playerOrigin, String str) {
        this.A04 = rfm;
        this.A03 = s5q;
        this.A06 = str;
        this.A05 = playerOrigin;
        this.A01 = choreographer;
        this.A02 = r2;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        int iDST;
        RFM rfm = this.A04;
        2np r2 = rfm.A0A;
        if (Fv3.A0u(r2) == this) {
            View view = (View) rfm.A0P.get();
            if (view == null || !view.isAttachedToWindow()) {
                int i = this.A00 + 1;
                this.A00 = i;
                if (i > 30) {
                    r2.A00();
                    return;
                }
            } else {
                this.A00 = 0;
            }
            S5Q s5q = this.A03;
            Integer num = s5q.A04;
            Integer num2 = 0Rv.A0C;
            if (num == num2) {
                19I r1 = this.A02;
                RBw rBw = Qqs.A0s;
                Aju ajuA0A = ((AaG) 19I.A0F(r1)).A0A(this.A05, this.A06);
                if (ajuA0A != null && (iDST = ajuA0A.DST()) > 0) {
                    AbstractC1600L6t.A1T(rfm.A05, ajuA0A.BRt());
                    float fA02 = 1Zw.A02(1.0f - (ajuA0A.BRt() / iDST));
                    if (s5q.A0H && s5q.A04 == num2) {
                        Fv4.A1G(s5q.A02, 1Zw.A02(fA02));
                    }
                }
            }
            this.A01.postFrameCallback(this);
        }
    }
}
