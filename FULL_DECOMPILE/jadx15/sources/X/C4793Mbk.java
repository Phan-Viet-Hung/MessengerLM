package X;

/* JADX INFO: renamed from: X.Mbk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4793Mbk {
    public NRL A00;
    public String A01;
    public String A02;
    public boolean A03;

    public static C4793Mbk A00(NRL nrl, String str, String str2, boolean z) {
        csz.A0g(str);
        C4793Mbk c4793Mbk = new C4793Mbk();
        c4793Mbk.A00 = nrl;
        c4793Mbk.A01 = str2;
        c4793Mbk.A02 = str;
        c4793Mbk.A03 = z;
        return c4793Mbk;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4793Mbk) {
                C4793Mbk c4793Mbk = (C4793Mbk) obj;
                if (!csz.areEqual(this.A00, c4793Mbk.A00) || !csz.areEqual(this.A01, c4793Mbk.A01) || !csz.A11() || !csz.areEqual(this.A02, c4793Mbk.A02) || this.A03 != c4793Mbk.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A06(this.A02, AbstractC1600L6t.A06(18k.A07(this.A00), 18o.A03(this.A01))));
    }

    public String toString() {
        NRL nrl = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(nrl, "ImagineNullStateUiState(typeaheadContent=");
        sbA0t.append(", eyebrowText=");
        sbA0t.append(str);
        sbA0t.append(", emphasizedText=");
        sbA0t.append((String) null);
        sbA0t.append(", promptBarPlaceholder=");
        sbA0t.append(str2);
        return 7Bt.A0w(", alwaysShowPromptBarGenerateButton=", sbA0t, z);
    }
}
