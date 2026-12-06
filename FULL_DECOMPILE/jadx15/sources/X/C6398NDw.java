package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.NDw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6398NDw implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        Integer num = null;
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1251119699) {
            return null;
        }
        C1921LKw c1921LKw = new C1921LKw(lm3.A00);
        String strA0F = c1921LKw.A0F("product_id");
        String strA0F2 = c1921LKw.A0F("title");
        String strA0F3 = c1921LKw.A0F("product_url");
        L76 l76A05 = c1921LKw.A05(C1920LKv.class, "image");
        String strA0E = l76A05 != null ? LMP.A02(l76A05).A0E("url") : null;
        ImmutableList immutableListA0A = c1921LKw.A0A("additional_images", C1919LKu.class);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            String strA0E2 = new LMP(4HW.A1F(it)).A0E("url");
            if (strA0E2 != null) {
                arrayListA0z.add(strA0E2);
            }
        }
        String strA0E3 = c1921LKw.A0E("price");
        String strA0E4 = c1921LKw.A0E("sale_price");
        String strA0E5 = c1921LKw.A0E("brand");
        MG9 mg9 = (MG9) c1921LKw.A0D("source_type", MG9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (mg9 != null) {
            int iOrdinal = mg9.ordinal();
            if (iOrdinal == 1) {
                num = 0Rv.A00;
            } else if (iOrdinal == 2) {
                num = 0Rv.A01;
            }
        }
        return C5307Mm5.A02(new N6G(num, strA0F, strA0F2, strA0F3, strA0E, strA0E3, strA0E4, strA0E5, c1921LKw.A0E("ad_tracking_code"), c1921LKw.A0E("catalog_id"), c1921LKw.A0E("checkout_eligibility_type"), arrayListA0z, c1921LKw.A0G("is_unavailable")));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6G) ? null : 300;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6G) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
