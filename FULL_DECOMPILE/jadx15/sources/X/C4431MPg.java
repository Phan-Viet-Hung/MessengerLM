package X;

/* JADX INFO: renamed from: X.MPg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4431MPg {
    public long A00;
    public long A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4431MPg) {
                C4431MPg c4431MPg = (C4431MPg) obj;
                if (!csz.areEqual(this.A03, c4431MPg.A03) || !csz.areEqual(this.A04, c4431MPg.A04) || this.A01 != c4431MPg.A01 || this.A00 != c4431MPg.A00 || !csz.areEqual(this.A05, c4431MPg.A05) || !csz.areEqual(this.A02, c4431MPg.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A02(this.A00, 002.A02(this.A01, 002.A06(this.A04, 18k.A0A(this.A03)))) + 18o.A03(this.A05)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A04;
        long j = this.A01;
        long j2 = this.A00;
        String str3 = this.A05;
        Integer num = this.A02;
        StringBuilder sbA0w = 001.A0w("ScheduledMessage(id=", str);
        sbA0w.append(", messageText=");
        sbA0w.append(str2);
        sbA0w.append(", scheduledTimestamp=");
        sbA0w.append(j);
        sbA0w.append(", createdAt=");
        sbA0w.append(j2);
        sbA0w.append(", timezoneDescriptor=");
        sbA0w.append(str3);
        return 18n.A0U(num, 4HV.A00(878), sbA0w);
    }
}
