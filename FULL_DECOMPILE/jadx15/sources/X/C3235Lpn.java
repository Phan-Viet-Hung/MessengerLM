package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lpn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3235Lpn extends 1NX {
    public final Function0 A00;
    public final Function0 A01;

    public C3235Lpn(Function0 function0, Function0 function1) {
        this.A01 = function0;
        this.A00 = function1;
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        r5.A09(-592049067, 0);
        try {
            2Vu r3 = 2Vk.A01(r5, L75.A04(121), 1OA.A00);
            return 2lr.A03(C6616NOn.A02(r3, this, 108), C6616NOn.A02(r3, this, 109), Fv8.A1W(r5, r3));
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
