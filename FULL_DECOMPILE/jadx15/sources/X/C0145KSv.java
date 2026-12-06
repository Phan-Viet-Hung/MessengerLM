package X;

import android.content.Context;
import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KSv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0145KSv implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C0145KSv(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.$t = i;
        this.A05 = obj5;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A04 = obj6;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA0v = 18k.A0v(8DU.A00, 51);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOOO(7, accountSession, this.A05, this.A03, this.A04, this.A02, Hqh.A00((MailboxFutureImpl) this.A01, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 2));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Boolean bool = (Boolean) obj;
                Context context = (Context) this.A01;
                csz.A0p(bool);
                boolean zBooleanValue = bool.booleanValue();
                ANS.A0J().A05(new KbZ(context, 1EB.A00(context, 49334), zBooleanValue));
                Bundle bundle = (Bundle) this.A02;
                if (bundle != null) {
                    FbUserSession fbUserSession = (FbUserSession) this.A03;
                    4fF r3 = (4fF) this.A04;
                    CommunityMessagingNotificationsLoggerModel parcelable = bundle.getParcelable(18j.A00(40));
                    if (parcelable != null) {
                        AWU.A00(fbUserSession, parcelable);
                        ThreadKey threadKeyA08 = ThreadKey.A08(4HX.A0A(parcelable.A07));
                        String strA00 = parcelable.A09;
                        if (strA00 == null) {
                            strA00 = 7Bq.A00(441);
                        }
                        r3.A0D(fbUserSession, threadKeyA08, strA00, zBooleanValue);
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                8r0 r5 = new 8r0();
                List list = (List) this.A01;
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    18l.A1U(arrayListA02, 002.A09(it));
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf(arrayListA02);
                r5.A03((0qG) this.A00, (64x) this.A02, (4qS) this.A03, (QuickPerformanceLogger) this.A04, 2, "security_keys_ux", immutableListCopyOf, 0L, 0L).A05(new V4y(this.A05, 32));
                break;
            case 3:
                Mailbox mailbox = (Mailbox) obj;
                try {
                    SettableFuture settableFuture = (SettableFuture) this.A03;
                    if (!settableFuture.isCancelled()) {
                        7Gp r6 = (7Gp) this.A05;
                        FbUserSession fbUserSession2 = r6.A00;
                        19p r7 = (19p) ANS.A0j(this.A01);
                        269 r8 = (269) this.A00;
                        4qS r4 = (4qS) this.A02;
                        csz.A0p(mailbox);
                        AccountSession accountSession2 = mailbox.getAccountSession();
                        csz.A0a(accountSession2);
                        csz.A0o(r7);
                        JUs jUs = new JUs();
                        jUs.A00 = fbUserSession2;
                        jUs.A01 = r7;
                        jUs.A05 = r8;
                        jUs.A03 = r4;
                        jUs.A02 = mailbox;
                        jUs.A04 = accountSession2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (!jUs.A00()) {
                            settableFuture.set(FetchThreadResult.A0B);
                        } else {
                            ThreadKey threadKey = (ThreadKey) this.A04;
                            int iA00 = ANf.A00(threadKey);
                            1EF r9 = HqA.A0M(fbUserSession2, 98969);
                            ExecutorService executorService = (ExecutorService) 190.A03(16437);
                            SettableFuture settableFutureA05 = 68W.A05();
                            if (jUs.A00()) {
                                37V r10 = ((269) r9.get()).A03(0, (Number) null, 4HW.A10(threadKey), (String) null, iA00, 0, 0, threadKey.A13(), false, false, false, false, true, false, true, false);
                                r10.A08(executorService);
                                settableFutureA05.addListener(new RunnableC0336Kaj(r10, settableFutureA05), 1Ip.A01);
                                r10.A7Y(Hqd.A00(settableFutureA05, 83), executorService);
                                r10.FnP(new DCG(jUs, threadKey, settableFutureA05, r6, executorService, iA00, 2));
                            } else {
                                settableFutureA05.set(FetchThreadResult.A0B);
                            }
                            settableFuture.setFuture(settableFutureA05);
                        }
                    }
                } catch (RuntimeException e) {
                    ((3Bl) this.A03).setException(e);
                    return;
                }
                break;
        }
    }
}
