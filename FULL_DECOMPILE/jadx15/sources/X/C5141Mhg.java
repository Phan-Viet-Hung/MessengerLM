package X;

/* JADX INFO: renamed from: X.Mhg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5141Mhg {
    public final int A00;
    public final C4991Mf0 A01;
    public final InterfaceC6682NRc A02;
    public final C4733Mal A03;
    public final String A04;
    public final String A05;

    public C5141Mhg(C4991Mf0 c4991Mf0, InterfaceC6682NRc interfaceC6682NRc, C4733Mal c4733Mal, String str, String str2, int i) {
        this.A05 = str;
        this.A04 = str2;
        this.A02 = interfaceC6682NRc;
        this.A03 = c4733Mal;
        this.A00 = i;
        this.A01 = c4991Mf0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5141Mhg) {
                C5141Mhg c5141Mhg = (C5141Mhg) obj;
                if (!csz.areEqual(this.A05, c5141Mhg.A05) || !csz.areEqual(this.A04, c5141Mhg.A04) || !this.A02.equals(c5141Mhg.A02) || !csz.areEqual(this.A03, c5141Mhg.A03) || this.A00 != c5141Mhg.A00 || !this.A01.equals(c5141Mhg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, (((002.A05(this.A02, ((18o.A03(this.A05) * 31) + 18o.A03(this.A04)) * 31) + 18l.A04(this.A03)) * 31) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A04;
        InterfaceC6682NRc interfaceC6682NRc = this.A02;
        C4733Mal c4733Mal = this.A03;
        int i = this.A00;
        C4991Mf0 c4991Mf0 = this.A01;
        StringBuilder sbA0w = 001.A0w("UIState(promptText=", str);
        sbA0w.append(", promptContextToken=");
        sbA0w.append(str2);
        sbA0w.append(", responseBodyState=");
        sbA0w.append(interfaceC6682NRc);
        sbA0w.append(", composerState=");
        sbA0w.append(c4733Mal);
        sbA0w.append(", bottomPaddingPx=");
        sbA0w.append(i);
        return 18n.A0U(c4991Mf0, ", feedbackFlow=", sbA0w);
    }

    public C5141Mhg() {
        this(C4991Mf0.A00, C6157N4k.A00, null, null, null, 0);
    }
}
