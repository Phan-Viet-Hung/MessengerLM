package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.inbox2.activenow.upsell.plugins.groupmembership.impl.ActiveNowUpsellGroupMembershipImplementation;
import com.facebook.messaging.inbox2.activenow.upsell.shared.ActiveNowUpsellBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmG extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmG(Object obj, int i) {
        super(3);
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws 0S4, 0Up {
        int iA00;
        HtJ htJ;
        int i;
        Kl0 kl0;
        PauseChatBottomSheetParams pauseChatBottomSheetParams;
        java.util.Map mapA03;
        String str;
        String str2;
        String str3;
        switch (this.$t) {
            case 0:
                FbUserSession fbUserSession = (FbUserSession) obj;
                Collection collection = (Collection) obj2;
                Function1 function1 = (Function1) obj3;
                18m.A1A(fbUserSession, collection, function1);
                return ((hNj) 19I.A0F(((hTU) this.A00).A02)).A00(fbUserSession, collection, function1);
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1V = 001.A1V(obj);
                JEt jEt = (JEt) obj2;
                int iA01 = 001.A00(obj3);
                csz.A0q(jEt, 1);
                J3c j3c = (J3c) this.A00;
                LithoView lithoView = ((I0p) j3c).A01;
                if (lithoView != null && j3c.getContext() != null) {
                    j3c.A1p();
                    1PS r4 = lithoView.A0B;
                    JoY joY = new JoY((1i4) null, (JQW) null, Q9h.A00, KRX.A00(j3c, 3), (String) null, (String) null, 2132029257, 0, false, true, false);
                    Js3 js3 = j3c.A01;
                    if (js3 == null) {
                        csz.A0x("baseSettingsHelper");
                        throw 0S4.createAndThrow();
                    }
                    MigColorScheme migColorSchemeA0b = Fv4.A0b(j3c);
                    FbUserSession fbUserSessionA0E = Fv3.A0E(js3.A02);
                    KfH kfHA0y = HqA.A0y(js3, 6);
                    HqQ hqQA0z = HqA.A0z(js3, 4);
                    KfH kfHA0y2 = HqA.A0y(js3, 7);
                    csz.A0q(fbUserSessionA0E, 0);
                    Iwe iwe = new Iwe();
                    iwe.A01 = fbUserSessionA0E;
                    iwe.A03 = migColorSchemeA0b;
                    iwe.A07 = zA1V;
                    iwe.A02 = jEt;
                    iwe.A00 = iA01;
                    iwe.A04 = kfHA0y;
                    iwe.A06 = hqQA0z;
                    iwe.A05 = kfHA0y2;
                    Fv6.A1F(iwe, r4, lithoView, j3c, joY);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                PauseDuration pauseDuration = (PauseDuration) obj;
                PausedReasonData pausedReasonData = (PausedReasonData) obj2;
                JDk jDk = (JDk) obj3;
                boolean zA1a = ANT.A1a(pauseDuration, pausedReasonData, jDk);
                PauseChatBottomSheet pauseChatBottomSheet = (PauseChatBottomSheet) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                pauseChatBottomSheet.A00 = pauseDuration;
                pauseChatBottomSheet.A02 = pausedReasonData;
                int iOrdinal = jDk.ordinal();
                if (iOrdinal == 0) {
                    pauseChatBottomSheetParams = pauseChatBottomSheet.A01;
                    if (pauseChatBottomSheetParams == null) {
                        csz.A0x("pauseChatBottomSheetParams");
                        throw 0S4.createAndThrow();
                    }
                    mapA03 = 39C.A03("pause_chat_duration", 0SF.A0C(pauseDuration.durationHr, "h"));
                    str = "pause_chat_duration_sheet";
                    str2 = "duration_options";
                    str3 = "choose_pause_chat_duration";
                } else {
                    if (iOrdinal != zA1a) {
                        throw 18k.A1A();
                    }
                    pauseChatBottomSheetParams = pauseChatBottomSheet.A01;
                    if (pauseChatBottomSheetParams == null) {
                        csz.A0x("pauseChatBottomSheetParams");
                        throw 0S4.createAndThrow();
                    }
                    mapA03 = null;
                    str = "pause_chat_add_reason_sheet";
                    str2 = "reason_input";
                    str3 = "input_pause_chat_reason";
                }
                PauseChatBottomSheet.A05(pauseChatBottomSheet, pauseChatBottomSheetParams, str, str2, str3, mapA03);
                return Unit.INSTANCE;
            case 3:
                Context context = (Context) obj;
                FbUserSession fbUserSession2 = (FbUserSession) obj2;
                User user = (User) obj3;
                18m.A1A(context, fbUserSession2, user);
                7hb.A00(context, fbUserSession2, 7HF.A1v, user);
                return Unit.INSTANCE;
            case 4:
                View view = (View) obj;
                18m.A1A(view, obj2, obj3);
                ActiveNowUpsellGroupMembershipImplementation activeNowUpsellGroupMembershipImplementation = (ActiveNowUpsellGroupMembershipImplementation) this.A00;
                0YG r7 = activeNowUpsellGroupMembershipImplementation.A00;
                if (view.isAttachedToWindow() && r7 != null && !r7.A1W() && !r7.A0B) {
                    0MK r10 = HqA.A09(activeNowUpsellGroupMembershipImplementation.A03);
                    FbUserSession fbUserSession3 = activeNowUpsellGroupMembershipImplementation.A01;
                    2bL r6 = 2bL.A0Z;
                    2bM r3 = 2bM.A04;
                    8eU r2 = 8eU.A01;
                    YpR.A00((2lG) null, r2, r6, r3, fbUserSession3);
                    ((YpR) r10.get()).A03(r2, fbUserSession3);
                    Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                    ActiveNowUpsellBottomSheet.A03(r7, new Kl1(8, view, activeNowUpsellGroupMembershipImplementation, obj2, obj3), HqS.A03(activeNowUpsellGroupMembershipImplementation, 164), HqS.A03(activeNowUpsellGroupMembershipImplementation, 165));
                }
                return Unit.INSTANCE;
            case 5:
                View view2 = (View) obj;
                HqD.A1O(obj2, obj3);
                csz.A0n(view2);
                C0596Kln.A00((2Vu) this.A00, 7, !view2.canScrollVertically(-1));
                return Unit.INSTANCE;
            case 6:
                iA00 = 001.A00(obj);
                csz.A0o(obj2);
                csz.A0f(obj3);
                htJ = (HtJ) this.A00;
                i = 8;
                kl0 = new Kl0(iA00, i, obj2, obj3, htJ);
                htJ.A00.post(new RunnableC0376Kbx(htJ, kl0, iA00));
                return Unit.INSTANCE;
            case 7:
                iA00 = 001.A00(obj);
                csz.A0o(obj2);
                csz.A0f(obj3);
                htJ = (HtJ) this.A00;
                i = 9;
                kl0 = new Kl0(iA00, i, obj2, obj3, htJ);
                htJ.A00.post(new RunnableC0376Kbx(htJ, kl0, iA00));
                return Unit.INSTANCE;
            case 8:
                int iA02 = 001.A00(obj);
                List list = (List) obj2;
                List list2 = (List) obj3;
                csz.A0o(list);
                csz.A0f(list2);
                HtJ htJ2 = (HtJ) this.A00;
                0Li r5 = htJ2.A0r;
                if (r5 == null || 001.A00(r5.first) != iA02) {
                    r5 = null;
                }
                if (!Jzf.A00(htJ2).A1t() || r5 == null) {
                    htJ2.A0S.A05(QJZ.A00, iA02);
                } else {
                    02y r8 = htJ2.A0q;
                    int iA03 = (r8 == null || 001.A00(r8.first) != iA02) ? 0 : 001.A00(r8.second);
                    1Yu r9 = new 1Yu();
                    if (list.isEmpty()) {
                        r9.add(JDs.A03);
                    }
                    if (iA03 == 0) {
                        r9.add(JDs.A02);
                    }
                    1Yu r11 = 3CF.A04(r9);
                    htJ2.A0m = r11.isEmpty() ? null : Integer.valueOf(iA02);
                    HtP htP = htJ2.A0S;
                    htP.A05(r11, iA02);
                    JDs jDs = JDs.A03;
                    if (r11.contains(jDs) && !htJ2.A0R.A07(iA02, list)) {
                        HtP.A02(htP, jDs, list, (List) null, iA02);
                    }
                    JDs jDs2 = JDs.A02;
                    if (r11.contains(jDs2) && !htJ2.A0Q.A07(iA02, list2)) {
                        HtP.A02(htP, jDs2, (List) null, list2, iA02);
                    }
                }
                return Unit.INSTANCE;
            default:
                iA00 = 001.A00(obj);
                csz.A0o(obj2);
                csz.A0f(obj3);
                htJ = (HtJ) this.A00;
                htJ.A0Q.A06(iA00);
                htJ.A0R.A06(iA00);
                kl0 = new Kl0(iA00, 10, obj3, obj2, htJ);
                htJ.A00.post(new RunnableC0376Kbx(htJ, kl0, iA00));
                return Unit.INSTANCE;
        }
    }
}
