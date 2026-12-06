package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MmF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5312MmF {
    public static final C5312MmF A00 = new C5312MmF();
    public static final Integer A01 = 0Rv.A0R;

    public static final String A00(String str) {
        String strA12;
        String strA15 = (str == null || (strA12 = 4HW.A12(str)) == null) ? "" : 4HW.A15(strA12);
        if (strA15.length() == 0) {
            return "missing";
        }
        if (strA15.startsWith("https://")) {
            return "https";
        }
        return strA15.startsWith("http://") ? "http" : "other";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A01(AoM aoM, N6G n6g, MYZ myz, String str) throws 0Up {
        String str2;
        String str3;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        aoM.A09("shopping_schema_version", "1");
        aoM.A09("shopping_event", str);
        switch (myz.A02.intValue()) {
            case 0:
                str2 = "compact";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "hero";
                break;
            default:
                str2 = "unknown";
                break;
        }
        aoM.A09("shopping_layout", str2);
        String strA00 = "unknown";
        String strValueOf = "unknown";
        aoM.A09("shopping_request_origin", "unknown");
        Integer num = n6g.A00;
        if (num != null && (iIntValue3 = num.intValue()) != -1) {
            if (iIntValue3 == 0) {
                strA00 = 7Bq.A00(97);
            } else {
                if (iIntValue3 != 1) {
                    throw 18k.A1A();
                }
                strA00 = 18j.A00(25);
            }
        }
        aoM.A09("shopping_source_type", strA00);
        Integer num2 = myz.A03;
        if (num2 == null || (iIntValue2 = num2.intValue()) < 0) {
            str3 = strValueOf;
        } else if (iIntValue2 < 5) {
            str3 = "0_4";
        } else {
            str3 = iIntValue2 < 10 ? "5_9" : "10_plus";
        }
        aoM.A09("shopping_position_bucket", str3);
        Integer num3 = myz.A01;
        if (num3 != null && (iIntValue = num3.intValue()) > 0) {
            strValueOf = iIntValue <= 5 ? String.valueOf(iIntValue) : "6_plus";
        }
        aoM.A09("shopping_item_count_bucket", strValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0048  */
    public static final void A02(N6G n6g, MYZ myz) {
        boolean z;
        boolean z2;
        csz.A0n(n6g);
        csz.A0o(myz);
        try {
            AoM aoMA05 = AoL.A05(A01, false);
            aoMA05.A05(myz.A00);
            A01(aoMA05, n6g, myz, "card_impression");
            aoMA05.A09("shopping_has_product_id", String.valueOf(!QJX.A19(n6g.A04)));
            aoMA05.A09("shopping_has_title", String.valueOf(!QJX.A19(n6g.A07)));
            String str = n6g.A01;
            if (str != null) {
                z = QJX.A19(str);
            }
            aoMA05.A09("shopping_has_brand", String.valueOf(!z));
            String str2 = n6g.A03;
            if (str2 != null) {
                z2 = QJX.A19(str2);
            }
            aoMA05.A09("shopping_has_price", String.valueOf(!z2));
            String str3 = n6g.A06;
            aoMA05.A09("shopping_has_sale_price", String.valueOf(!(str3 == null || QJX.A19(str3))));
            aoMA05.A09("shopping_image_url_scheme", A00(n6g.A02));
            aoMA05.A09("shopping_product_url_scheme", A00(n6g.A05));
            aoMA05.A09("shopping_is_unavailable", String.valueOf(n6g.A09));
            aoMA05.A03();
        } catch (Throwable unused) {
        }
    }

    public static final void A03(N6G n6g, MYZ myz, Integer num) {
        String strA00;
        try {
            AoM aoMA00 = AoL.A00(A01);
            AbstractC4953MeN.A01(aoMA00, "product_link");
            aoMA00.A05(myz.A00);
            A01(aoMA00, n6g, myz, "link_handoff");
            switch (num.intValue()) {
                case 0:
                    strA00 = "succeeded";
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    strA00 = ANQ.A00(343);
                    break;
                default:
                    strA00 = "exception";
                    break;
            }
            aoMA00.A09("shopping_link_handoff_outcome", strA00);
            aoMA00.A09("shopping_product_url_scheme", A00(n6g.A05));
            aoMA00.A03();
        } catch (Throwable unused) {
        }
    }
}
