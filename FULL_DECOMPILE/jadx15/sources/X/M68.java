package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M68 extends M89 {
    public static final String __redex_internal_original_name = "MEmuLiveCaptureFragment";

    @Override // X.M89, X.AbstractC1734LCd
    public C5341Mml A0C() {
        Integer numA01 = AbstractC1734LCd.A01(this);
        Integer num = 0Rv.A01;
        C5341Mml c5341Mml = (C5341Mml) ((AbstractC1734LCd) this).A01.getValue();
        if (numA01 != num) {
            MEJ mej = MEJ.ForceLightMode;
            MGY mgy = MGY.A3u;
            C6613NOk c6613NOkA04 = C6613NOk.A04(this, 92);
            return C5341Mml.A00(null, null, mej, null, c5341Mml, new C5161Mi0(7HS.A11, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, c6613NOkA04, 2132029188), mgy, null, null, null, null, null, 1073731263, 0L, false, false, true, false, false, false, false);
        }
        String string = requireContext().getString(2132026284);
        MEJ mej2 = MEJ.ForceLightMode;
        MGY mgy2 = MGY.A3u;
        7HS r1 = 7HS.A0v;
        C6613NOk c6613NOkA05 = C6613NOk.A04(this, 91);
        return C5341Mml.A00(null, null, mej2, null, c5341Mml, new C5161Mi0(r1, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, c6613NOkA05, 2132029433), mgy2, null, string, null, null, null, 1073731246, 0L, false, false, true, false, false, false, false);
    }

    public void onHiddenChanged(boolean z) {
        if (z) {
            return;
        }
        A0A(A0C());
    }
}
