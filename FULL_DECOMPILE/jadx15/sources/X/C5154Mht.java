package X;

import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mht, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5154Mht {
    public C4751Mb3 A00;
    public C4751Mb3 A01;
    public MCE A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public String A08;

    static {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "AMBIENT";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "LISTENING";
            case 3:
                return "THINKING";
            case 4:
                return "RESPONDING";
            case 5:
                return "ENDED";
            case 6:
                return "FAILED";
            case 7:
                return "NONE";
            default:
                return "CONNECTING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5154Mht) {
                C5154Mht c5154Mht = (C5154Mht) obj;
                if (!csz.areEqual(this.A08, c5154Mht.A08) || this.A06 != c5154Mht.A06 || !csz.areEqual(this.A00, c5154Mht.A00) || !csz.A11() || !csz.areEqual(this.A01, c5154Mht.A01) || this.A02 != c5154Mht.A02 || !csz.areEqual(this.A03, c5154Mht.A03) || !csz.areEqual(this.A05, c5154Mht.A05) || !csz.areEqual(this.A04, c5154Mht.A04) || !csz.areEqual(this.A07, c5154Mht.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A08);
        Integer num = this.A06;
        return AbstractC1602L6v.A08((((((((((AbstractC1600L6t.A06(AbstractC1603L6w.A05(num, A00(num), iA0A), 002.A04(this.A00)) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A04)) * 31, 18o.A03(this.A07)) * 31;
    }

    public String toString() {
        String str = this.A08;
        Integer num = this.A06;
        C4751Mb3 c4751Mb3 = this.A00;
        C4751Mb3 c4751Mb4 = this.A01;
        MCE mce = this.A02;
        Integer num2 = this.A03;
        Integer num3 = this.A05;
        Integer num4 = this.A04;
        String str2 = this.A07;
        StringBuilder sbA0w = 001.A0w("ThreadEmbodimentData(id=", str);
        sbA0w.append(", voiceState=");
        sbA0w.append(num != null ? A00(num) : "null");
        sbA0w.append(", backgroundMedia=");
        sbA0w.append(c4751Mb3);
        sbA0w.append(", foregroundMedia=");
        sbA0w.append((Object) null);
        sbA0w.append(", generatedMedia=");
        sbA0w.append(c4751Mb4);
        sbA0w.append(", botAnimationType=");
        sbA0w.append(mce);
        sbA0w.append(", currentChapterIndex=");
        sbA0w.append(num2);
        sbA0w.append(", totalChapterCount=");
        sbA0w.append(num3);
        sbA0w.append(", score=");
        sbA0w.append(num4);
        sbA0w.append(", botSpeakerId=");
        sbA0w.append(str2);
        sbA0w.append(", isScene=");
        sbA0w.append(false);
        return 18n.A0U((Object) null, ", currentFacts=", sbA0w);
    }
}
