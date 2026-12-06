package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9A extends AbstractC6053N0b {
    public 7HZ A00;
    public InterfaceC6707NSb A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M9A) {
                M9A m9a = (M9A) obj;
                if (!csz.areEqual(this.A01, m9a.A01) || !csz.areEqual(this.A03, m9a.A03) || this.A06 != m9a.A06 || this.A00 != m9a.A00 || !csz.areEqual(this.A02, m9a.A02) || !csz.areEqual(this.A05, m9a.A05) || !csz.areEqual(this.A04, m9a.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((002.A05(this.A00, 2n6.A03(this.A06, 002.A06(this.A03, 18k.A07(this.A01)))) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 4HW.A07(this.A04);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        String str = this.A03;
        boolean z = this.A06;
        7HZ r5 = this.A00;
        String str2 = this.A02;
        String str3 = this.A05;
        String str4 = this.A04;
        StringBuilder sbA05 = AbstractC1605L6y.A05(interfaceC6707NSb, "EditTopicSubscriptionLauncherArgs(foaUserSession=", str, z);
        sbA05.append(", entryPoint=");
        sbA05.append(r5);
        sbA05.append(", subscriptionId=");
        sbA05.append(str2);
        sbA05.append(", topicTitle=");
        sbA05.append(str3);
        return 4HX.A0l(", topicEmoji=", str4, sbA05);
    }
}
