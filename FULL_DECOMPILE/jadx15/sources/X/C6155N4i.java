package X;

/* JADX INFO: renamed from: X.N4i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6155N4i implements InterfaceC6682NRc {
    public int A00;
    public String A01;
    public String A02;
    public C4855Mcm A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6155N4i) {
                C6155N4i c6155N4i = (C6155N4i) obj;
                if (!csz.areEqual(this.A03, c6155N4i.A03) || this.A00 != c6155N4i.A00 || !csz.areEqual(this.A01, c6155N4i.A01) || !csz.areEqual(this.A02, c6155N4i.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A06(this.A01, ((002.A04(this.A03) * 31) + this.A00) * 31));
    }

    public String toString() {
        C4855Mcm c4855Mcm = this.A03;
        int i = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        StringBuilder sbA0t = 001.A0t(c4855Mcm, "Finished(content=");
        sbA0t.append(", chunkCount=");
        sbA0t.append(i);
        sbA0t.append(", requestId=");
        sbA0t.append(str);
        return 4HX.A0l(", responseId=", str2, sbA0t);
    }
}
