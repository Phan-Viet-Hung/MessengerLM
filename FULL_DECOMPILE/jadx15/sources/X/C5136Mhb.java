package X;

/* JADX INFO: renamed from: X.Mhb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5136Mhb {
    public final long A00;
    public final 1Rt A01;
    public final MCS A02;
    public final C4744Maw A03;
    public final Integer A04;
    public final Integer A05;

    public /* synthetic */ C5136Mhb(C4744Maw c4744Maw, Integer num, Integer num2, int i, long j) {
        num = (i & 2) != 0 ? 0Rv.A00 : num;
        j = (i & 4) != 0 ? 2J6.A0J() : j;
        MCS mcs = MCS.ICON_PRIMARY;
        num2 = (i & 16) != 0 ? null : num2;
        20X r0 = 1Rt.A02;
        csz.A0o(num);
        this.A03 = c4744Maw;
        this.A05 = num;
        this.A00 = j;
        this.A02 = mcs;
        this.A04 = num2;
        this.A01 = r0;
    }

    public static C3209LpN A00(C4744Maw c4744Maw, Integer num, int i, long j) {
        return new C3209LpN(new C5136Mhb(c4744Maw, num, Integer.valueOf(i), 104, j));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5136Mhb) {
                C5136Mhb c5136Mhb = (C5136Mhb) obj;
                if (!this.A03.equals(c5136Mhb.A03) || this.A05 != c5136Mhb.A05 || this.A00 != c5136Mhb.A00 || this.A02 != c5136Mhb.A02 || !csz.areEqual(this.A04, c5136Mhb.A04) || !this.A01.equals(c5136Mhb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A03);
        int iIntValue = this.A05.intValue();
        return 18k.A08(this.A01, AbstractC1600L6t.A06(002.A05(this.A02, Dhl.A03(this.A00, Dhl.A0I(1 != iIntValue ? "OUTLINE" : "FILLED", iIntValue, iA07))), 002.A04(this.A04)));
    }

    public String toString() {
        C4744Maw c4744Maw = this.A03;
        Integer num = this.A05;
        String strA09 = 1S9.A09(this.A00);
        MCS mcs = this.A02;
        Integer num2 = this.A04;
        1Rt r2 = this.A01;
        StringBuilder sbA0t = 001.A0t(c4744Maw, "ArenaFoaIconProps(icon=");
        sbA0t.append(1 - AbstractC1603L6w.A06(num, ", variant=", sbA0t) != 0 ? "OUTLINE" : "FILLED");
        sbA0t.append(", size=");
        sbA0t.append(strA09);
        sbA0t.append(", color=");
        sbA0t.append(mcs);
        sbA0t.append(", colorOverride=");
        sbA0t.append(num2);
        AbstractC1604L6x.A1U(sbA0t, "");
        return 18n.A0U(r2, ", style=", sbA0t);
    }
}
