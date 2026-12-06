package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4775MbS {
    public String A00;
    public String A01;
    public boolean A02;

    public static final C4775MbS A00(String str, String str2) {
        csz.A0o(str);
        csz.A0f(str2);
        C4775MbS c4775MbS = new C4775MbS();
        c4775MbS.A02 = false;
        c4775MbS.A00 = str;
        c4775MbS.A01 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4775MbS;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4775MbS) {
                C4775MbS c4775MbS = (C4775MbS) obj;
                if (this.A02 != c4775MbS.A02 || !csz.areEqual(this.A00, c4775MbS.A00) || !csz.areEqual(this.A01, c4775MbS.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A00, 4HW.A0A(this.A02)));
    }

    public String toString() {
        boolean z = this.A02;
        String str = this.A00;
        String str2 = this.A01;
        StringBuilder sbA0u = 18l.A0u("HeaderState(enabled=", z);
        sbA0u.append(", metagenRequestId=");
        sbA0u.append(str);
        return 4HX.A0l(", metagenResponseId=", str2, sbA0u);
    }
}
