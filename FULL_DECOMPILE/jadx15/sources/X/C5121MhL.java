package X;

import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5121MhL {
    public Integer A00 = null;
    public String A01 = null;
    public String A02 = null;

    public C5121MhL() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "IG_EXPLORE_PLACE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "IG_ACCOUNT";
            case 3:
                return "OPENTABLE";
            case 4:
                return "TRIPADVISOR";
            default:
                return "FB_PAGE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5121MhL) {
                C5121MhL c5121MhL = (C5121MhL) obj;
                if (this.A00 != c5121MhL.A00 || !csz.areEqual(this.A01, c5121MhL.A01) || !csz.areEqual(this.A02, c5121MhL.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return ((((num == null ? 0 : 4HX.A06(num, A00(num))) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        Integer num = this.A00;
        return 0SF.A1E("PlaceLinkData(type=", num != null ? A00(num) : "null", ", id=", this.A01, ", url=", this.A02, ")");
    }
}
