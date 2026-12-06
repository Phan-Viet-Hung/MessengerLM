package X;

/* JADX INFO: renamed from: X.MPs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4443MPs {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public java.util.Map A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4443MPs) {
                C4443MPs c4443MPs = (C4443MPs) obj;
                if (!csz.areEqual(this.A03, c4443MPs.A03) || !csz.areEqual(this.A04, c4443MPs.A04) || !csz.areEqual(this.A01, c4443MPs.A01) || this.A06 != c4443MPs.A06 || this.A00 != c4443MPs.A00 || !csz.areEqual(this.A02, c4443MPs.A02) || !csz.areEqual(this.A05, c4443MPs.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A06, (((18k.A0A(this.A03) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A01)) * 31);
        Integer num = this.A00;
        return 18k.A08(this.A05, (((iA03 + (num == null ? 0 : 4HX.A06(num, AbstractC4551MUc.A00(num)))) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A01;
        boolean z = this.A06;
        Integer num = this.A00;
        String str4 = this.A02;
        java.util.Map map = this.A05;
        StringBuilder sbA0w = 001.A0w("SourceParams(title=", str);
        sbA0w.append(", url=");
        sbA0w.append(str2);
        sbA0w.append(", imageUri=");
        sbA0w.append(str3);
        sbA0w.append(", showIcon=");
        sbA0w.append(z);
        sbA0w.append(", sourceType=");
        sbA0w.append(num != null ? AbstractC4551MUc.A00(num) : "null");
        sbA0w.append(", sourceEntityId=");
        sbA0w.append(str4);
        return 18n.A0U(map, ", imageSourceExtras=", sbA0w);
    }
}
