package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9D extends AbstractC6053N0b {
    public InterfaceC6707NSb A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;
    public boolean A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9D) {
                M9D m9d = (M9D) obj;
                if (!csz.areEqual(this.A00, m9d.A00) || !csz.areEqual(this.A05, m9d.A05) || !csz.areEqual(this.A06, m9d.A06) || this.A02 != m9d.A02 || !csz.areEqual(this.A07, m9d.A07) || !csz.areEqual(this.A08, m9d.A08) || this.A0A != m9d.A0A || !csz.areEqual(this.A09, m9d.A09) || this.A01 != m9d.A01 || !csz.areEqual(this.A04, m9d.A04) || !csz.areEqual(this.A03, m9d.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (2n6.A03(this.A0A, 002.A06(this.A08, 002.A06(this.A07, (002.A06(this.A06, 002.A06(this.A05, 18k.A07(this.A00))) + AbstractC4952MeM.A00(this.A02)) * 31))) + 002.A04(this.A09)) * 31;
        Integer num = this.A01;
        return 4HW.A08(this.A03, 002.A06(this.A04, AbstractC1603L6w.A05(num, iOQ.A00(num), iA03)));
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        String str = this.A05;
        String str2 = this.A06;
        Integer num = this.A02;
        String str3 = this.A07;
        String str4 = this.A08;
        boolean z = this.A0A;
        List list = this.A09;
        Integer num2 = this.A01;
        String str5 = this.A04;
        String str6 = this.A03;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "DeterministicThreadAskMetaAiArgs(foaUserSession=");
        AbstractC1604L6x.A1M(sbA0t, str);
        sbA0t.append(", message=");
        sbA0t.append(str2);
        sbA0t.append(", metaAiPromptSheetAppSurface=");
        sbA0t.append(AbstractC4952MeM.A01(num));
        AbstractC1604L6x.A1P(sbA0t, str3);
        sbA0t.append(", threadType=");
        sbA0t.append(str4);
        AbstractC1604L6x.A1V(sbA0t, z);
        sbA0t.append(", messagesList=");
        sbA0t.append(list);
        sbA0t.append(", entrypoint=");
        sbA0t.append(num2 != null ? iOQ.A00(num2) : "null");
        sbA0t.append(", creationSessionId=");
        sbA0t.append(str5);
        return 4HX.A0l(", bottomSheetSessionId=", str6, sbA0t);
    }
}
