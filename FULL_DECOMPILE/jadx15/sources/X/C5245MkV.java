package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MkV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5245MkV {
    public final MEK A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final Yod A05;
    public final boolean A06;

    public C5245MkV(MEK mek, Integer num, String str, String str2, String str3, Yod yod, boolean z) {
        csz.A0o(str);
        csz.A0j(yod);
        this.A00 = mek;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = num;
        this.A06 = z;
        this.A02 = str3;
        this.A05 = yod;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "SUGGESTED";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "POPULAR";
            case 3:
                return "SEARCH";
            default:
                return "RECENT_CONVERSATIONS";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5245MkV) {
                C5245MkV c5245MkV = (C5245MkV) obj;
                if (this.A00 != c5245MkV.A00 || !this.A03.equals(c5245MkV.A03) || !csz.areEqual(this.A04, c5245MkV.A04) || this.A01 != c5245MkV.A01 || this.A06 != c5245MkV.A06 || !csz.areEqual(this.A02, c5245MkV.A02) || !this.A05.equals(c5245MkV.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (002.A06(this.A03, 18k.A07(this.A00)) + 18o.A03(this.A04)) * 31;
        Integer num = this.A01;
        return 18k.A08(this.A05, (2n6.A03(this.A06, (iA06 + (num == null ? 0 : 4HX.A06(num, A00(num)))) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        MEK mek = this.A00;
        String str = this.A03;
        String str2 = this.A04;
        Integer num = this.A01;
        boolean z = this.A06;
        String str3 = this.A02;
        Yod yod = this.A05;
        StringBuilder sbA0t = 001.A0t(mek, "SearchData(loadingState=");
        sbA0t.append(", searchQuery=");
        sbA0t.append(str);
        AbstractC1604L6x.A1R(sbA0t, str2);
        sbA0t.append(", queryType=");
        sbA0t.append(num != null ? A00(num) : "null");
        sbA0t.append(", hasNextPage=");
        sbA0t.append(z);
        sbA0t.append(", afterCursor=");
        sbA0t.append(str3);
        return 18n.A0U(yod, ", personas=", sbA0t);
    }

    public C5245MkV() {
        this(MEK.Initial, null, "", null, null, huj.A01, false);
    }
}
