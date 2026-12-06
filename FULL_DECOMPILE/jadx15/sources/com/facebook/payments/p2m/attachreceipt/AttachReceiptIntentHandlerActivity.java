package com.facebook.payments.p2m.attachreceipt;

import X.001;
import X.09E;
import X.0MK;
import X.0S4;
import X.0sS;
import X.18k;
import X.18l;
import X.18m;
import X.190;
import X.19H;
import X.19I;
import X.7lj;
import X.C4489MRo;
import X.DialogInterfaceOnDismissListenerC5391Mnb;
import X.Fv7;
import X.HqE;
import X.HvU;
import X.MDA;
import X.Rnr;
import X.csz;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.attachreceipt.photopicker.AttachReceiptPhotoPickerActivity;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AttachReceiptIntentHandlerActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public 7lj A01;
    public MigColorScheme A02;
    public C4489MRo A03;
    public String A04;
    public String A05;
    public final 19I A06 = 19H.A00(196855);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A1H(AttachReceiptIntentHandlerActivity attachReceiptIntentHandlerActivity) throws 0S4 {
        if (attachReceiptIntentHandlerActivity.isFinishing()) {
            return;
        }
        Rnr rnr = (Rnr) 19I.A0F(attachReceiptIntentHandlerActivity.A06);
        if (attachReceiptIntentHandlerActivity.A00 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL;
        Map map = rnr.A02;
        Rnr.A01(rnr, (Long) map.get(mda), (String) null, (String) null);
        map.remove(mda);
        attachReceiptIntentHandlerActivity.finish();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) throws 0S4 {
        super.A36(bundle);
        this.A00 = HqE.A0C(this);
        this.A01 = Fv7.A0p();
        this.A04 = getIntent().getStringExtra("invoice_id");
        this.A05 = getIntent().getStringExtra("page_id");
        String str = this.A04;
        if (str == null || str.length() == 0) {
            return;
        }
        0MK r5 = this.A06.A00;
        Rnr rnr = (Rnr) r5.get();
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL;
        rnr.A04(mda, "XMA_CTA_CLICK");
        String str2 = this.A04;
        if (str2 != null) {
            ((Rnr) r5.get()).A05(mda, "invoice_id", str2);
        }
        String str3 = this.A05;
        if (str3 != null) {
            ((Rnr) r5.get()).A05(mda, "seller_id", str3);
        }
        Rnr rnr2 = (Rnr) r5.get();
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        rnr2.A03(mda, "photo_picker_opened");
        18l.A0Q().A09(this, new Intent((Context) this, (Class<?>) AttachReceiptPhotoPickerActivity.class), 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i, int i2, Intent intent) throws 0S4 {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            0MK r5 = this.A06.A00;
            Rnr rnr = (Rnr) r5.get();
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            MDA mda = MDA.MCOM_ATTACH_RECEIPTS_TIER_1_FUNNEL;
            rnr.A03(mda, "photo_picker_closed");
            if (i2 == -1) {
                if (intent == null) {
                    return;
                }
                String stringExtra = intent.getStringExtra("selected_photo_uri");
                if (stringExtra != null && stringExtra.length() != 0) {
                    Rnr rnr2 = (Rnr) r5.get();
                    if (this.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    rnr2.A03(mda, "image_selected");
                    String str = this.A04;
                    if (str != null && str.length() != 0) {
                        try {
                            09E.A04(stringExtra);
                            C4489MRo c4489MRo = this.A03;
                            if (c4489MRo == null) {
                                c4489MRo = (C4489MRo) 190.A03(131379);
                            }
                            this.A03 = c4489MRo;
                            if (this.A00 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                Rnr rnr3 = (Rnr) r5.get();
                                if (this.A00 != null) {
                                    rnr3.A03(mda, "image_upload_failed");
                                    if (this.A01 == null) {
                                        throw 001.A0P();
                                    }
                                    MigColorScheme migColorSchemeA0H = this.A02;
                                    if (migColorSchemeA0H == null) {
                                        migColorSchemeA0H = 18m.A0H();
                                    }
                                    this.A02 = migColorSchemeA0H;
                                    HvU hvUA03 = 7lj.A03(this, migColorSchemeA0H);
                                    hvUA03.A0L(2132040089);
                                    hvUA03.A03(2132024464);
                                    hvUA03.A0G((DialogInterface.OnClickListener) null, 2132033484);
                                    hvUA03.A0A(new DialogInterfaceOnDismissListenerC5391Mnb(this, 3));
                                    hvUA03.A0E();
                                    return;
                                }
                                csz.A0x("fbUserSession");
                            }
                            throw 0S4.createAndThrow();
                        } catch (SecurityException e) {
                            0sS.A0H("AttachReceiptIntentHandlerActivity", "Cannot parse image uri", e);
                            A1H(this);
                            return;
                        }
                    }
                }
            }
            A1H(this);
        }
    }
}
