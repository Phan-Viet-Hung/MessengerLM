package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Mqd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5484Mqd implements DefaultLifecycleObserver {
    public long A00;
    public boolean A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public cKL A04;
    public boolean A05;
    public boolean A06;
    public final 0V3 A08 = 0Uz.A01(L7B.A06(59));
    public final 19I A07 = 19H.A00(16417);

    public final void A00() {
        Lifecycle lifecycle;
        if (this.A01) {
            return;
        }
        this.A06 = false;
        this.A01 = true;
        this.A00++;
        0V3 r2 = this.A08;
        ((3ET) r2.getValue()).A0C("StatusCFListSizeFetcher");
        LifecycleOwner lifecycleOwner = this.A02;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.A02 = null;
        this.A04 = null;
        this.A03 = null;
        this.A05 = false;
        ((3ET) r2.getValue()).A09();
    }

    public final void A01(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        if (this.A01) {
            IllegalStateException illegalStateExceptionA0Q = 001.A0Q("A destroyed fetcher cannot be rebound");
            0I6 r0 = ((Rmz) 195.A02(82143)).A01("cf_status_list_size_rebind_after_destroy", "StatusCFListSizeFetcher", (String) null, (String) null);
            if (r0 != null) {
                r0.Ffh(illegalStateExceptionA0Q);
                r0.report();
                return;
            }
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.A02;
        if (lifecycleOwner2 != lifecycleOwner) {
            if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            ((3ET) this.A08.getValue()).A0C("StatusCFListSizeFetcher");
            this.A00++;
            this.A06 = false;
            this.A04 = null;
            this.A03 = null;
            this.A05 = false;
            this.A02 = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(this);
        }
    }

    public final void A02(FbUserSession fbUserSession, cKL ckl) {
        if (this.A01) {
            IllegalStateException illegalStateExceptionA0Q = 001.A0Q("A destroyed fetcher cannot fetch");
            0I6 r0 = ((Rmz) 195.A02(82143)).A01("cf_status_list_size_fetch_after_destroy", "StatusCFListSizeFetcher", (String) null, (String) null);
            if (r0 != null) {
                r0.Ffh(illegalStateExceptionA0Q);
                r0.report();
                return;
            }
            return;
        }
        this.A04 = ckl;
        this.A03 = fbUserSession;
        long j = this.A00 + 1;
        this.A00 = j;
        ((3ET) this.A08.getValue()).A0C("StatusCFListSizeFetcher");
        19I.A0G(this.A07).execute(new RunnableC6330NBf(fbUserSession, ckl, this, j));
    }

    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    public void onDestroy(LifecycleOwner lifecycleOwner) {
        csz.A0n(lifecycleOwner);
        if (lifecycleOwner == this.A02) {
            A00();
        }
    }

    public void onPause(LifecycleOwner lifecycleOwner) {
        ((3ET) this.A08.getValue()).A00 = true;
    }

    public void onResume(LifecycleOwner lifecycleOwner) {
        if (this.A06) {
            ((3ET) this.A08.getValue()).A0A();
        }
    }

    public void onStart(LifecycleOwner lifecycleOwner) {
        this.A06 = true;
        if (this.A05) {
            this.A05 = false;
            cKL ckl = this.A04;
            FbUserSession fbUserSession = this.A03;
            if (ckl == null || fbUserSession == null) {
                return;
            }
            A02(fbUserSession, ckl);
        }
    }

    public void onStop(LifecycleOwner lifecycleOwner) {
        boolean z = false;
        this.A06 = false;
        if (this.A04 != null && this.A03 != null) {
            z = true;
        }
        this.A05 = z;
        this.A00++;
        ((3ET) this.A08.getValue()).A0C("StatusCFListSizeFetcher");
    }
}
