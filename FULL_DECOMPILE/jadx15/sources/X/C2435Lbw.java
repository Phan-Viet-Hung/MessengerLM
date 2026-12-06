package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lbw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2435Lbw extends DataClassSuper {
    public ady A00;
    public EnumC4250MHz A01;
    public EnumC4125MCu A02;
    public Integer A03;
    public String A04;
    public Function1 A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2435Lbw) {
                C2435Lbw c2435Lbw = (C2435Lbw) obj;
                if (this.A00 != c2435Lbw.A00 || !csz.areEqual(this.A04, c2435Lbw.A04) || !csz.areEqual(this.A05, c2435Lbw.A05) || this.A03 != c2435Lbw.A03 || this.A02 != c2435Lbw.A02 || this.A01 != c2435Lbw.A01 || this.A06 != c2435Lbw.A06 || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA05 = 002.A05(this.A05, 002.A06(this.A04, 18k.A07(this.A00)));
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "ON_COLOR";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "ON_MEDIA";
                break;
            case 3:
                str = "ON_OVERLAY";
                break;
            case 4:
                str = "ON_OVERLAY_LIGHT";
                break;
            case 5:
                str = "ON_OVERLAY_EXTRA_LIGHT";
                break;
            default:
                str = "ON_SURFACE";
                break;
        }
        return 2n6.A03(this.A06, 002.A05(this.A01, 002.A05(this.A02, Dhl.A0I(str, iIntValue, iA05))));
    }
}
