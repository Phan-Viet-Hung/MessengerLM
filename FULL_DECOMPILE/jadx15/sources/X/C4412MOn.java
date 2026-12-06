package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MOn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4412MOn {
    public NR7 A00;
    public InterfaceC6707NSb A01;
    public Integer A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4412MOn) {
                C4412MOn c4412MOn = (C4412MOn) obj;
                if (!csz.areEqual(this.A01, c4412MOn.A01) || this.A02 != c4412MOn.A02 || !csz.areEqual(this.A00, c4412MOn.A00) || !csz.areEqual(this.A03, c4412MOn.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A01);
        Integer num = this.A02;
        return 18k.A08(this.A03, 002.A05(this.A00, AbstractC1603L6w.A05(num, UsJ.A02(num), iA07)));
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        Integer num = this.A02;
        NR7 nr7 = this.A00;
        Function0 function0 = this.A03;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "CdsBottomSheetOpenContainerArgs(foaUserSession=");
        sbA0t.append(", keyboardMode=");
        sbA0t.append(num != null ? UsJ.A02(num) : "null");
        sbA0t.append(QJC.A00(110));
        sbA0t.append(nr7);
        return 18n.A0U(function0, ", contentFragmentCreator=", sbA0t);
    }
}
