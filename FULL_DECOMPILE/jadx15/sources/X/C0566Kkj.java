package X;

import kotlin.Unit;

/* JADX INFO: renamed from: X.Kkj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0566Kkj extends ct3 implements 1X7 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0566Kkj(Object obj, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        if (i != 0) {
            str = "logUnblockOnMessengerFailed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
            i2 = 0;
            i3 = 8;
            str2 = "logUnblockOnMessengerFailed";
        } else {
            str = "logBlockOnMessengerFailed(Lcom/facebook/messaging/model/threadkey/ThreadKey;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXEntryPoint;Lcom/facebook/analytics/structuredlogger/enums/LsMessengerThreadDamagingActionsSourceType;Lcom/facebook/messaging/wellbeing/selfremediation/analytics/SRXSource;Ljava/lang/Long;)V";
            i2 = 0;
            i3 = 8;
            str2 = "logBlockOnMessengerFailed";
        }
        super(i3, obj, K63.class, str2, str, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        2Or r0;
        int i;
        int i2 = this.$t;
        String str = (String) obj2;
        String str2 = (String) obj3;
        String str3 = (String) obj4;
        csz.A0o(str);
        csz.A0h(obj5);
        csz.A0i(obj6);
        K63 k63 = (K63) ((ct1) this).receiver;
        csz.A0o(str);
        0Iz r1 = K63.A00(k63);
        if (i2 != 0) {
            r0 = 7Br.A0J(r1.A5Z("messenger_integrity_unblock_messages_failed"), 187);
            i = 4;
        } else {
            r0 = 7Br.A0J(r1.A5Z("messenger_integrity_block_messages_failed"), 177);
            i = 3;
        }
        8kF.A00(r0, new fdj(obj6, obj, k63, obj5, obj7, obj8, str, str2, str3, i));
        return Unit.INSTANCE;
    }
}
