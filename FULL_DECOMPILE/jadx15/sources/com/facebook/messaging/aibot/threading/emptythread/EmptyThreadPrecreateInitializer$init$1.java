package com.facebook.messaging.aibot.threading.emptythread;

import X.001;
import X.04M;
import X.18k;
import X.19I;
import X.1HI;
import X.1RK;
import X.5Bx;
import X.5jn;
import X.7Bq;
import X.7HC;
import X.7Kp;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aibot.threading.emptythread.EmptyThreadPrecreateInitializer$init$1", f = "EmptyThreadPrecreateInitializer.kt", l = {50}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class EmptyThreadPrecreateInitializer$init$1 extends Vuz implements fum {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ 7Kp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyThreadPrecreateInitializer$init$1(7Kp r2, 5Bx r3) {
        super(2, r3);
        this.this$0 = r2;
    }

    public final 5Bx create(Object obj, 5Bx r4) {
        EmptyThreadPrecreateInitializer$init$1 emptyThreadPrecreateInitializer$init$1 = new EmptyThreadPrecreateInitializer$init$1(this.this$0, r4);
        emptyThreadPrecreateInitializer$init$1.L$0 = obj;
        return emptyThreadPrecreateInitializer$init$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        7Kp r3;
        5jn r4;
        1HI r5 = 1HI.A02;
        int i = this.label;
        try {
            if (i == 0) {
                04M.A01(obj);
                r3 = this.this$0;
                MaybeCreateEmptyThreadNetworkService maybeCreateEmptyThreadNetworkService = (MaybeCreateEmptyThreadNetworkService) 19I.A0F(r3.A03);
                FbUserSession fbUserSession = r3.A00;
                this.L$0 = null;
                this.L$1 = r3;
                this.L$2 = null;
                this.label = 1;
                obj = maybeCreateEmptyThreadNetworkService.A00(fbUserSession, this);
                if (obj == r5) {
                    return r5;
                }
            } else {
                if (i != 1) {
                    throw 18k.A0i();
                }
                r3 = (7Kp) this.L$1;
                04M.A01(obj);
            }
            if (001.A1V(obj)) {
                7HC r0 = (7HC) 19I.A0F(r3.A02);
                r4 = 7HC.A02(r0).putBoolean(7HC.A07(r0).A00(7Bq.A00(1032)), true);
            } else {
                7HC r6 = (7HC) 19I.A0F(r3.A02);
                FbSharedPreferences fbSharedPreferencesA03 = 7HC.A03(r6);
                1RK r1 = 7HC.A07(r6);
                String strA00 = 7Bq.A00(1030);
                int iBzP = fbSharedPreferencesA03.BzP(r1.A00(strA00), 0);
                r4 = 7HC.A02(r6);
                r4.FOt(7HC.A07(r6).A00(strA00), iBzP + 1);
                r4.FOv(7HC.A07(r6).A00(7Bq.A00(1031)), 19I.A01(r6.A01));
            }
            r4.commit();
        } catch (Throwable th) {
            04M.A00(th);
        }
        return Unit.INSTANCE;
    }
}
