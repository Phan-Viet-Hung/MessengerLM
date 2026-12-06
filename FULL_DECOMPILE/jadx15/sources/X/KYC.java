package X;

import android.content.Context;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYC implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public KYC(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
        this.A03 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Edf(Throwable th) throws 0S4 {
        Integer numA1Q;
        switch (this.$t) {
            case 0:
                csz.A0q(th, 0);
                CallerContext callerContext = U2m.A0Y;
                0sS.A0Q("PhotoMessageView", th, "Failed to get ImageSource. Image=%s", new Object[]{((MediaMessageItem) this.A01).Bwu()});
                U2m u2m = (U2m) this.A02;
                6gb r0 = u2m.A0E;
                if (r0 != null) {
                    r0.A00();
                }
                U2m.A06(u2m);
                QuickPerformanceLogger quickPerformanceLogger = u2m.A0L;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerEnd(872953662, (short) 3);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                1rW r3 = (1rW) this.A00;
                1rW.A0B(r3.A0h(), r3, 1FI.A3H, this.A03);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(th, 0);
                HqA.A1M(this.A01);
                GfR gfR = (GfR) this.A02;
                GfR.A01(gfR).markerPoint(736560455, "login_activity_logout_failure");
                GfR.A01(gfR).markerAnnotate(736560455, "logout_failure_error", th.getMessage());
                PeerDevice peerDevice = gfR.A00;
                if (peerDevice == null) {
                    csz.A0x("device");
                    throw 0S4.createAndThrow();
                }
                String str = peerDevice.A05;
                if (str != null && (numA1Q = Skh.A1Q(str)) != null) {
                    int iIntValue = numA1Q.intValue();
                    190.A03(98944);
                    0qG r1 = ANS.A0K();
                    FbUserSession fbUserSession = gfR.A01;
                    if (fbUserSession == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    int iA00 = 1oc.A00(fbUserSession);
                    1ox r5 = gfR.A03;
                    if (r5 == null) {
                        csz.A0x("secureMessageOverWAMailbox");
                        throw 0S4.createAndThrow();
                    }
                    long jNow = r1.now() - TimeUnit.DAYS.toMillis(iA00);
                    1nq r10 = r5.A00.A06;
                    5He r2 = 18k.A0a(r10, 0);
                    MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r2);
                    18m.A15(mailboxFutureImplA03, r2, new FxD(iIntValue, 2, jNow, r10, mailboxFutureImplA03), false);
                }
                GfR.A05(gfR, 2132019227);
                0sS.A0H(Fv2.A00(189), "Remove peer device failed", th);
                return;
            default:
                csz.A0n(th);
                0sS.A0H("MessengerBlockHandlerGraphQLImpl", "Error while blocking/unblocking", th);
                ((InterfaceC0760KpB) this.A01).Edf(th);
                ((JtL) 19I.A0F(((J4C) this.A02).A02)).A01("Error while blocking/unblocking");
                return;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        boolean z;
        MediaMessageItem mediaMessageItem;
        Message messageCDk;
        switch (this.$t) {
            case 0:
                Fqo fqo = (Fqo) obj;
                U2m u2m = (U2m) this.A02;
                CallerContext callerContext = U2m.A0Y;
                if (fqo != null) {
                    if (u2m.A0V && !u2m.A0U && ((mediaMessageItem = u2m.A0K) == null || (messageCDk = mediaMessageItem.CDk()) == null || messageCDk.A02 != 20001)) {
                        19I.A0H(u2m.A09);
                        z = 18k.A1Y(18l.A0M(u2m.A04), 72343363982079755L);
                    }
                    CallerContext callerContext2 = (CallerContext) this.A00;
                    MediaMessageItem mediaMessageItem2 = (MediaMessageItem) this.A01;
                    if (z) {
                        ((2X9) 195.A02(164668)).A0F(((Cxy) 19I.A0F(u2m.A08)).A01(mediaMessageItem2.Bwu(), u2m.A04, (5dv) null)).FyB(new TFz(callerContext2, fqo, u2m, mediaMessageItem2, this.A03), 19I.A0G(u2m.A0D));
                        return;
                    }
                    U2m.A02(callerContext2, fqo, u2m, mediaMessageItem2, this.A03);
                } else {
                    6gb r0 = u2m.A0E;
                    if (r0 != null) {
                        r0.A00();
                    }
                }
                QuickPerformanceLogger quickPerformanceLogger = u2m.A0L;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerEnd(872953662, (short) 2);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                63B r6 = (63B) obj;
                if (r6 != null) {
                    InterfaceC1147KvS interfaceC1147KvS = (InterfaceC1147KvS) r6.Cue();
                    1rW r3 = (1rW) this.A00;
                    if (interfaceC1147KvS == null) {
                        1rW.A0B(r3.A0h(), r3, 1FI.A3H, this.A03);
                        return;
                    }
                    1rW.A0B(r3.A0h(), r3, 1FI.A3H, interfaceC1147KvS.CMI());
                    19I.A0H(((JmD) this.A02).A02);
                    BH5.A01((FbUserSession) this.A01, interfaceC1147KvS.CMI());
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                HqA.A1M(this.A01);
                GfR gfR = (GfR) this.A02;
                GfR.A01(gfR).markerPoint(736560455, "login_activity_logout_success");
                Fv5.A1X((7tO) 18n.A0Q((Context) this.A00, 49334), 2132019215);
                if (!gfR.isAdded()) {
                    0I6 r1 = 18m.A0M().AT6("login_activity_logout_success_fragment_detached", 736560455);
                    if (r1 != null) {
                        r1.report();
                        return;
                    }
                    return;
                }
                0YG parentFragmentManager = gfR.getParentFragmentManager();
                Bundle bundleA06 = 001.A06();
                PeerDevice peerDevice = gfR.A00;
                if (peerDevice == null) {
                    csz.A0x("device");
                    throw 0S4.createAndThrow();
                }
                bundleA06.putString("device_id", peerDevice.A05);
                parentFragmentManager.A1T(Fv2.A00(323), bundleA06);
                if (!this.A03) {
                    GfR.A03(gfR);
                    return;
                }
                gfR.A07 = false;
                0YG parentFragmentManager2 = gfR.getParentFragmentManager();
                GfR.A03(gfR);
                001.A07().postDelayed(new Haa(parentFragmentManager2), 2000L);
                return;
            default:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                if (graphQLResult == null || !this.A03) {
                    try {
                        Jc1.A00(graphQLResult, ((Iqj) this.A00).A09);
                        ((InterfaceC0760KpB) this.A01).onSuccess();
                    } catch (JHT e) {
                        Edf(e);
                        ((JtL) 19I.A0F(((J4C) this.A02).A02)).A01("Error while validating blocking/unblocking results");
                        return;
                    }
                }
                JtL jtL = (JtL) 19I.A0F(((J4C) this.A02).A02);
                if (18n.A1T(Boolean.TRUE)) {
                    long j = jtL.A00;
                    if (j != 0) {
                        jtL.A01.flowEndSuccess(j);
                        jtL.A00 = 0L;
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
