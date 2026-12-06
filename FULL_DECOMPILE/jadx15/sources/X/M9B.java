package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9B extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public NT6 A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Function1 A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9B) {
                M9B m9b = (M9B) obj;
                if (!csz.areEqual(this.A00, m9b.A00) || this.A02 != m9b.A02 || !csz.areEqual(this.A05, m9b.A05) || !csz.areEqual(this.A06, m9b.A06) || this.A08 != m9b.A08 || !csz.areEqual(this.A04, m9b.A04) || !csz.areEqual(this.A03, m9b.A03) || !csz.areEqual(this.A01, m9b.A01) || !csz.areEqual(this.A07, m9b.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, (002.A06(this.A03, 002.A06(this.A04, 2n6.A03(this.A08, 002.A06(this.A06, 002.A06(this.A05, (18k.A07(this.A00) + AbstractC4952MeM.A00(this.A02)) * 31))))) + 2n6.A00()) * 31) + 002.A04(this.A07);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        Integer num = this.A02;
        String str = this.A05;
        String str2 = this.A06;
        boolean z = this.A08;
        String str3 = this.A04;
        String str4 = this.A03;
        NT6 nt6 = this.A01;
        Function1 function1 = this.A07;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "ThreadPromptSheetArgs(foaUserSession=");
        sbA0t.append(", metaAiPromptSheetAppSurface=");
        sbA0t.append(AbstractC4952MeM.A01(num));
        AbstractC1604L6x.A1P(sbA0t, str);
        sbA0t.append(", threadType=");
        sbA0t.append(str2);
        AbstractC1604L6x.A1V(sbA0t, z);
        AbstractC1604L6x.A1A(", creationSessionId=", str3, str4, sbA0t);
        sbA0t.append(", isDarkModeForced=");
        sbA0t.append(false);
        sbA0t.append(", metaAIPromptSheetMessagesHelper=");
        sbA0t.append(nt6);
        return 18n.A0U(function1, ", onComposerTapped=", sbA0t);
    }
}
