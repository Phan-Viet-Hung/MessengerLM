package X;

import android.view.MotionEvent;
import android.view.View;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mdw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4926Mdw {
    public static Lf4 A00(1Jx r5, 1PS r6, VjA vjA, boolean z) {
        Tlf tlf = new Tlf();
        Lf4 lf4 = new Lf4(tlf, r6, 0);
        lf4.A03 = new String[]{"backgroundProp", "content"};
        BitSet bitSetA12 = Fv5.A12();
        lf4.A02 = bitSetA12;
        lf4.A01 = tlf;
        lf4.A00 = r6;
        bitSetA12.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        tlf.A00 = Fv7.A0O(r5);
        BitSet bitSet = lf4.A02;
        bitSet.set(1);
        lf4.A01.A01 = vjA;
        bitSet.set(0);
        lf4.A1y(z);
        if (vjA instanceof VFo) {
            Tx5 tx5 = (VFo) vjA;
            String string = tx5.A05;
            if (string == null) {
                string = Integer.toString(tx5.A03.BH7());
                tx5.A05 = string;
            }
            lf4.A1p(string);
        }
        return lf4;
    }

    public static boolean A01(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i = iArr[0];
        if (i <= rawX && rawX <= i + view.getWidth()) {
            int i2 = iArr[1];
            if (i2 <= rawY && rawY <= i2 + view.getHeight()) {
                return true;
            }
        }
        return false;
    }
}
