package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mau, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4742Mau {
    public final String A00;
    public final Function1 A01;

    public C4742Mau(String str, Function1 function1) {
        csz.A0n(str);
        csz.A0o(function1);
        this.A00 = str;
        this.A01 = function1;
    }

    public final 2LP A00() {
        return ANR.A0T(this.A01);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4742Mau) {
                C4742Mau c4742Mau = (C4742Mau) obj;
                if (!this.A00.equals(c4742Mau.A00) || this.A01 != c4742Mau.A01) {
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
