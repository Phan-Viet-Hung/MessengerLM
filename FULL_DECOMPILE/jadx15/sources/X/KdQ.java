package X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdQ implements 5zU {
    public FbUserSession A00;
    public String A01;
    public 0V3 A02;
    public 4uO A03;
    public 5Jf A04;
    public Fuj A05;
    public boolean A06;

    @NeverInline
    public static final void A00(KdQ kdQ, Function0 function0) {
        1G9.A07(new HqR(function0, kdQ, (5Bx) null, 23), kdQ);
    }

    public final void A01() {
        this.A04 = 1G9.A04(1EX.A00(), new Hth(this, Fv6.A16(this.A04), 58), this);
    }

    public 4sK getCoroutineContext() {
        return 1Et.A02((5dA) this.A02.getValue(), this.A03);
    }
}
