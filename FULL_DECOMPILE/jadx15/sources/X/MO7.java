package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO7 {
    public NR7 A00;
    public InterfaceC6707NSb A01;
    public Function0 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO7) {
                MO7 mo7 = (MO7) obj;
                if (!csz.areEqual(this.A00, mo7.A00) || !csz.areEqual(this.A01, mo7.A01) || !csz.areEqual(this.A02, mo7.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, 18k.A07(this.A00)));
    }

    public String toString() {
        NR7 nr7 = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        Function0 function0 = this.A02;
        StringBuilder sbA0t = 001.A0t(nr7, "MigBottomSheetOpenContainerArgs(args=");
        sbA0t.append(", foaUserSession=");
        sbA0t.append(interfaceC6707NSb);
        return 18n.A0U(function0, ", fragmentCreator=", sbA0t);
    }
}
