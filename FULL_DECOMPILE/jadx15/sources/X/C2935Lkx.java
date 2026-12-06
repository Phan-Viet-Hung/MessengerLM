package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2935Lkx extends 1NX {
    public FbUserSession A00;
    public Ui3 A01;
    public UFc A02;
    public MigColorScheme A03;
    public List A04;

    public 1Jx render(2Gk r31) {
        csz.A0q(r31, 0);
        19I r4 = 19H.A00(180922);
        20X r9 = 1Rt.A02;
        1Rt r20 = 2QR.A07(2QR.A06(Fv7.A0W(20Y.A0G(r9, -16777216)), new SpF(r4, this, 105), 0.0f, 0.0f), new SpF(r4, this, 106), 0.0f, 0.0f);
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        List list = this.A04;
        UFc uFc = this.A02;
        Ui3 ui3 = this.A01;
        Fv7.A1X(fbUserSession, migColorScheme, list, uFc);
        csz.A0h(ui3);
        C2934Lkw c2934Lkw = new C2934Lkw();
        c2934Lkw.A00 = fbUserSession;
        c2934Lkw.A03 = migColorScheme;
        c2934Lkw.A04 = list;
        c2934Lkw.A02 = uFc;
        c2934Lkw.A01 = ui3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1Rt r10 = AbstractC1601L6u.A0X(r9, c2934Lkw, arrayListA0z);
        ArrayList arrayListA0z2 = 001.A0z();
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A03;
        csz.A0q(fbUserSession2, 0);
        csz.A0o(migColorScheme2);
        C2677Lgn c2677Lgn = new C2677Lgn();
        c2677Lgn.A00 = fbUserSession2;
        c2677Lgn.A01 = migColorScheme2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c2677Lgn);
        arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
