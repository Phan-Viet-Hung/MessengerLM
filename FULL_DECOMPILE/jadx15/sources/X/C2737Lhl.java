package X;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lhl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2737Lhl extends 1NX {
    public int A00;
    public emx A01;
    public Function0 A02;

    public 1Jx render(2Gk r26) {
        2JS r15 = Fv3.A0r(r26, 0);
        1S9 r11 = Fv5.A0t();
        1Rt r10 = C6610NOh.A00(1Rt.A02, this, 44);
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A01;
        1PS r8 = r26.A0D;
        C4850Mch c4850Mch = emxVar.A0O;
        long jA0G = 2J6.A0G();
        1js r3 = 1js.A1R;
        Context context = c4850Mch.A00;
        1k9 r2 = 1k7.A02;
        1Jx r0 = C5329MmZ.A01(emxVar, r8, AbstractC1604L6x.A0b(context, r3, r2), null, 2132476545, jA0G, jA0G).A02;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        arrayListA0z.add(8hY.A0e(r26, 2ZT.A0I(r26, this.A00), r2.A04(c4850Mch.A00, r3), 2J6.A03()));
        return new 2JV(r10, r11, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
