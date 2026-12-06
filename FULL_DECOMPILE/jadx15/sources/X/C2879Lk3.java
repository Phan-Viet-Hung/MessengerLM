package X;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lk3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2879Lk3 extends 1NX {
    public RectF A00;
    public 1Rt A01;
    public List A02;
    public Function1 A03;

    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    public 1Jx render(2Gk r21) {
        boolean z;
        int i;
        csz.A0q(r21, 0);
        int iA06 = AbstractC5346Mmq.A06(r21, MGY.A0C, null);
        1Rt r10 = 2QL.A0U(Fv7.A0W(1Rt.A02), 2ZX.A03).A00(this.A01);
        ArrayList arrayListA0z = 001.A0z();
        for (RectF rectF : this.A02) {
            RectF rectF2 = this.A00;
            if (rectF2 != null) {
                csz.A0q(rectF, 0);
                if (rectF.left == rectF2.left && rectF.top == rectF2.top && rectF.right == rectF2.right) {
                    float f = rectF.bottom;
                    float f2 = rectF2.bottom;
                    z = true;
                    i = 255;
                    if (f != f2) {
                        z = false;
                        i = 153;
                    }
                } else {
                    z = false;
                    i = 153;
                }
            } else {
                z = false;
                i = 153;
            }
            C6570NMs c6570NMsA00 = C6570NMs.A00(rectF, this, 7);
            csz.A0q(rectF, 0);
            C2961LlN c2961LlN = new C2961LlN();
            c2961LlN.A02 = rectF;
            c2961LlN.A00 = iA06;
            c2961LlN.A01 = i;
            c2961LlN.A04 = z;
            c2961LlN.A03 = c6570NMsA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2961LlN);
        }
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
