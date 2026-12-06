package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2428Lbp extends DataClassSuper {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2428Lbp) {
                C2428Lbp c2428Lbp = (C2428Lbp) obj;
                if (!csz.areEqual(this.A03, c2428Lbp.A03) || !csz.areEqual(this.A04, c2428Lbp.A04) || !csz.areEqual(this.A02, c2428Lbp.A02) || !csz.areEqual(this.A00, c2428Lbp.A00) || this.A01 != c2428Lbp.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA03 = ((((((18o.A03(this.A03) * 31) + 18o.A03(this.A04)) * 31) + 002.A04(this.A02)) * 31) + 18l.A04(this.A00)) * 31;
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "STICKER";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "PHOTO";
                break;
            default:
                str = "GIF";
                break;
        }
        return 4HW.A09(str, iIntValue, iA03);
    }
}
