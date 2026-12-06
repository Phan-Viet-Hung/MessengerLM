package com.facebook.payments.p2m.attachreceipt;

import X.072;
import X.08j;
import X.09E;
import X.0Hn;
import X.0Jy;
import X.0S4;
import X.0sS;
import X.18k;
import X.18m;
import X.18n;
import X.19H;
import X.19I;
import X.19h;
import X.1DJ;
import X.1cj;
import X.1ck;
import X.6FD;
import X.7Br;
import X.7Bt;
import X.7lj;
import X.8f0;
import X.8f2;
import X.8f3;
import X.C4617MWr;
import X.C6490NJp;
import X.DialogInterfaceOnDismissListenerC5391Mnb;
import X.Fv7;
import X.HqB;
import X.HqC;
import X.HqE;
import X.HvU;
import X.InterfaceC0702KoF;
import X.InterfaceC6660NQf;
import X.KYW;
import X.LFC;
import X.LFY;
import X.LFb;
import X.LVK;
import X.MDA;
import X.Rnr;
import X.csz;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AttachReceiptActivity extends FbFragmentActivity implements InterfaceC0702KoF, InterfaceC6660NQf {
    public FbUserSession A00;
    public 7lj A01;
    public MigColorScheme A02;
    public 0Jy A03;
    public final 19I A04 = 19H.A00(196855);

    public static final Rnr A1H(AttachReceiptActivity attachReceiptActivity) {
        return (Rnr) 19I.A0F(attachReceiptActivity.A04);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A1I(AttachReceiptActivity attachReceiptActivity) {
        if (attachReceiptActivity.isFinishing()) {
            return;
        }
        Rnr rnrA1H = A1H(attachReceiptActivity);
        if (attachReceiptActivity.A00 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
        Map map = rnrA1H.A02;
        Rnr.A01(rnrA1H, (Long) map.get(mda), (String) null, (String) null);
        map.remove(mda);
        attachReceiptActivity.finish();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) throws 0S4 {
        super.A36(bundle);
        this.A00 = HqE.A0C(this);
        setContentView(2132803699);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        ((6FD) 1DJ.A06(fbUserSession, 131090)).A00(this);
        View viewFindViewById = findViewById(2131430082);
        if (viewFindViewById != null) {
            MigColorScheme migColorSchemeA0H = this.A02;
            if (migColorSchemeA0H == null) {
                migColorSchemeA0H = 18m.A0H();
            }
            this.A02 = migColorSchemeA0H;
            18n.A0s(viewFindViewById, migColorSchemeA0H);
        }
        String stringExtra = getIntent().getStringExtra("invoice_id");
        String stringExtra2 = getIntent().getStringExtra("page_id");
        String stringExtra3 = getIntent().getStringExtra("entry_point");
        if (stringExtra3 == null) {
            stringExtra3 = "UNKNOWN";
        }
        Rnr rnrA1H = A1H(this);
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
        rnrA1H.A04(mda, stringExtra3);
        if (stringExtra2 != null) {
            A1H(this).A05(mda, "seller_id", stringExtra2);
        }
        if (stringExtra != null) {
            A1H(this).A05(mda, "invoice_id", stringExtra);
            if (stringExtra.length() != 0 && stringExtra2 != null && stringExtra2.length() != 0) {
                View viewRequireViewById = requireViewById(2131427661);
                MigColorScheme migColorSchemeA0H2 = this.A02;
                if (migColorSchemeA0H2 == null) {
                    migColorSchemeA0H2 = 18m.A0H();
                }
                this.A02 = migColorSchemeA0H2;
                18n.A0s(viewRequireViewById, migColorSchemeA0H2);
                19I r0 = this.A03;
                if (r0 == null) {
                    r0 = 19h.A00(131380);
                }
                this.A03 = r0;
                C4617MWr c4617MWr = (C4617MWr) r0.get();
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                Rnr rnrA1H2 = A1H(this);
                if (this.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                rnrA1H2.A03(mda, "load_start");
                LFC lfc = new LFC();
                08j r6 = HqC.A0F(this);
                r6.A0S(lfc, "attach_receipt_loading_fragment", 2131430002);
                r6.A06();
                072 r7 = GraphQlCallInput.A02.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r7, stringExtra, "invoice_id");
                GraphQlQueryParamSet.A00(r7, graphQlQueryParamSetA0A, "input");
                SettableFuture settableFutureA0k = 7Bt.A0k(1ck.A00(7Br.A0O(graphQlQueryParamSetA0A, new 1cj(LVK.class, "MCOMOffsiteBankDetailsScreenRootCall", (String) null, "fbandroid", C6490NJp.A00, 1368404509, 0, 2083093256L, 2083093256L, false)).A03()), fbUserSession2);
                19I.A0I(c4617MWr.A00, new KYW(stringExtra, this, 10), settableFutureA0k);
                return;
            }
        }
        A1I(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC0702KoF
    public void EXa() throws 0S4 {
        Rnr rnrA1H = A1H(this);
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
        rnrA1H.A03(mda, "load_failure");
        Rnr rnrA1H2 = A1H(this);
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        Map map = rnrA1H2.A02;
        Rnr.A01(rnrA1H2, (Long) map.get(mda), "Data fetch failed", (String) null);
        map.remove(mda);
        7lj r0 = this.A01;
        if (r0 == null) {
            r0 = Fv7.A0p();
        }
        this.A01 = r0;
        MigColorScheme migColorSchemeA0H = this.A02;
        if (migColorSchemeA0H == null) {
            migColorSchemeA0H = 18m.A0H();
        }
        this.A02 = migColorSchemeA0H;
        HvU hvUA03 = 7lj.A03(this, migColorSchemeA0H);
        hvUA03.A0L(2132024443);
        hvUA03.A03(2132024464);
        hvUA03.A0G((DialogInterface.OnClickListener) null, 2132033484);
        hvUA03.A0A(new DialogInterfaceOnDismissListenerC5391Mnb(this, 2));
        hvUA03.A0E();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onActivityResult(int i, int i2, Intent intent) throws 0S4 {
        String stringExtra;
        LFY lfyA0a;
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            Rnr rnrA1H = A1H(this);
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL;
            rnrA1H.A03(mda, "photo_picker_closed");
            if (i2 != -1 || intent == null || (stringExtra = intent.getStringExtra("selected_photo_uri")) == null || stringExtra.length() == 0) {
                return;
            }
            Rnr rnrA1H2 = A1H(this);
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            rnrA1H2.A03(mda, "image_selected");
            LFb lFbA0a = DCY().A0a(LFb.__redex_internal_original_name);
            if (lFbA0a != null) {
                LFb.A01(lFbA0a, false);
                try {
                    Uri uriA04 = 09E.A04(stringExtra);
                    LithoView lithoView = lFbA0a.A00;
                    if (lithoView != null) {
                        8f2 r1 = 8f0.A05(lithoView.A0B);
                        r1.A27(8f3.A01(uriA04));
                        r1.A26(LFb.A08);
                        r1.A28(LFb.A07);
                        r1.A0B();
                        lithoView.A11(r1.A00);
                        FragmentActivity fragmentActivity = lFbA0a.A01;
                        if (fragmentActivity == null || (lfyA0a = fragmentActivity.DCY().A0a(LFY.__redex_internal_original_name)) == null) {
                            return;
                        }
                        lfyA0a.A00 = uriA04;
                        if (lfyA0a.A02 != null) {
                            lfyA0a.A06 = true;
                            LFY.A01(lfyA0a);
                        }
                    }
                } catch (SecurityException e) {
                    LFb.A01(lFbA0a, true);
                    0sS.A0H(LFb.__redex_internal_original_name, "Cannot parse image uri", e);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
        A1I(this);
    }
}
