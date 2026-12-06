package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8B extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "AiStudioHomeFragment";
    public final 0V3 A02;
    public final 0V3 A03;
    public final 0V3 A01 = C1618L7l.A03(this, 23);
    public final 0V3 A00 = C1618L7l.A03(this, 22);

    public M8B() {
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 24);
        C1618L7l c1618L7lA05 = C1618L7l.A04(this, 26);
        Integer num = 0Rv.A0C;
        0V3 r3 = C1618L7l.A02(num, c1618L7lA05, 27);
        this.A02 = HqM.A00(r3, C1618L7l.A04(r3, 28), c1618L7lA04, 18k.A1D(C1739LCk.class), 161);
        C1618L7l c1618L7lA06 = C1618L7l.A04(this, 25);
        0V3 r4 = C1618L7l.A02(num, C1618L7l.A04(this, 29), 30);
        this.A03 = HqM.A00(r4, C1618L7l.A04(r4, 31), c1618L7lA06, 18k.A1D(LDG.class), 162);
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        String string = requireContext().getString(2132018649);
        MGV mgv = MGV.A0a;
        boolean z = AbstractC1602L6v.A0t(this).A08;
        20X r3 = 1Rt.A02;
        MGY mgy = MGY.A3K;
        requireContext();
        1Rt r4 = 20Y.A0G(r3, AbstractC5296Mlq.A00(A09(), mgy));
        MEJ mejA09 = A09();
        M9J m9j = M9J.A00;
        C5161Mi0 c5161Mi0 = new C5161Mi0(7HS.A0k, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029188);
        long jA06 = 2J6.A06();
        return new C5341Mml(null, null, r4, null, mejA09, null, c5161Mi0, m9j, null, MGY.A2d, null, mgv, string, null, null, QJa.A00, null, null, null, jA06, false, false, false, true, z, false, false, false, true, false);
    }

    public void onResume() {
        int iA02 = 05s.A02(450819207);
        super.onResume();
        C1739LCk.A00((C1739LCk) this.A02.getValue(), "RECENTS_SECTION_ID", null, true);
        05s.A08(-888804995, iA02);
    }
}
