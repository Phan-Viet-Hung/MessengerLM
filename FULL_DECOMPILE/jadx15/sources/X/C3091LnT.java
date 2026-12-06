package X;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LnT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3091LnT extends 1NX {
    public long A00;
    public 1Rt A01;
    public String A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r9) {
        csz.A0q(r9, 0);
        r9.A09(610503267, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r9, C6556NMe.A02(r9, 136), new Object[]{Unit.INSTANCE});
            if (this.A04.isEmpty()) {
                return AbstractC1600L6t.A0P();
            }
            return new C3353Lrh(this.A01, null, this.A05, C6571NMt.A02(r9, drawableA00, this, 112), this.A00);
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
    }
}
