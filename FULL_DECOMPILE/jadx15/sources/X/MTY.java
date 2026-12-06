package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTY {
    public static final boolean A00(1PO r3, Function1 function1, Function1 function2, float f, float f2) {
        boolean zA0L;
        int iA05 = AbstractC1601L6u.A05(r3);
        if (iA05 == 0) {
            zA0L = true;
        } else {
            if (iA05 != 1) {
                if (iA05 != 2) {
                    0sS.A0F("ImagineTrimmerControl", 002.A0N("Unexpected MotionEvent: ", r3));
                    return true;
                }
                function2.invoke(Float.valueOf(1Zw.A03(r3.A00().getRawX(), f, f2)));
                return true;
            }
            zA0L = 001.A0L();
        }
        function1.invoke(zA0L);
        return true;
    }
}
