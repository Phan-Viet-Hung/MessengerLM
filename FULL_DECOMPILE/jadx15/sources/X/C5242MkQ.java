package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5242MkQ {
    public String A00;
    public Yod A01;
    public Yod A02;
    public boolean A03;

    public C5242MkQ() {
        ArrayList arrayListA10 = 001.A10(12);
        int i = 0;
        do {
            arrayListA10.add(null);
            i++;
        } while (i < 12);
        Yod yodA02 = EyS.A02(arrayListA10);
        huj hujVar = huj.A01;
        this.A02 = yodA02;
        this.A00 = "";
        this.A01 = hujVar;
        this.A03 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5242MkQ A00(String str, Yod yod, Yod yod2, boolean z) {
        csz.A0o(str);
        csz.A0f(yod2);
        C5242MkQ c5242MkQ = new C5242MkQ();
        c5242MkQ.A02 = yod;
        c5242MkQ.A00 = str;
        c5242MkQ.A01 = yod2;
        c5242MkQ.A03 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5242MkQ;
    }

    public static boolean A01(C5242MkQ c5242MkQ, Object obj, String str, Yod yod, Yoq yoq) {
        return yoq.AYl(obj, A00(str, yod, c5242MkQ.A01, c5242MkQ.A03));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5242MkQ) {
                C5242MkQ c5242MkQ = (C5242MkQ) obj;
                if (!csz.areEqual(this.A02, c5242MkQ.A02) || !csz.areEqual(this.A00, c5242MkQ.A00) || !csz.areEqual(this.A01, c5242MkQ.A01) || this.A03 != c5242MkQ.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A05(this.A01, 002.A06(this.A00, 002.A04(this.A02) * 31)));
    }

    public String toString() {
        Yod yod = this.A02;
        String str = this.A00;
        Yod yod2 = this.A01;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(yod, "UiState(presets=");
        sbA0t.append(", composerText=");
        sbA0t.append(str);
        sbA0t.append(", composerAttachments=");
        sbA0t.append(yod2);
        return 7Bt.A0w(", isSubmitting=", sbA0t, z);
    }
}
