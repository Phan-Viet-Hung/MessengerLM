package com.facebook.messaging.aiagent.messagingconsent;

import X.04M;
import X.18k;
import X.18m;
import X.1HI;
import X.390;
import X.4lh;
import X.5Bx;
import X.5He;
import X.7Br;
import X.95k;
import X.Hr8;
import X.Skh;
import X.Vuz;
import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl$resolveServerThreadKeys$2$3$1$serverThreadKey$1", f = "MobiClawE2EESemanticSearchBackend.kt", l = {233}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MobiClawE2EESemanticSearchBackendImpl$resolveServerThreadKeys$2$3$1$serverThreadKey$1 extends Vuz implements Function1 {
    public final /* synthetic */ String $transportId;
    public long J$0;
    public int label;
    public final /* synthetic */ MobiClawE2EESemanticSearchBackendImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobiClawE2EESemanticSearchBackendImpl$resolveServerThreadKeys$2$3$1$serverThreadKey$1(MobiClawE2EESemanticSearchBackendImpl mobiClawE2EESemanticSearchBackendImpl, String str, 5Bx r4) {
        super(1, r4);
        this.$transportId = str;
        this.this$0 = mobiClawE2EESemanticSearchBackendImpl;
    }

    public final 5Bx create(5Bx r4) {
        return new MobiClawE2EESemanticSearchBackendImpl$resolveServerThreadKeys$2$3$1$serverThreadKey$1(this.this$0, this.$transportId, r4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            Long lA1S = Skh.A1S(this.$transportId);
            if (lA1S == null) {
                return null;
            }
            long jLongValue = lA1S.longValue();
            95k r8 = (95k) this.this$0.A03.getValue();
            5He r0 = ((MailboxFeature) r8).mMailboxApiHandleMetaProvider.Amp(0);
            MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r0);
            18m.A15(mailboxFutureImplA03, r0, new Hr8(mailboxFutureImplA03, r8, 54, jLongValue), false);
            this.J$0 = jLongValue;
            this.label = 1;
            obj = 4lh.A01(mailboxFutureImplA03, this);
            if (obj == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        Number number = (Number) ((MailboxNullable) obj).value;
        if (number == null) {
            return null;
        }
        long jLongValue2 = 7Br.A0w(number.longValue()).longValue();
        if (jLongValue2 != 0) {
            return String.valueOf(jLongValue2);
        }
        return null;
    }
}
