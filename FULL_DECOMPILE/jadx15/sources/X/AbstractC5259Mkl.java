package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mkl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5259Mkl {
    public static final void A00(1PS r20, C5110MhA c5110MhA, String str, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, float f, int i, int i2, int i3) {
        18m.A1B(r20, c5110MhA, function1);
        1Pz r1 = c5110MhA.A00;
        4zL r0 = r1.A00;
        if (r0 == null || r0.CJm() == null) {
            0sS.A0F("FeedbackContextualMenuHelper", "Can't find anchor handle view");
        } else {
            3l2.A01(r20, r1, new NP6(UTJ.A00(r20, function6, new NOY(str2, str3, str, function0, function1, function2, function3, function4, function5), f), c5110MhA, i3, i, i2, 1, false));
        }
    }

    public static final void A01(1PS r16, C5110MhA c5110MhA, Function0 function0, Function0 function1, Function0 function2) {
        A00(r16, c5110MhA, null, null, null, function0, function1, null, null, null, null, function2, 10.0f, 0, 0, 8388659);
    }

    public static final void A02(1PS r16, C5110MhA c5110MhA, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, int i2) {
        A00(r16, c5110MhA, null, null, null, function0, function1, function2, null, null, null, function3, 0.0f, i, i2, 8388661);
    }

    public static final void A03(1PS r13, C5110MhA c5110MhA, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i, int i2, int i3) {
        A00(r13, c5110MhA, null, null, null, function0, function1, function2, function3, function4, null, function5, 0.0f, i, i2, i3);
    }
}
