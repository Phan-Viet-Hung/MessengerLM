package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5129MhT {
    public EnumC4147MDq A00;
    public List A01;
    public boolean A02;
    public boolean A03;

    public C5129MhT() {
        QJa qJa = QJa.A00;
        EnumC4147MDq enumC4147MDq = EnumC4147MDq.A03;
        this.A01 = qJa;
        this.A03 = false;
        this.A00 = enumC4147MDq;
        this.A02 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5129MhT A00(EnumC4147MDq enumC4147MDq, List list, boolean z, boolean z2) {
        csz.A0n(list);
        csz.A0f(enumC4147MDq);
        C5129MhT c5129MhT = new C5129MhT();
        c5129MhT.A01 = list;
        c5129MhT.A03 = z;
        c5129MhT.A00 = enumC4147MDq;
        c5129MhT.A02 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5129MhT;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5129MhT) {
                C5129MhT c5129MhT = (C5129MhT) obj;
                if (!csz.areEqual(this.A01, c5129MhT.A01) || this.A03 != c5129MhT.A03 || this.A00 != c5129MhT.A00 || this.A02 != c5129MhT.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 002.A05(this.A00, 2n6.A03(this.A03, 18k.A07(this.A01))));
    }

    public String toString() {
        List list = this.A01;
        boolean z = this.A03;
        EnumC4147MDq enumC4147MDq = this.A00;
        boolean z2 = this.A02;
        StringBuilder sbA0t = 001.A0t(list, "MEmuProfileState(profiles=");
        sbA0t.append(", isLoading=");
        sbA0t.append(z);
        sbA0t.append(", permission=");
        sbA0t.append(enumC4147MDq);
        return 7Bt.A0w(", hasOwnMemuProfile=", sbA0t, z2);
    }
}
