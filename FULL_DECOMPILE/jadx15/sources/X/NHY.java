package X;

import com.facebook.messaging.aibot.threading.mostrecent.MetaAIMostRecentThreadProvider;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHY extends Vuz implements fum {
    public final int $t = 0;
    public int A00;
    public int A01;
    public boolean A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHY(AiBotThreadNullStateCreator aiBotThreadNullStateCreator, 5Bx r3) {
        super(2, r3);
        this.A03 = aiBotThreadNullStateCreator;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        return this.$t != 0 ? new NHY((AiBotThreadNullStateCreator) this.A03, r6) : new NHY((X1Z) this.A03, r6, this.A00, this.A02);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NHY nhyA1C;
        if (this.$t != 0) {
            nhyA1C = new NHY((AiBotThreadNullStateCreator) this.A03, (5Bx) obj2);
        } else {
            nhyA1C = 18k.A1C(obj2, obj, this);
        }
        return nhyA1C.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT, PHI: r4
      0x00b4: PHI (r4v4 boolean) = (r4v3 boolean), (r4v3 boolean), (r4v3 boolean), (r4v5 boolean) binds: [B:18:0x005f, B:20:0x0071, B:22:0x0092, B:33:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x0102 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        boolean zA0i;
        Object objCollect;
        int iA00;
        if (this.$t != 0) {
            1HI r3 = 1HI.A02;
            int i = this.A01;
            if (i == 0) {
                04M.A01(obj);
                AiBotThreadNullStateCreator aiBotThreadNullStateCreator = (AiBotThreadNullStateCreator) this.A03;
                zA0i = ((1y8) aiBotThreadNullStateCreator.A05.DRE()).A0i(aiBotThreadNullStateCreator.A04);
                if (zA0i) {
                    3CK r1 = 1EX.A01();
                    L8I l8iA0R = L8I.A0R(aiBotThreadNullStateCreator, null, 48);
                    this.A02 = zA0i;
                    this.A01 = 1;
                    if (1G9.A00(this, r1, l8iA0R) == r3) {
                        return r3;
                    }
                }
            } else if (i == 1) {
                zA0i = this.A02;
                04M.A01(obj);
            } else if (i != 2) {
                04M.A01(obj);
            } else {
                zA0i = this.A02;
                04M.A01(obj);
                iA00 = 001.A00(obj);
                if (iA00 >= 2) {
                    3CK r2 = 1EX.A01();
                    L8I l8iA0R2 = L8I.A0R(this.A03, null, 49);
                    this.A02 = zA0i;
                    this.A00 = iA00;
                    this.A01 = 3;
                    objCollect = 1G9.A00(this, r2, l8iA0R2);
                } else if (!zA0i) {
                    AiBotThreadNullStateCreator aiBotThreadNullStateCreator2 = (AiBotThreadNullStateCreator) this.A03;
                    Scg scgA01 = 1wc.A01(1EX.A03(1EW.A05), MetaAIMostRecentThreadProvider.A02((MetaAIMostRecentThreadProvider) 18k.A0n(aiBotThreadNullStateCreator2.A0E)));
                    C6367NCr c6367NCrA00 = C6367NCr.A00(aiBotThreadNullStateCreator2, 23);
                    this.A02 = zA0i;
                    this.A01 = 4;
                    objCollect = scgA01.collect(c6367NCrA00, this);
                }
                if (objCollect == r3) {
                    return r3;
                }
            }
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator3 = (AiBotThreadNullStateCreator) this.A03;
            if (18k.A1Y(18l.A0M(AiBotThreadNullStateCreator.A00(aiBotThreadNullStateCreator3)), 72342238701234644L) && ((1y8) aiBotThreadNullStateCreator3.A05.DRE()).A0s(aiBotThreadNullStateCreator3.A04, aiBotThreadNullStateCreator3.A0L)) {
                7HC r0 = (7HC) 18k.A0n(aiBotThreadNullStateCreator3.A06);
                if (7HC.A03(r0).BA7(7HC.A07(r0).A00(Fv2.A00(148)), false)) {
                    if (!zA0i) {
                        AiBotThreadNullStateCreator aiBotThreadNullStateCreator4 = (AiBotThreadNullStateCreator) this.A03;
                        Scg scgA02 = 1wc.A01(1EX.A03(1EW.A05), MetaAIMostRecentThreadProvider.A02((MetaAIMostRecentThreadProvider) 18k.A0n(aiBotThreadNullStateCreator4.A0E)));
                        C6367NCr c6367NCrA01 = C6367NCr.A00(aiBotThreadNullStateCreator4, 23);
                        this.A02 = zA0i;
                        this.A01 = 4;
                        objCollect = scgA02.collect(c6367NCrA01, this);
                        if (objCollect == r3) {
                            return r3;
                        }
                    }
                } else if (!aiBotThreadNullStateCreator3.A0L.A1l() || !zA0i) {
                    Object objA0n = 18k.A0n(aiBotThreadNullStateCreator3.A0E);
                    this.A02 = zA0i;
                    this.A01 = 2;
                    obj = 1F0.A00(this, new Q0Q(objA0n, (5Bx) null, 0));
                    if (obj == r3) {
                        return r3;
                    }
                    iA00 = 001.A00(obj);
                    if (iA00 >= 2) {
                        3CK r4 = 1EX.A01();
                        L8I l8iA0R3 = L8I.A0R(this.A03, null, 49);
                        this.A02 = zA0i;
                        this.A00 = iA00;
                        this.A01 = 3;
                        objCollect = 1G9.A00(this, r4, l8iA0R3);
                    } else if (!zA0i) {
                        AiBotThreadNullStateCreator aiBotThreadNullStateCreator5 = (AiBotThreadNullStateCreator) this.A03;
                        Scg scgA03 = 1wc.A01(1EX.A03(1EW.A05), MetaAIMostRecentThreadProvider.A02((MetaAIMostRecentThreadProvider) 18k.A0n(aiBotThreadNullStateCreator5.A0E)));
                        C6367NCr c6367NCrA02 = C6367NCr.A00(aiBotThreadNullStateCreator5, 23);
                        this.A02 = zA0i;
                        this.A01 = 4;
                        objCollect = scgA03.collect(c6367NCrA02, this);
                    }
                    if (objCollect == r3) {
                        return r3;
                    }
                }
            } else if (!zA0i) {
                AiBotThreadNullStateCreator aiBotThreadNullStateCreator6 = (AiBotThreadNullStateCreator) this.A03;
                Scg scgA04 = 1wc.A01(1EX.A03(1EW.A05), MetaAIMostRecentThreadProvider.A02((MetaAIMostRecentThreadProvider) 18k.A0n(aiBotThreadNullStateCreator6.A0E)));
                C6367NCr c6367NCrA03 = C6367NCr.A00(aiBotThreadNullStateCreator6, 23);
                this.A02 = zA0i;
                this.A01 = 4;
                objCollect = scgA04.collect(c6367NCrA03, this);
                if (objCollect == r3) {
                    return r3;
                }
            }
        } else {
            if (this.A01 != 0) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            X1Z x1z = (X1Z) this.A03;
            int i2 = this.A00;
            boolean z = this.A02;
            if (i2 == x1z.A00) {
                Boolean bool = x1z.A03;
                x1z.A03 = Boolean.valueOf(z);
                if (!z) {
                    5Jf r5 = x1z.A06;
                    if (r5 != null) {
                        r5.AUe((CancellationException) null);
                    }
                    x1z.A06 = null;
                } else if (!18m.A1V(bool, true)) {
                    x1z.A06 = 1G9.A05(L8I.A0R(x1z, null, 45), x1z.A05);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHY(X1Z x1z, 5Bx r3, int i, boolean z) {
        super(2, r3);
        this.A03 = x1z;
        this.A00 = i;
        this.A02 = z;
    }
}
