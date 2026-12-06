package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.marketingmessaging.optinbottomsheet.MarketingMessagesStatusManagerBottomSheetFragment;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optin.MsysNotificationMessagesOptinCtaHandler;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optout.MsysNotificationMessagesOptoutCtaHandler;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0601Kls extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0601Kls(ThreadKey threadKey, K63 k63, JGJ jgj, String str, int i) {
        super(1);
        this.$t = i;
        this.A00 = jgj;
        this.A03 = k63;
        this.A02 = threadKey;
        this.A01 = null;
        this.A04 = str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x013d  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0j;
        String strA0j2;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        boolean z;
        boolean zA1X;
        boolean zA1X2;
        String strA01;
        0YG r2;
        KJ6 kj6;
        ThreadKey threadKey3;
        switch (this.$t) {
            case 0:
                String str = (String) obj;
                z = false;
                csz.A0q(str, 0);
                java.util.Map map = (java.util.Map) this.A02;
                String str2 = this.A04;
                zA1X = Dhh.A1X(str2, map);
                zA1X2 = Dhh.A1X(str2, (java.util.Map) this.A00);
                0MK r1 = ((19I) this.A01).A00;
                strA01 = ((Ju6) r1.get()).A03(str) ? ((Ju6) r1.get()).A01(str) : null;
                MsysNotificationMessagesOptinCtaHandler msysNotificationMessagesOptinCtaHandler = (MsysNotificationMessagesOptinCtaHandler) this.A03;
                r2 = msysNotificationMessagesOptinCtaHandler.A01;
                kj6 = new KJ6(3);
                threadKey3 = msysNotificationMessagesOptinCtaHandler.A05;
                MarketingMessagesStatusManagerBottomSheetFragment.A03(r2, kj6, threadKey3, strA01, zA1X, zA1X2, z);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                String str3 = (String) obj;
                z = false;
                csz.A0q(str3, 0);
                java.util.Map map2 = (java.util.Map) this.A02;
                String str4 = this.A04;
                zA1X = Dhh.A1X(str4, map2);
                zA1X2 = Dhh.A1X(str4, (java.util.Map) this.A00);
                0MK r3 = ((19I) this.A01).A00;
                strA01 = ((Ju6) r3.get()).A03(str3) ? ((Ju6) r3.get()).A01(str3) : null;
                MsysNotificationMessagesOptoutCtaHandler msysNotificationMessagesOptoutCtaHandler = (MsysNotificationMessagesOptoutCtaHandler) this.A03;
                r2 = msysNotificationMessagesOptoutCtaHandler.A01;
                kj6 = new KJ6(4);
                threadKey3 = msysNotificationMessagesOptoutCtaHandler.A05;
                MarketingMessagesStatusManagerBottomSheetFragment.A03(r2, kj6, threadKey3, strA01, zA1X, zA1X2, z);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1R7 r4 = Fv3.A0L(obj);
                Context context = ((1PS) this.A01).A0B;
                View viewA00 = r4.A00();
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                String str5 = this.A04;
                if (str5 == null) {
                    throw 001.A0P();
                }
                0qM.A00(context, str5, (String) null, 18m.A1T(context, migColorScheme));
                HqB.A0m(context, viewA00, migColorScheme, Fv7.A0q(context), 2132020446);
                Ix9 ix9 = (Ix9) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                K3q k3qA0k = Fv7.A0k();
                ThreadSummary threadSummary = ix9.A01;
                Long lA0e = null;
                if (threadSummary == null || (threadKey2 = threadSummary.A0c) == null) {
                    strA0j = null;
                    if (threadSummary != null) {
                    }
                    String strValueOf = String.valueOf(lA0e);
                    if (threadSummary != null || (threadKey = threadSummary.A0e) == null) {
                        strA0j2 = ix9.A08;
                    } else {
                        strA0j2 = 18m.A0j(threadKey);
                    }
                    k3qA0k.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf, strA0j2, (String) null, "copy_link", "direct_invite_sheet_null_state", "thread_user_copy_invite_link", ix9.A07, (String) null, (java.util.Map) null));
                    return Unit.INSTANCE;
                }
                strA0j = 18m.A0j(threadKey2);
                lA0e = HqA.A0e(threadSummary);
                String strValueOf2 = String.valueOf(lA0e);
                if (threadSummary != null) {
                    strA0j2 = ix9.A08;
                } else {
                    strA0j2 = ix9.A08;
                }
                k3qA0k.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf2, strA0j2, (String) null, "copy_link", "direct_invite_sheet_null_state", "thread_user_copy_invite_link", ix9.A07, (String) null, (java.util.Map) null));
                return Unit.INSTANCE;
            case 3:
                MXN mxn = (MXN) obj;
                csz.A0n(mxn);
                boolean z2 = mxn.A01;
                String str6 = this.A04;
                5nA r5 = (5nA) this.A00;
                2Vu r6 = (2Vu) this.A01;
                if (z2) {
                    r6.A04(new KlI(str6, 5));
                    r5.A00(new 1R7());
                }
                return Unit.INSTANCE;
            case 4:
                if (001.A1V(obj)) {
                    BCm bCm = (BCm) this.A03;
                    ThreadKey threadKey4 = (ThreadKey) this.A02;
                    if (BCm.A01(bCm, threadKey4)) {
                        0YG r7 = (0YG) this.A01;
                        if (!r7.A1W() && !r7.A0B) {
                            5LF r8 = (5LF) ANS.A0j(this.A00);
                            FbUserSession fbUserSession2 = bCm.A02;
                            String str7 = this.A04;
                            KlM klM = new KlM(str7, bCm, 8);
                            HqK hqKA06 = HqK.A06(72);
                            HqZ hqZA01 = HqZ.A01(threadKey4, bCm, 151);
                            7HZ r9 = 7HZ.A0w;
                            B5K b5k = B5K.A08;
                            csz.A0f(r7);
                            5LF.A0J(r7, r9, fbUserSession2, r8, threadKey4, b5k, (Integer) null, str7, hqKA06, hqZA01, klM, false);
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                0dB r10 = (0dB) obj;
                HqD.A1D(r10, this.A00);
                K63 k63 = (K63) this.A03;
                ThreadKey threadKey5 = (ThreadKey) this.A02;
                K63.A06(r10, threadKey5, k63, this.A01);
                r10.A0E("thread_id", 4HW.A0q(threadKey5));
                r10.A0F("request_id", this.A04);
                if (ThreadKey.A0y(threadKey5)) {
                    r10.A0E("other_user_id", Long.valueOf(threadKey5.A02));
                }
                return r10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0601Kls(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(1);
        this.$t = i;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A01 = obj;
        this.A04 = str;
        this.A00 = obj2;
    }
}
