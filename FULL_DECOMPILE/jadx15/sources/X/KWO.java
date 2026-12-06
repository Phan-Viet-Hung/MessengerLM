package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWO implements InterfaceC0710KoN {
    public final Jzf A00;
    public final String A01;

    public KWO(Jzf jzf, String str) {
        this.A00 = jzf;
        this.A01 = str;
    }

    public static KWO A00(Jzf jzf) {
        return new KWO(jzf, "MenuItems");
    }

    public List A01(Iqh iqh) {
        csz.A0q(iqh, 0);
        String str = this.A01;
        Jzf jzf = this.A00;
        Object[] objArr = {jzf.A00, jzf.A0C.A01, iqh.A04, iqh.A00, iqh.A08, iqh.A05, jzf.A05, jzf.A02, jzf.A06, jzf.A09, jzf.A07, jzf.A03};
        String strA00 = 18j.A00(1934);
        csz.A0o(str);
        Jfv jfv = (Jfv) 1c4.A00(strA00, str, objArr);
        JLF jlf = new JLF();
        jlf.A00 = jfv;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        int[] iArrCLv = jfv.A00.CLv();
        csz.A0a(iArrCLv);
        ArrayList arrayListA10 = 001.A10(iArrCLv.length);
        for (int i : iArrCLv) {
            JtO jtOCCd = jlf.A00.A00.CCd(i);
            arrayListA10.add(jtOCCd == null ? null : new Jo6((1vG) null, new KP1(jlf, i), i, jtOCCd.A00, 0, 0, true, false));
        }
        return QJb.A1L(arrayListA10);
    }

    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        return A01((Iqh) obj);
    }
}
