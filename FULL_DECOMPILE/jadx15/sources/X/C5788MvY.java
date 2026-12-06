package X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MvY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5788MvY implements 5cu {
    public 5sk A00;
    public 5Jf A01;
    public final LifecycleOwner A02;
    public final 19I A03;

    @NeverInline
    public C5788MvY(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        this.A02 = lifecycleOwner;
        this.A03 = 1DJ.A01(fbUserSession, 81947);
    }

    public void A8O(5sk r5) {
        csz.A0n(r5);
        this.A00 = r5;
        this.A01 = 1G9.A05(new Dhs(this, (5Bx) null, 29), Fv5.A17(this.A02));
    }

    public 38y AeN() {
        return new LFW();
    }

    public void FUu() {
        this.A00 = null;
        5Jf r0 = this.A01;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A01 = null;
    }

    public boolean FsF(FbUserSession fbUserSession) {
        return ((1wE) 19I.A0F(this.A03)).A0E();
    }
}
