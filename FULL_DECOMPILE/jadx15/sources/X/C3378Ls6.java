package X;

import java.util.List;

/* JADX INFO: renamed from: X.Ls6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3378Ls6 extends 1NX {
    public final InterfaceC6707NSb A00;
    public final C6403NEb A01;
    public final C4853Mck A02;
    public final MGY A03;
    public final MGV A04;
    public final C5309Mm7 A05;

    public C3378Ls6(InterfaceC6707NSb interfaceC6707NSb, C6403NEb c6403NEb, C4853Mck c4853Mck, MGY mgy, MGV mgv, C5309Mm7 c5309Mm7) {
        4HX.A1O(c4853Mck, interfaceC6707NSb, c5309Mm7);
        this.A02 = c4853Mck;
        this.A01 = c6403NEb;
        this.A00 = interfaceC6707NSb;
        this.A05 = c5309Mm7;
        this.A04 = mgv;
        this.A03 = mgy;
    }

    public 1Jx render(2Gk r18) {
        InterfaceC7005Nba interfaceC7005NbaA01;
        csz.A0q(r18, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r18);
        C6403NEb c6403NEb = this.A01;
        String str = c6403NEb.A0S;
        if (str == null || (interfaceC7005NbaA01 = BCh.A00(str)) == null) {
            interfaceC7005NbaA01 = AbstractC5253Mkf.A01(r18);
        }
        r18.A09(-1391396997, 0);
        try {
            C5583MsF c5583MsF = (C5583MsF) 2Gp.A00(r18, C6571NMt.A02(ns1A00, interfaceC7005NbaA01, this, 150), new Object[]{interfaceC7005NbaA01, this.A04, Boolean.valueOf(ns1A00.DwR())});
            r18.A07();
            r18.A09(-1391396996, 0);
            C6403NEb c6403NEb2 = (C6403NEb) 2Gp.A00(r18, C6562NMk.A04(this, 27), new Object[]{c6403NEb});
            02y[] r1 = 02y.A01(NS1.class, c5583MsF);
            C4853Mck c4853Mck = this.A02;
            String str2 = c4853Mck.A00;
            List list = c4853Mck.A01;
            return Fv3.A0Y(new C3614Lvv(this.A00, null, c6403NEb2, this.A03, MGV.A0l, null, str2, list, this.A05, c6403NEb.A12, false, false), r1, (02y[]) null);
        } finally {
            r18.A07();
        }
    }
}
