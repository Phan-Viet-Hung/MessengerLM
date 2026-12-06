package X;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5316MmJ {
    public final C4753Mb5 A00;
    public final C5128MhS A01;
    public final EnumC4147MDq A02;
    public final String A03;
    public final List A04;
    public final boolean A05;
    public final boolean A06;

    public C5316MmJ(C4753Mb5 c4753Mb5, C5128MhS c5128MhS, EnumC4147MDq enumC4147MDq, String str, List list) {
        this.A00 = c4753Mb5;
        this.A04 = list;
        this.A01 = c5128MhS;
        this.A02 = enumC4147MDq;
        this.A03 = str;
        this.A06 = c5128MhS.A03;
        this.A05 = 002.A0q(list.size(), c5128MhS.A02.size());
    }

    public static C5316MmJ A00(C4753Mb5 c4753Mb5, C5316MmJ c5316MmJ, C5128MhS c5128MhS, List list) {
        return new C5316MmJ(c4753Mb5, c5128MhS, c5316MmJ.A02, c5316MmJ.A03, list);
    }

    public static C5316MmJ A01(C5316MmJ c5316MmJ, C5120MhK c5120MhK, List list) {
        csz.A0o(list);
        C4753Mb5 c4753Mb5 = new C4753Mb5();
        c4753Mb5.A00 = c5120MhK;
        c4753Mb5.A01 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C5316MmJ(c4753Mb5, c5316MmJ.A01, c5316MmJ.A02, c5316MmJ.A03, c5316MmJ.A04);
    }

    public static void A02(C5316MmJ c5316MmJ, M6U m6u, String str) {
        m6u.A06 = new C5316MmJ(c5316MmJ.A00, c5316MmJ.A01, c5316MmJ.A02, str, c5316MmJ.A04);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5316MmJ) {
                C5316MmJ c5316MmJ = (C5316MmJ) obj;
                if (!this.A00.equals(c5316MmJ.A00) || !this.A04.equals(c5316MmJ.A04) || !this.A01.equals(c5316MmJ.A01) || this.A02 != c5316MmJ.A02 || !csz.areEqual(this.A03, c5316MmJ.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A01, 002.A05(this.A04, 18k.A07(this.A00))) + 002.A04(this.A02)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        C4753Mb5 c4753Mb5 = this.A00;
        List list = this.A04;
        C5128MhS c5128MhS = this.A01;
        EnumC4147MDq enumC4147MDq = this.A02;
        String str = this.A03;
        StringBuilder sbA0t = 001.A0t(c4753Mb5, "MEmuOnboardingData(allPosesData=");
        sbA0t.append(", userUploadedImages=");
        sbA0t.append(list);
        sbA0t.append(", profileResponse=");
        sbA0t.append(c5128MhS);
        sbA0t.append(", selectedSwapMePermission=");
        sbA0t.append(enumC4147MDq);
        return 4HX.A0l(", voiceCloneAudioHandle=", str, sbA0t);
    }

    public /* synthetic */ C5316MmJ(C4753Mb5 c4753Mb5, C5128MhS c5128MhS, EnumC4147MDq enumC4147MDq, String str, List list, DefaultConstructorMarker defaultConstructorMarker, int i) {
        QJa qJa = QJa.A00;
        C4753Mb5 c4753Mb6 = new C4753Mb5();
        c4753Mb6.A00 = null;
        c4753Mb6.A01 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        huj hujVar = huj.A01;
        this(c4753Mb6, new C5128MhS(null, hujVar, hujVar, false), null, null, qJa);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5316MmJ() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31);
    }
}
