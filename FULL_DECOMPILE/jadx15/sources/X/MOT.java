package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOT {
    public String A00;
    public List A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOT) {
                MOT mot = (MOT) obj;
                if (!csz.areEqual(this.A00, mot.A00) || !csz.areEqual(this.A01, mot.A01) || this.A02 != mot.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, 002.A05(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        List list = this.A01;
        boolean z = this.A02;
        StringBuilder sbA0w = 001.A0w("GenAIP13NUISignals(signalType=", str);
        sbA0w.append(", signals=");
        sbA0w.append(list);
        return 7Bt.A0w(", isMemorySignal=", sbA0w, z);
    }
}
