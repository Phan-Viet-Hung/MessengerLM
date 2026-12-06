package X;

import android.content.Context;
import android.net.Uri;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEN implements NTJ, DY2 {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        LMP lmpA02;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        String strA0E = null;
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1373544662) {
            return null;
        }
        LKH lkh = new LKH(lm3.A00);
        L76 l76A05 = lkh.A05(LKG.class, "latex_image");
        Uri uriA00 = MT6.A00(l76A05 != null ? LMP.A02(l76A05) : null);
        String strA0F = lkh.A0F("latex_expression");
        L76 l76A06 = lkh.A05(LKG.class, "latex_image");
        LMP lmpA03 = l76A06 != null ? LMP.A02(l76A06) : null;
        double dA03 = lkh.A03("font_height");
        double dA04 = lkh.A03("padding");
        L76 l76A07 = lkh.A05(LKG.class, "latex_image");
        if (l76A07 != null && (lmpA02 = LMP.A02(l76A07)) != null) {
            strA0E = lmpA02.A0E("mime_type");
        }
        C4834McQ c4834McQA00 = MT2.A00(uriA00, lmpA03, null, strA0F, strA0E, null, dA03, dA04);
        C4372MMz c4372MMz = new C4372MMz();
        c4372MMz.A00 = c4834McQA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        N5P n5p = new N5P();
        n5p.A00 = c4372MMz;
        return C5307Mm5.A03(n5p);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        if (interfaceC6732NTa instanceof N5P) {
            return AbstractC1601L6u.A0x(((N5P) interfaceC6732NTa).A00.A00.A09);
        }
        return null;
    }

    public CharSequence DFf(Context context, CGZ cgz) {
        csz.A0n(cgz);
        if (4HX.A04(cgz) != -1373544662) {
            return null;
        }
        return new LKH(cgz.A00).A0F("latex_expression");
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N5P) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
