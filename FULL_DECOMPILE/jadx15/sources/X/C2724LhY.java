package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2724LhY extends 1NX {
    public C6403NEb A00;
    public List A01;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        List list = this.A01;
        if (list.size() < 2) {
            C4805Mbw c4805Mbw = (C4805Mbw) QJb.A0y(list);
            Uri uri = c4805Mbw != null ? c4805Mbw.A00 : null;
            C6403NEb c6403NEb = this.A00;
            20X r1 = 1Rt.A02;
            csz.A0f(c6403NEb);
            C2897LkL c2897LkL = new C2897LkL();
            c2897LkL.A01 = uri;
            c2897LkL.A00 = 40;
            c2897LkL.A03 = c6403NEb;
            c2897LkL.A02 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2897LkL;
        }
        20X r8 = 1Rt.A02;
        1Rt r9 = Fv7.A0U(r8);
        ArrayList arrayListA0z = 001.A0z();
        Uri uri2 = ((C4805Mbw) list.get(0)).A00;
        C6403NEb c6403NEb2 = this.A00;
        csz.A0f(c6403NEb2);
        C2897LkL c2897LkL2 = new C2897LkL();
        c2897LkL2.A01 = uri2;
        c2897LkL2.A00 = 26;
        c2897LkL2.A03 = c6403NEb2;
        c2897LkL2.A02 = r8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2897LkL2);
        Uri uri3 = ((C4805Mbw) list.get(1)).A00;
        1Rt r0 = Fv6.A0f(r8, Fv6.A0u(-12), 2J6.A0F());
        csz.A0f(c6403NEb2);
        C2897LkL c2897LkL3 = new C2897LkL();
        c2897LkL3.A01 = uri3;
        c2897LkL3.A00 = 26;
        c2897LkL3.A03 = c6403NEb2;
        c2897LkL3.A02 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2897LkL3);
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
