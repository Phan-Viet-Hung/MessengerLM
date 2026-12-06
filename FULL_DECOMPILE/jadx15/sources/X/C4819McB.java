package X;

/* JADX INFO: renamed from: X.McB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4819McB {
    public static final java.util.Map A06 = 4NS.A0M(new 02y[]{C5119MhJ.A00(null, MDU.H1, 22.0f, 700), C5119MhJ.A00(null, MDU.H2, 18.0f, 700), C5119MhJ.A00(null, MDU.H3, 16.0f, 550), C5119MhJ.A00(null, MDU.H4, 16.0f, 550), C5119MhJ.A00(null, MDU.H5, 14.0f, 550), C5119MhJ.A00(null, MDU.H6, 12.0f, 550)});
    public int A00;
    public int A01;
    public int A02;
    public Integer A03;
    public java.util.Map A04;
    public java.util.Map A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4819McB) {
                C4819McB c4819McB = (C4819McB) obj;
                if (this.A02 != c4819McB.A02 || this.A01 != c4819McB.A01 || !csz.areEqual(this.A03, c4819McB.A03) || this.A00 != c4819McB.A00 || !csz.areEqual(this.A04, c4819McB.A04) || !csz.areEqual(this.A05, c4819McB.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A05, 002.A05(this.A04, ((((((((this.A02 * 31) + this.A01) * 31) + 002.A04((Object) null)) * 31) + 18l.A04(this.A03)) * 31) + this.A00) * 31));
    }

    public String toString() {
        int i = this.A02;
        int i2 = this.A01;
        Integer num = this.A03;
        int i3 = this.A00;
        java.util.Map map = this.A04;
        java.util.Map map2 = this.A05;
        StringBuilder sbA0s = 001.A0s(i, "HeadingFormatConfig(verticalPaddingForStartOrEndPx=");
        sbA0s.append(", verticalPaddingForMiddlePx=");
        sbA0s.append(i2);
        sbA0s.append(", topSpacing=");
        sbA0s.append((Object) null);
        sbA0s.append(", bottomSpacing=");
        sbA0s.append(num);
        sbA0s.append(", maxLevel=");
        sbA0s.append(i3);
        sbA0s.append(", headerSpacingForLevel=");
        sbA0s.append(map);
        return 18n.A0U(map2, ", headerStyleForLevel=", sbA0s);
    }
}
