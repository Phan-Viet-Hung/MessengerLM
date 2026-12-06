package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.fb.fragment.LoggingConfiguration;
import com.facebook.messaging.games.extension.discovery.models.GamesDiscoveryExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.ui.FbLinearLayout;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1794LFm extends 38y implements DaU, VgQ {
    public static final String __redex_internal_original_name = "GamesDiscoveryExtensionFragment";
    public FbUserSession A00;
    public Vl9 A01;
    public ThreadKey A02;
    public Boolean A03;
    public View A04;
    public LithoView A05;
    public final 19I A07 = 19h.A00(99308);
    public final 19I A06 = 19h.A00(32884);

    /* JADX WARN: Code duplicated, block: B:106:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0184  */
    public static final void A01(Bundle bundle, View view, C1794LFm c1794LFm) {
        String str;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        boolean z;
        boolean z2;
        GLa ivF;
        boolean z3;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams2;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams3;
        C3871M1d c3871M1d;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams4;
        ThreadKey threadKey;
        18w r1 = 18w.A00(82238);
        if (bundle != null && (gamesDiscoveryExtensionParams4 = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params")) != null && (threadKey = gamesDiscoveryExtensionParams4.A00) != null) {
            c1794LFm.A02 = threadKey;
        }
        Uk2 uk2 = (Uk2) r1.get();
        FbUserSession fbUserSession = c1794LFm.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        ThreadKey threadKey2 = c1794LFm.A02;
        if (threadKey2 == null) {
            csz.A0x("threadKey");
            throw 0S4.createAndThrow();
        }
        String strA00 = UOg.A00(fbUserSession, uk2, threadKey2);
        bJu bju = bJu.A03;
        FbUserSessionImpl fbUserSessionImpl = c1794LFm.A00;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        ThreadKey threadKey3 = c1794LFm.A02;
        if (threadKey3 == null) {
            csz.A0x("threadKey");
            throw 0S4.createAndThrow();
        }
        C2464LcY c2464LcY = new C2464LcY(null, threadKey3, strA00);
        String str2 = fbUserSessionImpl.A02;
        MK6 mk6 = new MK6();
        mk6.A01 = str2;
        mk6.A00 = c2464LcY;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        bju.A02 = mk6;
        if (bundle != null) {
            str = "extension_params";
            gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params");
            if (gamesDiscoveryExtensionParams == null) {
                str = "extension_params";
                gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) c1794LFm.requireArguments().getParcelable("extension_params");
                if (gamesDiscoveryExtensionParams == null) {
                    throw 001.A0P();
                }
            }
        } else {
            str = "extension_params";
            gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) c1794LFm.requireArguments().getParcelable("extension_params");
            if (gamesDiscoveryExtensionParams == null) {
                throw 001.A0P();
            }
        }
        if (gamesDiscoveryExtensionParams.A05) {
            return;
        }
        19I.A0H(c1794LFm.A07);
        if (c1794LFm.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (18k.A1Y(1B2.A09(), 36314824661214069L)) {
            return;
        }
        if (c1794LFm.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36317302857412503L);
        if (zA1Y && A03(bundle, c1794LFm)) {
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            FbUserSession fbUserSession2 = c1794LFm.A00;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            Integer num = 0Rv.A00;
            M1Y m1y = new M1Y(bundle, view, c1794LFm);
            csz.A0f(migColorSchemeA0H);
            ivF = new GLa();
            ivF.A00 = fbUserSession2;
            ivF.A03 = num;
            ivF.A01 = migColorSchemeA0H;
            ivF.A02 = m1y;
        } else {
            if (c1794LFm.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (18k.A1Y(1B2.A09(), 36317302857805722L)) {
                if (c1794LFm.A02()) {
                    FbUserSession fbUserSession3 = c1794LFm.A00;
                    if (fbUserSession3 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    MV2.A00(fbUserSession3, "msgr_games_discovery_drawer");
                }
                MigColorScheme migColorSchemeA0H2 = 18m.A0H();
                FbUserSession fbUserSession4 = c1794LFm.A00;
                if (fbUserSession4 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                boolean zA02 = c1794LFm.A02();
                if (c1794LFm.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (18k.A1Y(1B2.A06(), 72340542189869551L)) {
                    if (c1794LFm.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    String strA0k = 18m.A0k(1B2.A06(), 72903492146626844L);
                    Bundle bundle2 = ((Fragment) c1794LFm).mArguments;
                    if (bundle2 != null && (gamesDiscoveryExtensionParams3 = (GamesDiscoveryExtensionParams) bundle2.getParcelable(str)) != null) {
                        z3 = ANR.A10(strA0k, ",").contains(eCS.A00(gamesDiscoveryExtensionParams3.A01));
                    }
                }
                Bundle bundle3 = ((Fragment) c1794LFm).mArguments;
                String str3 = (bundle3 == null || (gamesDiscoveryExtensionParams2 = (GamesDiscoveryExtensionParams) bundle3.getParcelable(str)) == null) ? null : gamesDiscoveryExtensionParams2.A02;
                csz.A0o(migColorSchemeA0H2);
                ivF = new Tgv();
                ((Tgv) ivF).A00 = fbUserSession4;
                ((Tgv) ivF).A01 = migColorSchemeA0H2;
                ((Tgv) ivF).A03 = strA00;
                ((Tgv) ivF).A04 = zA02;
                ((Tgv) ivF).A05 = z3;
                ((Tgv) ivF).A02 = str3;
            } else {
                FbUserSession fbUserSession5 = c1794LFm.A00;
                if (fbUserSession5 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                ThreadKey threadKey4 = c1794LFm.A02;
                if (threadKey4 == null) {
                    csz.A0x("threadKey");
                    throw 0S4.createAndThrow();
                }
                if (!threadKey4.A1b()) {
                    z = threadKey4.A18();
                }
                if (!threadKey4.A19()) {
                    z2 = threadKey4.A18();
                }
                Hia hia = new Hia(11, bundle, c1794LFm, zA1Y);
                ivF = new IvF();
                ((IvF) ivF).A00 = fbUserSession5;
                ((IvF) ivF).A01 = strA00;
                ((IvF) ivF).A04 = z;
                ((IvF) ivF).A03 = z2;
                ((IvF) ivF).A02 = hia;
            }
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoView = c1794LFm.A05;
        if (lithoView == null) {
            csz.A0x("gameListView");
            throw 0S4.createAndThrow();
        }
        lithoView.A11(ivF);
        if (c1794LFm.A02()) {
            Object obj = c1794LFm.A04;
            if (!(obj instanceof C3871M1d) || (c3871M1d = (C3871M1d) obj) == null) {
                return;
            }
            c3871M1d.A04.A11(ivF);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final boolean A02() throws 0S4 {
        5yS r2;
        long j;
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (!18k.A1Y(1B2.A06(), 72340542189672941L)) {
            ThreadKey threadKey = this.A02;
            if (threadKey == null) {
                csz.A0x("threadKey");
                throw 0S4.createAndThrow();
            }
            if (threadKey.A1b()) {
                if (this.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r2 = 1B2.A06();
                j = 72340542191180286L;
            } else if (threadKey.A1M()) {
                if (this.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r2 = 1B2.A06();
                j = 72340542191245823L;
            } else if (threadKey.A1t()) {
                if (this.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r2 = 1B2.A06();
                j = 72340542191311360L;
            }
            return 18k.A1Y(r2, j);
        }
        return true;
    }

    public static final boolean A03(Bundle bundle, C1794LFm c1794LFm) {
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        if (18m.A1V(c1794LFm.A03, true)) {
            return false;
        }
        if ((bundle == null || (gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params")) == null) && (gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) c1794LFm.requireArguments().getParcelable("extension_params")) == null) {
            throw 001.A0P();
        }
        return gamesDiscoveryExtensionParams.A03;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:49:0x0169  */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0172  */
    /* JADX WARN: Code duplicated, block: B:54:0x0181  */
    /* JADX WARN: Code duplicated, block: B:56:0x0185  */
    /* JADX WARN: Code duplicated, block: B:57:0x018a  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.M1d, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, androidx.lifecycle.LifecycleObserver, java.lang.Object] */
    public void A1e(Bundle bundle) throws 0S4 {
        ThreadKey threadKey;
        this.A00 = Fv8.A0E(this);
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) requireArguments().getParcelable("extension_params");
        if (gamesDiscoveryExtensionParams == null || (threadKey = gamesDiscoveryExtensionParams.A00) == null) {
            throw 001.A0P();
        }
        this.A02 = threadKey;
        FbUserSessionImpl fbUserSessionImpl = this.A00;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
        } else {
            efb.A00.set(new eLS(threadKey, fbUserSessionImpl.A02, (String) null, QJa.A00));
            1G5 r0 = 7Br.A1D();
            requireContext();
            ThreadKey threadKey2 = this.A02;
            if (threadKey2 == null) {
                csz.A0x("threadKey");
            } else {
                HIm hIm = new HIm(r0, this, 1);
                4uo r3 = HqD.A0S();
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                } else {
                    4uo.A00(2Oy.A00, fbUserSession, CallerContext.A0A(__redex_internal_original_name), r3, threadKey2).A03(hIm);
                    ThreadKey threadKey3 = this.A02;
                    if (threadKey3 == null) {
                        csz.A0x("threadKey");
                    } else {
                        String strName = threadKey3.A07.name();
                        Uk2 uk2 = (Uk2) 19I.A0F(19h.A00(82238));
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            ThreadKey threadKey4 = this.A02;
                            if (threadKey4 == null) {
                                csz.A0x("threadKey");
                            } else {
                                String strA00 = UOg.A00(fbUserSession2, uk2, threadKey4);
                                bJu bju = bJu.A03;
                                FbUserSessionImpl fbUserSessionImpl2 = this.A00;
                                if (fbUserSessionImpl2 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    ThreadKey threadKey5 = this.A02;
                                    if (threadKey5 == null) {
                                        csz.A0x("threadKey");
                                    } else {
                                        C2464LcY c2464LcY = new C2464LcY(null, threadKey5, strA00);
                                        String str = fbUserSessionImpl2.A02;
                                        MK6 mk6 = new MK6();
                                        mk6.A01 = str;
                                        mk6.A00 = c2464LcY;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        bju.A02 = mk6;
                                        if (A02()) {
                                            if (this.A00 == null) {
                                                csz.A0x("fbUserSession");
                                            } else if (!18k.A1Y(1B2.A09(), 36317302857805722L)) {
                                                MigColorScheme migColorSchemeA0H = 18m.A0H();
                                                Context contextRequireContext = requireContext();
                                                FbUserSession fbUserSession3 = this.A00;
                                                if (fbUserSession3 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    ThreadKey threadKey6 = this.A02;
                                                    if (threadKey6 == null) {
                                                        csz.A0x("threadKey");
                                                    } else {
                                                        csz.A0f(migColorSchemeA0H);
                                                        ?? c3871M1d = new C3871M1d(contextRequireContext);
                                                        c3871M1d.A02 = fbUserSession3;
                                                        c3871M1d.A08 = migColorSchemeA0H;
                                                        c3871M1d.A0A = strA00;
                                                        c3871M1d.A0B = strName;
                                                        c3871M1d.A07 = threadKey6;
                                                        c3871M1d.A03 = 1DJ.A01(fbUserSession3, 131343);
                                                        c3871M1d.A01 = new C5489Mqi(c3871M1d, 0);
                                                        View.inflate(contextRequireContext, 2132804140, c3871M1d);
                                                        LithoView lithoViewFindViewById = c3871M1d.findViewById(2131429411);
                                                        csz.A0a(lithoViewFindViewById);
                                                        c3871M1d.A04 = lithoViewFindViewById;
                                                        c3871M1d.A05 = c3871M1d.findViewById(2131429660);
                                                        c3871M1d.A06 = c3871M1d.findViewById(2131429412);
                                                        FbLinearLayout fbLinearLayoutFindViewById = c3871M1d.findViewById(2131429413);
                                                        c3871M1d.A09 = fbLinearLayoutFindViewById;
                                                        if (fbLinearLayoutFindViewById != null) {
                                                            fbLinearLayoutFindViewById.setVisibility(0);
                                                        }
                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        this.A04 = c3871M1d;
                                                        getLifecycle().addObserver((LifecycleObserver) c3871M1d);
                                                        c3871M1d.A00 = this;
                                                        if (this.A00 == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            if (!18k.A1Y(1B2.A09(), 36317302857609112L)) {
                                                                return;
                                                            }
                                                            if (this.A00 != null) {
                                                                boolean zA1Y = 18k.A1Y(1B2.A09(), 36317302857674649L);
                                                                Context context = getContext();
                                                                GlZ glZ = new GlZ();
                                                                ((6BS) glZ).A00 = context.getApplicationContext();
                                                                BitSet bitSetA0y = Fv3.A0y(1);
                                                                bitSetA0y.clear();
                                                                glZ.A00 = strA00;
                                                                glZ.A01 = zA1Y;
                                                                bitSetA0y.set(0);
                                                                5TY.A01(bitSetA0y, new String[]{"isInternalListEnabled"}, 1);
                                                                ((5vJ) 19I.A0F(this.A06)).A04(this, LoggingConfiguration.A00(__redex_internal_original_name).A00(), glZ);
                                                                return;
                                                            }
                                                            csz.A0x("fbUserSession");
                                                        }
                                                    }
                                                }
                                            } else if (this.A00 == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                if (!18k.A1Y(1B2.A09(), 36317302857609112L)) {
                                                    return;
                                                }
                                                if (this.A00 != null) {
                                                    boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36317302857674649L);
                                                    Context context2 = getContext();
                                                    GlZ glZ2 = new GlZ();
                                                    ((6BS) glZ2).A00 = context2.getApplicationContext();
                                                    BitSet bitSetA0y2 = Fv3.A0y(1);
                                                    bitSetA0y2.clear();
                                                    glZ2.A00 = strA00;
                                                    glZ2.A01 = zA1Y2;
                                                    bitSetA0y2.set(0);
                                                    5TY.A01(bitSetA0y2, new String[]{"isInternalListEnabled"}, 1);
                                                    ((5vJ) 19I.A0F(this.A06)).A04(this, LoggingConfiguration.A00(__redex_internal_original_name).A00(), glZ2);
                                                    return;
                                                }
                                                csz.A0x("fbUserSession");
                                            }
                                        } else if (this.A00 == null) {
                                            csz.A0x("fbUserSession");
                                        } else {
                                            if (!18k.A1Y(1B2.A09(), 36317302857609112L)) {
                                                return;
                                            }
                                            if (this.A00 != null) {
                                                boolean zA1Y3 = 18k.A1Y(1B2.A09(), 36317302857674649L);
                                                Context context3 = getContext();
                                                GlZ glZ3 = new GlZ();
                                                ((6BS) glZ3).A00 = context3.getApplicationContext();
                                                BitSet bitSetA0y3 = Fv3.A0y(1);
                                                bitSetA0y3.clear();
                                                glZ3.A00 = strA00;
                                                glZ3.A01 = zA1Y3;
                                                bitSetA0y3.set(0);
                                                5TY.A01(bitSetA0y3, new String[]{"isInternalListEnabled"}, 1);
                                                ((5vJ) 19I.A0F(this.A06)).A04(this, LoggingConfiguration.A00(__redex_internal_original_name).A00(), glZ3);
                                                return;
                                            }
                                            csz.A0x("fbUserSession");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public void EN2() {
    }

    public void EN3() {
        View view = ((Fragment) this).mView;
        if (view != null) {
            2Jt.A05(view, 500L);
            view.post(new N8V(view));
        }
    }

    public boolean EPP() {
        return false;
    }

    public void EQ3() {
    }

    public void FEC() {
    }

    public void FfN(Vl9 vl9) {
        csz.A0n(vl9);
        this.A01 = vl9;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        LithoView lithoViewInflate;
        LithoView lithoView;
        int i;
        String str;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        int iA02 = 05s.A02(-1547032427);
        csz.A0q(layoutInflater, 0);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        if (this.A00 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        if (18k.A1Y(1B2.A09(), 36317302857609112L)) {
            if (bundle != null) {
                str = "extension_params";
                gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params");
                if (gamesDiscoveryExtensionParams == null) {
                    str = "extension_params";
                    gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) requireArguments().getParcelable("extension_params");
                    if (gamesDiscoveryExtensionParams == null) {
                        throw 001.A0P();
                    }
                }
            } else {
                str = "extension_params";
                gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) requireArguments().getParcelable("extension_params");
                if (gamesDiscoveryExtensionParams == null) {
                    throw 001.A0P();
                }
            }
            boolean z = gamesDiscoveryExtensionParams.A05;
            boolean zA03 = A03(bundle, this);
            if (!18n.A1U(this.A03) && ((bundle == null || bundle.getParcelable(str) == null) && requireArguments().getParcelable(str) == null)) {
                throw 001.A0P();
            }
            lithoViewInflate = ((5vJ) 19I.A0F(this.A06)).A00(new HNd(this, migColorSchemeA0H, z, zA03));
            i = 917156571;
        } else {
            if (!A02() || (lithoViewInflate = this.A04) == null) {
                lithoViewInflate = layoutInflater.inflate(2132804140, viewGroup, false);
                LithoView lithoViewFindViewById = lithoViewInflate.findViewById(2131429411);
                csz.A0a(lithoViewFindViewById);
                lithoView = lithoViewFindViewById;
            } else {
                lithoView = ((C3871M1d) lithoViewInflate).A04;
            }
            this.A05 = lithoView;
            i = -1544125753;
        }
        05s.A08(i, iA02);
        return lithoViewInflate;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-853634745);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A04 = null;
        05s.A08(-1159387850, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        if (this.A00 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        if (18k.A1Y(1B2.A09(), 36317302857609112L)) {
            return;
        }
        A01(bundle, view, this);
    }
}
