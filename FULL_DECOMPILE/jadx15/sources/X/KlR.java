package X;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.data.repository.sharedmedia.ThreadKeyAndMedia;
import com.facebook.messaging.homebase.repository.HomebaseNuxConsentSync;
import com.facebook.messaging.inbox.jewel.plugins.suggestedmoment.actionhandler.SuggestedMomentJewelActionHandler;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Optional;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlR extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlR(Object obj, Object obj2, String str, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        switch (this.$t) {
            case 0:
                if (18m.A1Z((AtomicBoolean) this.A00)) {
                    ((Iu5) this.A01).A03.invoke(this.A02);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) obj;
                K5M k5m = (K5M) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                if (communityMessagingInviteLinkData != null) {
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = InterfaceC0810Kq0.A00;
                    K5M.A01(fbUserSession, k5m, communityMessagingInviteLinkData, true);
                } else {
                    K5M.A03(fbUserSession, k5m, this.A02, new SY8(0, fbUserSession, k5m, (Object) null, (Object) null, true));
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean zA1V = 001.A1V(obj);
                AGv aGv = (AGv) this.A00;
                String str = this.A02;
                if (zA1V) {
                    aGv.FLS(str, "mailbox_sdk_dispatch");
                } else {
                    HqE.A1I(aGv, str);
                    fpi fpiVar = (fpi) ((Optional) this.A01).orNull();
                    if (fpiVar != null) {
                        fpiVar.AUs(str);
                    }
                }
                break;
            case 3:
                ThreadKey threadKey = (ThreadKey) obj;
                csz.A0n(threadKey);
                JMI jmi = (JMI) ANS.A0j(this.A00);
                ThreadKeyAndMedia threadKeyAndMediaA00 = K1z.A00(threadKey, this.A02);
                boolean z = ((K1z) this.A01).A0A;
                190.A03(115742);
                2Ec r0 = HqD.A0J();
                Application applicationA00 = 0ZN.A00();
                FbUserSession fbUserSession2 = jmi.A00;
                csz.A0o(fbUserSession2);
                csz.A0f(r0);
                J0o j0o = new J0o(r0, threadKeyAndMediaA00);
                j0o.A00 = applicationA00;
                j0o.A03 = z;
                190.A03(115611);
                Jog jog = new Jog();
                jog.A00 = applicationA00;
                jog.A02 = 19h.A00(149293);
                jog.A03 = 19h.A00(115690);
                jog.A01 = ANS.A0J();
                jog.A09 = 001.A12();
                HashMap mapA12 = 001.A12();
                jog.A08 = mapA12;
                jog.A07 = "PHOTO_AND_VIDEO";
                jog.A06 = (7tO) 1FV.A01(applicationA00, 49334);
                mapA12.put("PHOTO_AND_VIDEO", "");
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                j0o.A02 = jog;
                j0o.A01 = fbUserSession2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                java.util.Map map = jmi.A01;
                csz.A0Z(map);
                map.put(threadKeyAndMediaA00, j0o);
                return j0o;
            case 4:
                csz.A0n(obj);
                fpi fpiVar2 = (fpi) ((Optional) this.A00).orNull();
                if (fpiVar2 != null) {
                    fpiVar2.AUs(this.A02);
                }
                ANR.A1M(this.A01, obj);
                break;
            case 5:
                if (001.A1V(obj)) {
                    4HW.A1R(this.A01);
                } else {
                    String str2 = this.A02;
                    if (str2 != null) {
                        ((HomebaseNuxConsentSync) HqA.A0f(this.A00, 115333)).A03(str2);
                    }
                }
                break;
            case 6:
                Js9 js9 = (Js9) this.A01;
                String str3 = this.A02;
                Object obj2 = this.A00;
                synchronized (js9) {
                    java.util.Map map2 = js9.A03;
                    if (map2.get(str3) == obj2) {
                        map2.remove(str3);
                    }
                    break;
                }
                break;
            case 7:
                SuggestedMomentJewelActionHandler suggestedMomentJewelActionHandler = (SuggestedMomentJewelActionHandler) this.A01;
                19I.A0H(suggestedMomentJewelActionHandler.A03);
                View view = suggestedMomentJewelActionHandler.A01;
                String str4 = this.A02;
                ThreadKey threadKey2 = (ThreadKey) this.A00;
                csz.A0o(str4);
                for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof FragmentActivity) {
                        FragmentActivity fragmentActivity = (FragmentActivity) context;
                        if (fragmentActivity != null) {
                            String strA0f = 18l.A0f();
                            String strA0f2 = 18l.A0f();
                            HqD.A1K(new B7g((Long) null, (Long) null, 4HX.A0f(), (Long) null, (Long) null, (Long) null, (Long) null, str4, strA0f2, (String) null), HqC.A0f(), strA0f, 8L);
                            I0h i0h = new I0h();
                            Bundle bundleA06 = 001.A06();
                            bundleA06.putString("server_collection_id", str4);
                            bundleA06.putLong("entrypoint", 8L);
                            bundleA06.putString("moments_session_id", strA0f);
                            bundleA06.putString("client_moment_id", strA0f2);
                            if (threadKey2 != null) {
                                HqD.A15(bundleA06, threadKey2);
                            }
                            i0h.setArguments(bundleA06);
                            HqE.A0A(i0h, fragmentActivity.DCY()).A07();
                        }
                    }
                    break;
                }
                break;
            case 8:
                Iwz iwz = (Iwz) this.A01;
                Jhd jhd = iwz.A02;
                String str5 = this.A02;
                boolean z2 = !iwz.A08;
                csz.A0q(str5, 0);
                SelectMessagesFragment selectMessagesFragment = jhd.A00.A00;
                J1Q j1q = selectMessagesFragment.A02;
                if (j1q != null) {
                    FbUserSession fbUserSession3 = selectMessagesFragment.A00;
                    if (fbUserSession3 != null) {
                        List list = j1q.A08;
                        if (list.size() != 10) {
                            if (z2) {
                                list.add(str5);
                            }
                            J1Q.A01(j1q, false);
                        } else if (z2) {
                            if (001.A1T(((Htn) j1q).A00)) {
                                SelectMessagesFragment selectMessagesFragment2 = (SelectMessagesFragment) j1q.A0j();
                                190.A03(115910);
                                if (selectMessagesFragment2.A00 == null) {
                                    18k.A1I();
                                } else {
                                    HvU hvUA03 = 7lj.A03(selectMessagesFragment2.requireContext(), 18m.A0H());
                                    hvUA03.A0L(2132037486);
                                    hvUA03.A03(2132037485);
                                    hvUA03.A07(new K6Y());
                                    hvUA03.A0E();
                                }
                            }
                            FRXParams fRXParams = j1q.A01;
                            if (fRXParams != null) {
                                K67 k67 = (K67) 190.A03(116152);
                                ThreadKey threadKey3 = fRXParams.A05;
                                AOx aOx = fRXParams.A01;
                                csz.A0a(aOx);
                                String str6 = j1q.A06;
                                AOv aOv = fRXParams.A0A;
                                csz.A0a(aOv);
                                0K2 r1 = 1Nf.A00(fbUserSession3).A5Z("frx_messenger_feedback_select_messages_max_limit_reached");
                                if (r1.isSampled() && threadKey3 != null) {
                                    K3Z.A00(r1, fbUserSession3, k67);
                                    K67.A03(r1, fbUserSession3, aOx, threadKey3);
                                    K67.A06(r1, fbUserSession3, threadKey3, aOv, str6);
                                }
                            }
                        }
                        list.remove(str5);
                        J1Q.A01(j1q, false);
                    } else {
                        18k.A1I();
                    }
                    break;
                } else {
                    Fv3.A19();
                }
                throw 0S4.createAndThrow();
            case 9:
                JsE jsE = (JsE) this.A01;
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                String str7 = this.A02;
                SettableFuture settableFutureA05 = 68W.A05();
                C0100KRc c0100KRc = new C0100KRc(fbUserSession4, jsE, settableFutureA05, str7);
                2Fw r2 = (2Fw) 1DJ.A06(fbUserSession4, 114726);
                r2.A00(c0100KRc);
                MailboxFeature mailboxFeatureA0W = HqA.A0W(fbUserSession4, 65581);
                long j = Long.parseLong(str7);
                Hr9 hr9 = new Hr9(40, r2, c0100KRc, settableFutureA05);
                5He r3 = mailboxFeatureA0W.mMailboxApiHandleMetaProvider.Amp(0);
                MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r3, hr9);
                18m.A15(mailboxFutureImplA05, r3, new Hr8(49, j, mailboxFeatureA0W, mailboxFutureImplA05), false);
                return 2O5.A01(settableFutureA05, 19I.A0G(jsE.A02), Hqz.A02(obj, 21));
            case 10:
                0dB r4 = (0dB) obj;
                r4.A0E("limit", (Long) this.A00);
                r4.A0F("mid", this.A02);
                r4.A0B(4Sn.A00((ThreadKey) this.A01), "thread_type");
                return r4;
            default:
                0dB r5 = (0dB) obj;
                HqD.A1D(r5, this.A00);
                r5.A0F("source", "GROUP_THREAD");
                r5.A0E("thread_id", 18l.A0Z(this.A02));
                r5.A0F("source_type", ((JGz) this.A01).name());
                return r5;
        }
        return Unit.INSTANCE;
    }
}
