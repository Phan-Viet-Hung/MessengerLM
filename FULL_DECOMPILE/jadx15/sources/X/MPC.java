package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPC {
    public C5132MhW A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPC) {
                MPC mpc = (MPC) obj;
                if (!csz.areEqual(this.A01, mpc.A01) || !csz.areEqual(this.A03, mpc.A03) || !csz.areEqual(this.A02, mpc.A02) || !csz.areEqual(this.A00, mpc.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, (002.A06(this.A03, 18k.A0A(this.A01)) + 18o.A03(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A03;
        String str3 = this.A02;
        C5132MhW c5132MhW = this.A00;
        StringBuilder sbA0w = 001.A0w("TopicSubscription(taskId=", str);
        sbA0w.append(", topicTitle=");
        sbA0w.append(str2);
        sbA0w.append(", topicEmoji=");
        sbA0w.append(str3);
        return 18n.A0U(c5132MhW, ", schedule=", sbA0w);
    }
}
