package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.picassolike.PicassoLikeViewStub;
import com.facebook.zero.cms.ZeroCmsUtil;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NBs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6343NBs implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForAutoFlexController$2";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 7PM A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public RunnableC6343NBs(Activity activity, FbUserSession fbUserSession, 7PM r3, String str, boolean z) {
        this.A01 = fbUserSession;
        this.A04 = z;
        this.A03 = str;
        this.A00 = activity;
        this.A02 = r3;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0248  */
    /* JADX WARN: Code duplicated, block: B:68:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x02c4  */
    @Override // java.lang.Runnable
    public void run() {
        Activity activityA0K;
        String strA00;
        int i;
        Dialog dialog;
        Dialog dialog2;
        7PM r3 = this.A02;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A04;
        String str = this.A03;
        0Jy r7 = r3.A0D;
        61U r16 = (61U) r7.get();
        0Jy r5 = r3.A02;
        boolean zA0Q = 7Br.A0L(r5).A0Q();
        boolean z2 = false;
        if (!z ? !zA0Q : zA0Q) {
            if (7Bt.A0K(r5) != null && (z || !((1nS) r3.A03.get()).A08(18j.A00(382)))) {
                z2 = true;
            }
        }
        9Cz r6 = 9Cz.A00(fbUserSession, r16, "ZeroAutoFlexOptin", str, z, z2);
        if (z) {
            r6.EG3(18j.A00(173));
            activityA0K = 7Bt.A0K(r5);
            if (activityA0K != null) {
                0Jy r12 = r3.A03;
                if (((1nS) r12.get()).A09(18j.A00(379))) {
                    r6.AmD("flex_autoflex_transition_flow_start");
                    ((C5076MgY) r3.A06.get()).A01(((61U) r7.get()).BF0(fbUserSession));
                    ((Xgd) r3.A0B.get()).A0F(fbUserSession, activityA0K);
                } else if (!7Br.A0L(r5).A0Q()) {
                    i = 1728;
                    strA00 = 7Bq.A00(i);
                } else if (((1nS) r12.get()).A08("autoflex_free_to_paid_interstitial")) {
                    0Jy r1 = r3.A01;
                    C5232MkB c5232MkB = (C5232MkB) r1.get();
                    if (18m.A08(c5232MkB.A03) - 18m.A06(18k.A0d(c5232MkB.A05), 18m.A0L(18m.A0N().A0X)) > 2592000000L) {
                        r6.AmD(7Bq.A00(1257));
                        C5232MkB c5232MkB2 = (C5232MkB) r1.get();
                        synchronized (c5232MkB2) {
                            Activity activityA0K2 = 7Bt.A0K(c5232MkB2.A04);
                            if (activityA0K2 != null) {
                                AtomicBoolean atomicBoolean = c5232MkB2.A0C;
                                if (!atomicBoolean.get() && ((dialog = c5232MkB2.A00) == null || !dialog.isShowing())) {
                                    Resources resources = activityA0K2.getResources();
                                    0Jy r10 = c5232MkB2.A08;
                                    String strA04 = ((ZeroCmsUtil) r10.get()).A04(fbUserSession, "autoflex_upgrade_interstitial_dont_ask_again", resources.getString(2132019469));
                                    String strA05 = ((ZeroCmsUtil) r10.get()).A04(fbUserSession, "autoflex_upgrade_interstitial_desc", resources.getString(2132019468));
                                    String strA06 = ((ZeroCmsUtil) r10.get()).A04(fbUserSession, "autoflex_upgrade_interstitial_title", resources.getString(2132019470));
                                    String strA07 = ((ZeroCmsUtil) r10.get()).A04(fbUserSession, "autoflex_upgrade_interstitial_confirm", resources.getString(2132019467));
                                    String strA08 = ((ZeroCmsUtil) r10.get()).A04(fbUserSession, "autoflex_upgrade_interstitial_cancel", resources.getString(2132019466));
                                    LCE lce = new LCE(activityA0K2);
                                    lce.A02 = strA04;
                                    View viewInflate = AbstractC1601L6u.A0F(lce).inflate(2132805313, lce);
                                    lce.A00 = (CheckBox) viewInflate.findViewById(2131432707);
                                    TextView textViewA0D = Dhk.A0D(viewInflate, 2131431169);
                                    lce.A01 = textViewA0D;
                                    textViewA0D.setText(lce.A02);
                                    lce.A00.setChecked(false);
                                    Sq5 sq5 = new Sq5(activityA0K2);
                                    sq5.A0b(strA05);
                                    sq5.A0X(new UxE(5, c5232MkB2, fbUserSession, lce), strA07);
                                    sq5.A0V(new DialogInterfaceOnClickListenerC5366MnC(activityA0K2, c5232MkB2, 3), strA08);
                                    sq5.A0d(false);
                                    String strBF4 = ((61U) c5232MkB2.A0B.get()).BF4();
                                    LCI lci = new LCI(activityA0K2);
                                    lci.A03 = 18v.A00(98842);
                                    lci.A02 = (C5545Mrc) 4HW.A0s(426);
                                    lci.A04 = Collections.newSetFromMap(7Br.A1A());
                                    Dhk.A0D(AbstractC1601L6u.A0F(lci).inflate(2132805314, lci), 2131432709).setText(strA06);
                                    ImageView imageView = (ImageView) lci.requireViewById(2131428658);
                                    lci.A01 = imageView;
                                    imageView.setImageDrawable(((2KU) lci.A03.get()).A03(2132476386, -7829368));
                                    lci.A01.setVisibility(0);
                                    ViewOnClickListenerC5443Mpy.A00(lci.A01, lci, 35);
                                    View viewA00 = ((PicassoLikeViewStub) lci.requireViewById(2131432708)).A00();
                                    lci.A00 = viewA00;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c5232MkB2.A01 = lci;
                                    viewA00.getLayoutParams().height = (int) lci.getResources().getDimension(2132410508);
                                    if (lci.A02 != null) {
                                        View view = lci.A00;
                                        csz.A0o(view);
                                        csz.A0f(strBF4);
                                        SqZ.A02(09E.A04(strBF4), view, AbstractC1601L6u.A0L(2Qt.A07, new 2Qr(2Qp.A0i)), C5545Mrc.A00);
                                    }
                                    LCI lci2 = c5232MkB2.A01;
                                    ((Vv3) sq5).A00.A0C = lci2;
                                    sq5.A04 = lce;
                                    lci2.A01.setVisibility(8);
                                    c5232MkB2.A00 = sq5.A0K();
                                    if (!atomicBoolean.get() && (dialog2 = c5232MkB2.A00) != null && !dialog2.isShowing()) {
                                        activityA0K2.runOnUiThread(new N9H(c5232MkB2));
                                    }
                                }
                            }
                        }
                    } else if (((1nS) r12.get()).A08(18j.A00(138))) {
                        r3.A01(activityA0K, fbUserSession, r6);
                    } else {
                        strA00 = null;
                    }
                } else if (((1nS) r12.get()).A08(18j.A00(138))) {
                    r3.A01(activityA0K, fbUserSession, r6);
                } else {
                    strA00 = null;
                }
            } else {
                strA00 = "activity_null";
            }
            r6.AmD(strA00);
        } else {
            0Jy r8 = r3.A03;
            if (((1nS) r8.get()).A08(18j.A00(382))) {
                strA00 = "incorrect_controller";
            } else {
                r6.EG3(18j.A00(501));
                activityA0K = 7Bt.A0K(r5);
                if (activityA0K == null) {
                    strA00 = "activity_null";
                } else if (((1nS) r8.get()).A09(18j.A00(379))) {
                    r6.AmD("flex_autoflex_transition_flow_start");
                    0Jy r9 = r3.A06;
                    ((C5076MgY) r9.get()).A01(((61U) r7.get()).BF0(fbUserSession));
                    C5076MgY c5076MgY = (C5076MgY) r9.get();
                    C5076MgY.A00(c5076MgY).flowMarkPoint(c5076MgY.A00, "switch_to_free");
                    7Br.A0L(r5).A0Y((4Gd) null, 18j.A00(29));
                    if (18k.A1Y(18k.A0V(r3.A04), 36310503927186321L)) {
                        r5.get();
                        activityA0K.getApplicationContext();
                    }
                    ((Xgd) r3.A0B.get()).A0F(fbUserSession, activityA0K);
                } else if (7Br.A0L(r5).A0Q()) {
                    strA00 = 18j.A00(487);
                } else if (((1nS) r8.get()).A08(18j.A00(202))) {
                    if (((4G3) r3.A0C.get()).Dua()) {
                        i = 1519;
                        strA00 = 7Bq.A00(i);
                    } else {
                        r6.AmD(7Bq.A00(1496));
                        int iNextInt = new Random().nextInt(Integer.MAX_VALUE) + 1;
                        0Jy r11 = r3.A05;
                        18k.A0e(r11).markerStartForE2E(238954909, iNextInt, String.valueOf(iNextInt));
                        18k.A0e(r11).markerAnnotate(238954909, iNextInt, "product", 7Bq.A00(404));
                        18k.A0e(r11).markerPoint(238954909, iNextInt, "autoflex_optin_flow_started");
                        ((C5232MkB) r3.A01.get()).A02(fbUserSession, r6.C1R(), iNextInt);
                    }
                } else if ((((1nS) r8.get()).A08(18j.A00(380)) && 18k.A1Y(18k.A0V(r3.A04), 36310503928628117L)) || ((1nS) r8.get()).A08(18j.A00(374))) {
                    strA00 = "zero_balance_auto_switch_disabled";
                } else {
                    r6.EG3(7Bq.A00(1645));
                    r6.EG3(7Bq.A00(1773));
                    C5232MkB c5232MkB3 = (C5232MkB) r3.A01.get();
                    synchronized (c5232MkB3) {
                        0Jy r13 = c5232MkB3.A04;
                        Activity activityA0K3 = 7Bt.A0K(r13);
                        if (activityA0K3 == null) {
                            r6.AoU("activity_null", (String) null);
                        } else {
                            r6.EG3("check_if_new_res_expired");
                            if (((4G3) c5232MkB3.A0A.get()).Fs4(fbUserSession)) {
                                r6.AmD(7Bq.A00(1468));
                            } else {
                                7Br.A0L(r13).A0Y(r6, 18j.A00(29));
                                if (18k.A1Y(1B2.A09(), 36310503927186321L)) {
                                    r13.get();
                                    activityA0K3.getApplicationContext();
                                }
                                activityA0K3.runOnUiThread(new YH8(activityA0K3, new C5705MuD(c5232MkB3), r6, c5232MkB3));
                            }
                        }
                    }
                }
            }
            r6.AmD(strA00);
        }
        r3.A02(this.A00, fbUserSession, z);
    }
}
