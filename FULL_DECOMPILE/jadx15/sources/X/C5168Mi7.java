package X;

import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mi7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5168Mi7 {
    public T1k A00;
    public final int A01;
    public final T1k A02;
    public final ColorData A03;
    public final ColorData A04;
    public final CdsBottomSheetDimmingBehaviour A05;
    public final Vkp A06;
    public final MEJ A07;
    public final NR6 A08;
    public final Float A09;
    public final Integer A0A;
    public final Function0 A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C5168Mi7(T1k t1k, T1k t1k2, ColorData colorData, ColorData colorData2, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, Vkp vkp, MEJ mej, NR6 nr6, Float f, Integer num, Function0 function0, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        csz.A0o(mej);
        csz.A0g(num);
        this.A06 = vkp;
        this.A07 = mej;
        this.A01 = i;
        this.A0A = num;
        this.A05 = cdsBottomSheetDimmingBehaviour;
        this.A0B = function0;
        this.A00 = t1k;
        this.A0C = z;
        this.A0D = z2;
        this.A0F = z3;
        this.A0H = z4;
        this.A04 = colorData;
        this.A03 = colorData2;
        this.A0E = z5;
        this.A02 = t1k2;
        this.A0G = z6;
        this.A09 = f;
        this.A08 = nr6;
        this.A0I = z7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5168Mi7) {
                C5168Mi7 c5168Mi7 = (C5168Mi7) obj;
                if (!this.A06.equals(c5168Mi7.A06) || this.A07 != c5168Mi7.A07 || this.A01 != c5168Mi7.A01 || this.A0A != c5168Mi7.A0A || !this.A05.equals(c5168Mi7.A05) || !csz.areEqual(this.A0B, c5168Mi7.A0B) || this.A00 != c5168Mi7.A00 || this.A0C != c5168Mi7.A0C || this.A0D != c5168Mi7.A0D || this.A0F != c5168Mi7.A0F || this.A0H != c5168Mi7.A0H || !csz.areEqual(this.A04, c5168Mi7.A04) || !csz.areEqual(this.A03, c5168Mi7.A03) || this.A0E != c5168Mi7.A0E || this.A02 != c5168Mi7.A02 || this.A0G != c5168Mi7.A0G || !csz.areEqual(this.A09, c5168Mi7.A09) || !csz.areEqual(this.A08, c5168Mi7.A08) || this.A0I != c5168Mi7.A0I) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = (002.A05(this.A07, 18k.A07(this.A06)) + this.A01) * 31;
        Integer num = this.A0A;
        return 2n6.A02(this.A0I, (((2n6.A03(this.A0G, (2n6.A03(this.A0E, (((2n6.A03(this.A0H, 2n6.A03(this.A0F, 2n6.A03(this.A0D, 2n6.A03(this.A0C, (((002.A05(this.A05, AbstractC1603L6w.A05(num, UsJ.A02(num), iA05)) + 002.A04(this.A0B)) * 31) + 002.A04(this.A00)) * 31)))) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A09)) * 31) + 18l.A04(this.A08)) * 31);
    }

    public String toString() {
        Vkp vkp = this.A06;
        MEJ mej = this.A07;
        int i = this.A01;
        Integer num = this.A0A;
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = this.A05;
        Function0 function0 = this.A0B;
        T1k t1k = this.A00;
        boolean z = this.A0C;
        boolean z2 = this.A0D;
        boolean z3 = this.A0F;
        boolean z4 = this.A0H;
        ColorData colorData = this.A04;
        ColorData colorData2 = this.A03;
        boolean z5 = this.A0E;
        T1k t1k2 = this.A02;
        boolean z6 = this.A0G;
        Float f = this.A09;
        NR6 nr6 = this.A08;
        boolean z7 = this.A0I;
        StringBuilder sbA0t = 001.A0t(vkp, "BottomSheetContainerParams(layoutConfig=");
        sbA0t.append(", darkModeConfig=");
        sbA0t.append(mej);
        sbA0t.append(", keyboardSoftInputMode=");
        sbA0t.append(i);
        sbA0t.append(", keyboardMode=");
        sbA0t.append(UsJ.A02(num));
        sbA0t.append(", dimmingBehaviour=");
        sbA0t.append(cdsBottomSheetDimmingBehaviour);
        sbA0t.append(", backButtonOverride=");
        sbA0t.append(function0);
        sbA0t.append(", animationType=");
        sbA0t.append(t1k);
        sbA0t.append(", addToBackStack=");
        sbA0t.append(z);
        sbA0t.append(", disableDragToDismiss=");
        sbA0t.append(z2);
        sbA0t.append(", removeGradientBackground=");
        sbA0t.append(z3);
        sbA0t.append(", skipExitAnimation=");
        sbA0t.append(z4);
        sbA0t.append(", solidBackgroundColor=");
        sbA0t.append(colorData);
        sbA0t.append(", dragHandleColor=");
        sbA0t.append(colorData2);
        sbA0t.append(", enableEdgeToEdge=");
        sbA0t.append(z5);
        sbA0t.append(", dismissAnimationType=");
        sbA0t.append(t1k2);
        sbA0t.append(", setBottomSheetActive=");
        sbA0t.append(z6);
        sbA0t.append(", expandedAutoSheetModeInitialHeightPct=");
        sbA0t.append(f);
        sbA0t.append(", navigationObjectSet=");
        sbA0t.append(nr6);
        return 7Bt.A0w(", useHostAppNavigation=", sbA0t, z7);
    }

    public C5168Mi7() {
        this(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), MEJ.Default, null, null, 0Rv.A0N, null, 48, true, false, false, false, false, true, false);
    }
}
