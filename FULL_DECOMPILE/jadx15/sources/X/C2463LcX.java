package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LcX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2463LcX extends DataClassSuper {
    public final ady A00;
    public final String A01;
    public final Function0 A02;

    public C2463LcX(ady adyVar, String str, Function0 function0) {
        csz.A0m(function0);
        this.A01 = str;
        this.A00 = adyVar;
        this.A02 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2463LcX) {
                C2463LcX c2463LcX = (C2463LcX) obj;
                if (!csz.areEqual(this.A01, c2463LcX.A01) || this.A00 != c2463LcX.A00 || !csz.A11() || !csz.areEqual(this.A02, c2463LcX.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, AbstractC1600L6t.A06(18k.A0A(this.A01), 002.A04(this.A00)) * 31 * 31 * 31 * 31 * 31 * 31);
    }
}
