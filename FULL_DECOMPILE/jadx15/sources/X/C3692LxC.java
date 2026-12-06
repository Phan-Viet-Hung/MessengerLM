package X;

import android.graphics.PointF;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3692LxC extends 579 {
    public static final 1Rc A04 = new 1Rc(1SN.A00, C5894MxH.A00, (Function1) null, 3, true);
    public PointF A00;
    public PointF A01;
    public float[] A02;
    public int[] A03;

    public /* synthetic */ C3692LxC(float[] fArr, int[] iArr, int i) {
        fArr = (i & 2) != 0 ? null : fArr;
        PointF pointF = new PointF(0.0f, 0.0f);
        PointF pointF2 = new PointF(0.0f, 1.0f);
        csz.A0n(iArr);
        this.A03 = iArr;
        this.A02 = fArr;
        this.A01 = pointF;
        this.A00 = pointF2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 2L5 A08(2Ks r9) {
        csz.A0q(r9, 0);
        return AbstractC1600L6t.A0Q(Fv7.A0W(1Rt.A02), new 1RY(0, 0), new 1RG(A04, C1655L8w.A01(31), C6612NOj.A03(this, 166), r9.A0B()));
    }
}
