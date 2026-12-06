package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW1 implements 5WY {
    public int A00;
    public FbUserSession A01;
    public 7Is A02;
    public JNb A03;

    public ListenableFuture ApP(String str) {
        boolean z;
        csz.A0n(str);
        JNb jNb = this.A03;
        if (jNb != null && str.equals(jNb.A01)) {
            ListenableFuture listenableFuture = jNb.A00;
            if (listenableFuture.isDone()) {
                try {
                    1JE.A0D(listenableFuture);
                } catch (CancellationException | ExecutionException unused) {
                    z = false;
                }
            }
            z = true;
            if (z) {
                return listenableFuture;
            }
        }
        2OD r2 = this.A02.A01(this.A01, str, this.A00);
        JNb jNb2 = new JNb();
        jNb2.A01 = str;
        jNb2.A00 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = jNb2;
        return r2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof KW1)) {
            return false;
        }
        KW1 kw1 = (KW1) obj;
        return csz.areEqual(this.A01, kw1.A01) && this.A00 == kw1.A00;
    }

    public int hashCode() {
        return Objects.hash(001.A1Z(this.A01, this.A00));
    }
}
