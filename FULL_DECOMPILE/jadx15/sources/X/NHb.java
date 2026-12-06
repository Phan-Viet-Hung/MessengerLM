package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryDatabaseHelper;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHb extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final double A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHb(MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository, 5Bx r3, Fuj fuj, double d) {
        super(2, r3);
        this.$t = 1;
        this.A04 = metaAiThreadSummarySingletonRepository;
        this.A03 = d;
        this.A01 = fuj;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        double d;
        int i;
        int i2 = this.$t;
        Object obj2 = this.A04;
        switch (i2) {
            case 0:
                d = this.A03;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                return new NHb((MetaAiThreadSummarySingletonRepository) obj2, r8, (Fuj) this.A01, this.A03);
            default:
                d = this.A03;
                i = 2;
                break;
        }
        NHb nHb = new NHb(obj2, r8, d, i);
        nHb.A01 = obj;
        return nHb;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objEmit;
        Scg scgA08;
        Sen sen;
        1HI r3;
        int i;
        int i2;
        0V3 r0;
        switch (this.$t) {
            case 0:
                sen = (Sen) this.A01;
                r3 = 1HI.A02;
                int i3 = this.A00;
                i = 2;
                i2 = 1;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                        return Unit.INSTANCE;
                    }
                    sen = (Sen) this.A02;
                    04M.A01(obj);
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = i;
                    if (sen.emit(obj, this) == r3) {
                        return r3;
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                r0 = ((MetaAiThreadSummaryRepository) this.A04).A0B;
                MetaAiThreadSummaryDatabaseHelper metaAiThreadSummaryDatabaseHelper = (MetaAiThreadSummaryDatabaseHelper) r0.getValue();
                long j = (long) this.A03;
                this.A01 = null;
                this.A02 = sen;
                this.A00 = i2;
                obj = metaAiThreadSummaryDatabaseHelper.A03(this, 50, j);
                if (obj == r3) {
                    return r3;
                }
                this.A01 = null;
                this.A02 = null;
                this.A00 = i;
                if (sen.emit(obj, this) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r4 = 1HI.A02;
                int i4 = this.A00;
                try {
                    try {
                        if (i4 != 0) {
                            if (i4 == 1) {
                                04M.A01(obj);
                            } else if (i4 != 2) {
                                04M.A01(obj);
                            } else {
                                04M.A01(obj);
                            }
                            ((MetaAiThreadSummarySingletonRepository) this.A04).A0F = null;
                            return Unit.INSTANCE;
                        }
                        04M.A01(obj);
                        MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = (MetaAiThreadSummarySingletonRepository) this.A04;
                        double d = this.A03;
                        if (18k.A1Y(AbstractC1600L6t.A0U(metaAiThreadSummarySingletonRepository.A04), 72339459860728145L)) {
                            scgA08 = 1wG.A00(NIB.A02(metaAiThreadSummarySingletonRepository, null, 54), new 1wR(new NHb(metaAiThreadSummarySingletonRepository, (5Bx) null, d, 2)), 1wG.A00);
                        } else {
                            5ra r1 = (5ra) metaAiThreadSummarySingletonRepository.A04.DRE();
                            ThreadKey threadKey = metaAiThreadSummarySingletonRepository.A06;
                            boolean zA02 = r1.A02(threadKey);
                            C5325MmU c5325MmU = (C5325MmU) metaAiThreadSummarySingletonRepository.A0C.getValue();
                            scgA08 = zA02 ? c5325MmU.A08(threadKey, d) : c5325MmU.A07(threadKey, d);
                        }
                        C5235MkF.A00(metaAiThreadSummarySingletonRepository.A08, "summary_request_start");
                        6Ca r2 = AbstractC1604L6x.A0P(new NIL(metaAiThreadSummarySingletonRepository, null, 7), new fvC(AbstractC1601L6u.A0g(NIB.A02(metaAiThreadSummarySingletonRepository, null, 53), new c7o(new fvE(scgA08, metaAiThreadSummarySingletonRepository, 51), 7)), 73));
                        C6367NCr c6367NCrA00 = C6367NCr.A00((Fuj) this.A01, 29);
                        this.A00 = 1;
                        if (r2.collect(c6367NCrA00, this) == r4) {
                            return r4;
                        }
                        Fuj fuj = (Fuj) this.A01;
                        C3845Lzj c3845Lzj = new C3845Lzj();
                        this.A00 = 2;
                        objEmit = fuj.emit(c3845Lzj, this);
                    } catch (Throwable th) {
                        Fuj fuj2 = (Fuj) this.A01;
                        C3843Lzh c3843Lzh = new C3843Lzh();
                        c3843Lzh.A00 = th;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A02 = null;
                        this.A00 = 3;
                        objEmit = fuj2.emit(c3843Lzh, this);
                    }
                    if (objEmit == r4) {
                        return r4;
                    }
                    ((MetaAiThreadSummarySingletonRepository) this.A04).A0F = null;
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    ((MetaAiThreadSummarySingletonRepository) this.A04).A0F = null;
                    throw th2;
                }
            default:
                sen = (Sen) this.A01;
                r3 = 1HI.A02;
                int i5 = this.A00;
                i = 2;
                i2 = 1;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                        return Unit.INSTANCE;
                    }
                    sen = (Sen) this.A02;
                    04M.A01(obj);
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = i;
                    if (sen.emit(obj, this) == r3) {
                        return r3;
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                r0 = ((MetaAiThreadSummarySingletonRepository) this.A04).A0B;
                MetaAiThreadSummaryDatabaseHelper metaAiThreadSummaryDatabaseHelper2 = (MetaAiThreadSummaryDatabaseHelper) r0.getValue();
                long j2 = (long) this.A03;
                this.A01 = null;
                this.A02 = sen;
                this.A00 = i2;
                obj = metaAiThreadSummaryDatabaseHelper2.A03(this, 50, j2);
                if (obj == r3) {
                    return r3;
                }
                this.A01 = null;
                this.A02 = null;
                this.A00 = i;
                if (sen.emit(obj, this) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHb(Object obj, 5Bx r3, double d, int i) {
        super(2, r3);
        this.$t = i;
        this.A04 = obj;
        this.A03 = d;
    }
}
