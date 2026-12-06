package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButtonGroup;

/* JADX INFO: renamed from: X.Ljl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2861Ljl extends 1NX {
    public FbUserSession A00;
    public aYi A01;
    public java.util.Map A02;
    public boolean A03;

    public 1Jx render(2Gk r12) {
        int iA03;
        csz.A0q(r12, 0);
        java.util.Map map = this.A02;
        aYi ayi = this.A01;
        if (map.containsKey(ayi)) {
            Object obj = map.get(ayi);
            csz.A0p(obj);
            iA03 = ((bEy) obj).A03();
        } else {
            iA03 = 2132022739;
        }
        02y[] r3 = Fv9.A1b();
        String strA0I = 2ZT.A0I(r12, iA03);
        boolean z = this.A03;
        Integer num = 0Rv.A00;
        return Fv3.A0Y(new FDSButtonGroup(C2497Ld8.A00(num, strA0I, C6616NOn.A02(r12, this, 119), z, false), null, null, 0Rv.A0C, num, num), (02y[]) null, r3);
    }
}
