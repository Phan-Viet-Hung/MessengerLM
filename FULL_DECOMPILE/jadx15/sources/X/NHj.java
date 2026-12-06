package X;

import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHj extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHj(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, 5Bx r3) {
        super(2, r3);
        this.A07 = metaAiRsysSdkRealTimeSession;
    }

    public final 5Bx create(Object obj, 5Bx r5) {
        return this.$t != 0 ? new NHj((A7r) this.A07, this.A04, r5) : new NHj((MetaAiRsysSdkRealTimeSession) this.A07, r5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NHj nHj;
        if (this.$t != 0) {
            nHj = (NHj) 18k.A1C(obj2, obj, this);
        } else {
            nHj = new NHj((MetaAiRsysSdkRealTimeSession) this.A07, (5Bx) obj2);
        }
        return nHj.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0066 -> B:7:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00aa -> B:39:0x00b0). Please report as a decompilation issue!!! */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        1G5 r3;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession;
        A7r a7r;
        int i3;
        Object obj2;
        int i4;
        long j;
        if (this.$t == 0) {
            Unit unit = 1HI.A02;
            try {
                if (this.A03 != 0) {
                    i = this.A01;
                    i2 = this.A00;
                    metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A05;
                    r3 = (1G5) this.A04;
                    04M.A01(obj);
                } else {
                    r3 = Dhh.A0v(obj);
                    metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A07;
                    i2 = 2;
                    if (i < i2) {
                        5Oq r0 = MetaAiRsysSdkRealTimeSession.A04(metaAiRsysSdkRealTimeSession, "no_mic_access");
                        this.A04 = r3;
                        this.A05 = metaAiRsysSdkRealTimeSession;
                        this.A06 = null;
                        this.A00 = i2;
                        this.A01 = i;
                        this.A02 = i;
                        this.A03 = 1;
                        if (r0.AQi(this) == unit) {
                            return unit;
                        }
                    } else {
                        Throwable th = (Throwable) r3.element;
                        if (th != null) {
                            4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Ordered mic-access termination failed; forcing call end", th);
                        }
                        try {
                            ((MetaAiRsysSdkRealTimeSession) this.A07).A0C.A02(1, "no_mic_access");
                        } catch (Exception e) {
                            4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Forced mic-access call end failed", e);
                        }
                    }
                }
            } catch (Exception e2) {
                r3.element = e2;
                i = MetaAiRsysSdkRealTimeSession.A0B(metaAiRsysSdkRealTimeSession) ? 0 : i + 1;
                return Unit.INSTANCE;
            }
            unit = Unit.INSTANCE;
            return unit;
        }
        1HI r6 = 1HI.A02;
        if (this.A03 != 0) {
            i4 = this.A01;
            i3 = this.A00;
            obj2 = this.A06;
            a7r = (A7r) this.A05;
            04M.A01(obj);
        } else {
            04M.A01(obj);
            a7r = (A7r) this.A07;
            i3 = a7r.A02.A01 - 1;
            obj2 = this.A04;
            i4 = 0;
            if (i4 < i3) {
                j = a7r.A02.A02;
                this.A05 = a7r;
                this.A06 = obj2;
                this.A00 = i3;
                this.A01 = i4;
                this.A02 = i4;
                this.A03 = 1;
                if (1yl.A01(this, j) == r6) {
                    return r6;
                }
            }
        }
        synchronized (a7r.A06) {
            if (a7r.A0C || !a7r.A0B || a7r.A05 != obj2) {
                return Unit.INSTANCE;
            }
            a7r.A07.addLast(new A7q(A7r.A00(a7r, 0)));
            A7r.A03(a7r, A7r.A04(a7r));
            i4++;
            if (i4 < i3) {
                j = a7r.A02.A02;
                this.A05 = a7r;
                this.A06 = obj2;
                this.A00 = i3;
                this.A01 = i4;
                this.A02 = i4;
                this.A03 = 1;
                if (1yl.A01(this, j) == r6) {
                    return r6;
                }
                synchronized (a7r.A06) {
                    if (a7r.A0C) {
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHj(A7r a7r, Object obj, 5Bx r4) {
        super(2, r4);
        this.A07 = a7r;
        this.A04 = obj;
    }
}
