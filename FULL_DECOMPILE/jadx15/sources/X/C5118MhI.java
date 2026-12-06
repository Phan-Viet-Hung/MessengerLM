package X;

/* JADX INFO: renamed from: X.MhI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5118MhI {
    public final String A00;
    public final String A01;
    public final boolean A02;

    public C5118MhI(String str, String str2, boolean z) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5118MhI) {
                C5118MhI c5118MhI = (C5118MhI) obj;
                if (!csz.areEqual(this.A01, c5118MhI.A01) || !csz.areEqual(this.A00, c5118MhI.A00) || this.A02 != c5118MhI.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, ((18o.A03(this.A01) * 31) + 4HW.A07(this.A00)) * 31);
    }

    public String toString() {
        return 0SF.A1I("AiBotStreamingResponse(streamingId=", this.A01, ", promptText=", this.A00, ", isStreaming=", ")", this.A02);
    }

    public C5118MhI() {
        this(null, null, false);
    }
}
