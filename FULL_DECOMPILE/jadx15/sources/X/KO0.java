package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO0 implements Q6x {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC0662Knb A02;
    public K3e A03;
    public MigColorScheme A04;
    public 38A A05;
    public String A06;

    public ImmutableList G0W(PFD pfd, ImmutableList immutableList) {
        String string;
        csz.A0q(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        DPY dpyA0V = 18l.A0V(immutableList);
        User user = null;
        while (dpyA0V.hasNext()) {
            User userA0a = HqA.A0a(dpyA0V);
            MigColorScheme migColorScheme = this.A04;
            csz.A0p(userA0a);
            FbUserSession fbUserSession = this.A01;
            ACn aCnA01 = this.A03.A01(fbUserSession, migColorScheme, userA0a);
            if (aCnA01 != null) {
                String str = userA0a.A18;
                if (!csz.areEqual(str, this.A06)) {
                    18v r10 = 18v.A00(131080);
                    1zk r7 = HqC.A0j(fbUserSession);
                    98x r2 = Fv3.A0g();
                    r2.A00 = Fv5.A05(str, "search");
                    r2.A02(migColorScheme);
                    9B2 r1 = new 9B2();
                    r1.A04(r7.A0f(userA0a));
                    r2.A04 = r1.A02();
                    r2.A02 = aCnA01;
                    r2.A03(userA0a.A0C() ? K3e.A00((2qc) r10.get(), userA0a) : null);
                    KQ6.A01(r2, userA0a, this, 26);
                    AF4 af4A00 = r2.A00();
                    if ((user == null || user.A0C() != userA0a.A0C()) && userA0a.A0C() && (string = this.A05.getString(2132029012)) != null) {
                        builder.add(new 91a((View.OnClickListener) null, (View.OnLongClickListener) null, 1VA.A03, (2QH) null, migColorScheme, string, (String) null, (String) null, (String) null, 1, string.hashCode(), true));
                    }
                    builder.add(af4A00);
                }
            }
            user = userA0a;
        }
        return 393.A00(builder);
    }
}
