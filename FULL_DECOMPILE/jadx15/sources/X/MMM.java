package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMM {
    public C4439MPo A00;
    public 37y A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof MMM)) {
                MMM mmm = (MMM) obj;
                if (csz.areEqual(this.A01, mmm.A01)) {
                    C4439MPo c4439MPo = this.A00;
                    C4439MPo c4439MPo2 = mmm.A00;
                    if (c4439MPo != null) {
                        if (!c4439MPo.equals(c4439MPo2)) {
                        }
                    } else if (c4439MPo2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A06(this.A01, this.A00, getClass());
    }
}
