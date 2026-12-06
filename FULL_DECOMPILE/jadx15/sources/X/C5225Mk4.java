package X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rtc.activities.upgradepolicy.msgr.MsgrRUPBlockActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mk4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5225Mk4 {
    public InterfaceC6729NSx A00;
    public final 19I A01;
    public final 19I A02;

    public C5225Mk4(int i) {
        this.A02 = 19H.A00(4);
        this.A01 = 19H.A00(163914);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public static final void A00(Context context, EnumC4093MBn enumC4093MBn, InterfaceC6729NSx interfaceC6729NSx, C5225Mk4 c5225Mk4, boolean z) {
        1Dh r3;
        Intent intentPutExtra;
        if (c5225Mk4.A00 != null) {
            4df.A01("RUPBlockControllerImpl", "Already showing RUP block – ignoring attempt to launch again", new Object[0]);
            return;
        }
        int iOrdinal = enumC4093MBn.ordinal();
        try {
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    r3 = 847.A0Z;
                }
                c5225Mk4.A00 = interfaceC6729NSx;
                intentPutExtra = new Intent(context, (Class<?>) MsgrRUPBlockActivity.class).putExtra("BlockTypeExtraKey", enumC4093MBn).putExtra("IsMetaAiExtraKey", z);
                csz.A0a(intentPutExtra);
                intentPutExtra.setFlags(268468224);
                if (7Bt.A0g(c5225Mk4.A02).A0A(context, intentPutExtra)) {
                    return;
                }
                c5225Mk4.A00 = null;
                return;
            }
            r3 = 847.A0b;
            if (7Bt.A0g(c5225Mk4.A02).A0A(context, intentPutExtra)) {
                c5225Mk4.A00 = null;
                return;
            }
            return;
        } catch (Exception e) {
            4df.A02("RUPBlockControllerImpl", 002.A0N("Exception launching RUP block activity: ", e), new Object[]{e});
        }
        0MK r4 = c5225Mk4.A01.A00;
        18l.A1L(((FbSharedPreferences) r4.get()).edit(), r3, ((FbSharedPreferences) r4.get()).BzP(r3, 0));
        1Dh r5 = iOrdinal != 0 ? 847.A0a : 847.A0c;
        5jn r2 = ((FbSharedPreferences) r4.get()).edit();
        r2.FOv(r5, SystemClock.elapsedRealtime());
        r2.commit();
        c5225Mk4.A00 = interfaceC6729NSx;
        intentPutExtra = new Intent(context, (Class<?>) MsgrRUPBlockActivity.class).putExtra("BlockTypeExtraKey", enumC4093MBn).putExtra("IsMetaAiExtraKey", z);
        csz.A0a(intentPutExtra);
        intentPutExtra.setFlags(268468224);
    }

    public void A01(Context context, FbUserSession fbUserSession, EnumC4093MBn enumC4093MBn, Function0 function0) {
        A00(context, enumC4093MBn, new C5968MyV(function0), this, 18m.A1S(fbUserSession, context));
    }

    public C5225Mk4() {
        this(0);
    }
}
