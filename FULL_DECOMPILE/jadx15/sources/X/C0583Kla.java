package X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kla, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0583Kla extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0583Kla(int i, long j, Object obj, Object obj2, Object obj3, boolean z) {
        super(1);
        this.$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A04 = z;
        this.A00 = j;
        this.A01 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t != 0) {
            boolean zA1V = 001.A1V(obj);
            K3E k3e = (K3E) this.A03;
            JtA jtA = (JtA) 19I.A0F(k3e.A05);
            Integer num = (Integer) this.A02;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            jtA.A01(fbUserSession, num, zA1V);
            if (this.A04) {
                19I.A0H(k3e.A02);
                long j = this.A00;
                csz.A0n(fbUserSession);
                Long lValueOf = Long.valueOf(j);
                if (zA1V) {
                    Bx2.A0B(fbUserSession, lValueOf, 151, 3, 19);
                } else {
                    Bx2.A0B(fbUserSession, lValueOf, 152, 3, 19);
                }
            }
        } else {
            Jkq jkq = (Jkq) obj;
            Number number = jkq != null ? jkq.A01 : null;
            if ((number instanceof Long) && number != null) {
                long jLongValue = number.longValue();
                001.A07().post(new RunnableC6349NBy((FragmentActivity) this.A02, (FbUserSession) this.A03, 18n.A1U(jkq.A00) ? ThreadKey.A0K(jLongValue) : ThreadKey.A06(jLongValue), (Function1) this.A01, this.A00, this.A04));
            }
        }
        return Unit.INSTANCE;
    }
}
