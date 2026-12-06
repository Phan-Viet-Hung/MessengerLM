package com.facebook.messaging.media.resharehub.ui;

import X.001;
import X.05s;
import X.0S4;
import X.18j;
import X.19H;
import X.19I;
import X.1EB;
import X.1PS;
import X.1Rt;
import X.1S9;
import X.1ct;
import X.1d1;
import X.1i2;
import X.1xt;
import X.20V;
import X.20X;
import X.2JR;
import X.2JS;
import X.2JV;
import X.2QF;
import X.4zs;
import X.551;
import X.5aS;
import X.5op;
import X.5tT;
import X.C2758Li6;
import X.C3039Lmd;
import X.C5797Mvh;
import X.Fv3;
import X.Fv8;
import X.JuE;
import X.PhA;
import X.csz;
import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.navigation.statusbar.StatusBarUtil;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ReshareHubMediaPreviewFragment extends 551 {
    public FbUserSession A00;
    public LithoView A01;
    public LithoView A02;
    public ReshareHubPreviewModel A03;
    public ThreadKey A04;
    public MigColorScheme A05;
    public final 20V A0A = 20V.A0C;
    public final 19I A09 = 1EB.A01(this, 149143);
    public final 19I A08 = 19H.A00(98511);
    public final 19I A07 = 19H.A00(98948);
    public final 19I A06 = 19H.A00(131096);

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-814662366);
        super.onCreate(bundle);
        this.A00 = Fv8.A0E(this);
        A1F(2, R.style.Theme.NoTitleBar);
        05s.A08(-1091070859, iA02);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1099483279);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132805029, viewGroup, false);
        05s.A08(-1717889697, iA02);
        return viewInflate;
    }

    public void onDestroy() {
        int iA02 = 05s.A02(-251218753);
        super.onDestroy();
        1ct.A00(A1g(), 4);
        05s.A08(-372078540, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        ReshareHubPreviewModel parcelable;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = ((Fragment) this).mArguments;
        MigColorScheme migColorScheme = bundle2 != null ? (MigColorScheme) bundle2.getParcelable(18j.A00(98)) : null;
        if (migColorScheme == null) {
            throw 001.A0Q("Required value was null.");
        }
        this.A05 = migColorScheme;
        Bundle bundle3 = ((Fragment) this).mArguments;
        if (bundle3 == null || (parcelable = bundle3.getParcelable("media_preview_model")) == null) {
            throw 001.A0Q("Required value was null.");
        }
        this.A03 = parcelable;
        Bundle bundle4 = ((Fragment) this).mArguments;
        this.A04 = bundle4 != null ? (ThreadKey) bundle4.getParcelable("thread_key") : null;
        Dialog dialogA1B = A1B();
        Window window = dialogA1B != null ? dialogA1B.getWindow() : null;
        MigColorScheme migColorScheme2 = this.A05;
        if (migColorScheme2 == null) {
            Fv3.A1B();
        } else {
            int iDCs = migColorScheme2.DCs();
            if (window != null) {
                window.setBackgroundDrawable(Fv3.A08(iDCs));
                1xt.A01(window, iDCs);
                StatusBarUtil.A05(window, false);
                StatusBarUtil.A04(window, iDCs);
            }
            this.A02 = view.requireViewById(2131431391);
            this.A01 = view.requireViewById(2131431390);
            LithoView lithoView = this.A02;
            if (lithoView == null) {
                csz.A0x("toolbar");
            } else {
                1PS r1 = lithoView.A0B;
                ReshareHubPreviewModel reshareHubPreviewModel = this.A03;
                if (reshareHubPreviewModel == null) {
                    csz.A0x("reshareHubPreviewModel");
                } else {
                    String strA0M = r1.A0M("REEL".equals(reshareHubPreviewModel.A09) ? 2132036436 : 2132036435);
                    2JS r21 = 2JS.A04;
                    20X r16 = 1Rt.A02;
                    ArrayList arrayListA0z = 001.A0z();
                    MigColorScheme migColorScheme3 = this.A05;
                    if (migColorScheme3 == null) {
                        csz.A0x("colorScheme");
                    } else {
                        20V r9 = this.A0A;
                        2QF r7 = 2QF.A0B;
                        FbUserSession fbUserSession = this.A00;
                        if (fbUserSession == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            csz.A0f(r9);
                            C3039Lmd c3039Lmd = new C3039Lmd();
                            c3039Lmd.A05 = migColorScheme3;
                            c3039Lmd.A06 = strA0M;
                            c3039Lmd.A04 = r9;
                            c3039Lmd.A03 = r7;
                            c3039Lmd.A02 = fbUserSession;
                            c3039Lmd.A01 = truncateAt;
                            c3039Lmd.A00 = Integer.MAX_VALUE;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3039Lmd);
                            2JV r15 = new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            5op r3 = 5aS.A04(r1);
                            FbUserSession fbUserSession2 = this.A00;
                            if (fbUserSession2 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                r3.A24(fbUserSession2);
                                MigColorScheme migColorScheme4 = this.A05;
                                if (migColorScheme4 == null) {
                                    csz.A0x("colorScheme");
                                } else {
                                    r3.A26(migColorScheme4);
                                    r3.A27(1i2.A02);
                                    r3.A01.A01 = migColorScheme4.AtX();
                                    r3.A28(new C5797Mvh(this, 1));
                                    r3.A2B(false);
                                    r3.A25(r15);
                                    int i = 4zs.A00;
                                    JuE juE = new JuE(r1.A0M(2132036437));
                                    MigColorScheme migColorScheme5 = this.A05;
                                    if (migColorScheme5 == null) {
                                        csz.A0x("colorScheme");
                                    } else {
                                        juE.A03 = migColorScheme5;
                                        juE.A02(r1.A0M(2132036434));
                                        juE.A02 = new PhA(this, 4);
                                        r3.A29(juE.A00());
                                        5aS r2 = r3.A23();
                                        LithoView lithoView2 = this.A02;
                                        if (lithoView2 == null) {
                                            csz.A0x("toolbar");
                                        } else {
                                            lithoView2.A12(r2);
                                            ReshareHubPreviewModel reshareHubPreviewModel2 = this.A03;
                                            if (reshareHubPreviewModel2 == null) {
                                                csz.A0x("reshareHubPreviewModel");
                                            } else {
                                                if ("PHOTO".equals(reshareHubPreviewModel2.A09)) {
                                                    ((1d1) 19I.A0F(this.A06)).A00();
                                                }
                                                LithoView lithoView3 = this.A01;
                                                if (lithoView3 == null) {
                                                    csz.A0x("content");
                                                } else {
                                                    FbUserSession fbUserSession3 = this.A00;
                                                    if (fbUserSession3 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        ReshareHubPreviewModel reshareHubPreviewModel3 = this.A03;
                                                        if (reshareHubPreviewModel3 == null) {
                                                            csz.A0x("reshareHubPreviewModel");
                                                        } else {
                                                            MigColorScheme migColorScheme6 = this.A05;
                                                            if (migColorScheme6 != null) {
                                                                C2758Li6 c2758Li6 = new C2758Li6();
                                                                c2758Li6.A00 = fbUserSession3;
                                                                c2758Li6.A01 = reshareHubPreviewModel3;
                                                                c2758Li6.A02 = migColorScheme6;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                lithoView3.A12(c2758Li6);
                                                                1ct.A00(A1g(), 1);
                                                                return;
                                                            }
                                                            csz.A0x("colorScheme");
                                                        }
                                                    }
                                                }
                                            }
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
}
