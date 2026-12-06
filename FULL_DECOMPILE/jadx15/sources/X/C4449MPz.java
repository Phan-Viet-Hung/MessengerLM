package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MPz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4449MPz {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4449MPz) {
                C4449MPz c4449MPz = (C4449MPz) obj;
                if (this.A00 != c4449MPz.A00 || !csz.areEqual(this.A02, c4449MPz.A02) || !csz.areEqual(this.A03, c4449MPz.A03) || !csz.areEqual(this.A05, c4449MPz.A05) || !csz.areEqual(this.A06, c4449MPz.A06) || !csz.areEqual(this.A07, c4449MPz.A07) || !csz.areEqual(this.A01, c4449MPz.A01) || !csz.areEqual(this.A04, c4449MPz.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        Integer num = this.A00;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "CUSTOM";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "META_AI_VOICE";
                    break;
                case 3:
                    str = "PUBLIC_FIGURE";
                    break;
                default:
                    str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue);
        }
        return (((((((((((((iA08 * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A04);
    }

    public String toString() {
        Integer num = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        String str3 = this.A05;
        String str4 = this.A06;
        String str5 = this.A07;
        String str6 = this.A01;
        String str7 = this.A04;
        StringBuilder sbA0v = 001.A0v("MetaAIVoiceOption(category=");
        sbA0v.append(num != null ? MUY.A00(num) : "null");
        sbA0v.append(", identifier=");
        AbstractC1604L6x.A1C(str, str2, sbA0v);
        sbA0v.append(", sampleAudioUrl=");
        sbA0v.append(str3);
        sbA0v.append(", subTitle=");
        sbA0v.append(str4);
        sbA0v.append(", thumbnailUrl=");
        sbA0v.append(str5);
        sbA0v.append(", displayCategoryName=");
        sbA0v.append(str6);
        return 4HX.A0l(", ringColor=", str7, sbA0v);
    }
}
