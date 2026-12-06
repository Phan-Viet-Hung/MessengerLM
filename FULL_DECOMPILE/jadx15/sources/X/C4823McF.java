package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.McF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4823McF {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "PROBABILITY_CHANGE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "STATUS_CHANGE";
            case 3:
                return "RESOLUTION";
            case 4:
                return "MARKET_UPDATED";
            default:
                return "MARKET_CREATED";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4823McF) {
                C4823McF c4823McF = (C4823McF) obj;
                if (!csz.areEqual(this.A05, c4823McF.A05) || this.A04 != c4823McF.A04 || this.A03 != c4823McF.A03 || this.A01 != c4823McF.A01 || this.A00 != c4823McF.A00 || this.A02 != c4823McF.A02 || !csz.areEqual(this.A07, c4823McF.A07) || !csz.areEqual(this.A06, c4823McF.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A05);
        Integer num = this.A04;
        return ((((((((Dhl.A03(this.A03, AbstractC1603L6w.A05(num, A00(num), iA0A)) + this.A01) * 31) + this.A00) * 31) + this.A02) * 31) + 18o.A03(this.A07)) * 31) + 4HW.A07(this.A06);
    }

    public String toString() {
        String str = this.A05;
        Integer num = this.A04;
        long j = this.A03;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A02;
        String str2 = this.A07;
        String str3 = this.A06;
        StringBuilder sbA0w = 001.A0w("ArenaMarketEvent(id=", str);
        sbA0w.append(", eventType=");
        sbA0w.append(num != null ? A00(num) : "null");
        sbA0w.append(", creationTime=");
        sbA0w.append(j);
        sbA0w.append(", previousProbability=");
        sbA0w.append(i);
        sbA0w.append(", newProbability=");
        sbA0w.append(i2);
        sbA0w.append(", volume=");
        sbA0w.append(i3);
        sbA0w.append(", previousStatus=");
        sbA0w.append(str2);
        return 4HX.A0l(", newStatus=", str3, sbA0w);
    }
}
