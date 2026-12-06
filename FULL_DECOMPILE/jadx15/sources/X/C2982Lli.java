package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lli, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2982Lli extends 1NX {
    public 7HS A00;
    public 7HS A01;
    public String A02;
    public Yoq A03;
    public boolean A04;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        r21.A09(1108979648, 0);
        try {
            boolean zA1b = AbstractC1603L6w.A1b(r21, this.A03);
            r21.A09(1108979649, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r21, C6568NMq.A01(r21, this, 70), new Object[]{this.A00, null});
            r21.A09(1108979650, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r21, C6568NMq.A01(r21, this, 71), new Object[]{this.A01, null});
            boolean z = this.A04;
            1Rt r9 = 20Y.A0C(Fv3.A0U(20Y.A02((Drawable) null, 2Jv.A07(20Y.A0e(20Y.A0O(1Rt.A02, Fv5.A0u()), z), this.A02))), z ? 1.0f : 0.3f);
            if (zA1b) {
                drawableA00 = drawableA01;
            }
            2JS r14 = 2JS.A04;
            2JR r15 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_CROP, null, arrayListA0z);
            return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, r15, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
