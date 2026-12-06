package X;

import android.view.View;

/* JADX INFO: renamed from: X.MsN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5591MsN implements Yak {
    public final float A00;

    public C5591MsN(float f) {
        if (f < 0.0f) {
            throw 001.A0O(0SF.A0T("Given invalid ratio: ", f));
        }
        this.A00 = f;
    }

    public int Ceh(View view, int i) {
        return (int) (this.A00 * i);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && 002.A0r(this, obj) && Float.compare(((C5591MsN) obj).A00, this.A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        String strA0d = 001.A0d(this);
        float f = this.A00;
        StringBuilder sbA0u = 001.A0u(strA0d);
        sbA0u.append("{ ratio: ");
        sbA0u.append(f);
        return 001.A0j(" }", sbA0u);
    }
}
