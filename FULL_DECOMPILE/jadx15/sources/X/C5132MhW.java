package X;

import java.util.Set;

/* JADX INFO: renamed from: X.MhW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5132MhW {
    public final MDR A00;
    public final Long A01;
    public final Long A02;
    public final Set A03;

    public C5132MhW(MDR mdr, Long l, Long l2, Set set) {
        csz.A0n(mdr);
        this.A00 = mdr;
        this.A03 = set;
        this.A01 = l;
        this.A02 = l2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5132MhW) {
                C5132MhW c5132MhW = (C5132MhW) obj;
                if (this.A00 != c5132MhW.A00 || !this.A03.equals(c5132MhW.A03) || !csz.areEqual(this.A01, c5132MhW.A01) || !csz.areEqual(this.A02, c5132MhW.A02) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((002.A05(this.A03, 18k.A07(this.A00)) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31;
    }

    public String toString() {
        MDR mdr = this.A00;
        Set set = this.A03;
        Long l = this.A01;
        Long l2 = this.A02;
        StringBuilder sbA0t = 001.A0t(mdr, "TopicSchedule(cadence=");
        sbA0t.append(", selectedWeekdays=");
        sbA0t.append(set);
        sbA0t.append(", deliveryTime=");
        sbA0t.append(l);
        sbA0t.append(", startDateTime=");
        sbA0t.append(l2);
        return 18n.A0U((Object) null, ", preferredDayOfMonth=", sbA0t);
    }

    public C5132MhW() {
        this(MDR.DAILY, null, null, QJZ.A00);
    }
}
