package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNH {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNH) {
                MNH mnh = (MNH) obj;
                if (!csz.areEqual(this.A00, mnh.A00) || !csz.areEqual(this.A01, mnh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return AbstractC1600L6t.A12("BotParticipantProfile(botId=", this.A00, ", botName=", this.A01);
    }
}
