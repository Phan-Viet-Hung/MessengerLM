package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MOz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4424MOz {
    public 7HS A00;
    public MGY A01;
    public MGY A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4424MOz) {
                C4424MOz c4424MOz = (C4424MOz) obj;
                if (this.A00 != c4424MOz.A00 || this.A01 != c4424MOz.A01 || this.A02 != c4424MOz.A02 || !csz.areEqual(this.A03, c4424MOz.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A02, 002.A05(this.A01, 18k.A07(this.A00))));
    }

    public String toString() {
        7HS r1 = this.A00;
        MGY mgy = this.A01;
        MGY mgy2 = this.A02;
        Function0 function0 = this.A03;
        StringBuilder sbA0t = 001.A0t(r1, "MetaAiTextInputEndAddOnConfig(iconName=");
        AbstractC1604L6x.A1L(sbA0t, mgy);
        sbA0t.append(", iconTintColor=");
        sbA0t.append(mgy2);
        return 18n.A0U(function0, ", onClick=", sbA0t);
    }
}
