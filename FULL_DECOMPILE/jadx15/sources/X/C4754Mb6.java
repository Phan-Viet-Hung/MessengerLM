package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mb6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4754Mb6 {
    public MJ2 A00;
    public String A01;

    public static boolean A00(C4754Mb6 c4754Mb6, MJ2 mj2, Object obj, Yoq yoq) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = c4754Mb6.A01;
        csz.A0n(str);
        C4754Mb6 c4754Mb7 = new C4754Mb6();
        c4754Mb7.A01 = str;
        c4754Mb7.A00 = mj2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return yoq.AYl(obj, c4754Mb7);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4754Mb6) {
                C4754Mb6 c4754Mb6 = (C4754Mb6) obj;
                if (!csz.areEqual(this.A01, c4754Mb6.A01) || !csz.areEqual(this.A00, c4754Mb6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", content=", 001.A0w("DeterministicAskMetaAiUIState(prompt=", this.A01));
    }
}
