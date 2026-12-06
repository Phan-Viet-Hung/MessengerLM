package X;

/* JADX INFO: renamed from: X.Mi6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5167Mi6 {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C5167Mi6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.A05 = z;
        this.A06 = z2;
        this.A0G = z3;
        this.A08 = z4;
        this.A07 = z5;
        this.A0D = z6;
        this.A09 = true;
        this.A03 = z7;
        this.A0B = z8;
        this.A0H = z9;
        this.A0C = z10;
        this.A04 = z11;
        this.A0A = z12;
        this.A01 = z13;
        this.A00 = z14;
        this.A0E = z15;
        this.A0I = z16;
        this.A02 = z17;
        this.A0F = z18;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5167Mi6) {
                C5167Mi6 c5167Mi6 = (C5167Mi6) obj;
                if (this.A05 != c5167Mi6.A05 || this.A06 != c5167Mi6.A06 || this.A0G != c5167Mi6.A0G || this.A08 != c5167Mi6.A08 || this.A07 != c5167Mi6.A07 || this.A0D != c5167Mi6.A0D || this.A03 != c5167Mi6.A03 || this.A0B != c5167Mi6.A0B || this.A0H != c5167Mi6.A0H || this.A0C != c5167Mi6.A0C || this.A04 != c5167Mi6.A04 || this.A0A != c5167Mi6.A0A || this.A01 != c5167Mi6.A01 || this.A00 != c5167Mi6.A00 || this.A0E != c5167Mi6.A0E || this.A0I != c5167Mi6.A0I || this.A02 != c5167Mi6.A02 || this.A0F != c5167Mi6.A0F) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(false, 2n6.A03(this.A0F, 2n6.A03(this.A02, 2n6.A03(this.A0I, 2n6.A03(this.A0E, 2n6.A03(this.A00, 2n6.A03(this.A01, 2n6.A03(this.A0A, 2n6.A03(this.A04, 2n6.A03(this.A0C, 2n6.A03(this.A0H, 2n6.A03(false, 2n6.A03(this.A0B, 2n6.A03(false, 2n6.A03(this.A03, 2n6.A03(true, 2n6.A03(false, 2n6.A03(this.A0D, 2n6.A03(this.A07, 2n6.A03(false, 2n6.A03(this.A08, 2n6.A03(false, 2n6.A03(this.A0G, 2n6.A03(this.A06, 4HW.A0A(this.A05)))))))))))))))))))))))));
    }

    public String toString() {
        boolean z = this.A05;
        boolean z2 = this.A06;
        boolean z3 = this.A0G;
        boolean z4 = this.A08;
        boolean z5 = this.A07;
        boolean z6 = this.A0D;
        boolean z7 = this.A03;
        boolean z8 = this.A0B;
        boolean z9 = this.A0H;
        boolean z10 = this.A0C;
        boolean z11 = this.A04;
        boolean z12 = this.A0A;
        boolean z13 = this.A01;
        boolean z14 = this.A00;
        boolean z15 = this.A0E;
        boolean z16 = this.A0I;
        boolean z17 = this.A02;
        boolean z18 = this.A0F;
        StringBuilder sbA0u = 18l.A0u("MetaAiSourcesConfig(shouldShowAddOnIcon=", z);
        sbA0u.append(", shouldShowCitationNumbers=");
        sbA0u.append(z2);
        sbA0u.append(", useReferencesSubtitle=");
        sbA0u.append(z3);
        sbA0u.append(", useSourceContentType=");
        sbA0u.append(false);
        sbA0u.append(", shouldShowSubtitleIconLeft=");
        sbA0u.append(z4);
        sbA0u.append(", tintFavIconColorGrey=");
        sbA0u.append(false);
        sbA0u.append(", shouldShowDividerLine=");
        sbA0u.append(z5);
        sbA0u.append(", useBorderColorTransparent=");
        sbA0u.append(z6);
        sbA0u.append(", useBorderColorEmphasized=");
        sbA0u.append(false);
        sbA0u.append(", showBorder=");
        sbA0u.append(true);
        sbA0u.append(", isContextual=");
        sbA0u.append(z7);
        sbA0u.append(", overrideDragHandleColor=");
        sbA0u.append(false);
        sbA0u.append(", showPlaceHolderIconInBottomSheet=");
        sbA0u.append(z8);
        sbA0u.append(", showPlaceHolderIconWhileFaviconLoads=");
        sbA0u.append(false);
        sbA0u.append(", useSeeDetailsSourcesCTA=");
        sbA0u.append(z9);
        sbA0u.append(", showSourcesIconInFooter=");
        sbA0u.append(z10);
        sbA0u.append(", shouldOpenCitationInBrowser=");
        sbA0u.append(z11);
        sbA0u.append(", showDateTextInSubtitle=");
        sbA0u.append(z12);
        sbA0u.append(", isBubbleless=");
        sbA0u.append(z13);
        sbA0u.append(", hideTitleNavigationButton=");
        sbA0u.append(z14);
        sbA0u.append(", useDeemphasizedBackground=");
        sbA0u.append(z15);
        sbA0u.append(", useTransparentCellBackground=");
        sbA0u.append(z16);
        sbA0u.append(", isCompact=");
        sbA0u.append(z17);
        sbA0u.append(", useHeadline3EmphasizedTitle=");
        sbA0u.append(z18);
        return 7Bt.A0w(", useCompactSectionedLayout=", sbA0u, false);
    }

    public C5167Mi6() {
        this(true, true, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false);
    }
}
