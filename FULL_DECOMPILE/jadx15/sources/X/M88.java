package X;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M88 extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "AiStudioHorizontalGridHomeFragment";
    public final 0V3 A02;
    public final 0V3 A01 = C1618L7l.A03(this, 37);
    public final 0V3 A00 = C1618L7l.A03(this, 36);

    public M88() {
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 41);
        0V3 r3 = C1618L7l.A02(0Rv.A0C, C1618L7l.A04(this, 38), 39);
        this.A02 = HqM.A00(r3, C1618L7l.A04(r3, 40), c1618L7lA04, 18k.A1D(C1737LCi.class), 163);
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        String string = requireContext().getString(2132018649);
        MGV mgv = MGV.A0d;
        boolean z = AbstractC1602L6v.A0t(this).A08;
        20X r2 = 1Rt.A02;
        MGY mgy = MGY.A3K;
        requireContext();
        1Rt r8 = 20Y.A0G(r2, AbstractC5296Mlq.A00(A09(), mgy));
        MEJ mejA09 = A09();
        M9J m9j = M9J.A00;
        7HS r43 = 7HS.A0k;
        MGY mgy2 = MGY.A2b;
        Integer num = 0Rv.A00;
        C5161Mi0 c5161Mi0 = new C5161Mi0(r43, mgy2, null, null, null, MGV.A02, null, num, C6607NOe.A01(), 2132029188);
        String string2 = requireContext().getString(2132037378);
        7HS r32 = 7HS.A0g;
        L7H l7hA02 = L7H.A02(this, 78);
        MGV mgv2 = MGV.A0Y;
        MGY mgy3 = MGY.A2U;
        MGT mgt = MGT.A0G;
        MGX mgx = MGX.A1J;
        return new C5341Mml(null, null, r8, null, mejA09, null, c5161Mi0, m9j, null, MGY.A2d, null, mgv, string, null, null, Arrays.asList(new C4838McU(r32, mgy2, mgy3, null, mgt, mgx, null, mgv2, null, num, string2, l7hA02, true), new C4838McU(7HS.A2G, mgy2, mgy3, null, mgt, mgx, null, mgv2, null, num, requireContext().getString(2132021811), L7H.A02(this, 77), true)), null, null, null, 2J6.A0d(2), false, false, false, true, z, false, false, false, true, false);
    }
}
