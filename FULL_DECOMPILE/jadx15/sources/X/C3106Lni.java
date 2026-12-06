package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3106Lni extends 1NX {
    public FbUserSession A00;
    public XbU A01;
    public MigColorScheme A02;
    public C2524Lds A03;
    public InterfaceC6744NTn A04;
    public GwK A05;
    public Object A06;
    public Function1 A07;
    public Function1 A08;

    public 1Jx render(2Gk r19) {
        csz.A0q(r19, 0);
        190.A03(98853);
        FbUserSession fbUserSession = this.A00;
        boolean zA1Y = 18k.A1Y(18k.A0X(fbUserSession, 0), 72339876476293551L);
        19I r5 = 1DJ.A01(fbUserSession, 131104);
        String strA0I = 2ZT.A0I(r19, 2132030189);
        int iA00 = MRO.A00(Fv8.A00(r19), false, false);
        r19.A09(1835150932, 0);
        try {
            MigColorScheme migColorScheme = this.A02;
            XbU xbU = this.A01;
            GwK gwK = this.A05;
            XeU xeU = (XeU) 2Gp.A00(r19, new C6516NKq(strA0I, this, 7), new Object[]{fbUserSession, migColorScheme, strA0I, xbU, gwK});
            r19.A07();
            r19.A09(1835150933, 0);
            C1664L9f.A04(r19, xeU, this, new Object[]{xeU, this.A07, gwK}, 31);
            r19.A07();
            InterfaceC6744NTn interfaceC6744NTn = this.A04;
            csz.A0q(interfaceC6744NTn, 1);
            C5762Mv8 c5762Mv8 = new C5762Mv8(fbUserSession, interfaceC6744NTn);
            xeU.A03 = c5762Mv8;
            XeU.A03(xeU, new YTb(c5762Mv8, 4));
            if (xeU.A0T != zA1Y) {
                xeU.A0T = zA1Y;
                XeU.A03(xeU, new YTc(zA1Y, 0));
            }
            r19.A09(1835150934, 0);
            Function1 function1A01 = C6616NOn.A01(r19, r5, this, 140);
            xeU.A0M = function1A01;
            XeU.A03(xeU, new YTb(function1A01, 10));
            20X r1 = 1Rt.A02;
            return new 2IP(2QL.A0Q(20Y.A0B(20Y.A0R(Fv5.A0X(2H1.A08(2H1.A0C(2H1.A03(r1, 30.0f), Fv5.A06(iA00)), 100.0f), migColorScheme), this.A06)), (1S9) null, (Float) null, ANR.A0i(), (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new WZ9(Fv5.A0T(2QL.A0Q(r1, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 100.0f), xeU)), false);
        } catch (Throwable th) {
            r19.A07();
            throw th;
        }
    }
}
