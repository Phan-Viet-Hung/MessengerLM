package X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mh5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5105Mh5 {
    public final String A00;
    public final Function0 A01;

    @NeverInline
    public C5105Mh5(String str, Function0 function0) {
        this.A00 = str;
        this.A01 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5105Mh5) {
                C5105Mh5 c5105Mh5 = (C5105Mh5) obj;
                if (!csz.areEqual(this.A00, c5105Mh5.A00) || !csz.areEqual(this.A01, c5105Mh5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18o.A03(this.A00) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", retryFunction=", 001.A0w("ErrorMessage(message=", this.A00));
    }

    public C5105Mh5() {
        this(null, null);
    }
}
