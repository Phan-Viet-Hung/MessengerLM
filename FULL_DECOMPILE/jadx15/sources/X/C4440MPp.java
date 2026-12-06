package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MPp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4440MPp {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public Function1 A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4440MPp) {
                C4440MPp c4440MPp = (C4440MPp) obj;
                if (!csz.areEqual(this.A03, c4440MPp.A03) || !csz.areEqual(this.A02, c4440MPp.A02) || this.A06 != c4440MPp.A06 || this.A00 != c4440MPp.A00 || !csz.areEqual(this.A05, c4440MPp.A05) || !csz.areEqual(this.A04, c4440MPp.A04) || !csz.areEqual(this.A01, c4440MPp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A05(this.A04, 002.A05(this.A05, (2n6.A03(this.A06, 002.A06(this.A02, 18k.A0A(this.A03))) + this.A00) * 31)));
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A02;
        boolean z = this.A06;
        int i = this.A00;
        Function1 function1 = this.A05;
        Function0 function0 = this.A04;
        String str3 = this.A01;
        StringBuilder sbA0w = 001.A0w("ArenaFoaPickTextInputProps(text=", str);
        sbA0w.append(", placeholder=");
        sbA0w.append(str2);
        sbA0w.append(", enabled=");
        sbA0w.append(z);
        sbA0w.append(", maxLength=");
        sbA0w.append(i);
        sbA0w.append(", onTextChanged=");
        sbA0w.append(function1);
        sbA0w.append(", onActivate=");
        sbA0w.append(function0);
        return 4HX.A0l(", label=", str3, sbA0w);
    }
}
