package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mgl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5087Mgl {
    public final MWS A00;
    public final String A01;
    public final String A02;
    public final Function1 A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5087Mgl(String str, Function1 function1) {
        this(str, null, function1);
        csz.A0o(function1);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5087Mgl) {
                C5087Mgl c5087Mgl = (C5087Mgl) obj;
                if (!csz.areEqual(this.A01, c5087Mgl.A01) || !csz.areEqual(this.A02, c5087Mgl.A02) || this.A03 != c5087Mgl.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 18o.A04(this.A01) * 31;
        String str = this.A02;
        return 18k.A08(this.A03, (iA04 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public C5087Mgl(String str, String str2, Function1 function1) {
        csz.A0f(function1);
        this.A01 = str;
        this.A02 = str2;
        this.A03 = function1;
        this.A00 = new MWS();
    }
}
