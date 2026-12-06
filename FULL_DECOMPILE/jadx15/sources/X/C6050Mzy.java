package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6050Mzy implements InterfaceC7001NbU {
    public static final C6046Mzu A0G;
    public static final C6046Mzu A0H;
    public int A00;
    public NT1 A01;
    public NT1 A02;
    public MGY A03;
    public MGY A04;
    public MGY A05;
    public MGY A06;
    public MGT A07;
    public MGW A08;
    public MGX A09;
    public MGX A0A;
    public C6046Mzu A0B;
    public C6046Mzu A0C;
    public Integer A0D;
    public boolean A0E;
    public static final MGX A0F = MGX.A2J;
    public static final Integer A0I = 0Rv.A01;

    static {
        MGV mgv = MGV.A1i;
        A0G = new C6046Mzu(MGY.A2d, mgv, null, null, false, false);
        A0H = new C6046Mzu(MGY.A2p, mgv, null, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) {
        boolean z;
        boolean zA1U = 18m.A1U(context, ns1);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1);
        if (!this.A0E) {
            z = ns1.DwR();
        }
        int iAYS = interfaceC7005NbaA00.AYS(MGY.A3X, z);
        int iAYS2 = interfaceC7005NbaA00.AYS(this.A03, z);
        int iAYS3 = interfaceC7005NbaA00.AYS(this.A05, z);
        int iAYS4 = interfaceC7005NbaA00.AYS(this.A06, z);
        int iAYS5 = interfaceC7005NbaA00.AYS(this.A04, z);
        int iAal = (int) interfaceC7005NbaA00.Aal(this.A07);
        C4773MbQ c4773MbQ = new C4773MbQ(zA1U ? 1 : 0, iAal, iAYS3);
        C4773MbQ c4773MbQ2 = new C4773MbQ(zA1U ? 1 : 0, iAal, iAYS4);
        int iAYS6 = interfaceC7005NbaA00.AYS(MGY.A2p, z);
        int iFvB = (int) interfaceC7005NbaA00.FvB(MGX.A2Q);
        C6046Mzu c6046Mzu = this.A0C;
        C6046Mzu c6046Mzu2 = this.A0B;
        int i = this.A00;
        int iAYS7 = interfaceC7005NbaA00.AYS(MGY.A3V, z);
        Integer num = 0Rv.A01;
        int iFuR = (int) interfaceC7005NbaA00.FuR(this.A08);
        int iFvB2 = (int) interfaceC7005NbaA00.FvB(MGX.A2P);
        int iFvB3 = (int) interfaceC7005NbaA00.FvB(MGX.A2K);
        NT1 nt1 = this.A02;
        int iFvB4 = (int) interfaceC7005NbaA00.FvB(this.A0A);
        NT1 nt2 = this.A01;
        int iFvB5 = (int) interfaceC7005NbaA00.FvB(this.A09);
        Integer num2 = this.A0D;
        Integer numValueOf = Integer.valueOf(iAYS6);
        Integer numValueOf2 = Integer.valueOf(iAYS7);
        csz.A0q(c6046Mzu, zA1U ? 1 : 0);
        csz.A0o(c6046Mzu2);
        csz.A0q(num2, 36);
        MQK mqk = new MQK();
        mqk.A0M = c6046Mzu;
        mqk.A0K = c6046Mzu2;
        mqk.A0A = i;
        mqk.A0V = numValueOf;
        mqk.A01 = iAYS;
        mqk.A0U = numValueOf2;
        mqk.A0N = null;
        mqk.A0D = zA1U ? 1 : 0;
        mqk.A0C = zA1U ? 1 : 0;
        mqk.A0E = zA1U ? 1 : 0;
        mqk.A0W = num;
        mqk.A0Y = num;
        mqk.A0L = null;
        mqk.A06 = zA1U ? 1 : 0;
        mqk.A05 = zA1U ? 1 : 0;
        mqk.A07 = zA1U ? 1 : 0;
        mqk.A08 = zA1U ? 1 : 0;
        mqk.A0F = iFuR;
        mqk.A0H = iFvB2;
        mqk.A0I = iFvB;
        mqk.A04 = iFvB3;
        mqk.A00 = iFvB;
        mqk.A0B = zA1U ? 1 : 0;
        mqk.A09 = iAYS2;
        mqk.A0P = c4773MbQ;
        mqk.A0J = iAYS2;
        mqk.A0Q = c4773MbQ2;
        mqk.A02 = iAYS5;
        mqk.A0O = c4773MbQ2;
        mqk.A0S = nt1;
        mqk.A0G = iFvB4;
        mqk.A0X = num;
        mqk.A0R = nt2;
        mqk.A03 = iFvB5;
        mqk.A0T = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mqk;
    }
}
