package com.facebook.payments.checkout.errors.dialog;

import X.001;
import X.04P;
import X.05s;
import X.072;
import X.0Rv;
import X.0SF;
import X.18j;
import X.195;
import X.1JE;
import X.1Jx;
import X.1PS;
import X.1S7;
import X.1cj;
import X.1cl;
import X.1js;
import X.3DF;
import X.4HX;
import X.551;
import X.7Bq;
import X.7Br;
import X.7Bt;
import X.7ZN;
import X.AbstractC1600L6t;
import X.C2577LfA;
import X.C3718Lxc;
import X.C3724Lxj;
import X.C4616MWq;
import X.C6489NJo;
import X.DialogInterfaceOnShowListenerC5394Mne;
import X.Fv3;
import X.L8T;
import X.LVG;
import X.Lf9;
import X.QJC;
import X.Rq7;
import X.Sq5;
import X.Vw9;
import X.WtD;
import X.WtM;
import X.XcE;
import X.csz;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.checkout.errors.model.PaymentsError;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class PaymentsErrorActionDialog extends 551 {
    public Context A00;
    public Vw9 A01;
    public FbUserSession A02;
    public PaymentsError A03;
    public XcE A04;
    public PaymentsLoggingSessionData A05;
    public Integer A06;
    public String A07;
    public Executor A08;
    public Rq7 A09;
    public LithoView A0A;
    public final C4616MWq A0B = new C4616MWq(this);

    private C3718Lxc A03(1PS r7, String str, boolean z, boolean z2) {
        C3718Lxc c3718Lxc = new C3718Lxc();
        Lf9 lf9 = new Lf9(c3718Lxc, r7, 0);
        lf9.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA0y = Fv3.A0y(1);
        lf9.A02 = bitSetA0y;
        lf9.A01 = c3718Lxc;
        lf9.A00 = r7;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A02;
        fbUserSession.getClass();
        C3718Lxc c3718Lxc2 = lf9.A01;
        c3718Lxc2.A00 = fbUserSession;
        BitSet bitSet = lf9.A02;
        bitSet.set(0);
        c3718Lxc2.A03 = this.A07;
        c3718Lxc2.A05 = z;
        c3718Lxc2.A02 = str;
        c3718Lxc2.A01 = this.A0B;
        c3718Lxc2.A04 = z2;
        3DF.A05(bitSet, lf9.A03, 1);
        lf9.A0B();
        return lf9.A01;
    }

    public static void A05(Button button, PaymentsErrorActionDialog paymentsErrorActionDialog, WtM wtM, String str) {
        paymentsErrorActionDialog.A04.A07(paymentsErrorActionDialog.A05, paymentsErrorActionDialog.A03.A08, "error_flow_step");
        XcE xcE = paymentsErrorActionDialog.A04;
        PaymentsLoggingSessionData paymentsLoggingSessionData = paymentsErrorActionDialog.A05;
        String str2 = wtM.type;
        Locale locale = Locale.US;
        csz.A0b(locale);
        xcE.A07(paymentsLoggingSessionData, str2.toLowerCase(locale), "cta_type");
        paymentsErrorActionDialog.A04.A07(paymentsErrorActionDialog.A05, button.getText(), "cta_label");
        if (wtM == WtM.A03) {
            paymentsErrorActionDialog.A04.A07(paymentsErrorActionDialog.A05, str != null ? str : "", "link");
        }
        paymentsErrorActionDialog.A04.A04(PaymentsFlowStep.A0d, paymentsErrorActionDialog.A05, 18j.A00(980));
        int iOrdinal = wtM.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw 0SF.A06("Unexpected paymentsErrorCallToActionType passed ", wtM.type.toLowerCase(locale));
                }
                int iIntValue = paymentsErrorActionDialog.A06.intValue();
                if (iIntValue == 0) {
                    button.setText(paymentsErrorActionDialog.A00.getResources().getString(2132024459));
                    Button button2 = paymentsErrorActionDialog.A01.A00.A0H;
                    button2.setEnabled(false);
                    button2.setTextColor(Fv3.A01(paymentsErrorActionDialog.A00, 1js.A0e));
                    A06(paymentsErrorActionDialog, 0Rv.A01, null);
                    paymentsErrorActionDialog.A01.getWindow().clearFlags(131072);
                    paymentsErrorActionDialog.A01.getWindow().clearFlags(8);
                    paymentsErrorActionDialog.A01.getWindow().setSoftInputMode(4);
                    return;
                }
                if (iIntValue != 1 && iIntValue != 3) {
                    if (iIntValue == 4) {
                        A06(paymentsErrorActionDialog, 0Rv.A0Y, null);
                        return;
                    }
                    return;
                }
                A06(paymentsErrorActionDialog, 0Rv.A0C, null);
                04P r4 = GraphQlCallInput.A02;
                String str3 = paymentsErrorActionDialog.A07;
                csz.A0q(str3, 0);
                072 r6 = 7Br.A0K(r4, str3, "user_note");
                String str4 = paymentsErrorActionDialog.A03.A08;
                csz.A0q(str4, 0);
                072.A00(r6, str4, "flow_step");
                String str5 = paymentsErrorActionDialog.A03.A01().paymentType;
                csz.A0q(str5, 0);
                072.A00(r6, str5, QJC.A00(8));
                PaymentsError paymentsError = paymentsErrorActionDialog.A03;
                AbstractC1600L6t.A1R(r6, "error_code", paymentsError.A00);
                PaymentsLoggingSessionData paymentsLoggingSessionData2 = paymentsErrorActionDialog.A05;
                072.A00(r6, paymentsLoggingSessionData2.sessionId, QJC.A00(85));
                paymentsErrorActionDialog.A04.A07(paymentsLoggingSessionData2, paymentsError.A08, "error_flow_step");
                paymentsErrorActionDialog.A04.A04(PaymentsFlowStep.A06, paymentsErrorActionDialog.A05, 7Bq.A00(539));
                FbUserSession fbUserSession = paymentsErrorActionDialog.A02;
                fbUserSession.getClass();
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                GraphQlQueryParamSet.A00(r6, graphQlQueryParamSetA0Q, "input");
                1JE.A0G(new L8T(paymentsErrorActionDialog, 6), 7ZN.A00(7Bt.A0k(1cj.A00(graphQlQueryParamSetA0Q, new 1cl(LVG.class, "PaymentsSrtJobMutation", (String) null, "input", "fbandroid", C6489NJo.A00, 126808074, 384, 1217494446L, 1217494446L, false)), fbUserSession)), paymentsErrorActionDialog.A08);
                return;
            }
            str.getClass();
            paymentsErrorActionDialog.A09.A05(paymentsErrorActionDialog.getContext(), str);
        }
        paymentsErrorActionDialog.A01.dismiss();
    }

    public static void A06(PaymentsErrorActionDialog paymentsErrorActionDialog, Integer num, String str) {
        LithoView lithoView;
        1Jx r0;
        String string = str;
        1PS r3 = new 1PS(paymentsErrorActionDialog.getContext());
        paymentsErrorActionDialog.A06 = num;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            lithoView = paymentsErrorActionDialog.A0A;
            C2577LfA c2577LfAA04 = C3724Lxj.A04(r3);
            FbUserSession fbUserSession = paymentsErrorActionDialog.A02;
            fbUserSession.getClass();
            C3724Lxj c3724Lxj = c2577LfAA04.A01;
            c3724Lxj.A00 = fbUserSession;
            BitSet bitSet = c2577LfAA04.A02;
            bitSet.set(0);
            c3724Lxj.A01 = paymentsErrorActionDialog.A03;
            bitSet.set(1);
            3DF.A03(bitSet, c2577LfAA04.A03);
            c2577LfAA04.A0B();
            r0 = c2577LfAA04.A01;
        } else if (iIntValue == 1) {
            lithoView = paymentsErrorActionDialog.A0A;
            r0 = paymentsErrorActionDialog.A03(r3, null, false, false);
        } else {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    LithoView lithoView2 = paymentsErrorActionDialog.A0A;
                    String string2 = paymentsErrorActionDialog.A00.getResources().getString(2132022041);
                    if (str == null) {
                        string = paymentsErrorActionDialog.A00.getResources().getString(2132022040);
                    }
                    HashSet hashSetA13 = 001.A13();
                    csz.A0q(string2, 0);
                    csz.A0q(string, 0);
                    PaymentsError paymentsError = new PaymentsError((CallToAction) null, (CallToAction) null, (WtD) null, (PaymentItemType) null, string, string2, (String) null, "", hashSetA13, 0);
                    C2577LfA c2577LfAA05 = C3724Lxj.A04(r3);
                    FbUserSession fbUserSession2 = paymentsErrorActionDialog.A02;
                    fbUserSession2.getClass();
                    C3724Lxj c3724Lxj2 = c2577LfAA05.A01;
                    c3724Lxj2.A00 = fbUserSession2;
                    BitSet bitSet2 = c2577LfAA05.A02;
                    bitSet2.set(0);
                    c3724Lxj2.A01 = paymentsError;
                    bitSet2.set(1);
                    3DF.A03(bitSet2, c2577LfAA05.A03);
                    c2577LfAA05.A0B();
                    lithoView2.A11(c2577LfAA05.A01);
                    paymentsErrorActionDialog.A01.A00.A0H.setVisibility(8);
                    paymentsErrorActionDialog.A01.A00.A0F.setText(paymentsErrorActionDialog.A00.getResources().getString(2132033484));
                } else {
                    String string3 = paymentsErrorActionDialog.A00.getResources().getString(2132022038);
                    lithoView = paymentsErrorActionDialog.A0A;
                    r0 = paymentsErrorActionDialog.A03(r3, string3, true, false);
                }
                paymentsErrorActionDialog.A06 = num;
            }
            lithoView = paymentsErrorActionDialog.A0A;
            r0 = paymentsErrorActionDialog.A03(r3, null, false, true);
        }
        lithoView.A11(r0);
        paymentsErrorActionDialog.A06 = num;
    }

    public Dialog A1N(Bundle bundle) {
        A06(this, 0Rv.A00, null);
        CallToAction callToActionA00 = this.A03.A00();
        Sq5 sq5 = new Sq5(requireContext());
        sq5.A0a(this.A0A);
        String string = callToActionA00.A00;
        if (1S7.A08(string)) {
            string = this.A00.getResources().getString(2132022452);
        }
        sq5.A0X((DialogInterface.OnClickListener) null, string);
        CallToAction callToAction = this.A03.A02;
        if (callToAction != null) {
            sq5.A0H((DialogInterface.OnClickListener) null, callToAction.A00);
        }
        Vw9 vw9A0K = sq5.A0K();
        this.A01 = vw9A0K;
        vw9A0K.setOnShowListener(new DialogInterfaceOnShowListenerC5394Mne(this, 4));
        return this.A01;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-306255471);
        super.onCreate(bundle);
        this.A02 = 4HX.A0G().A0K(this);
        this.A06 = 0Rv.A00;
        this.A03 = requireArguments().getParcelable("extra_payment_error_model");
        this.A05 = requireArguments().getParcelable("extra_payment_logging_session_data");
        this.A0A = new LithoView(getContext());
        this.A00 = requireContext();
        this.A09 = (Rq7) 195.A02(166175);
        this.A04 = (XcE) 195.A02(196853);
        this.A08 = (Executor) 195.A02(16396);
        05s.A08(-1917322144, iA02);
    }
}
