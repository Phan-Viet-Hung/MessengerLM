package X;

import java.util.List;

/* JADX INFO: renamed from: X.MPc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4427MPc {
    public String A00;
    public List A01;
    public List A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4427MPc) {
                C4427MPc c4427MPc = (C4427MPc) obj;
                if (!csz.areEqual(this.A02, c4427MPc.A02) || !csz.areEqual(this.A00, c4427MPc.A00) || !csz.A11() || !csz.areEqual(this.A01, c4427MPc.A01) || this.A05 != c4427MPc.A05 || this.A04 != c4427MPc.A04 || this.A03 != c4427MPc.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 2n6.A03(this.A04, 2n6.A03(this.A05, ((002.A06(this.A00, 18k.A07(this.A02)) * 31 * 31) + 18l.A04(this.A01)) * 31)));
    }

    public String toString() {
        List list = this.A02;
        String str = this.A00;
        List list2 = this.A01;
        boolean z = this.A05;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        StringBuilder sbA0t = 001.A0t(list, "AiPlannerParams(steps=");
        sbA0t.append(", surface=");
        sbA0t.append(str);
        sbA0t.append(", threadIdentifier=");
        sbA0t.append((String) null);
        sbA0t.append(", messageIdentifier=");
        sbA0t.append((String) null);
        sbA0t.append(", sources=");
        sbA0t.append(list2);
        sbA0t.append(", shouldShowSources=");
        sbA0t.append(z);
        sbA0t.append(", launchSourcesAndSteps=");
        sbA0t.append(z2);
        return 7Bt.A0w(", forceDarkMode=", sbA0t, z3);
    }
}
