package X;

import android.content.Context;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MaV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4718MaV {
    public Context A00;
    public 4z0 A01;
    public InterfaceC6707NSb A02;
    public C6209N6n A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public Fuk A09;

    public static final C6209N6n A00(C4718MaV c4718MaV) {
        C6209N6n c6209N6n = c4718MaV.A03;
        if (c6209N6n == null || c6209N6n.A00 == null) {
            throw 001.A0Q("Bottom sheet container is null. Please call show() first");
        }
        return c6209N6n;
    }

    public final ViewModelStoreOwner A01() {
        return A00(this).A00.DTT();
    }

    public final String A02() {
        MOX mox;
        C6209N6n c6209N6n = this.A03;
        if (c6209N6n == null || (mox = (MOX) c6209N6n.A03.A0U()) == null) {
            return null;
        }
        return mox.A02;
    }
}
