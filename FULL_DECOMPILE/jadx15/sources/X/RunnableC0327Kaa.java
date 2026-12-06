package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: X.Kaa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0327Kaa implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationHandler$onAppStartup$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessageExpirationHandler A01;

    public RunnableC0327Kaa(FbUserSession fbUserSession, MessageExpirationHandler messageExpirationHandler) {
        this.A00 = fbUserSession;
        this.A01 = messageExpirationHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A00;
        JUe jUe = (JUe) 1DJ.A06(fbUserSession, 115959);
        if (jUe.A00() <= 0) {
            SettableFuture settableFutureA05 = 68W.A05();
            MailboxFeature mailboxFeatureA0r = HqC.A0r(jUe.A02);
            Hqd hqdA00 = Hqd.A00(settableFutureA05, 68);
            5He r2 = mailboxFeatureA0r.mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r2, hqdA00);
            18m.A15(mailboxFutureImplA05, r2, HqT.A01(mailboxFeatureA0r, mailboxFutureImplA05, 22), false);
            19I.A0I(jUe.A03, HrE.A00(jUe, 33), settableFutureA05);
        }
        MessageExpirationHandler messageExpirationHandler = this.A01;
        if (18k.A1Y(19I.A0A(messageExpirationHandler.A01), 36316624253823791L)) {
            K1b k1b = (K1b) 19I.A0F(messageExpirationHandler.A00);
            1JE.A0G(HrE.A00(k1b, 51), K1b.A00(fbUserSession), (Executor) 18k.A0n(k1b.A02));
        }
        if (!MessageExpirationHandler.A00(fbUserSession, messageExpirationHandler)) {
            2Eg r4 = (2Eg) 1DJ.A06(fbUserSession, 114856);
            JuW juWA00 = 2Eg.A00(r4);
            Integer num = 0Rv.A01;
            19I.A0D(juWA00.A01).markerStart(766120745);
            2Ee r3 = new 2Ee();
            2Eg.A00(r4).A03(num, "STATE_SYNC_STATE_UPDATE_START");
            JOi jOiA01 = 2Eg.A01(r4);
            19I.A0C(jOiA01.A01).BA7(2Dw.A00((2Dv) 19I.A0F(jOiA01.A02), 1FI.A79), false);
            2Eg.A02(r4);
            JOi jOiA02 = 2Eg.A01(r4);
            5jn r1 = 19I.A0C(jOiA02.A01).edit();
            1Dn r11 = 1FI.A7C;
            1Dn r0 = 2Dw.A00((2Dv) 19I.A0F(jOiA02.A02), r11);
            String str = "DISABLED";
            r1.FOy(r0, "DISABLED");
            r1.commitImmediately();
            2Eg.A00(r4).A03(num, "STATE_SYNC_STATE_UPDATE_END");
            JOi jOiA03 = 2Eg.A01(r4);
            String strDA3 = 19I.A0C(jOiA03.A01).DA3(2Dw.A00((2Dv) 19I.A0F(jOiA03.A02), r11));
            if (strDA3 == null) {
                strDA3 = "DISABLED";
            }
            if (strDA3.equals("DISABLED")) {
                num = 0Rv.A00;
            } else if (!strDA3.equals("INIT")) {
                if (!strDA3.equals("ENABLED")) {
                    throw 001.A0O(strDA3);
                }
                num = 0Rv.A0C;
            }
            JuW juWA01 = 2Eg.A00(r4);
            switch (num.intValue()) {
                case 0:
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    str = "INIT";
                    break;
                default:
                    str = "ENABLED";
                    break;
            }
            19I.A0D(juWA01.A01).markerAnnotate(766120745, "STATE_SYNC_STATE", str);
            2Eg.A02(r4);
            7Bt.A1L(2Eg.A00(r4).A01.A00, 766120745, (short) 4);
            r3.A04();
            r3.A05(new KCP(1, r4, messageExpirationHandler, fbUserSession));
            if (jUe.A00() <= 0) {
                return;
            }
        }
        0MK r5 = messageExpirationHandler.A02.A00;
        JuW juW = (JuW) r5.get();
        Integer num2 = 0Rv.A00;
        19I.A0D(juW.A01).markerStart(766130369);
        JOi jOi = (JOi) 1DJ.A06(fbUserSession, 115960);
        if (19I.A0C(jOi.A01).BA7(2Dw.A00((2Dv) 19I.A0F(jOi.A02), 1FI.A78), false)) {
            ((JuW) r5.get()).A03(num2, "MESSAGE_EXPIRATION_CURRENTLY_ENABLED");
            2Dw.A01((2Dv) 19I.A0F(jOi.A02), 19I.A0C(jOi.A01).edit(), 1FI.A75, true);
        } else {
            if (19I.A0C(jOi.A01).BA7(2Dw.A00((2Dv) 19I.A0F(jOi.A02), 1FI.A6v), false)) {
                ((JuW) r5.get()).A03(num2, "MEDIA_EXPIRATION_CURRENTLY_ENABLED");
            }
        }
        if (19I.A0C(jOi.A01).BA7(2Dw.A00((2Dv) 19I.A0F(jOi.A02), 1FI.A75), false)) {
            ((JuW) r5.get()).A03(num2, "MESSAGE_EXPIRATION_PREVIOUSLY_TRIGGERED");
        }
        if (19I.A0C(jOi.A01).BA7(2Dw.A00((2Dv) 19I.A0F(jOi.A02), 1FI.A6u), false)) {
            ((JuW) r5.get()).A03(num2, "MEDIA_EXPIRATION_PREVIOUSLY_TRIGGERED");
        }
        7Bt.A1L(((JuW) r5.get()).A01.A00, 766130369, (short) 2);
    }
}
