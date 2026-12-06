package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4798Mbp {
    public Boolean A00 = null;
    public C4829McL A02 = null;
    public C4741Mat A03 = null;
    public String A01 = null;

    public C4798Mbp() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4798Mbp) {
                C4798Mbp c4798Mbp = (C4798Mbp) obj;
                if (!csz.areEqual(this.A00, c4798Mbp.A00) || !csz.areEqual(this.A02, c4798Mbp.A02) || !csz.areEqual(this.A03, c4798Mbp.A03) || !csz.areEqual(this.A01, c4798Mbp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((002.A04(this.A00) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A03)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        Boolean bool = this.A00;
        C4829McL c4829McL = this.A02;
        C4741Mat c4741Mat = this.A03;
        String str = this.A01;
        StringBuilder sbA0t = 001.A0t(bool, "UnifiedResponseVideoMetadata(isLipSync=");
        sbA0t.append(", musicClipInfo=");
        sbA0t.append(c4829McL);
        sbA0t.append(", textToSpeechInfo=");
        sbA0t.append(c4741Mat);
        return 4HX.A0l(ANQ.A00(186), str, sbA0t);
    }
}
