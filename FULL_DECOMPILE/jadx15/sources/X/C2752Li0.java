package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Li0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2752Li0 extends 1NX {
    public FbUserSession A00;
    public Vln A01;
    public 9Ae A02;

    public 1Jx render(2Gk r15) {
        iMh imh;
        csz.A0q(r15, 0);
        Vln vln = this.A01;
        9Ae r1 = this.A02;
        Uut uutA04 = Ssq.A04(vln, r1, 53);
        String string = vln.getString(55);
        String string2 = vln.getString(58);
        int i = 0;
        if (string2 != null && string2.length() != 0) {
            if ("SEE_ALL".equals(string2)) {
                i = 1;
            } else if ("SEE_MORE".equals(string2)) {
                i = 2;
            }
        }
        FbUserSession fbUserSession = this.A00;
        1PS r11 = r15.A0D;
        csz.A0f(r1);
        Vln vlnCIu = vln.CIu(54);
        if (vlnCIu == null) {
            imh = null;
        } else {
            VjA vjAA05 = Ssq.A05(vlnCIu, r1);
            54R r2 = AbstractC1600L6t.A0R();
            vjAA05.FNS(new VFq(r2, r11, 3));
            imh = (iMh) r2.A00;
        }
        boolean z = vln.getBoolean(63, false);
        C3732Lxr c3732Lxr = new C3732Lxr();
        C2573Lew c2573Lew = new C2573Lew(c3732Lxr, r11, 0);
        c2573Lew.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA0y = Fv3.A0y(1);
        c2573Lew.A02 = bitSetA0y;
        c2573Lew.A00 = c3732Lxr;
        c2573Lew.A01 = r11;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3732Lxr.A02 = fbUserSession;
        bitSetA0y.set(0);
        c3732Lxr.A05 = string;
        c3732Lxr.A00 = imh == null ? 0 : 1;
        c3732Lxr.A04 = z ? iI4.A03 : iI4.A02;
        c3732Lxr.A03 = imh;
        c2573Lew.A00.A07 = vln.getBoolean(57, false);
        boolean z2 = vln.getBoolean(56, true);
        C3732Lxr c3732Lxr2 = c2573Lew.A00;
        c3732Lxr2.A06 = z2;
        c3732Lxr2.A01 = i;
        02y[] r3 = Fv9.A1b();
        c2573Lew.A1I(uutA04 == null ? null : ANR.A0T(L89.A00(uutA04, this, r15, 17)));
        3DF.A05(c2573Lew.A02, c2573Lew.A03, 1);
        c2573Lew.A0B();
        C3732Lxr c3732Lxr3 = c2573Lew.A00;
        csz.A0a(c3732Lxr3);
        return AbstractC1601L6u.A0Y(c3732Lxr3, r3);
    }
}
