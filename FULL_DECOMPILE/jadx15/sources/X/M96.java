package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M96 extends AbstractC6053N0b {
    public long A00;
    public InterfaceC6707NSb A01;
    public Function1 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M96) {
                M96 m96 = (M96) obj;
                if (!csz.areEqual(this.A01, m96.A01) || this.A00 != m96.A00 || !csz.areEqual(this.A02, m96.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, Dhl.A03(this.A00, 18k.A07(this.A01)));
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        long j = this.A00;
        Function1 function1 = this.A02;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "ModelSelectionArgs(foaUserSession=");
        sbA0t.append(", currentModeId=");
        sbA0t.append(j);
        return 18n.A0U(function1, ", onModeSelected=", sbA0t);
    }
}
