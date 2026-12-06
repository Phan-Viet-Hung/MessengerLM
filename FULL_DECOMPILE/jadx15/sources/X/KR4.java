package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.common.viewmode.IABViewModeLaunchConfig;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR4 implements Q9h {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KR4(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00ab  */
    public final void onClick(View view) {
        UserKey userKey;
        GDu gDu;
        Object value;
        GE0 ge0;
        boolean z;
        switch (this.$t) {
            case 0:
                Gao gao = (Gao) this.A03;
                if (!gao.A0A) {
                    GdN gdN = gao.A01;
                    String str = (String) Fv3.A0w(this.A02);
                    List listA1O = QJb.A1O((Iterable) Fv3.A0w(this.A00));
                    18n.A19(str, listA1O);
                    AiBotCreationViewModel aiBotCreationViewModel = gdN.A09;
                    if (aiBotCreationViewModel != null) {
                        Yoq yoq = aiBotCreationViewModel.A0G;
                        GE0 ge1 = (GE0) yoq.getValue();
                        if (ge1 != null && (gDu = ge1.A01) != null) {
                            GDu gDuA00 = GDu.A00(gDu, (String) null, str, (List) null, (List) null, (List) null, (List) null, listA1O, 319);
                            do {
                                value = yoq.getValue();
                                ge0 = (GE0) value;
                            } while (!yoq.AYl(value, ge0 != null ? GE0.A02(gDuA00, ge0) : null));
                        }
                    }
                    gdN.A09();
                    return;
                }
                2Vu r4 = (2Vu) this.A02;
                String str2 = (String) r4.getValue();
                if (str2.length() > 0) {
                    z = str2.equals(gao.A06) ? false : true;
                }
                String str3 = null;
                String str4 = z ? (String) r4.getValue() : null;
                2Vu r2 = (2Vu) this.A00;
                Object value2 = Gao.A04(gao, (List) r2.getValue()) ? r2.getValue() : null;
                2Vu r3 = (2Vu) this.A01;
                String str5 = (String) r3.getValue();
                if (!gao.A09 || (str5.length() > 0 && !str5.equals(gao.A04))) {
                    str3 = (String) r3.getValue();
                }
                String str6 = gao.A05;
                if (str6 != null) {
                    GdN gdN2 = gao.A01;
                    cFL cfl = new cFL(value2, gdN2, str6, str3, str4, 0);
                    AiBotCreationViewModel aiBotCreationViewModel2 = gdN2.A09;
                    if (aiBotCreationViewModel2 == null || !aiBotCreationViewModel2.A0Y()) {
                        GdN.A08(gdN2, cfl);
                        return;
                    } else {
                        cfl.invoke();
                        return;
                    }
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                K3m k3m = (K3m) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                String strA0u = HqA.A0u((User) this.A03);
                JEw jEw = (JEw) this.A01;
                csz.A0n(fbUserSession);
                FeedbackReportFragment feedbackReportFragment = k3m.A07;
                if (feedbackReportFragment == null) {
                    throw 001.A0P();
                }
                K3m.A00(fbUserSession, k3m, jEw, strA0u);
                String str7 = feedbackReportFragment.A0W;
                if (str7 == null || (userKey = k3m.A0A) == null) {
                    return;
                }
                K67 k67 = k3m.A01;
                ThreadKey threadKey = k3m.A09;
                FRXParams fRXParams = k3m.A03;
                AOx aOx = fRXParams.A01;
                csz.A0a(aOx);
                String str8 = userKey.id;
                AOv aOv = fRXParams.A0A;
                csz.A0a(aOv);
                0K2 r5 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2133));
                if (!r5.isSampled() || threadKey == null) {
                    return;
                }
                r5.A9w("evidence_source", str7);
                r5.A9w(000.A00(146), strA0u);
                K67.A03(r5, fbUserSession, aOx, threadKey);
                r5.A7P("is_other_user_mo", K67.A00(fbUserSession, threadKey, str8));
                K3Z.A00(r5, fbUserSession, k67);
                HqA.A1E(r5, aOv.serverEntryPoint);
                r5.A8Y("other_user_id", K67.A02(threadKey, str8));
                r5.EAs();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(view);
                ThreadSummary threadSummary = (ThreadSummary) this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                if (threadSummary == null) {
                    7Bs.A0M(fbUserSession2, HqD.A0S(), (ThreadKey) this.A02, "BroadChannelShareButtonFactory").A03(new KKI(this.A00, fbUserSession2, 3));
                    return;
                } else {
                    JxK.A01((Context) this.A00, fbUserSession2, threadSummary);
                    return;
                }
            case 3:
                ((Q8e) this.A03).Dj2((FbUserSession) this.A00, (BroadcastFlowMnetItem) this.A01);
                return;
            case 4:
                csz.A0n(view);
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                KP9 kp9 = (KP9) this.A02;
                ThreadKey threadKey2 = (ThreadKey) this.A03;
                190.A03(115677);
                Jxi.A00(fbUserSession3, threadKey2).A07(fbUserSession3, kp9.A03, (Integer) null, "thread_settings_row", (String) null);
                View.OnClickListener onClickListener = kp9.A01;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            default:
                csz.A0q(view, 0);
                XLX xlx = (XLX) this.A00;
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                xlx.A00(fbUserSession4, WtJ.A04, WtI.A02, new McomThreadIds(null, "", "", 0, "", null, ""), (ImmutableMap) null, AbstractC1599L6s.A00(430));
                MessengerBrowserLauncher messengerBrowserLauncher = (MessengerBrowserLauncher) this.A02;
                Context contextA04 = Fv4.A04(this.A03);
                Uri uri = C5025Mfc.A02;
                4uX r11 = 4uX.A1K;
                MessengerWebViewParams messengerWebViewParams = new MessengerWebViewParams();
                messengerWebViewParams.A00 = 1.0d;
                messengerWebViewParams.A02 = null;
                messengerWebViewParams.A01 = null;
                messengerWebViewParams.A04 = false;
                messengerWebViewParams.A03 = false;
                messengerWebViewParams.A09 = true;
                messengerWebViewParams.A06 = true;
                messengerWebViewParams.A08 = false;
                messengerWebViewParams.A07 = false;
                messengerWebViewParams.A05 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                MessengerBrowserLauncher.A0B(contextA04, uri, fbUserSession4, messengerBrowserLauncher, (Message) null, new MessengerInAppBrowserLaunchParam((Bundle) null, (IABViewModeLaunchConfig) null, (IabCommonTrait) null, (ZonePolicy) null, r11, messengerWebViewParams, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false), Hso.A00);
                return;
        }
    }
}
