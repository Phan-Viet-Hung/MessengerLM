package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.notifications.richresponse.handler.RichResponseNotificationHandlerImpl;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KXs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0268KXs implements 5Fa {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0268KXs(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    public /* bridge */ /* synthetic */ ListenableFuture ABm(Object obj) {
        ThreadKey threadKey;
        Long lA1S;
        8CN is9;
        2iq r1;
        ThreadParticipant threadParticipantA08;
        ParticipantInfo participantInfo;
        SecretString secretString;
        String str;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                K0p k0p = (K0p) this.A01;
                JQA jqa = (JQA) this.A00;
                if (threadSummary != null) {
                    FbUserSession fbUserSession = jqa.A01;
                    csz.A0q(fbUserSession, 0);
                    ThreadKey threadKey2 = threadSummary.A0e;
                    int iOrdinal = threadKey2.A07.ordinal();
                    if (iOrdinal == 1) {
                        String str2 = threadSummary.A1n;
                        if (str2 != null && !QJX.A19(str2)) {
                            ImmutableList immutableList = threadSummary.A16;
                            csz.A0a(immutableList);
                            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                                Iterator it = immutableList.iterator();
                                while (it.hasNext()) {
                                    ParticipantInfo participantInfo2 = 7Br.A0c(it).A05;
                                    csz.A0a(participantInfo2);
                                    if (K0p.A00(fbUserSession, k0p, participantInfo2)) {
                                    }
                                }
                                if (18k.A1Y(1B2.A06(), 72345129213708376L)) {
                                    Uri uri = threadSummary.A0R;
                                    is9 = new Is9();
                                    ((Is9) is9).A01 = threadKey2;
                                    ((Is9) is9).A03 = str2;
                                    ((Is9) is9).A00 = uri;
                                    ((Is9) is9).A02 = immutableList;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return 2FM.A01(new C0269KXt(1, is9, jqa, k0p), ((8CO) 18k.A0n(k0p.A02)).A02(fbUserSession, is9, 0, jqa.A03, true), (Executor) k0p.A00.DRE());
                                }
                            } else if (18k.A1Y(1B2.A06(), 72345129213708376L)) {
                                Uri uri2 = threadSummary.A0R;
                                is9 = new Is9();
                                ((Is9) is9).A01 = threadKey2;
                                ((Is9) is9).A03 = str2;
                                ((Is9) is9).A00 = uri2;
                                ((Is9) is9).A02 = immutableList;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return 2FM.A01(new C0269KXt(1, is9, jqa, k0p), ((8CO) 18k.A0n(k0p.A02)).A02(fbUserSession, is9, 0, jqa.A03, true), (Executor) k0p.A00.DRE());
                            }
                        }
                    } else if ((iOrdinal == 0 || iOrdinal == 7) && (threadParticipantA08 = (r1 = (2iq) 1DJ.A06(fbUserSession, 98947)).A08(threadSummary)) != null && (participantInfo = threadParticipantA08.A05) != null && (secretString = participantInfo.A09) != null && (str = secretString.A00) != null && !QJX.A19(str) && !r1.A0G(threadSummary) && !K0p.A00(fbUserSession, k0p, participantInfo)) {
                        1BG r2 = HqA.A0b();
                        r2.A03(participantInfo.A0F.id);
                        r2.A0S = new Name(str);
                        is9 = new 8CN(new User(r2));
                        return 2FM.A01(new C0269KXt(1, is9, jqa, k0p), ((8CO) 18k.A0n(k0p.A02)).A02(fbUserSession, is9, 0, jqa.A03, true), (Executor) k0p.A00.DRE());
                    }
                }
                return new 24G(001.A0L());
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str3 = (String) obj;
                return ((4sE) this.A00).Aon(((Ger) this.A01).A01, (ThreadKey) null, (str3 == null || (lA1S = Skh.A1S(str3)) == null) ? -1L : lA1S.longValue());
            case 3:
                if (obj == null) {
                    return 24G.A01;
                }
                RichResponseNotificationHandlerImpl richResponseNotificationHandlerImpl = (RichResponseNotificationHandlerImpl) this.A01;
                MessagingNotification messagingNotification = (MessagingNotification) this.A00;
                FbUserSession fbUserSession2 = richResponseNotificationHandlerImpl.A01;
                csz.A0o(messagingNotification);
                SettableFuture settableFutureA05 = 68W.A05();
                AXQ axq = new AXQ(fbUserSession2, (4fF) 195.A02(114740), messagingNotification, new KMn(settableFutureA05), ((1Zc) 195.A02(114761)).A00(18j.A00(427)));
                ((AXR) 195.A02(66048)).A00(fbUserSession2, axq);
                ((AXF) 195.A02(66046)).A0A(axq, obj.toString());
                return settableFutureA05;
            case 4:
                return ((7cP) this.A00).A03((InterstitialTrigger) this.A01, 13387);
            case 5:
            default:
                User user = (User) obj;
                Hsi hsi = (Hsi) this.A01;
                csz.A0p(user);
                return hsi.A04((FbUserSession) this.A00, user, true);
            case 6:
                ThreadKey threadKey3 = (ThreadKey) obj;
                if (((OkR) this.A00).A01 && !threadKey3.A19()) {
                    0sS.A0E(Nc0.A00(130), "Refusing to mark E2EE missed-call follow-up with an OPEN thread key");
                    return 1JE.A0B(Unit.INSTANCE);
                }
                PJt pJt = (PJt) this.A01;
                Q9M q9m = (Q9M) 19I.A0F(pJt.A02);
                FbUserSession fbUserSession3 = pJt.A01;
                csz.A0p(threadKey3);
                return q9m.EFn(fbUserSession3, threadKey3);
            case 7:
                JNQ jnq = (JNQ) obj;
                return (ListenableFuture) ((jnq == null || (threadKey = jnq.A00) == null) ? ((Function0) this.A00).invoke() : ((fum) this.A01).invoke(threadKey, Boolean.valueOf(jnq.A01)));
        }
    }
}
