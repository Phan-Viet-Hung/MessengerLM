package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mbj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4792Mbj {
    public final int A00;
    public final String A01;
    public final List A02;
    public final boolean A03;

    public C4792Mbj(String str, List list, int i, boolean z) {
        csz.A0n(str);
        csz.A0o(list);
        this.A01 = str;
        this.A02 = list;
        this.A00 = i;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4792Mbj) {
                C4792Mbj c4792Mbj = (C4792Mbj) obj;
                if (!this.A01.equals(c4792Mbj.A01) || !this.A02.equals(c4792Mbj.A02) || this.A00 != c4792Mbj.A00 || this.A03 != c4792Mbj.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (002.A05(this.A02, 18k.A0A(this.A01)) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A01;
        List list = this.A02;
        int i = this.A00;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("ImagineGenerateResponse(prompt=", str);
        sbA0w.append(", images=");
        sbA0w.append(list);
        sbA0w.append(", numOfImagesRequested=");
        sbA0w.append(i);
        return 7Bt.A0w(", isMEmuPrompt=", sbA0w, z);
    }
}
