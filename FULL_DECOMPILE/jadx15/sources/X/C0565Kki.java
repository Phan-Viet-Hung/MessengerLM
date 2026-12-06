package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0565Kki extends ct3 implements 1X6 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0565Kki(Object obj, int i) {
        Class<K4u> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = K63.class;
                str = "logBlockOnMessengerConfirmed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logBlockOnMessengerConfirmed";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = K63.class;
                str = "logUnblockOnMessengerConfirmed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logUnblockOnMessengerConfirmed";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = K63.class;
                str = "logBlockOnMessengerSucceeded(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logBlockOnMessengerSucceeded";
                break;
            case 3:
                cls = K63.class;
                str = "logUnblockOnMessengerSucceeded(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logUnblockOnMessengerSucceeded";
                break;
            case 4:
                cls = K4u.class;
                str = "logNotReadyToBlockRestrictBottomSheetShown(Lcom/facebook/auth/usersession/FbUserSession;Ljava/lang/String;Lcom/facebook/messaging/model/threadkey/ThreadKey;JLcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSource;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logNotReadyToBlockRestrictBottomSheetShown";
                break;
            default:
                cls = K4u.class;
                str = "logNotReadyToBlockRestrictBottomSheetNotNow(Lcom/facebook/auth/usersession/FbUserSession;Ljava/lang/String;Lcom/facebook/messaging/model/threadkey/ThreadKey;JLcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSource;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;)V";
                i2 = 0;
                i3 = 7;
                str2 = "logNotReadyToBlockRestrictBottomSheetNotNow";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0012. Please report as an issue. */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        FbUserSession fbUserSession;
        String str;
        ThreadKey threadKey;
        long jA04;
        JHM jhm;
        JHI jhi;
        JGz jGz;
        K4u k4u;
        2Or r0;
        int i;
        ThreadKey threadKey2;
        String str2;
        String str3;
        JGJ jgj;
        JGz jGz2;
        JG8 jg8;
        Long l;
        K63 k63;
        int i2;
        Function1 c0590Klh;
        switch (this.$t) {
            case 0:
                threadKey2 = (ThreadKey) obj;
                str2 = (String) obj2;
                str3 = (String) obj3;
                jgj = (JGJ) obj4;
                jGz2 = (JGz) obj5;
                jg8 = (JG8) obj6;
                l = (Long) obj7;
                HqC.A1V(str2, jgj, jGz2);
                k63 = (K63) ((ct1) this).receiver;
                r0 = 7Br.A0J(K63.A00(k63).A5Z(18j.A00(2603)), 176);
                i2 = 0;
                c0590Klh = new C0590Klh(jGz2, threadKey2, k63, jgj, jg8, l, str2, str3, i2);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                threadKey2 = (ThreadKey) obj;
                str2 = (String) obj2;
                str3 = (String) obj3;
                jgj = (JGJ) obj4;
                jGz2 = (JGz) obj5;
                jg8 = (JG8) obj6;
                l = (Long) obj7;
                HqC.A1V(str2, jgj, jGz2);
                k63 = (K63) ((ct1) this).receiver;
                r0 = 7Br.A0J(K63.A00(k63).A5Z(18j.A00(2609)), 186);
                i2 = 2;
                c0590Klh = new C0590Klh(jGz2, threadKey2, k63, jgj, jg8, l, str2, str3, i2);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                threadKey2 = (ThreadKey) obj;
                str2 = (String) obj2;
                str3 = (String) obj3;
                jgj = (JGJ) obj4;
                jGz2 = (JGz) obj5;
                jg8 = (JG8) obj6;
                l = (Long) obj7;
                HqC.A1V(str2, jgj, jGz2);
                k63 = (K63) ((ct1) this).receiver;
                csz.A0o(str2);
                r0 = 7Br.A0J(K63.A00(k63).A5Z(18j.A00(905)), 178);
                i2 = 1;
                c0590Klh = new C0590Klh(jGz2, threadKey2, k63, jgj, jg8, l, str2, str3, i2);
                break;
            case 3:
                threadKey2 = (ThreadKey) obj;
                str2 = (String) obj2;
                str3 = (String) obj3;
                jgj = (JGJ) obj4;
                jGz2 = (JGz) obj5;
                jg8 = (JG8) obj6;
                l = (Long) obj7;
                HqC.A1V(str2, jgj, jGz2);
                k63 = (K63) ((ct1) this).receiver;
                csz.A0o(str2);
                r0 = 7Br.A0J(K63.A00(k63).A5Z(18j.A00(907)), 188);
                i2 = 3;
                c0590Klh = new C0590Klh(jGz2, threadKey2, k63, jgj, jg8, l, str2, str3, i2);
                break;
            case 4:
                fbUserSession = (FbUserSession) obj;
                str = (String) obj2;
                threadKey = (ThreadKey) obj3;
                jA04 = 001.A04(obj4);
                jhm = (JHM) obj5;
                jhi = (JHI) obj6;
                jGz = (JGz) obj7;
                7Bs.A1O(fbUserSession, str, jhm);
                k4u = (K4u) ((ct1) this).receiver;
                r0 = 7Br.A0J(1Nf.A01(fbUserSession).A5Z(18j.A00(2697)), 212);
                i = 13;
                c0590Klh = new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4u, str, i, jA04);
                break;
            default:
                fbUserSession = (FbUserSession) obj;
                str = (String) obj2;
                threadKey = (ThreadKey) obj3;
                jA04 = 001.A04(obj4);
                jhm = (JHM) obj5;
                jhi = (JHI) obj6;
                jGz = (JGz) obj7;
                7Bs.A1O(fbUserSession, str, jhm);
                k4u = (K4u) ((ct1) this).receiver;
                r0 = 7Br.A0J(1Nf.A01(fbUserSession).A5Z(18j.A00(2696)), 211);
                i = 12;
                c0590Klh = new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4u, str, i, jA04);
                break;
        }
        8kF.A00(r0, c0590Klh);
        return Unit.INSTANCE;
    }
}
