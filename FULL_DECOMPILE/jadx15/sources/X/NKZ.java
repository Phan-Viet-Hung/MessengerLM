package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NKZ extends ct3 implements 1X3 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    @NeverInline
    public NKZ(Object obj, int i) {
        Class<4aj> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        if (i != 0) {
            cls = 4aj.class;
            str = "onMentionClickAction(Lcom/facebook/auth/usersession/FbUserSession;Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V";
            i2 = 0;
            i3 = 4;
            str2 = "onMentionClickAction";
        } else {
            cls = MMS.class;
            str = "logCardEntry(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z";
            i2 = 0;
            i3 = 4;
            str2 = "logCardEntry";
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        java.util.Map mapA0N;
        if (this.$t != 0) {
            FbUserSession fbUserSession = (FbUserSession) obj;
            Context context = (Context) obj2;
            String str = (String) obj3;
            Function0 function0 = (Function0) obj4;
            18m.A1A(fbUserSession, context, str);
            C6616NOn c6616NOnA02 = C6616NOn.A02(context, fbUserSession, 122);
            UserKey userKeyA01 = UserKey.A01(str);
            4HX.A0N().A00(context, fbUserSession, userKeyA01).A03(new KKY(c6616NOnA02, userKeyA01, 4));
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
        String str2 = (String) obj;
        Number number = (Number) obj2;
        String str3 = (String) obj3;
        Function0 function1 = (Function0) obj4;
        4HX.A1O(str2, str3, function1);
        MMS mms = (MMS) ((ct1) this).receiver;
        MsgrArenaLoggingContext msgrArenaLoggingContext = new MsgrArenaLoggingContext(MHG.XMA, str2);
        EnumC4211MGe enumC4211MGe = EnumC4211MGe.A0H;
        if (number != null) {
            mapA0N = 39C.A03(MDW.CTA_INDEX, String.valueOf(number.intValue()));
            if (mapA0N == null) {
                mapA0N = 4NS.A0N();
            }
        } else {
            mapA0N = 4NS.A0N();
        }
        String str4 = mms.A01;
        Boolean bool = (Boolean) function1.invoke();
        if (!bool.booleanValue() || csz.areEqual(mms.A01, str4)) {
            return bool;
        }
        mms.A01(null, MHW.MSGR_THREAD, msgrArenaLoggingContext, enumC4211MGe, 0Rv.A00, null, null, null, str3, mapA0N);
        return bool;
    }
}
