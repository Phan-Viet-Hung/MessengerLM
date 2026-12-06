package X;

import android.view.View;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M4i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3918M4i extends AbstractC1702LAs {
    public final C3978M7b A00;
    public final /* synthetic */ C3921M4l A01;

    public C3918M4i(C3921M4l c3921M4l, C3978M7b c3978M7b) {
        this.A01 = c3921M4l;
        super.A00 = ((N1W) c3921M4l).A01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3978M7b;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Hf3 hf3;
        AoM aoMA00 = AoL.A00(0Rv.A0Q);
        C3978M7b c3978M7b = this.A00;
        aoMA00.A09("url", c3978M7b.A02);
        aoMA00.A03();
        C3921M4l c3921M4l = this.A01;
        C5309Mm7 c5309Mm7 = c3921M4l.A02;
        String strA00 = C5309Mm7.A00(Hq8.class, c5309Mm7);
        java.util.Map map = c5309Mm7.A00;
        Iterator itA17 = 001.A17(map);
        do {
            hf3 = null;
            if (!itA17.hasNext()) {
                break;
            }
        } while (!Fv9.A1X(Hq8.class, itA17));
        Iterator itA01 = C5309Mm7.A01(Hf3.class, strA00, map, c5309Mm7);
        while (itA01.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA01);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(Hf3.class, r0)) {
                hf3 = (Hf3) (value instanceof Hf3 ? value : null);
                break;
            }
        }
        if (!c3978M7b.A03 && hf3 != null) {
            String str = c3978M7b.A02;
            csz.A0n(str);
            Gq7 gq7 = hf3.A00;
            2QH r1 = Gq7.A0g;
            NSR nsr = gq7.A0P;
            if (nsr != null && nsr.EjA(str)) {
                return;
            }
        }
        C5219Mjx.A00.A01(c3921M4l.A00, c3921M4l.A01, 0Rv.A0Y, c3978M7b.A02, c5309Mm7);
    }
}
