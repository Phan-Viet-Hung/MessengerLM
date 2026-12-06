package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M99 extends AbstractC6053N0b {
    public NR6 A00;
    public InterfaceC6707NSb A01;
    public C4378MNf A02;
    public MetaAILoggingParams A03;
    public EnumC4132MDb A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M99) {
                M99 m99 = (M99) obj;
                if (!csz.areEqual(this.A01, m99.A01) || this.A04 != m99.A04 || !csz.areEqual(this.A05, m99.A05) || !csz.areEqual(this.A02, m99.A02) || !csz.areEqual(this.A03, m99.A03) || !csz.A11() || !csz.areEqual(this.A00, m99.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A05(this.A03, 002.A05(this.A02, 002.A06(this.A05, 002.A05(this.A04, 18k.A07(this.A01))))) * 31 * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        EnumC4132MDb enumC4132MDb = this.A04;
        String str = this.A05;
        C4378MNf c4378MNf = this.A02;
        MetaAILoggingParams metaAILoggingParams = this.A03;
        NR6 nr6 = this.A00;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "MetaAIConsentNuxArgs(foaUserSession=");
        sbA0t.append(", intentType=");
        sbA0t.append(enumC4132MDb);
        sbA0t.append(", entryPoint=");
        sbA0t.append(str);
        AbstractC1604L6x.A12(c4378MNf, metaAILoggingParams, ", nuxProductConfig=", sbA0t);
        sbA0t.append(", surfaceStringOverride=");
        sbA0t.append((String) null);
        sbA0t.append(", surfaceOverride=");
        sbA0t.append((Object) null);
        return 18n.A0U(nr6, ", navigationObjectSet=", sbA0t);
    }
}
