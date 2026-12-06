package com.facebook.messaging.aiagent.messagingconsent;

import X.001;
import X.04M;
import X.0sS;
import X.18k;
import X.1HI;
import X.5Bx;
import X.7Br;
import X.Vuz;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESearchRunner$findRestrictedServerThreadKeys$2$1$1", f = "MobiClawE2EESearchRunner.kt", l = {482}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MobiClawE2EESearchRunner$findRestrictedServerThreadKeys$2$1$1 extends Vuz implements fum {
    public final /* synthetic */ fum $loadLimitSharingEnabled;
    public final /* synthetic */ long $serverThreadKey;
    public long J$0;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobiClawE2EESearchRunner$findRestrictedServerThreadKeys$2$1$1(5Bx r2, fum fumVar, long j) {
        super(2, r2);
        this.$serverThreadKey = j;
        this.$loadLimitSharingEnabled = fumVar;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        return new MobiClawE2EESearchRunner$findRestrictedServerThreadKeys$2$1$1(r6, this.$loadLimitSharingEnabled, this.$serverThreadKey);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2 = 1HI.A02;
        int i = this.label;
        try {
            if (i == 0) {
                04M.A01(obj);
                long j = this.$serverThreadKey;
                Long lA0w = 7Br.A0w(j);
                fum fumVar = this.$loadLimitSharingEnabled;
                long jLongValue = lA0w.longValue();
                Long lA0w2 = 7Br.A0w(j);
                this.L$0 = lA0w;
                this.J$0 = jLongValue;
                this.label = 1;
                obj = fumVar.invoke(lA0w2, this);
                if (obj != obj2) {
                    obj2 = lA0w;
                }
                return obj2;
            }
            if (i != 1) {
                throw 18k.A0i();
            }
            obj2 = this.L$0;
            04M.A01(obj);
            if (csz.areEqual(obj, false)) {
                return null;
            }
            return obj2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            0sS.A0K("MobiClawE2EESearch", "Limit Sharing check failed thread=%d error=%s", new Object[]{7Br.A0w(this.$serverThreadKey), 001.A0d(e2)});
            return 7Br.A0w(this.$serverThreadKey);
        }
    }
}
