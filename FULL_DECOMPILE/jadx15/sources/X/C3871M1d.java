package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.resources.ui.FbFrameLayout;
import com.facebook.resources.ui.FbLinearLayout;
import java.util.concurrent.Executor;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M1d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3871M1d extends FbFrameLayout implements LifecycleObserver {
    public LifecycleOwner A00;
    public Observer A01;
    public FbUserSession A02;
    public 19I A03;
    public LithoView A04;
    public LithoView A05;
    public LithoView A06;
    public ThreadKey A07;
    public MigColorScheme A08;
    public FbLinearLayout A09;
    public String A0A;
    public String A0B;

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        MLT mlt = (MLT) 19I.A0F(this.A03);
        ((ML7) 19I.A0F(mlt.A04)).A02 = mlt.A05;
        ((MLT) 19I.A0F(this.A03)).A00.observeForever(this.A01);
        FbUserSession fbUserSession = this.A02;
        C5796Mvg c5796Mvg = new C5796Mvg(this, 0);
        MigColorScheme migColorScheme = this.A08;
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72340542189869551L);
        csz.A0n(fbUserSession);
        csz.A0f(migColorScheme);
        C2847LjX c2847LjX = new C2847LjX();
        c2847LjX.A00 = fbUserSession;
        c2847LjX.A02 = c5796Mvg;
        c2847LjX.A01 = migColorScheme;
        c2847LjX.A03 = zA1Y;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (MobileConfigUnsafeContext.A09(72340542189869551L)) {
            this.A04.setVisibility(8);
            LithoView lithoView = this.A05;
            if (lithoView != null) {
                lithoView.setVisibility(0);
            }
            MV2.A00(this.A02, "msgr_games_discovery_horizon_tab");
        }
        LithoView lithoView2 = this.A06;
        if (lithoView2 != null) {
            lithoView2.A11(c2847LjX);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.A00;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        ((MLT) 19I.A0F(this.A03)).A00.removeObserver(this.A01);
        ((ML7) 19I.A0F(((MLT) 19I.A0F(this.A03)).A04)).A02 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        ML7 ml7 = (ML7) 19I.A0F(((MLT) 19I.A0F(this.A03)).A04);
        19I.A0H(ml7.A01);
        FbUserSession fbUserSession = ml7.A00;
        C4603MWc c4603MWc = new C4603MWc(ml7);
        csz.A0q(fbUserSession, 0);
        1ck r2 = 7Br.A0O(7Br.A0Q(), new 1cj(C2163LUe.class, "GamesDiscoveryDrawerHorizonWorldsQuery", (String) null, "fbandroid", NJX.A00, -529878584, 0, 1237079019L, 1237079019L, false));
        ((3D3) r2).A03 = 0L;
        r2.A06(0L);
        Executor executorA0t = 4HX.A0t();
        1JE.A0G(new L8T(c4603MWc, 3), 7Bt.A0k(r2, fbUserSession), executorA0t);
    }
}
