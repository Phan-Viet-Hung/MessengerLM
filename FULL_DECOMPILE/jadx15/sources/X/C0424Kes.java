package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Kes, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0424Kes extends Vuz implements fum {
    public final int $t = 0;
    public int A00;
    public Object A01;
    public Object A02;
    public boolean A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0424Kes(Iow iow, Iox iox, C0226KWc c0226KWc, 5Bx r5) {
        super(2, r5);
        this.A04 = c0226KWc;
        this.A01 = iow;
        this.A02 = iox;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        if (this.$t == 0) {
            return new C0424Kes((Hvb) this.A04, r6, this.A03);
        }
        return new C0424Kes((Iow) this.A01, (Iox) this.A02, (C0226KWc) this.A04, r6);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0135  */
    public final Object invokeSuspend(Object obj) throws 0Up {
        8Jm r5;
        Object objA0F = obj;
        if (this.$t != 0) {
            1HI r1 = 1HI.A02;
            int i = this.A00;
            try {
                if (i == 0) {
                    04M.A01(objA0F);
                    C0226KWc c0226KWc = (C0226KWc) this.A04;
                    19I.A0H(c0226KWc.A07);
                    FbUserSession fbUserSession = c0226KWc.A05;
                    String str = ((Iow) this.A01).A03;
                    JEi jEi = JEi.A02;
                    this.A00 = 1;
                    objA0F = 1G9.A00(this, 1EX.A00(), new Kf2(jEi, fbUserSession, str, null));
                    if (objA0F == r1) {
                        return r1;
                    }
                } else if (i != 1) {
                    04M.A01(objA0F);
                } else {
                    04M.A01(objA0F);
                }
                boolean zA1V = 001.A1V(objA0F);
                if (zA1V) {
                    3CK r6 = 1EX.A01();
                    HqR hqR = new HqR((Iox) this.A02, (C0226KWc) this.A04, (5Bx) null, 73);
                    this.A03 = zA1V;
                    this.A00 = 2;
                    if (1G9.A00(this, r6, hqR) == r1) {
                        return r1;
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                0sS.A0H("OpaliteEventHandler", 0SF.A0b("CREATE_WIDGET: failed to send TAPPED signal for id=", ((Iow) this.A01).A03), th);
            }
        } else {
            1HI r2 = 1HI.A02;
            int i2 = this.A00;
            if (i2 != 0) {
                if (i2 != 1) {
                    04M.A01(objA0F);
                } else {
                    04M.A01(objA0F);
                }
                r5 = new 8Jm(Unit.INSTANCE);
                if (!(r5 instanceof 8Jm)) {
                    if (r5 instanceof M4F) {
                        throw 18k.A1A();
                    }
                    0sS.A0E("MemuSettingFragmentViewModel", "failed to update MEmu in Feed settings");
                }
            } else {
                04M.A01(objA0F);
                JK4 jk4 = (JK4) ((Hvb) this.A04).A05.getValue();
                boolean z = this.A03;
                this.A00 = 1;
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A06("client_mutation_id", 18l.A0f());
                FbUserSessionImpl fbUserSessionImpl = jk4.A00;
                graphQlQueryParamSetA0Q.A06("user_id", fbUserSessionImpl.A02);
                graphQlQueryParamSetA0Q.A04("should_see_in_feed", Boolean.valueOf(z));
                1dx r7 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(IU6.class, "UpdateMeMuSettings", (String) null, (String) null, "fbandroid", Kh0.A00, 51455195, 0, 1942887038L, 1942887038L, false));
                csz.A0q(fbUserSessionImpl, 0);
                5tF r8 = 1dJ.A00(fbUserSessionImpl);
                1HQ r9 = 7Bt.A17(this, 1);
                KGe.A00(new Hqy(r9, 5), r8, r7, r9, 6);
                objA0F = r9.A0F();
                if (objA0F == r2) {
                    return r2;
                }
            }
            r5 = (afs) objA0F;
            boolean z2 = this.A03;
            Object obj2 = this.A04;
            if (r5 instanceof 8Jm) {
                Object obj3 = r5.A00;
                3CK r3 = 1EX.A01();
                Kep kep = new Kep(obj3, obj2, null, 0, z2);
                this.A01 = null;
                this.A02 = null;
                this.A00 = 2;
                if (1G9.A00(this, r3, kep) == r2) {
                    return r2;
                }
                r5 = new 8Jm(Unit.INSTANCE);
            } else if (!(r5 instanceof M4F)) {
                throw 18k.A1A();
            }
            if (!(r5 instanceof 8Jm)) {
                if (r5 instanceof M4F) {
                    throw 18k.A1A();
                }
                0sS.A0E("MemuSettingFragmentViewModel", "failed to update MEmu in Feed settings");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0424Kes(Hvb hvb, 5Bx r3, boolean z) {
        super(2, r3);
        this.A04 = hvb;
        this.A03 = z;
    }
}
