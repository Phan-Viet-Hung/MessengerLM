package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4837McT {
    public int A02 = 0;
    public boolean A08 = false;
    public boolean A0A = false;
    public boolean A0C = false;
    public Function0 A06 = null;
    public boolean A0B = false;
    public C4713MaP A03 = null;
    public C6403NEb A05 = null;
    public NTK A07 = null;
    public InterfaceC7030Nbz A04 = null;
    public int A01 = 0;
    public int A00 = 0;
    public boolean A09 = false;

    public C4837McT() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4837McT) {
                C4837McT c4837McT = (C4837McT) obj;
                if (this.A02 != c4837McT.A02 || this.A08 != c4837McT.A08 || this.A0A != c4837McT.A0A || this.A0C != c4837McT.A0C || !csz.areEqual(this.A06, c4837McT.A06) || this.A0B != c4837McT.A0B || !csz.areEqual(this.A03, c4837McT.A03) || !csz.areEqual(this.A05, c4837McT.A05) || !csz.areEqual(this.A07, c4837McT.A07) || !csz.areEqual(this.A04, c4837McT.A04) || this.A01 != c4837McT.A01 || this.A00 != c4837McT.A00 || this.A09 != c4837McT.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A09, (((AbstractC1600L6t.A06((AbstractC1600L6t.A06((2n6.A03(this.A0B, (2n6.A03(this.A0C, 2n6.A03(this.A0A, 2n6.A03(this.A08, this.A02 * 31))) + 002.A04(this.A06)) * 31) + 002.A04(this.A03)) * 31, 002.A04(this.A05)) + 002.A04(this.A07)) * 31, 002.A04(this.A04)) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        int i = this.A02;
        boolean z = this.A08;
        boolean z2 = this.A0A;
        boolean z3 = this.A0C;
        Function0 function0 = this.A06;
        boolean z4 = this.A0B;
        C4713MaP c4713MaP = this.A03;
        C6403NEb c6403NEb = this.A05;
        NTK ntk = this.A07;
        InterfaceC7030Nbz interfaceC7030Nbz = this.A04;
        int i2 = this.A01;
        int i3 = this.A00;
        boolean z5 = this.A09;
        StringBuilder sbA0s = 001.A0s(i, "RichResponseViewExtras(sectionIndex=");
        sbA0s.append(", isBottomSection=");
        sbA0s.append(z);
        sbA0s.append(", isInHScroll=");
        sbA0s.append(z2);
        sbA0s.append(", useTextStreamingCallback=");
        sbA0s.append(z3);
        sbA0s.append(", onOpenItemCTAClick=");
        sbA0s.append(function0);
        sbA0s.append(", showDateInContainerIfExists=");
        sbA0s.append(z4);
        sbA0s.append(", loggingInfo=");
        sbA0s.append(c4713MaP);
        sbA0s.append(", richResponseContainerConfig=");
        sbA0s.append(c6403NEb);
        sbA0s.append(", richResponseGestureHandler=");
        sbA0s.append((Object) null);
        sbA0s.append(", componentResolver=");
        sbA0s.append(ntk);
        sbA0s.append(", richResponseComponentsFactory=");
        sbA0s.append(interfaceC7030Nbz);
        sbA0s.append(", sideBySideLauncherConfig=");
        sbA0s.append((Object) null);
        sbA0s.append(", cardItemPosition=");
        sbA0s.append(i2);
        sbA0s.append(", cardItemCount=");
        sbA0s.append(i3);
        return 7Bt.A0w(", isInFooter=", sbA0s, z5);
    }
}
