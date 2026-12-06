package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.friending.messenger.MessengerQPMoreDetailsActivity;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.inbox2.activenow.upsell.plugins.groupmembership.impl.ActiveNowUpsellGroupMembershipImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.facebook.messaging.mutators.DeleteThreadsHelper;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl1 extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl1(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i;
        this.A00 = obj3;
        this.A03 = obj2;
        this.A01 = obj4;
        this.A02 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public /* bridge */ /* synthetic */ Object invoke() {
        1Cz r4;
        Runnable kbK;
        K0O k0o;
        long jA09;
        long jA0A;
        long jA07;
        boolean z;
        PauseReasonController pauseReasonController;
        int i;
        HqK hqKA03;
        C5305Mm2 c5305Mm2;
        boolean z2;
        InterfaceC0757Kp8 kpy;
        Jmd jmd;
        switch (this.$t) {
            case 0:
                r4 = (1Cz) ANS.A0j(this.A00);
                kbK = new KbK((Context) this.A02, (MessengerQPMoreDetailsActivity) this.A03, (1PS) this.A01);
                r4.A05(kbK);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r4 = (1Cz) ANS.A0j(this.A00);
                kbK = new KbL((Context) this.A02, (MessengerQPMoreDetailsActivity) this.A03, (1PS) this.A01);
                r4.A05(kbK);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                K4e.A01((0YG) this.A00, (K4e) this.A03, (JEu) this.A01);
                return Unit.INSTANCE;
            case 3:
                Parcelable parcelable = (Community) this.A00;
                csz.A0n(parcelable);
                2TK r3 = new 2TK();
                Bundle bundleA06 = 001.A06();
                bundleA06.putParcelable("community", parcelable);
                r3.setArguments(bundleA06);
                ((5KX) this.A02).FWU(r3, 18j.A00(283));
                k0o = (K0O) this.A01;
                jA09 = HqC.A09(parcelable);
                jA0A = HqC.A0A(parcelable);
                jA07 = 7Bs.A07((User) this.A03);
                z = true;
                k0o.A02("take_photo", jA09, jA0A, jA07, z);
                return Unit.INSTANCE;
            case 4:
                Parcelable parcelable2 = (Community) this.A00;
                z = false;
                csz.A0q(parcelable2, 0);
                2TK r5 = new 2TK();
                Bundle bundleA07 = 001.A06();
                bundleA07.putParcelable("community", parcelable2);
                r5.setArguments(bundleA07);
                ((5KX) this.A02).FWU(r5, 18j.A00(283));
                k0o = (K0O) this.A01;
                jA09 = HqC.A09(parcelable2);
                jA0A = HqC.A0A(parcelable2);
                jA07 = 7Bs.A07((User) this.A03);
                k0o.A02("take_photo", jA09, jA0A, jA07, z);
                return Unit.INSTANCE;
            case 5:
                001.A07().post(new KcE((2Gk) this.A02, (2Vu) this.A01, (2Vu) this.A00, (Iwh) this.A03));
                return null;
            case 6:
                pauseReasonController = (PauseDurationController) this.A02;
                ((PauseDurationController) pauseReasonController).A00 = new HuN((2Vu) this.A00, (2Vu) this.A01, (IxJ) this.A03, 11);
                i = 54;
                hqKA03 = HqS.A03(pauseReasonController, i);
                return new 2ac(hqKA03);
            case 7:
                pauseReasonController = (PauseReasonController) this.A02;
                pauseReasonController.A00 = new HuN((2Vu) this.A01, (2Vu) this.A00, (IxJ) this.A03, 12);
                i = 55;
                hqKA03 = HqS.A03(pauseReasonController, i);
                return new 2ac(hqKA03);
            case 8:
                ActiveNowUpsellGroupMembershipImplementation activeNowUpsellGroupMembershipImplementation = (ActiveNowUpsellGroupMembershipImplementation) this.A03;
                YpR ypR = (YpR) 19I.A0F(activeNowUpsellGroupMembershipImplementation.A03);
                FbUserSession fbUserSession = activeNowUpsellGroupMembershipImplementation.A01;
                ypR.A05(8eU.A01, fbUserSession);
                ((HrG) 19I.A0F(activeNowUpsellGroupMembershipImplementation.A02)).A00((View) this.A02, (View) null, (View) null, fbUserSession, activeNowUpsellGroupMembershipImplementation.A04, HqZ.A01(this.A01, activeNowUpsellGroupMembershipImplementation, 167));
                4HW.A1R(this.A00);
                return Unit.INSTANCE;
            case 9:
                K1u k1u = (K1u) this.A03;
                C5305Mm2 c5305Mm3 = k1u.A01;
                if (c5305Mm3 != null) {
                    c5305Mm3.A03("bubble_menu_edit", 39C.A03("scheduled_message_id", ((C4431MPg) this.A01).A03));
                }
                Context context = (Context) this.A00;
                C4431MPg c4431MPg = (C4431MPg) this.A01;
                Function0 function0 = (Function0) this.A02;
                boolean zA1S = 18m.A1S(context, c4431MPg);
                if (function0 != null) {
                    function0.invoke();
                }
                InterfaceC6707NSb interfaceC6707NSb = k1u.A00;
                MessengerScheduleMessageSender messengerScheduleMessageSender = new MessengerScheduleMessageSender(interfaceC6707NSb);
                if (c5305Mm3 != null) {
                    String str = k1u.A02;
                    Integer num = 0Rv.A0N;
                    c5305Mm2 = new C5305Mm2(null, num, num, str, c5305Mm3.A07, 88);
                } else {
                    c5305Mm2 = null;
                }
                AbstractC4527MTe.A00(context, messengerScheduleMessageSender, interfaceC6707NSb, c5305Mm2, c4431MPg, k1u.A02, null, KmF.A02(k1u, 32), zA1S);
                return Unit.INSTANCE;
            case 10:
                DeleteThreadsHelper.A02((FbUserSession) this.A00, (DeleteThreadsHelper) this.A03, (ImmutableList) this.A02, (SettableFuture) this.A01, (Throwable) null);
                return Unit.INSTANCE;
            case 11:
                001.A07().post(new KcS((2Gk) this.A02, (2Vu) this.A01, (2Vu) this.A00, (IxV) this.A03));
                hqKA03 = HqK.A06(112);
                return new 2ac(hqKA03);
            case 12:
                ((5K4) 1DJ.A06(((JTV) this.A03).A00, 147457)).A07();
                OoK ooK = (OoK) this.A01;
                ooK.A0F.invoke();
                Dhg.A1L(this.A00, ((Resources) ANS.A0j(this.A02)).getString(2132023947), ooK.A0P, 0);
                return Unit.INSTANCE;
            case 13:
                1xf r2 = (1xf) this.A01;
                if (!r2.element) {
                    r2.element = true;
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) ((1G5) this.A02).element;
                    if (onGlobalLayoutListener != null) {
                        ViewTreeObserver viewTreeObserver = ((View) this.A03).getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
                        }
                    }
                    4HW.A1R(this.A00);
                }
                return Unit.INSTANCE;
            default:
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                Jzf jzf = (Jzf) this.A01;
                ThreadKey threadKey = jzf.A0C.A01;
                if (!threadKey.A1b() && !threadKey.A1h() && !ThreadKey.A0n(threadKey)) {
                    z2 = ThreadKey.A0i(threadKey);
                }
                Jme jme = null;
                if (z2) {
                    Context context2 = jzf.A00;
                    0YG r6 = jzf.A02;
                    InterfaceC0808Kpy interfaceC0808Kpy = (InterfaceC0808Kpy) this.A02;
                    18n.A1B(fbUserSession2, context2, r6, threadKey);
                    csz.A0h(interfaceC0808Kpy);
                    kpy = new KPX(r6, fbUserSession2, threadKey, interfaceC0808Kpy, 18k.A10(context2));
                } else if (threadKey.A1R()) {
                    Context context3 = jzf.A00;
                    0YG r7 = jzf.A02;
                    InterfaceC0808Kpy interfaceC0808Kpy2 = (InterfaceC0808Kpy) this.A02;
                    HqD.A1P(fbUserSession2, context3, r7, interfaceC0808Kpy2);
                    kpy = new KPY(r7, fbUserSession2, threadKey, interfaceC0808Kpy2, 18k.A10(context3));
                } else {
                    kpy = null;
                }
                ThreadKey threadKey2 = jzf.A0C.A01;
                if (threadKey2.A1b() || threadKey2.A1h() || ThreadKey.A0n(threadKey2) || ThreadKey.A0i(threadKey2)) {
                    Context context4 = jzf.A00;
                    0YG r9 = jzf.A02;
                    InterfaceC0808Kpy interfaceC0808Kpy3 = (InterfaceC0808Kpy) this.A02;
                    18n.A1B(fbUserSession2, context4, r9, threadKey2);
                    csz.A0h(interfaceC0808Kpy3);
                    jmd = new Jmd(r9, fbUserSession2, threadKey2, interfaceC0808Kpy3, 18k.A10(context4));
                } else {
                    jmd = null;
                }
                ThreadKey threadKey3 = jzf.A0C.A01;
                if (threadKey3.A1R()) {
                    Context context5 = jzf.A00;
                    0YG r15 = jzf.A02;
                    InterfaceC0808Kpy interfaceC0808Kpy4 = (InterfaceC0808Kpy) this.A02;
                    18n.A1B(fbUserSession2, context5, r15, threadKey3);
                    csz.A0h(interfaceC0808Kpy4);
                    jme = new Jme(r15, fbUserSession2, threadKey3, interfaceC0808Kpy4, 18k.A10(context5));
                }
                ThreadKey threadKey4 = jzf.A0C.A01;
                csz.A0n(fbUserSession2);
                csz.A0o(migColorScheme);
                C0237KWn c0237KWn = new C0237KWn();
                c0237KWn.A00 = fbUserSession2;
                c0237KWn.A05 = migColorScheme;
                c0237KWn.A04 = kpy;
                c0237KWn.A01 = jmd;
                c0237KWn.A02 = jme;
                c0237KWn.A03 = threadKey4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c0237KWn;
        }
    }
}
