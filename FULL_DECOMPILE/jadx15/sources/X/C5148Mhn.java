package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mhn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5148Mhn {
    public final C4732Mak A00;
    public final List A01;
    public final List A02;
    public final List A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public /* synthetic */ C5148Mhn(C4732Mak c4732Mak, List list, int i, boolean z, boolean z2, boolean z3) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        List listA0M = 18r.A0M(MCE.values());
        List listA0M2 = 18r.A0M(MCE.values());
        z3 = (i & 32) != 0 ? false : z3;
        if ((i & 64) != 0) {
            c4732Mak = new C4732Mak();
            c4732Mak.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        list = (i & 128) != 0 ? null : list;
        csz.A0g(listA0M);
        csz.A0h(listA0M2);
        csz.A0j(c4732Mak);
        this.A05 = z;
        this.A04 = z2;
        this.A06 = z2;
        this.A02 = listA0M;
        this.A03 = listA0M2;
        this.A07 = z3;
        this.A00 = c4732Mak;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5148Mhn) {
                C5148Mhn c5148Mhn = (C5148Mhn) obj;
                if (this.A05 != c5148Mhn.A05 || this.A04 != c5148Mhn.A04 || this.A06 != c5148Mhn.A06 || !this.A02.equals(c5148Mhn.A02) || !this.A03.equals(c5148Mhn.A03) || this.A07 != c5148Mhn.A07 || !this.A00.equals(c5148Mhn.A00) || !csz.areEqual(this.A01, c5148Mhn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06(002.A05(this.A00, 2n6.A03(this.A07, 002.A05(this.A03, 002.A05(this.A02, 2n6.A03(this.A06, 2n6.A03(this.A04, 4HW.A0A(this.A05))))))), 002.A04(this.A01)) + 2n6.A00();
    }

    public String toString() {
        boolean z = this.A05;
        boolean z2 = this.A04;
        boolean z3 = this.A06;
        List list = this.A02;
        List list2 = this.A03;
        boolean z4 = this.A07;
        C4732Mak c4732Mak = this.A00;
        List list3 = this.A01;
        StringBuilder sbA0u = 18l.A0u("ThreadEmbodimentConfig(isEmbodimentEnabled=", z);
        sbA0u.append(", doesVideoHaveAlphaMask=");
        sbA0u.append(z2);
        sbA0u.append(", isEmbodimentSegmentationEnabled=");
        sbA0u.append(z3);
        sbA0u.append(", enabledBackgroundAnimationTypes=");
        sbA0u.append(list);
        sbA0u.append(", enabledBotAnimationTypes=");
        sbA0u.append(list2);
        sbA0u.append(", isGroupEmbodimentEnabled=");
        sbA0u.append(z4);
        sbA0u.append(", sergeantBuckleyDemoPrototypeConfig=");
        sbA0u.append(c4732Mak);
        sbA0u.append(", botParticipantProfiles=");
        sbA0u.append(list3);
        sbA0u.append(", videoCropConfig=");
        sbA0u.append((Object) null);
        return 7Bt.A0w(", keepScreenOnDuringCall=", sbA0u, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C5148Mhn() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, 1023, z, z, z);
    }
}
