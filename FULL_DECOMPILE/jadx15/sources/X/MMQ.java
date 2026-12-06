package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMQ {
    public String A00;
    public Function1 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MMQ) {
                MMQ mmq = (MMQ) obj;
                if (!csz.areEqual(this.A00, mmq.A00) || this.A01 != mmq.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A0A(this.A00));
    }
}
