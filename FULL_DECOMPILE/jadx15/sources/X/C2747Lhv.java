package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickEventImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lhv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2747Lhv extends 1NX {
    public FbUserSession A00;
    public MM6 A01;
    public Function0 A02;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        MM6 mm6 = this.A01;
        QuickEventImpl quickEventImpl = mm6.A00;
        List listBg4 = quickEventImpl.Bg4();
        r21.A09(489020388, 0);
        try {
            2mN r1 = Fv3.A0X("open");
            r1.A04(2ae.A0A);
            r1.A01(((7eS) 195.A02(99193)).A05());
            2mc.A00(r21, r1);
            r21.A07();
            ArrayList arrayListA0z = 001.A0z();
            0CR r14 = quickEventImpl.A0B;
            if (r14 != null) {
                int i = r14.A01;
                int iA05 = 0;
                while (iA05 < i) {
                    long j = r14.A03[iA05] / 1000000;
                    String str = r14.A06[iA05];
                    if (str == null) {
                        str = "";
                    }
                    FbUserSession fbUserSession = this.A00;
                    csz.A0q(fbUserSession, 0);
                    C2745Lht c2745Lht = new C2745Lht();
                    c2745Lht.A01 = fbUserSession;
                    c2745Lht.A00 = j;
                    c2745Lht.A02 = str;
                    iA05 = 7Bs.A05(c2745Lht, arrayListA0z, iA05);
                }
            }
            if (arrayListA0z.size() > 1) {
                ct4.A28(arrayListA0z, new NCK(0));
            }
            20X r3 = 1Rt.A02;
            1Rt r10 = 2H1.A00(4bK.A01(r21.A0D, r3, "open"));
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3341LrV(mm6, this.A02, null));
            arrayListA0z2.add(8eo.A02(r21, r3, L89.A00(listBg4, this, arrayListA0z, 2), -1, 2J6.A0G(), 2J6.A07()));
            return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
