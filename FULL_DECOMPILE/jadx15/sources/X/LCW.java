package X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCW extends 0Lv {
    public View A00;
    public int[] A01;
    public float A02;
    public Float A03;

    public 0Rr A0B(0Rr r5, 0R4 r6) {
        boolean zA1S = 18m.A1S(r6, r5);
        Float f = this.A03;
        if ((r6.A00.A07() & 8) != 0 && f != null) {
            float fFloatValue = f.floatValue();
            View view = this.A00;
            int[] iArr = this.A01;
            view.getLocationOnScreen(iArr);
            float f2 = iArr[zA1S ? 1 : 0];
            View view2 = this.A00;
            float translationY = fFloatValue - (f2 - view2.getTranslationY());
            this.A02 = translationY;
            view2.setTranslationY(translationY);
        }
        return r5;
    }

    public 0OP A0C(0OP r6, List list) {
        Object next;
        csz.A0n(r6);
        csz.A0o(list);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while ((((0R4) next).A00.A07() & 8) == 0);
        0R4 r4 = (0R4) next;
        if (r4 != null) {
            this.A00.setTranslationY(this.A02 * (1.0f - r4.A00.A06()));
        }
        return r6;
    }

    public void A0D(0R4 r3) {
        csz.A0n(r3);
        if ((r3.A00.A07() & 8) != 0) {
            this.A00.setTranslationY(0.0f);
            this.A03 = null;
            this.A02 = 0.0f;
        }
    }

    public void A0E(0R4 r3) {
        csz.A0n(r3);
        if ((r3.A00.A07() & 8) != 0) {
            View view = this.A00;
            int[] iArr = this.A01;
            view.getLocationOnScreen(iArr);
            this.A03 = Float.valueOf(iArr[1]);
        }
    }
}
