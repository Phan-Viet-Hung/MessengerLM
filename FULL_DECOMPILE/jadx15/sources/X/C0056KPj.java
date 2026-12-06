package X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.threading.inbox.menu.MetaAiFolderActionMenuDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.messaging.wellbeing.spectra.plugins.settings.mesettings.spectraentry.SpectraEntrySetting;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.KPj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0056KPj implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    public C0056KPj(int i, Object obj, boolean z) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) throws 0S4 {
        J3W j3w;
        SettableFuture settableFutureA0k;
        Hrt hrtA00;
        MetaAiFolderActionMenuDialogFragment metaAiFolderActionMenuDialogFragment;
        37V r1;
        MailboxCallback mailboxCallback;
        List list;
        MigColorScheme migColorScheme;
        7hc r4;
        ThreadKey threadKey;
        switch (this.$t) {
            case 0:
                Ubg ubg = (Ubg) this.A00;
                boolean z = !this.A01;
                anC anc = ubg.A01.A00;
                if (anc == null) {
                    csz.A0x("flmEffectConsentController");
                    throw 0S4.createAndThrow();
                }
                anc.A01(z, true);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                RZH rzh = (RZH) this.A00;
                boolean z2 = this.A01;
                Qum qum = rzh.A00;
                qum.A0I = z2;
                Qum.A09(qum);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                metaAiFolderActionMenuDialogFragment = (MetaAiFolderActionMenuDialogFragment) this.A00;
                boolean z3 = this.A01;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                if (z3) {
                    JRS jrs = (JRS) 19I.A0F(metaAiFolderActionMenuDialogFragment.A01);
                    ((1rU) jrs.A05.getValue()).A05(jrs.A00, ThreadKey.A0B(-31L), JEZ.A08, 1CW.A0Q, (String) null, (String) null);
                } else {
                    0YG parentFragmentManager = metaAiFolderActionMenuDialogFragment.getParentFragmentManager();
                    JRS jrs2 = (JRS) 19I.A0F(metaAiFolderActionMenuDialogFragment.A01);
                    Context contextRequireContext = metaAiFolderActionMenuDialogFragment.requireContext();
                    2hk r2 = new 2hk();
                    r2.A01(ThreadKey.A0B(-31L));
                    1CW r3 = 1CW.A0Q;
                    r2.A10 = r3;
                    ThreadSummary threadSummary = new ThreadSummary(r2);
                    19I.A0H(jrs2.A02);
                    Jsq.A00(JxS.A00(contextRequireContext, parentFragmentManager, jrs2.A00, ThreadKey.A0B(-31L), threadSummary), r3, (String) null, (String) null, (String) null);
                }
                metaAiFolderActionMenuDialogFragment.A1O();
                return;
            case 3:
                metaAiFolderActionMenuDialogFragment = (MetaAiFolderActionMenuDialogFragment) this.A00;
                boolean z4 = this.A01;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                JTM jtm = (JTM) 19I.A0F(((JRS) 19I.A0F(metaAiFolderActionMenuDialogFragment.A01)).A01);
                if (z4) {
                    jtm.A00();
                } else {
                    new 95s(HqA.A0W(jtm.A00, 65580).mMailboxApiHandleMetaProvider).A03(-31L).A9g(C0160KTk.A00);
                }
                metaAiFolderActionMenuDialogFragment.A1O();
                return;
            case 4:
                metaAiFolderActionMenuDialogFragment = (MetaAiFolderActionMenuDialogFragment) this.A00;
                boolean z5 = this.A01;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                5eU r0 = HqA.A0W(((JRS) 19I.A0F(metaAiFolderActionMenuDialogFragment.A01)).A00, 65580).mMailboxApiHandleMetaProvider;
                if (z5) {
                    r1 = new 95s(r0).A04(-31L);
                    mailboxCallback = C0162KTm.A00;
                } else {
                    r1 = new 95s(r0).A01(-31L);
                    mailboxCallback = C0161KTl.A00;
                }
                r1.A9g(mailboxCallback);
                metaAiFolderActionMenuDialogFragment.A1O();
                return;
            case 5:
                Onu onu = (Onu) this.A00;
                boolean z6 = !this.A01;
                synchronized (onu.A05) {
                    Yoq yoq = onu.A06;
                    OIQ oiq = (OIQ) yoq.getValue();
                    if (oiq.A01 != z6) {
                        18l.A1M(19I.A0B(onu.A01), onu.A02, z6);
                        Dhh.A1I(yoq, new OIQ(z6, oiq.A00));
                    }
                    break;
                }
                return;
            case 6:
                KJP kjp = (KmX) this.A00;
                boolean z7 = !this.A01;
                K3y k3y = (K3y) 195.A02(115102);
                I0k i0k = kjp.A00;
                int i = I0k.A0k;
                FbUserSession fbUserSession = i0k.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                String strValueOf = String.valueOf(i0k.A0A);
                String str = i0k.A0G;
                String str2 = i0k.A0K;
                String str3 = i0k.A0E;
                if (str3 == null) {
                    csz.A0x("channelEditingVersion");
                    throw 0S4.createAndThrow();
                }
                k3y.A04(fbUserSession, strValueOf, str, str2, str3.equals("CHAT_SUGGESTION") ? "chat_suggestion_bottom_sheet" : "chat_creation_sheet", z7);
                i0k.A0Q = z7;
                I0k.A0B(i0k);
                return;
            case 7:
                Jgm jgm = (Jgm) this.A00;
                Boolean boolA0t = Fv3.A0t(this.A01);
                I0g i0g = jgm.A00;
                i0g.A05 = boolA0t;
                I0g.A01(i0g.A00, i0g);
                return;
            case 8:
                JhQ jhQ = (JhQ) this.A00;
                boolean z8 = !this.A01;
                I1J i1j = jhQ.A00;
                if (i1j.A0D != null) {
                    if (i1j.A0P && (threadKey = i1j.A0C) != null && threadKey.A1O()) {
                        FbUserSession fbUserSession2 = i1j.A02;
                        if (fbUserSession2 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ((elp) 1DJ.A06(fbUserSession2, 229688)).A0A(new dPT(JHN.A0G, JGx.A03, (JHD) null, JHG.A04, JHG.A0A, (Integer) null, (Integer) null, (Integer) null, (Integer) null, I1J.A03(i1j), (String) null, QJa.A00, 39C.A03("new_state", z8 ? "on" : "off")));
                    }
                    ThreadSummary threadSummary2 = i1j.A0D;
                    if (threadSummary2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    if (2mY.A09(threadSummary2) && i1j.A0E != null) {
                        Long lA0p = 4HW.A0p(threadSummary2.A0e);
                        FbUserSession fbUserSession3 = i1j.A02;
                        if (fbUserSession3 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        Biv.A06(fbUserSession3, lA0p, z8 ? 54 : 53, 33, 12);
                    }
                    if (I1J.A0E(i1j) && (r4 = i1j.A06) != null && r4.A0F(i1j.A0D)) {
                        return;
                    }
                    if (!z8 || !I1J.A0E(i1j)) {
                        List list2 = i1j.A0J;
                        boolean z9 = ((list2 == null || list2.isEmpty()) && ((list = i1j.A0I) == null || list.isEmpty())) ? false : true;
                        if (z8 || !z9) {
                            I1J.A0C(i1j, z8);
                            return;
                        } else {
                            I1J.A0B(i1j, true);
                            return;
                        }
                    }
                    Context context = i1j.getContext();
                    if (context == null || (migColorScheme = i1j.A0G) == null) {
                        return;
                    }
                    HvU hvUA00 = HvU.A00(context, migColorScheme);
                    hvUA00.A0L(2132039890);
                    hvUA00.A03(2132039889);
                    hvUA00.A0D(true);
                    hvUA00.A05((DialogInterface.OnClickListener) null);
                    K8A.A03(hvUA00, i1j, 45, 2132039888);
                    Fv4.A12(hvUA00);
                    return;
                }
                return;
            case 9:
                JlT jlT = (JlT) this.A00;
                boolean z10 = !this.A01;
                if (jlT.A00) {
                    return;
                }
                jlT.A00 = true;
                j3w = jlT.A02;
                19I.A0H(j3w.A0Q);
                FbUserSession fbUserSession4 = j3w.A02;
                if (fbUserSession4 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0K2 r5 = 1Nf.A00(fbUserSession4).A5Z(18j.A00(672));
                if (r5.isSampled()) {
                    r5.A9w("event_name", "badging_controls_toggle_clicked");
                    r5.A9w("new_value", z10 ? "enabled" : "disabled");
                    r5.EAs();
                }
                Object objA0F = 19I.A0F(j3w.A0O);
                FbUserSessionImpl fbUserSessionImpl = j3w.A02;
                if (fbUserSessionImpl == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                j3w.requireContext();
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                String str4 = fbUserSessionImpl.A02;
                String strA0f = 18l.A0f();
                072 r7 = GraphQlCallInput.A02.A02();
                ANT.A18(r7, str4, strA0f, "actor_id");
                072.A00(r7, Boolean.valueOf(!z10), "messenger_story_badging_disabled");
                GraphQlQueryParamSet.A00(r7, graphQlQueryParamSetA0Q, "data");
                1dx r6 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(Ic3.class, "UpdateMontageBadgeSettingMutation", (String) null, "data", "fbandroid", Kj1.A00, -260099746, 96, 322565671L, 322565671L, false));
                5Rh r8 = 1UN.A01(fbUserSessionImpl);
                csz.A0a(r8);
                settableFutureA0k = 34p.A00(r8, r6);
                Hrt.A00(settableFutureA0k, fbUserSessionImpl, objA0F, 7Br.A1B(16433), 23);
                hrtA00 = jlT.A01;
                19I.A0I(j3w.A0V, hrtA00, settableFutureA0k);
                return;
            case 10:
                JlT jlT2 = (JlT) this.A00;
                boolean z11 = !this.A01;
                j3w = jlT2.A02;
                19I.A0H(j3w.A0S);
                FbUserSession fbUserSession5 = j3w.A02;
                if (fbUserSession5 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                bLt.A01(2lG.A2C, 2bL.A0W, 2bM.A1E, 2bQ.A07, fbUserSession5, (53l) null, (MessengerStoryCreationLoggerData) null);
                j3w.A0B = z11;
                j3w.A1s();
                j3w.A1q();
                Jqt jqt = (Jqt) 19I.A0F(j3w.A0R);
                if (jqt == null) {
                    throw 001.A0P();
                }
                FbUserSession fbUserSession6 = j3w.A02;
                if (fbUserSession6 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                j3w.requireContext();
                04P r9 = GraphQlCallInput.A02;
                1bk r10 = new 1bk(121);
                ArrayList arrayListA0z = 001.A0z();
                1bk r11 = new 1bk(120);
                r11.A0C("crosspost_setting", Boolean.valueOf(z11));
                072 r12 = 7Br.A0K(r9, "IG", Yor.A00(130));
                072.A00(r12, "STORY", 4HV.A00(14));
                072.A00(r12, "STORY", 18j.A00(770));
                r11.A06().A0H(r12, "app_surface");
                arrayListA0z.add(r11);
                r10.A0G("crosspost_app_surface_list", arrayListA0z);
                r10.A0F(4HV.A00(801), "FB");
                072 r13 = r9.A02();
                r13.A0H(r10.A06(), "config_request");
                GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                GraphQlQueryParamSet.A00(r13, graphQlQueryParamSetA0Q2, "configs_request");
                settableFutureA0k = 7Bt.A0k(1cj.A00(graphQlQueryParamSetA0Q2, new 1cl(ISw.class, "UpdateMontageXpostSettingMutation", (String) null, "configs_request", "fbandroid", Kj2.A00, -1511172128, 96, 4105464226L, 4105464226L, false)), fbUserSession6);
                19I.A0I(jqt.A01, new KY3(2, jqt, z11), settableFutureA0k);
                hrtA00 = HrE.A00(j3w, 38);
                19I.A0I(j3w.A0V, hrtA00, settableFutureA0k);
                return;
            case 11:
                18l.A1V(this.A01, (Function1) this.A00);
                return;
            default:
                190.A03(115174);
                SpectraEntrySetting spectraEntrySetting = (SpectraEntrySetting) this.A00;
                FbUserSessionImpl fbUserSessionImpl2 = spectraEntrySetting.A01;
                K2T.A00(fbUserSessionImpl2, "SpectraEntry");
                K1W k1w = spectraEntrySetting.A02;
                if (k1w.A01(fbUserSessionImpl2, 0Rv.A01) || k1w.A01) {
                    18l.A1M(19I.A0B(k1w.A02), 1Dn.A02(K1W.A05, fbUserSessionImpl2.A00), true);
                    K2T.A00(fbUserSessionImpl2, "SpectraEntryNewBadge");
                }
                JcF.A00(spectraEntrySetting.A00, fbUserSessionImpl2, JEx.A04, (String) null, this.A01);
                return;
        }
    }
}
