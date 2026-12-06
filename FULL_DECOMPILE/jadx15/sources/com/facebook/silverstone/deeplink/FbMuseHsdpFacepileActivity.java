package com.facebook.silverstone.deeplink;

import X.000;
import X.001;
import X.04M;
import X.05s;
import X.0S4;
import X.0Wi;
import X.0sS;
import X.18k;
import X.18m;
import X.190;
import X.195;
import X.19p;
import X.1G9;
import X.1HI;
import X.1cj;
import X.1ck;
import X.1k7;
import X.1uA;
import X.3Bc;
import X.3D3;
import X.5Bx;
import X.5Jf;
import X.5tF;
import X.7Br;
import X.7nV;
import X.8Fl;
import X.8Jm;
import X.AbstractC1603L6w;
import X.C1685LAb;
import X.C2427Lbo;
import X.C3502Lu6;
import X.C4702MaE;
import X.C6436NGe;
import X.C6488NJn;
import X.Dhg;
import X.Dhh;
import X.Fv3;
import X.Fv6;
import X.HqD;
import X.HqE;
import X.LV6;
import X.M4F;
import X.NIA;
import X.NV1;
import X.NV2;
import X.NYU;
import X.QJX;
import X.QJb;
import X.ViewTreeObserverOnGlobalLayoutListenerC5459MqE;
import X.XZ3;
import X.XgT;
import X.YnB;
import X.afs;
import X.css;
import X.csz;
import android.R;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FbMuseHsdpFacepileActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public LithoView A01;
    public 5Jf A02;
    public boolean A03;
    public boolean A04;
    public C4702MaE A05;
    public 5Jf A06;

    public static final FbUserSession A1H(Intent intent) {
        csz.A0n(intent);
        try {
            19p r1 = (19p) 195.A02(81927);
            ViewerContext viewerContextA02 = 19p.A02(intent.getExtras());
            if (viewerContextA02 != null) {
                FbUserSessionImpl fbUserSessionImplA0L = r1.A0L(viewerContextA02);
                FbUserSessionImpl fbUserSessionImpl = fbUserSessionImplA0L;
                if (!fbUserSessionImpl.A03 && fbUserSessionImpl.A02.equals(intent.getStringExtra("muse_facepile_user_id"))) {
                    return fbUserSessionImplA0L;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object A1I(FbUserSession fbUserSession, FbMuseHsdpFacepileActivity fbMuseHsdpFacepileActivity, 5Bx r18) {
        C6436NGe c6436NGeA00;
        YnB ynBDdq;
        String strD4g;
        String uri;
        if (r18 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r18;
            if (c6436NGeA00.$t == 5) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(fbMuseHsdpFacepileActivity, r18, 5);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(fbMuseHsdpFacepileActivity, r18, 5);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(fbMuseHsdpFacepileActivity, r18, 5);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r2 = HqE.A0J(fbUserSession, 1);
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            graphQlQueryParamSetA0Q.A03("include_profile_pics");
            graphQlQueryParamSetA0Q.A05("profile_picture_size", 7Br.A0v((int) (32.0f * 18m.A00(fbMuseHsdpFacepileActivity))));
            1ck r6 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(LV6.class, "HatchSocialContextFbQuery", (String) null, "fbandroid", C6488NJn.A00, 765965483, 0, 2477360380L, 2477360380L, false));
            ((3D3) r6).A01 = 2;
            ((3D3) r6).A03 = 3600000L;
            r6.A06(86400000L);
            c6436NGeA00.A01 = null;
            c6436NGeA00.A00 = 1;
            objA01 = 8Fl.A01(r2, r6, c6436NGeA00);
            if (objA01 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            NV2 nv2 = (NV2) HqD.A0n(afsVar);
            if (nv2 != null && (ynBDdq = nv2.Ddq()) != null && (strD4g = ynBDdq.D4g()) != null && !QJX.A19(strD4g)) {
                ImmutableList immutableListCT9 = ynBDdq.CT9();
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj : immutableListCT9) {
                    NV1 nv1CkQ = ((NYU) obj).CkQ();
                    if (nv1CkQ != null && (uri = nv1CkQ.getUri()) != null && !QJX.A19(uri)) {
                        arrayListA0z.add(obj);
                    }
                }
                List listA1S = QJb.A1S(arrayListA0z, 3);
                if (listA1S.isEmpty()) {
                    listA1S = QJb.A1S(ynBDdq.CT9(), 3);
                }
                ArrayList arrayListA0z2 = 001.A0z();
                Iterator it = listA1S.iterator();
                while (it.hasNext()) {
                    NV1 nv1CkQ2 = ((NYU) it.next()).CkQ();
                    if (nv1CkQ2 != null) {
                        AbstractC1603L6w.A1P(nv1CkQ2.getUri(), arrayListA0z2);
                    }
                }
                int iCTA = ynBDdq.CTA();
                ArrayList arrayListA0z3 = 001.A0z();
                Iterator it2 = listA1S.iterator();
                while (it2.hasNext()) {
                    AbstractC1603L6w.A1P(((NYU) it2.next()).getName(), arrayListA0z3);
                }
                C2427Lbo c2427Lbo = new C2427Lbo();
                c2427Lbo.A01 = strD4g;
                c2427Lbo.A03 = arrayListA0z2;
                c2427Lbo.A00 = iCTA;
                c2427Lbo.A02 = arrayListA0z3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2427Lbo;
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            0sS.A0O("FbMuseHsdpFacepileActivity", (Throwable) ((M4F) afsVar).A00, "Muse social context query failed");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A1J() {
        C4702MaE c4702MaE = this.A05;
        if (c4702MaE != null) {
            c4702MaE.A01();
        }
        this.A05 = null;
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(getIntent().getBooleanExtra("muse_hsdp_social_proof_delayed", false) ? getDrawable(R.color.transparent) : Fv3.A08(1k7.A02.A02(this)));
            if (!getIntent().getBooleanExtra("muse_hsdp_social_proof_delayed", false)) {
                window.clearFlags(2);
                return;
            }
            window.addFlags(2);
            window.setDimAmount(0.6f);
            C4702MaE c4702MaE2 = new C4702MaE();
            View decorView = window.getDecorView();
            csz.A0a(decorView);
            c4702MaE2.A05 = decorView;
            c4702MaE2.A04 = decorView.getForeground();
            c4702MaE2.A07 = new 0Wi(decorView, window);
            c4702MaE2.A00 = Dhg.A02(0.6f, 255.0f);
            ArrayList arrayListA10 = 001.A10(4);
            int i = 0;
            do {
                ColorDrawable colorDrawableA08 = Fv3.A08(-16777216);
                colorDrawableA08.setAlpha(0);
                arrayListA10.add(colorDrawableA08);
                i++;
            } while (i < 4);
            c4702MaE2.A09 = arrayListA10;
            C1685LAb c1685LAb = new C1685LAb(c4702MaE2, (Drawable[]) QJb.A1D(arrayListA10, 3Bc.A0E(c4702MaE2.A04)).toArray(new Drawable[0]));
            c4702MaE2.A08 = c1685LAb;
            c4702MaE2.A01 = c4702MaE2.A04 != null ? 1 : 0;
            c4702MaE2.A03 = -1;
            c4702MaE2.A02 = -1;
            ViewTreeObserverOnGlobalLayoutListenerC5459MqE viewTreeObserverOnGlobalLayoutListenerC5459MqE = new ViewTreeObserverOnGlobalLayoutListenerC5459MqE(c4702MaE2, 3);
            c4702MaE2.A06 = viewTreeObserverOnGlobalLayoutListenerC5459MqE;
            c1685LAb.setPaddingMode(1);
            c4702MaE2.A05.setForeground(c1685LAb);
            c4702MaE2.A05.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC5459MqE);
            C4702MaE.A00(c4702MaE2);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A05 = c4702MaE2;
        }
    }

    private final void A1K() {
        5Bx r4 = Fv6.A16(this.A06);
        FbUserSessionImpl fbUserSessionImpl = this.A00;
        if (fbUserSessionImpl == null || fbUserSessionImpl.A03) {
            return;
        }
        this.A06 = 1G9.A05(new NIA((FbUserSession) fbUserSessionImpl, this, r4, 9), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A1L() {
        if (this.A03 || isFinishing() || isDestroyed()) {
            return;
        }
        FbUserSessionImpl fbUserSessionImpl = this.A00;
        if (fbUserSessionImpl == null || fbUserSessionImpl.A03) {
            finish();
            return;
        }
        if (!getIntent().getBooleanExtra("muse_hsdp_social_proof_delayed", false)) {
            A1M(fbUserSessionImpl, this);
            return;
        }
        5Jf r0 = this.A02;
        if (r0 == null || !r0.Dta()) {
            this.A02 = 1G9.A05(new NIA((FbUserSession) fbUserSessionImpl, this, (5Bx) null, 10), LifecycleOwnerKt.getLifecycleScope(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A1M(FbUserSession fbUserSession, FbMuseHsdpFacepileActivity fbMuseHsdpFacepileActivity) {
        if (fbMuseHsdpFacepileActivity.A03 || fbMuseHsdpFacepileActivity.isFinishing() || fbMuseHsdpFacepileActivity.isDestroyed()) {
            return;
        }
        fbMuseHsdpFacepileActivity.A03 = true;
        Intent intent = (Intent) XZ3.A01(fbMuseHsdpFacepileActivity.getIntent(), Intent.class, "muse_facepile_hsdp_intent");
        if (intent != null) {
            try {
                if (XgT.A00.A0A(fbMuseHsdpFacepileActivity, intent, fbUserSession)) {
                    return;
                }
            } catch (Exception e) {
                0sS.A0O("FbMuseHsdpFacepileActivity", e, "HSDP unavailable, opening the Play Store");
            }
        }
        try {
            if (7nV.A02(fbMuseHsdpFacepileActivity, (7nV) 190.A03(99066), 000.A00(270), fbMuseHsdpFacepileActivity.getIntent().getStringExtra("utm_source"), fbMuseHsdpFacepileActivity.getIntent().getStringExtra("utm_campaign"), fbMuseHsdpFacepileActivity.getIntent().getStringExtra("utm_medium"), fbMuseHsdpFacepileActivity.getIntent().getStringExtra(css.A00(64)), 1231246)) {
                return;
            }
            fbMuseHsdpFacepileActivity.finish();
        } catch (Exception e2) {
            0sS.A0O("FbMuseHsdpFacepileActivity", e2, "Play Store launch failed");
            fbMuseHsdpFacepileActivity.finish();
        }
    }

    public void A2u() {
        C4702MaE c4702MaE = this.A05;
        if (c4702MaE != null) {
            c4702MaE.A01();
        }
        this.A05 = null;
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            lithoView.A0z();
        }
        super.A2u();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x0063 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    public void A35(Intent intent) throws 0S4 {
        Intent intent2;
        String uri;
        Intent intent3;
        csz.A0q(intent, 0);
        super.A35(intent);
        Intent intent4 = getIntent();
        csz.A0q(intent4, 0);
        List listAsList = Arrays.asList("muse_facepile_user_id", "utm_source", "utm_campaign", "utm_medium", css.A00(64));
        if (intent4.getBooleanExtra("muse_hsdp_social_proof_delayed", false) == intent.getBooleanExtra("muse_hsdp_social_proof_delayed", false)) {
            if ((listAsList instanceof Collection) && listAsList.isEmpty()) {
                intent2 = (Intent) XZ3.A01(intent4, Intent.class, "muse_facepile_hsdp_intent");
                if (intent2 != null) {
                    uri = intent2.toUri(0);
                } else {
                    uri = null;
                }
                intent3 = (Intent) XZ3.A01(intent, Intent.class, "muse_facepile_hsdp_intent");
                if (csz.areEqual(uri, intent3 != null ? intent3.toUri(0) : null)) {
                    return;
                }
            } else {
                Iterator it = listAsList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String strA0n = 001.A0n(it);
                        if (!csz.areEqual(intent4.getStringExtra(strA0n), intent.getStringExtra(strA0n))) {
                        }
                    } else {
                        intent2 = (Intent) XZ3.A01(intent4, Intent.class, "muse_facepile_hsdp_intent");
                        if (intent2 != null) {
                            uri = intent2.toUri(0);
                        } else {
                            uri = null;
                        }
                        intent3 = (Intent) XZ3.A01(intent, Intent.class, "muse_facepile_hsdp_intent");
                        if (csz.areEqual(uri, intent3 != null ? intent3.toUri(0) : null)) {
                            return;
                        }
                    }
                }
            }
        }
        setIntent(intent);
        this.A00 = A1H(intent);
        this.A03 = false;
        this.A04 = false;
        5Jf r0 = this.A02;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A02 = null;
        A1J();
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            Fv3.A18();
            throw 0S4.createAndThrow();
        }
        boolean booleanExtra = getIntent().getBooleanExtra("muse_hsdp_social_proof_delayed", false);
        C3502Lu6 c3502Lu6 = new C3502Lu6();
        c3502Lu6.A00 = null;
        c3502Lu6.A01 = booleanExtra;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A12(c3502Lu6);
        A1K();
        if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            A1L();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        this.A00 = A1H(getIntent());
        boolean z = false;
        if (bundle != null && bundle.getBoolean("store_launched")) {
            z = true;
        }
        this.A03 = z;
        this.A04 = z;
        A1J();
        boolean booleanExtra = getIntent().getBooleanExtra("muse_hsdp_social_proof_delayed", false);
        C3502Lu6 c3502Lu6 = new C3502Lu6();
        c3502Lu6.A00 = null;
        c3502Lu6.A01 = booleanExtra;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA00 = 1uA.A00(this, c3502Lu6);
        this.A01 = lithoViewA00;
        setContentView(lithoViewA00);
        A1K();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1231246) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        int iA00 = 05s.A00(-1139046363);
        if (this.A03) {
            Window window = getWindow();
            if (window != null) {
                window.clearFlags(2);
                window.setDimAmount(0.0f);
            }
            this.A04 = true;
        } else if (!isChangingConfigurations()) {
            Dhh.A1Q(this.A02);
            finish();
        }
        super.onPause();
        05s.A07(-1956736171, iA00);
    }

    public void onResume() {
        int i;
        int iA00 = 05s.A00(2091307615);
        super.onResume();
        if (this.A04) {
            finish();
            i = 1182991715;
        } else {
            A1L();
            i = -368163651;
        }
        05s.A07(i, iA00);
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("store_launched", this.A03);
    }
}
