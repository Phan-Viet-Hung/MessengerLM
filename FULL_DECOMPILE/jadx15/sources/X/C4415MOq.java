package X;

import java.util.List;

/* JADX INFO: renamed from: X.MOq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4415MOq {
    public int A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4415MOq) {
                C4415MOq c4415MOq = (C4415MOq) obj;
                if (!csz.areEqual(this.A02, c4415MOq.A02) || !csz.areEqual(this.A01, c4415MOq.A01) || this.A00 != c4415MOq.A00 || !csz.areEqual(this.A03, c4415MOq.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, (002.A06(this.A01, 18k.A0A(this.A02)) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        int i = this.A00;
        List list = this.A03;
        StringBuilder sbA0w = 001.A0w("AiBotMessageStreamingState(streamingId=", str);
        sbA0w.append(", promptText=");
        sbA0w.append(str2);
        sbA0w.append(", currentStreamingWordIndex=");
        sbA0w.append(i);
        return 18n.A0U(list, ", wordStops=", sbA0w);
    }
}
