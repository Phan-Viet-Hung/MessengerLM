package X;

import android.graphics.Color;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lfw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2625Lfw extends 1NX {
    public int A00;

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        int iAlpha = Color.alpha(this.A00);
        1G5 r4 = 7Br.A1D();
        C2349LaY c2349LaY = new C2349LaY(r4, 2);
        1Rt r5 = 2QR.A01(20Y.A0C(Fv4.A0S(1Rt.A02, 2J6.A0J()), iAlpha / 255.0f), L8W.A03(r4, 104));
        ArrayList arrayListA0z = 001.A0z();
        C2624Lfv c2624Lfv = new C2624Lfv();
        c2624Lfv.A00 = c2349LaY;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2624Lfv);
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
