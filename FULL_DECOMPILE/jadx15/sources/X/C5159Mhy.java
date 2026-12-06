package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mhy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5159Mhy {
    public final long A00;
    public final long A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;

    public C5159Mhy(Integer num, String str, String str2, String str3, String str4, String str5, List list, long j, long j2, boolean z) {
        csz.A0g(list);
        this.A07 = str;
        this.A03 = str2;
        this.A02 = num;
        this.A08 = list;
        this.A04 = str3;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = str4;
        this.A05 = str5;
        this.A09 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5159Mhy) {
                C5159Mhy c5159Mhy = (C5159Mhy) obj;
                if (!csz.areEqual(this.A07, c5159Mhy.A07) || !csz.areEqual(this.A03, c5159Mhy.A03) || this.A02 != c5159Mhy.A02 || !this.A08.equals(c5159Mhy.A08) || !csz.areEqual(this.A04, c5159Mhy.A04) || this.A01 != c5159Mhy.A01 || this.A00 != c5159Mhy.A00 || !csz.areEqual(this.A06, c5159Mhy.A06) || !csz.areEqual(this.A05, c5159Mhy.A05) || this.A09 != c5159Mhy.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08;
        int iA03 = ((18o.A03(this.A07) * 31) + 18o.A03(this.A03)) * 31;
        Integer num = this.A02;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            iA08 = Dhj.A08(1 != iIntValue ? "USER" : "ASSISTANT", iIntValue);
        }
        return 2n6.A02(this.A09, (((002.A02(this.A00, 002.A02(this.A01, (002.A05(this.A08, (iA03 + iA08) * 31) + 18o.A03(this.A04)) * 31)) + 18o.A03(this.A06)) * 31) + 4HW.A07(this.A05)) * 31);
    }

    public String toString() {
        String str;
        Integer num = this.A02;
        long j = this.A01;
        long j2 = this.A00;
        boolean z = this.A09;
        StringBuilder sbA0v = 001.A0v("State(latestSpeaker=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "USER" : "ASSISTANT";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", userCaptionTurnKey=");
        sbA0v.append(j);
        sbA0v.append(", botCaptionTurnKey=");
        sbA0v.append(j2);
        return 7Bt.A0w(", isAwaitingAuthoritativeBotResponseId=", sbA0v, z);
    }

    public C5159Mhy() {
        this(null, null, null, null, null, null, QJa.A00, 0L, 0L, false);
    }
}
