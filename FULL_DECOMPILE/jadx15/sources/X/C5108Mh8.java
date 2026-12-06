package X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mh8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5108Mh8 {
    public final String A00;
    public final Function0 A01;

    @NeverInline
    public C5108Mh8(String str, Function0 function0) {
        this.A00 = str;
        this.A01 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5108Mh8) {
                C5108Mh8 c5108Mh8 = (C5108Mh8) obj;
                if (!csz.areEqual(this.A00, c5108Mh8.A00) || !csz.areEqual(this.A01, c5108Mh8.A01) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06(((((18o.A03(this.A00) * 31) + 002.A04(this.A01)) * 31) + 002.A04((Object) null)) * 31, 18o.A03((String) null));
    }

    public String toString() {
        String str = this.A00;
        Function0 function0 = this.A01;
        StringBuilder sbA0w = 001.A0w("ErrorMessage(message=", str);
        sbA0w.append(", retryFunction=");
        sbA0w.append(function0);
        sbA0w.append(", anchorViewId=");
        sbA0w.append((Object) null);
        sbA0w.append(", idempotencyKey=");
        sbA0w.append((String) null);
        sbA0w.append(", actionLabel=");
        sbA0w.append((String) null);
        return 18n.A0U((Object) null, ", actionCallback=", sbA0w);
    }

    public C5108Mh8() {
        this(null, null);
    }
}
