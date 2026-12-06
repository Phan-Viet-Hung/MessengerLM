package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2515LdQ extends DataClassSuper {
    public final double A00;

    public C2515LdQ(double d) {
        this.A00 = d;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2515LdQ) && Double.compare(this.A00, ((C2515LdQ) obj).A00) == 0);
    }

    public int hashCode() {
        return (7cm.A00(this.A00) * 31) + 2n6.A00();
    }

    public String toString() {
        double d = this.A00;
        StringBuilder sbA0v = 001.A0v("CtaWebViewConfig(browserDisplayHeightRatio=");
        sbA0v.append(d);
        return 7Bt.A0w(", shouldHideWebviewShareButton=", sbA0v, false);
    }

    public C2515LdQ() {
        this.A00 = 1.0d;
    }
}
