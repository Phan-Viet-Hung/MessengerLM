package X;

import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeQ extends Vuz implements Function1 {
    public final int $t;
    public int A00;
    public long A01;
    public final long A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeQ(MobiClawE2EESemanticSearchBackendImpl mobiClawE2EESemanticSearchBackendImpl, String str, 5Bx r4, int i, long j) {
        super(1, r4);
        this.$t = i;
        this.A04 = str;
        this.A03 = mobiClawE2EESemanticSearchBackendImpl;
        this.A02 = j;
    }

    public final 5Bx create(5Bx r8) {
        int i = this.$t;
        String str = this.A04;
        return new KeQ((MobiClawE2EESemanticSearchBackendImpl) this.A03, str, r8, i != 0 ? 1 : 0, this.A02);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        MailboxFutureImpl mailboxFutureImplA04;
        int i = this.$t;
        1HI r6 = 1HI.A02;
        int i2 = this.A00;
        if (i != 0) {
            if (i2 == 0) {
                04M.A01(obj);
                Long lA1S = Skh.A1S(this.A04);
                if (lA1S == null) {
                    return null;
                }
                jLongValue = lA1S.longValue();
                mailboxFutureImplA04 = ((82X) ((MobiClawE2EESemanticSearchBackendImpl) this.A03).A02.getValue()).A05(jLongValue, this.A02);
                this.A01 = jLongValue;
                this.A00 = 1;
                obj = 4lh.A01(mailboxFutureImplA04, this);
                if (obj == r6) {
                    return r6;
                }
            } else {
                04M.A01(obj);
            }
        } else if (i2 == 0) {
            04M.A01(obj);
            Long lA1S2 = Skh.A1S(this.A04);
            if (lA1S2 == null) {
                return null;
            }
            jLongValue = lA1S2.longValue();
            mailboxFutureImplA04 = ((82X) ((MobiClawE2EESemanticSearchBackendImpl) this.A03).A02.getValue()).A04(jLongValue, this.A02);
            this.A01 = jLongValue;
            this.A00 = 1;
            obj = 4lh.A01(mailboxFutureImplA04, this);
            if (obj == r6) {
                return r6;
            }
        } else {
            04M.A01(obj);
        }
        return ((MailboxNullable) obj).value;
    }
}
