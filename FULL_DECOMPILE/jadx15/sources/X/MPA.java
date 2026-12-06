package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPA {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPA) {
                MPA mpa = (MPA) obj;
                if (!csz.areEqual(this.A03, mpa.A03) || !csz.areEqual(this.A00, mpa.A00) || !csz.areEqual(this.A02, mpa.A02) || this.A01 != mpa.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = (((18k.A0A(this.A03) + 002.A04(this.A00)) * 31) + 18l.A04(this.A02)) * 31;
        int iIntValue = this.A01.intValue();
        return 4HW.A09(1 != iIntValue ? "HOME" : "AWAY", iIntValue, iA0A);
    }

    public String toString() {
        String str;
        String str2 = this.A03;
        Integer num = this.A00;
        Integer num2 = this.A02;
        Integer num3 = this.A01;
        StringBuilder sbA0w = 001.A0w("SoccerGoal(playerName=", str2);
        sbA0w.append(", minute=");
        sbA0w.append(num);
        sbA0w.append(", stoppageMinute=");
        sbA0w.append(num2);
        sbA0w.append(", side=");
        if (num3 != null) {
            str = 1 - num3.intValue() != 0 ? "HOME" : "AWAY";
        } else {
            str = "null";
        }
        return AbstractC1602L6v.A16(str, sbA0w);
    }
}
