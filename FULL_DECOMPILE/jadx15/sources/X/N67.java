package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N67 implements InterfaceC7007Nbc {
    public final MG5 A00;
    public final MFP A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06 = QJa.A00;

    public N67(MG5 mg5, MFP mfp, String str, String str2, String str3, String str4) {
        this.A04 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A01 = mfp;
        this.A00 = mg5;
        this.A02 = str4;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "follow_up_suggestion_pill";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N67) {
                N67 n67 = (N67) obj;
                if (!this.A04.equals(n67.A04) || !csz.areEqual(this.A05, n67.A05) || !csz.areEqual(this.A03, n67.A03) || this.A01 != n67.A01 || this.A00 != n67.A00 || !csz.areEqual(this.A02, n67.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((18k.A0A(this.A04) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A05;
        String str3 = this.A03;
        MFP mfp = this.A01;
        MG5 mg5 = this.A00;
        String str4 = this.A02;
        StringBuilder sbA0w = 001.A0w("FollowUpSuggestionPillSectionContent(promptText=", str);
        sbA0w.append(", category=");
        sbA0w.append(str2);
        AbstractC1604L6x.A1M(sbA0w, str3);
        sbA0w.append(", destination=");
        sbA0w.append(mfp);
        sbA0w.append(ANQ.A00(85));
        sbA0w.append(mg5);
        return 4HX.A0l(", displayText=", str4, sbA0w);
    }
}
