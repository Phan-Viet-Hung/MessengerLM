package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3086LnO extends 1NX {
    public int A00;
    public int A01;
    public MigColorScheme A02;
    public List A03;
    public Function1 A04;
    public fum A05;
    public 1X4 A06;
    public boolean A07;

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        int iA02 = Fv5.A02(r14, 16.0d);
        int i = this.A01;
        int iA01 = Fv4.A01(r14, 120);
        int iA04 = i - (iA02 * 2);
        if (iA04 < 0) {
            iA04 = 0;
        }
        if (iA04 > iA01) {
            iA04 = 1Zw.A04((int) (iA04 * 0.55f), iA01, iA04);
        }
        r14.A09(-62548387, 0);
        try {
            List list = this.A03;
            String str = (String) L7G.A01(r14, this, new Object[]{list}, 53);
            r14.A07();
            r14.A09(-62548386, 0);
            Integer numValueOf = Integer.valueOf(iA04);
            MigColorScheme migColorScheme = this.A02;
            List listA13 = Fv7.A13(r14, new Hhr(iA04, 11, r14, this), new Object[]{numValueOf, list, migColorScheme});
            1X4 r5 = this.A06;
            int i2 = this.A00;
            boolean z = this.A07;
            fum fumVar = this.A05;
            Function1 function1 = this.A04;
            csz.A0q(r5, 0);
            csz.A0o(list);
            csz.A0q(migColorScheme, 2);
            csz.A0h(str);
            csz.A0j(fumVar);
            csz.A0k(function1);
            csz.A0d(listA13);
            C3136LoC c3136LoC = new C3136LoC();
            c3136LoC.A09 = r5;
            c3136LoC.A05 = list;
            c3136LoC.A03 = migColorScheme;
            c3136LoC.A00 = i2;
            c3136LoC.A04 = str;
            c3136LoC.A0A = z;
            c3136LoC.A08 = fumVar;
            c3136LoC.A07 = function1;
            c3136LoC.A02 = i;
            c3136LoC.A01 = iA02;
            c3136LoC.A06 = listA13;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3136LoC;
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
