package X;

/* JADX INFO: renamed from: X.Mhu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5155Mhu {
    public final C4751Mb3 A00;
    public final MCE A01;
    public final MCE A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public C5155Mhu(C4751Mb3 c4751Mb3, MCE mce, MCE mce2, Integer num, Integer num2, Integer num3, String str, boolean z, boolean z2) {
        this.A00 = c4751Mb3;
        this.A01 = mce;
        this.A02 = mce2;
        this.A08 = z;
        this.A07 = z2;
        this.A03 = num;
        this.A05 = num2;
        this.A04 = num3;
        this.A06 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5155Mhu) {
                C5155Mhu c5155Mhu = (C5155Mhu) obj;
                if (!csz.areEqual(this.A00, c5155Mhu.A00) || !csz.A11() || this.A01 != c5155Mhu.A01 || this.A02 != c5155Mhu.A02 || this.A08 != c5155Mhu.A08 || this.A07 != c5155Mhu.A07 || !csz.areEqual(this.A03, c5155Mhu.A03) || !csz.areEqual(this.A05, c5155Mhu.A05) || !csz.areEqual(this.A04, c5155Mhu.A04) || !csz.areEqual(this.A06, c5155Mhu.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((2n6.A03(this.A07, 2n6.A03(this.A08, 002.A05(this.A02, 002.A05(this.A01, 002.A04(this.A00) * 31 * 31)))) + 002.A04(this.A03)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A04)) * 31) + 4HW.A07(this.A06);
    }

    public String toString() {
        C4751Mb3 c4751Mb3 = this.A00;
        MCE mce = this.A01;
        MCE mce2 = this.A02;
        boolean z = this.A08;
        boolean z2 = this.A07;
        Integer num = this.A03;
        Integer num2 = this.A05;
        Integer num3 = this.A04;
        String str = this.A06;
        StringBuilder sbA0t = 001.A0t(c4751Mb3, "ThreadEmbodimentViewData(backgroundMedia=");
        sbA0t.append(", foregroundMedia=");
        sbA0t.append((Object) null);
        sbA0t.append(", backgroundAnimationType=");
        sbA0t.append(mce);
        sbA0t.append(", botAnimationType=");
        sbA0t.append(mce2);
        sbA0t.append(", shouldShowVideo=");
        sbA0t.append(z);
        sbA0t.append(", shouldAnimateAfterMediaChange=");
        sbA0t.append(z2);
        sbA0t.append(", currentChapterIndex=");
        sbA0t.append(num);
        sbA0t.append(", totalChapterCount=");
        sbA0t.append(num2);
        sbA0t.append(", score=");
        sbA0t.append(num3);
        return 4HX.A0l(", botSpeakerId=", str, sbA0t);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5155Mhu() {
        MCE mce = MCE.IDLE;
        this(null, mce, mce, null, null, null, null, false, false);
    }
}
