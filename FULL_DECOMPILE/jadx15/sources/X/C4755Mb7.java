package X;

/* JADX INFO: renamed from: X.Mb7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4755Mb7 {
    public final String A00;
    public final boolean A01;

    public C4755Mb7(String str, boolean z) {
        csz.A0n(str);
        this.A00 = str;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4755Mb7) {
                C4755Mb7 c4755Mb7 = (C4755Mb7) obj;
                if (!this.A00.equals(c4755Mb7.A00) || !csz.A11() || this.A01 != c4755Mb7.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A0A(this.A00) * 31 * 31);
    }

    public String toString() {
        String str = this.A00;
        boolean z = this.A01;
        StringBuilder sbA0w = 001.A0w("ScheduleMessageParams(threadId=", str);
        sbA0w.append(", prepopulatedMessage=");
        sbA0w.append((String) null);
        sbA0w.append(", prepopulatedEvent=");
        sbA0w.append((Object) null);
        return 7Bt.A0w(", isPresentedFromThreadDetails=", sbA0w, z);
    }
}
