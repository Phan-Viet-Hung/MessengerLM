package X;

import android.content.Context;
import android.graphics.Typeface;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6046Mzu implements InterfaceC7000NbT {
    public final MGY A00;
    public final MGV A01;
    public final Integer A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C6046Mzu(MGY mgy, MGV mgv, Integer num, String str, boolean z, boolean z2) {
        csz.A0n(mgv);
        csz.A0o(mgy);
        this.A01 = mgv;
        this.A00 = mgy;
        this.A05 = z;
        this.A03 = str;
        this.A04 = z2;
        this.A02 = num;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    @Override // X.NSW
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C4426MPb FZM(Context context, NS1 ns1) {
        InterfaceC7005Nba interfaceC7005NbaA00;
        boolean z;
        int iAYS;
        csz.A0n(context);
        csz.A0o(ns1);
        String str = this.A03;
        if (str == null || (interfaceC7005NbaA00 = BCh.A00(str)) == null) {
            interfaceC7005NbaA00 = C5205Mjh.A00(ns1);
        }
        Integer num = this.A02;
        if (num != null) {
            iAYS = num.intValue();
        } else {
            MGY mgy = this.A00;
            if (!this.A04) {
                z = ns1.DwR();
            }
            iAYS = interfaceC7005NbaA00.AYS(mgy, z);
        }
        2RE r6 = interfaceC7005NbaA00.G1M(this.A01);
        Typeface typefaceA02 = Vxg.A02(context, L9F.A00(context, ((5b6) r6.A04).getValue(), 0), MQd.A00(r6.A03), false);
        csz.A0a(typefaceA02);
        float f = r6.A00;
        float f2 = r6.A01;
        NQH nqh = r6.A02;
        boolean z2 = this.A05;
        C4426MPb c4426MPb = new C4426MPb();
        c4426MPb.A03 = typefaceA02;
        c4426MPb.A00 = f;
        c4426MPb.A01 = f2;
        c4426MPb.A04 = nqh;
        c4426MPb.A02 = iAYS;
        c4426MPb.A05 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4426MPb;
    }
}
