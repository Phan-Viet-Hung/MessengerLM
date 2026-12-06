package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.aiagent.ssa.plugins.threadsettings.dataaccess.clickhandler.MobiClawDataAccessClickHandler;
import com.facebook.messaging.aiagent.ssa.plugins.threadsettings.scheduledjobs.clickhandler.MobiClawScheduledJobsClickHandler;
import com.facebook.messaging.aibot.tasks.graphql.MessengerMetaAiTasksService;
import com.facebook.messaging.bugreporter.plugins.threadsettings.clickhandler.ReportBugRowClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.deletethread.ThreadSettingsDeleteThreadClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.proactivemetaairesponse.ThreadSettingsEnableProactiveMetaAIResponseClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.showgroupmembers.ThreadSettingsSeeGroupMembersGroupClickHandler;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.homebase.nux.HomebaseE2eeSecurityInfoFragment;
import com.facebook.messaging.homebase.plugins.threadsettings.row.clickhandler.e2eesecurity.HomebaseE2eeSecurityRowClickHandler;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.opalite.plugins.threadsettingsrow.opalite.clickhandler.ThreadSettingsOpaliteClickHandler;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockuser.ThreadSettingsBlockUserClickHandler;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.concurrent.CancellationException;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KWp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0239KWp implements InterfaceC0714KoR {
    public final int $t;
    public final Object A00;

    public C0239KWp(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0714KoR
    public final void onClick(View view) {
        LiveData liveDataApj;
        KBi kBi;
        ThreadSettingsDeleteThreadClickHandler threadSettingsDeleteThreadClickHandler;
        19I r6;
        int i;
        InterfaceC0753Kp4 interfaceC0753Kp4;
        int i2;
        switch (this.$t) {
            case 0:
                interfaceC0753Kp4 = ((MobiClawDataAccessClickHandler) this.A00).A00;
                i2 = 34;
                interfaceC0753Kp4.FJB(i2);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                interfaceC0753Kp4 = ((MobiClawScheduledJobsClickHandler) this.A00).A00;
                i2 = 33;
                interfaceC0753Kp4.FJB(i2);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(view);
                5KX r7 = 2C2.A00(view);
                if (r7.E4M()) {
                    GfF gfF = new GfF();
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A00;
                    if (gfF.A03 == null) {
                        MessengerMetaAiTasksService messengerMetaAiTasksService = new MessengerMetaAiTasksService(4HX.A0J(interfaceC6707NSb));
                        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(gfF);
                        gfF.A03 = 1G9.A01(0Rv.A0N, 1Eu.A00, new Fy3(messengerMetaAiTasksService, (5Bx) null, 42), lifecycleScope);
                    }
                    try {
                        HqA.A17(gfF, r7, Fv2.A00(215));
                        return;
                    } catch (Throwable th) {
                        5Oq r1 = gfF.A03;
                        if (r1 != null) {
                            r1.AUe((CancellationException) null);
                        }
                        gfF.A03 = null;
                        throw th;
                    }
                }
                return;
            case 3:
                ReportBugRowClickHandler reportBugRowClickHandler = (ReportBugRowClickHandler) this.A00;
                Context context = (Context) 02u.A00(reportBugRowClickHandler.A00, Activity.class);
                if (context == null) {
                    reportBugRowClickHandler.A03.FBL(103);
                    return;
                }
                Uq6 uq6 = (Uq6) 195.A02(115146);
                FbUserSession fbUserSession = reportBugRowClickHandler.A01;
                ThreadKey threadKey = reportBugRowClickHandler.A02;
                InterfaceC0751Kp2 interfaceC0751Kp2 = reportBugRowClickHandler.A03;
                J0T j0t = new J0T();
                j0t.A00 = threadKey;
                j0t.A01 = interfaceC0751Kp2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                uq6.A00(context, fbUserSession, j0t);
                return;
            case 4:
                threadSettingsDeleteThreadClickHandler = (ThreadSettingsDeleteThreadClickHandler) this.A00;
                ThreadKey threadKey2 = threadSettingsDeleteThreadClickHandler.A03;
                FbUserSession fbUserSession2 = threadSettingsDeleteThreadClickHandler.A02;
                liveDataApj = ((Q6D) 1DJ.A04(fbUserSession2, 65627)).Apj(fbUserSession2, threadKey2);
                r6 = 19H.A00(114688);
                i = 9;
                kBi = new KBi(i, r6, liveDataApj, threadSettingsDeleteThreadClickHandler);
                liveDataApj.observeForever(kBi);
                return;
            case 5:
                interfaceC0753Kp4 = ((ThreadSettingsEnableProactiveMetaAIResponseClickHandler) this.A00).A00;
                i2 = 20;
                interfaceC0753Kp4.FJB(i2);
                return;
            case 6:
                threadSettingsDeleteThreadClickHandler = (ThreadSettingsSeeGroupMembersGroupClickHandler) this.A00;
                r6 = ((ThreadSettingsSeeGroupMembersGroupClickHandler) threadSettingsDeleteThreadClickHandler).A02;
                4pq r0 = ((ThreadSettingsSeeGroupMembersGroupClickHandler) threadSettingsDeleteThreadClickHandler).A03;
                FbUserSession fbUserSession3 = ((ThreadSettingsSeeGroupMembersGroupClickHandler) threadSettingsDeleteThreadClickHandler).A00;
                if (r0.AkE(fbUserSession3)) {
                    19I.A0H(((ThreadSettingsSeeGroupMembersGroupClickHandler) threadSettingsDeleteThreadClickHandler).A01);
                    HrL.A06(2lG.A10, 2bL.A0a, 2bM.A1L, fbUserSession3, false);
                }
                liveDataApj = ((Q6D) 1DJ.A04(fbUserSession3, 65627)).Apj(fbUserSession3, r6);
                i = 10;
                kBi = new KBi(i, r6, liveDataApj, threadSettingsDeleteThreadClickHandler);
                liveDataApj.observeForever(kBi);
                return;
            case 7:
                ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler = (ThreadSettingsLeaveGroupClickHandler) this.A00;
                liveDataApj = ((Q6D) 18k.A0n(threadSettingsLeaveGroupClickHandler.A03)).Apj(threadSettingsLeaveGroupClickHandler.A02, threadSettingsLeaveGroupClickHandler.A09);
                kBi = KBh.A00(liveDataApj, threadSettingsLeaveGroupClickHandler, 36);
                liveDataApj.observeForever(kBi);
                return;
            case 8:
                HomebaseE2eeSecurityRowClickHandler homebaseE2eeSecurityRowClickHandler = (HomebaseE2eeSecurityRowClickHandler) this.A00;
                0YG r5 = homebaseE2eeSecurityRowClickHandler.A00;
                ThreadKey threadKey3 = homebaseE2eeSecurityRowClickHandler.A01;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                csz.A0n(r5);
                csz.A0o(threadKey3);
                if (r5.A1W() || r5.A0B) {
                    return;
                }
                HomebaseE2eeSecurityInfoFragment homebaseE2eeSecurityInfoFragment = new HomebaseE2eeSecurityInfoFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("HomebaseE2eeSecurityInfoFragment.thread_key", threadKey3.A16());
                homebaseE2eeSecurityInfoFragment.setArguments(bundleA06);
                homebaseE2eeSecurityInfoFragment.A1L(r5, "HomebaseE2eeSecurityInfoFragment");
                return;
            case 9:
                ViewListingThreadSettingsAction viewListingThreadSettingsAction = (ViewListingThreadSettingsAction) this.A00;
                Object objA03 = viewListingThreadSettingsAction.A05.A03("marketplace_listing_id", String.class);
                if (objA03 == null) {
                    throw 001.A0P();
                }
                JuG juG = (JuG) viewListingThreadSettingsAction.A02.DRE();
                FbUserSession fbUserSession4 = viewListingThreadSettingsAction.A01;
                csz.A0n(fbUserSession4);
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("fb://marketplace_product_details?id=%s&referralSurface=%s", objA03, "messenger_thread_details");
                csz.A0a(strLocaleSafe);
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://facebook.com/marketplace/item/%s/?referralSurface=%s", objA03, "messenger_thread_details");
                csz.A0a(strLocaleSafe2);
                juG.A04(fbUserSession4, strLocaleSafe, strLocaleSafe2);
                return;
            case 10:
                csz.A0n(view);
                Parcelable parcelable = ((ThreadSettingsOpaliteClickHandler) this.A00).A00;
                csz.A0o(parcelable);
                5KX r3 = 2C2.A00(view);
                if (r3.E4M()) {
                    Bundle bundleA07 = 001.A06();
                    bundleA07.putParcelable("thread_key_arg", parcelable);
                    J3f j3f = new J3f();
                    j3f.setArguments(bundleA07);
                    HqA.A17(j3f, r3, "opalite_fragment_content_tag");
                    return;
                }
                return;
            case 11:
                ThreadSettingsBlockUserClickHandler threadSettingsBlockUserClickHandler = (ThreadSettingsBlockUserClickHandler) this.A00;
                FbUserSession fbUserSession5 = threadSettingsBlockUserClickHandler.A02;
                liveDataApj = ((Q6D) 1DJ.A04(fbUserSession5, 65627)).Apj(fbUserSession5, threadSettingsBlockUserClickHandler.A03);
                kBi = new KBi(23, liveDataApj, fbUserSession5, threadSettingsBlockUserClickHandler);
                liveDataApj.observeForever(kBi);
                return;
            default:
                return;
        }
    }
}
