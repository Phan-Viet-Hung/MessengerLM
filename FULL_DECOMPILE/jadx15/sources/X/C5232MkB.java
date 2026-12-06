package X;

import android.app.Activity;
import android.app.Dialog;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.MkB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5232MkB {
    public Dialog A00;
    public LCI A01;
    public final 0Jy A04 = 18v.A00(164770);
    public final 0Jy A07 = 18v.A00(246699);
    public final 0Jy A05 = ANR.A0P();
    public final 0Jy A08 = 18v.A00(49255);
    public final 0Jy A03 = 18v.A00(196624);
    public final 0Jy A0B = 18w.A00(81934);
    public final 0Jy A02 = 18v.A00(131371);
    public final 0Jy A0E = 18v.A00(49266);
    public final 0Jy A09 = 18v.A00(196990);
    public final 0Jy A0A = 18v.A00(147566);
    public final 0Jy A06 = AbstractC1601L6u.A0O();
    public final AtomicBoolean A0C = 4HW.A1B(false);
    public final AtomicBoolean A0D = 4HW.A1B(false);

    public static void A00(0Jy r1) {
        ((C5232MkB) r1.get()).A0C.set(false);
    }

    public static void A01(C5232MkB c5232MkB, String str, int i) {
        18k.A0e(c5232MkB.A06).markerAnnotate(238954909, i, "optin_impl", str);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x014c A[Catch: all -> 0x026b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0011, B:7:0x0034, B:10:0x0073, B:12:0x0089, B:13:0x00ac, B:15:0x00b5, B:16:0x00c9, B:17:0x00cb, B:19:0x0142, B:21:0x0146, B:27:0x018b, B:29:0x0193, B:30:0x01c7, B:32:0x01e1, B:33:0x01f4, B:34:0x0202, B:36:0x0211, B:38:0x0219, B:39:0x0238, B:23:0x014c, B:24:0x016c, B:26:0x0175), top: B:47:0x0003 }] */
    public synchronized void A02(FbUserSession fbUserSession, String str, int i) {
        String str2;
        0Jy r9;
        Dialog dialog;
        Activity activityA0K = 7Bt.A0K(this.A04);
        if (activityA0K == null) {
            ((C4772MbP) this.A02.get()).A01("activity missing");
            0Jy r2 = this.A06;
            18k.A0e(r2).markerPoint(238954909, i, "activity_is_null");
            18k.A0e(r2).markerEnd(238954909, i, (short) 3);
        } else {
            this.A07.get();
            activityA0K.getApplicationContext();
            0Jy r0 = this.A02;
            C4772MbP c4772MbP = (C4772MbP) r0.get();
            0Jy r3 = this.A0B;
            String strBF0 = ((61U) r3.get()).BF0(fbUserSession);
            String strBZz = ((61U) r3.get()).BZz(fbUserSession, 1ow.A01((String) 190.A03(147568)));
            if (strBZz == null) {
                strBZz = "";
            }
            0Jy r1 = this.A05;
            String str3 = a7X.A00(activityA0K, 18k.A0d(r1)).A0C;
            if (c4772MbP.A00 != 0) {
                ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowMarkPoint(c4772MbP.A00, "cancelled_new_flow_started");
                ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowEndCancel(c4772MbP.A00, 18j.A00(30));
            }
            if ("ZeroAutoFlexOptin".equals(str3)) {
                c4772MbP.A00 = ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).generateNewFlowId(238953812);
                str2 = "autoflex_optin";
            } else if ("ZeroOlympusOptin".equals(str3)) {
                c4772MbP.A00 = ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).generateNewFlowId(238950630);
                str2 = "freemium_optin";
            } else {
                ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowStart(c4772MbP.A00, new UserFlowConfig(c4772MbP.A01, true));
                ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowAnnotate(c4772MbP.A00, "carrier_id", strBF0);
                ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowAnnotate(c4772MbP.A00, 18j.A00(176), strBZz);
                ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowAnnotate(c4772MbP.A00, 7Bq.A00(1497), str3);
                ((C4772MbP) r0.get()).A02("optin_flow_init");
                a7X a7xA00 = a7X.A00(activityA0K, 18k.A0d(r1));
                r9 = this.A06;
                18k.A0e(r9).markerAnnotate(238954909, i, "optin_flow_type", a7xA00.A0C);
                if (!this.A0C.get() || ((dialog = this.A00) != null && dialog.isShowing())) {
                    ((C4772MbP) r0.get()).A01("existing activity or dialog active");
                    18k.A0e(r9).markerPoint(238954909, i, "existing_activity_or_dialog_active");
                    18k.A0e(r9).markerEnd(238954909, i, (short) 4);
                } else if (1S7.A08(a7xA00.A0B)) {
                    ((C4772MbP) r0.get()).A01("optin content missing");
                    18k.A0e(r9).markerPoint(238954909, i, "optin_content_missing");
                    18k.A0e(r9).markerEnd(238954909, i, (short) 3);
                    ((ZeroInterstitialEligibilityManager) this.A0E.get()).A02(fbUserSession, 7Bq.A00(1155), str);
                } else {
                    if (18k.A0d(r1).BA7(18m.A0L(((1QU) 190.A03(164910)).A0C), false)) {
                        18n.A0E(r1).putBoolean(18m.A0L(((1QU) 190.A03(164910)).A0C), false);
                    } else if (18k.A1Y(1B2.A09(), 36310503941669852L)) {
                        if (this.A0D.get()) {
                            ((C4772MbP) r0.get()).A01("optin dialog in cooldown");
                            18k.A0e(r9).markerPoint(238954909, i, "optin_dialog_is_cooldown");
                            18k.A0e(r9).markerEnd(238954909, i, (short) 4);
                        }
                    } else if (18m.A08(this.A03) - 18k.A0d(r1).C7Z(18m.A0L(((1QU) 190.A03(164910)).A04), 0L) < 18k.A0J(1B2.A09(), 36591978915955091L) * 60000) {
                        ((C4772MbP) r0.get()).A01("optin dialog in cooldown");
                        18k.A0e(r9).markerPoint(238954909, i, "optin_dialog_is_cooldown");
                        18k.A0e(r9).markerEnd(238954909, i, (short) 4);
                    }
                    activityA0K.runOnUiThread(new RunnableC6345NBu(activityA0K, fbUserSession, a7xA00, this, i));
                }
            }
            c4772MbP.A01 = str2;
            ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowStart(c4772MbP.A00, new UserFlowConfig(c4772MbP.A01, true));
            ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowAnnotate(c4772MbP.A00, "carrier_id", strBF0);
            ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowAnnotate(c4772MbP.A00, 18j.A00(176), strBZz);
            ((UserFlowLogger) 18k.A0n(c4772MbP.A02)).flowAnnotate(c4772MbP.A00, 7Bq.A00(1497), str3);
            ((C4772MbP) r0.get()).A02("optin_flow_init");
            a7X a7xA01 = a7X.A00(activityA0K, 18k.A0d(r1));
            r9 = this.A06;
            18k.A0e(r9).markerAnnotate(238954909, i, "optin_flow_type", a7xA01.A0C);
            if (this.A0C.get()) {
                ((C4772MbP) r0.get()).A01("existing activity or dialog active");
                18k.A0e(r9).markerPoint(238954909, i, "existing_activity_or_dialog_active");
                18k.A0e(r9).markerEnd(238954909, i, (short) 4);
            } else {
                ((C4772MbP) r0.get()).A01("existing activity or dialog active");
                18k.A0e(r9).markerPoint(238954909, i, "existing_activity_or_dialog_active");
                18k.A0e(r9).markerEnd(238954909, i, (short) 4);
            }
        }
    }
}
