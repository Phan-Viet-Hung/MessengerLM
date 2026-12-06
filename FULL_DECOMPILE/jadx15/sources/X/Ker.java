package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ker extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public boolean A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ker(J3o j3o, 5Bx r3, boolean z, boolean z2, boolean z3) {
        super(2, r3);
        this.A02 = j3o;
        this.A03 = z;
        this.A04 = z2;
        this.A01 = z3;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        int i = this.$t;
        J3o j3o = (J3o) this.A02;
        return i != 0 ? new Ker(j3o, r10, this.A03, this.A04) : new Ker(j3o, r10, this.A03, this.A04, this.A01);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        if (this.$t == 0) {
            if (this.A00 != 0) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            J3o j3o = (J3o) this.A02;
            j3o.A03 = false;
            boolean z = this.A03;
            boolean z2 = this.A04;
            if (z) {
                J3o.A04(j3o, z2 ? "business_assistant_proactive_toggle_on_success" : "business_assistant_proactive_toggle_off_success");
                FbUserSession fbUserSession = j3o.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                ((4vz) 1DJ.A06(fbUserSession, 98332)).A00(j3o.A1r(), (7HF) null);
            } else {
                J3o.A04(j3o, z2 ? "business_assistant_proactive_toggle_on_failure" : "business_assistant_proactive_toggle_off_failure");
                j3o.A04 = this.A01;
            }
            J3o.A03(j3o);
            return Unit.INSTANCE;
        }
        1HI r5 = 1HI.A02;
        int i = this.A00;
        if (i != 0) {
            if (i != 1) {
                04M.A01(obj);
            } else {
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        J3o j3o2 = (J3o) this.A02;
        AiBotProactiveNudgingRepository aiBotProactiveNudgingRepository = j3o2.A02;
        if (aiBotProactiveNudgingRepository == null) {
            csz.A0x("repository");
            throw 0S4.createAndThrow();
        }
        boolean z3 = this.A03;
        ThreadKey threadKeyA1r = j3o2.A1r();
        this.A00 = 1;
        obj = aiBotProactiveNudgingRepository.A00(threadKeyA1r, this, z3);
        if (obj == r5) {
            return r5;
        }
        boolean zA1V = 001.A1V(obj);
        3CK r0 = 1EX.A01();
        Ker ker = new Ker((J3o) this.A02, null, zA1V, this.A03, this.A04);
        this.A01 = zA1V;
        this.A00 = 2;
        if (1G9.A00(this, r0, ker) == r5) {
            return r5;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ker(J3o j3o, 5Bx r3, boolean z, boolean z2) {
        super(2, r3);
        this.A02 = j3o;
        this.A03 = z;
        this.A04 = z2;
    }
}
