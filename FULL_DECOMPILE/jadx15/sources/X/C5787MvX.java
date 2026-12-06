package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MvX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5787MvX implements 5cu {
    public Context A00;
    public LifecycleOwner A01;
    public 19I A02;
    public 19I A03;
    public 5sk A04;
    public 5Jf A05;

    public void A8O(5sk r4) {
        csz.A0n(r4);
        02k.A05("AudioMessageStatusBarFragmentController.addListener", 233382125);
        try {
            this.A04 = r4;
            this.A05 = 1G9.A05(L8I.A0R(this, null, 41), Fv5.A17(this.A01));
            int i = -951370775;
        } finally {
            02k.A00(-1599216302);
        }
    }

    public 38y AeN() {
        02k.A05("AudioMessageStatusBarFragmentController.createStatusBarFragment", -119077719);
        try {
            int i = -1596247040;
            return new LFN();
        } finally {
            02k.A00(-1414689882);
        }
    }

    public void FUu() {
        this.A04 = null;
        5Jf r0 = this.A05;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A05 = null;
    }

    public boolean FsF(FbUserSession fbUserSession) {
        csz.A0q(fbUserSession, 0);
        if (((8C4) 19I.A0F(this.A02)).A09.getValue() == null) {
            return false;
        }
        19I.A0H(this.A03);
        return 1yu.A01(this.A00, fbUserSession);
    }
}
