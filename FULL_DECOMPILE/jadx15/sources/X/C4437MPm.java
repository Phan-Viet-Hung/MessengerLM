package X;

/* JADX INFO: renamed from: X.MPm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4437MPm {
    public MBD A00;
    public MO2 A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4437MPm) {
                C4437MPm c4437MPm = (C4437MPm) obj;
                if (!csz.areEqual(this.A02, c4437MPm.A02) || !csz.areEqual(this.A04, c4437MPm.A04) || !csz.areEqual(this.A05, c4437MPm.A05) || !csz.areEqual(this.A03, c4437MPm.A03) || !csz.areEqual(this.A01, c4437MPm.A01) || this.A00 != c4437MPm.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 002.A05(this.A01, ((((((18o.A03(this.A02) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A05)) * 31) + 4HW.A07(this.A03)) * 31));
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A04;
        String str3 = this.A05;
        String str4 = this.A03;
        MO2 mo2 = this.A01;
        MBD mbd = this.A00;
        StringBuilder sbA0w = 001.A0w("WriteWithAIContext(initialContent=", str);
        AbstractC1604L6x.A13(", prefetchedSuggestion=", str2, str3, sbA0w);
        sbA0w.append(", initialPromptRequestId=");
        sbA0w.append(str4);
        sbA0w.append(", requestInput=");
        sbA0w.append(mo2);
        return 18n.A0U(mbd, ", suggestedPromptType=", sbA0w);
    }
}
