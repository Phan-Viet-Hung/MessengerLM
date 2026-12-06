package X;

import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5122MhM {
    public Integer A01 = null;
    public double A00 = 0.0d;
    public String A02 = null;

    public C5122MhM() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "CATEGORY_PRIMARY";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "CATEGORY_SECONDARY";
            case 3:
                return "CHAIN";
            case 4:
                return "TEXT";
            case 5:
                return "ADDRESS";
            case 6:
                return "HIGH_CONFIDENCE";
            case 7:
                return "EXPLICIT_PREFERENCE";
            case 8:
                return "PAST_ENGAGEMENT";
            default:
                return "OFFERING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5122MhM) {
                C5122MhM c5122MhM = (C5122MhM) obj;
                if (this.A01 != c5122MhM.A01 || Double.compare(this.A00, c5122MhM.A00) != 0 || !csz.areEqual(this.A02, c5122MhM.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return 7cm.A01(this.A00, (num == null ? 0 : 4HX.A06(num, A00(num))) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        Integer num = this.A01;
        double d = this.A00;
        String str = this.A02;
        StringBuilder sbA0v = 001.A0v("ProvenanceData(type=");
        sbA0v.append(num != null ? A00(num) : "null");
        sbA0v.append(", value=");
        sbA0v.append(d);
        return 4HX.A0l(", reason=", str, sbA0v);
    }
}
