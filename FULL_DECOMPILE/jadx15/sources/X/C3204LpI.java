package X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3204LpI extends 1NX {
    public emx A00;

    public C3204LpI(emx emxVar) {
        csz.A0n(emxVar);
        this.A00 = emxVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        r12.A09(1268536913, 0);
        try {
            2Vu r3 = Fv5.A0H(r12, C6566NMo.A07(48));
            r12.A09(1268536914, 0);
            Function0 function0A11 = Fv3.A11(r12, C6557NMf.A02(r3, 46));
            emx emxVar = this.A00;
            boolean zA01 = 7Uc.A01(emxVar.A0F, 7V0.A0O, true);
            long j = C3526LuV.A06;
            return new C3526LuV(emxVar, zA01 ? 2H1.A0W(20Y.A02((Drawable) null, 1Rt.A02), Fv8.A0o()) : null, C6571NMt.A02(function0A11, r3, this, 2), false, false, false);
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
