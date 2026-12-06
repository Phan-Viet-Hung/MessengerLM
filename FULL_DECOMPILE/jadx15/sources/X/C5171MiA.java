package X;

import android.content.LocusId;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: X.MiA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5171MiA {
    public final String A00;
    public final LocusId A01;

    public C5171MiA(String str) {
        if (TextUtils.isEmpty(str)) {
            throw 001.A0O(String.valueOf("id cannot be empty"));
        }
        this.A00 = str;
        this.A01 = Build.VERSION.SDK_INT >= 29 ? AbstractC4858Mcp.A00(str) : null;
    }

    public static C5171MiA A00(LocusId locusId) {
        0Fp.A02(locusId, "locusId cannot be null");
        String strA01 = AbstractC4858Mcp.A01(locusId);
        if (TextUtils.isEmpty(strA01)) {
            throw 001.A0O(String.valueOf("id cannot be empty"));
        }
        return new C5171MiA(strA01);
    }

    public LocusId A01() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.A00;
            String str2 = ((C5171MiA) obj).A00;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return 18o.A03(this.A00) + 31;
    }

    public String toString() {
        return 0SF.A0o("LocusIdCompat[", 0SF.A0C(this.A00.length(), "_chars"), "]");
    }
}
