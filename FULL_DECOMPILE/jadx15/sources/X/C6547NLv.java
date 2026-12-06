package X;

import android.os.Handler;
import app.hushmessenger.extension.TonePalette;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6547NLv extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6547NLv(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, boolean z) {
        super(0);
        this.$t = i;
        this.A02 = obj10;
        this.A08 = obj8;
        this.A05 = obj5;
        this.A0B = z;
        this.A07 = obj9;
        this.A09 = obj3;
        this.A01 = obj4;
        this.A03 = obj6;
        this.A04 = obj11;
        this.A06 = obj;
        this.A00 = obj7;
        this.A0A = obj2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        2Vu r9;
        2np r7;
        1PX r4;
        1PX r5;
        2np r8;
        Object obj;
        boolean z;
        1PX r6;
        2Vu r10;
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        switch (this.$t) {
            case 0:
                C3621Lw2 c3621Lw2 = (C3621Lw2) this.A02;
                2Vu r11 = (2Vu) this.A08;
                2np r12 = (2np) this.A05;
                boolean z2 = this.A0B;
                2Vu r13 = (2Vu) this.A07;
                2Gk r2 = (2Gk) this.A09;
                1Pz r3 = (1Pz) this.A01;
                2np r14 = (2np) this.A03;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.A04;
                C3621Lw2.A03((Handler) this.A06, (19I) this.A0A, r2, r3, r12, r14, (2np) this.A00, r11, r13, c3621Lw2, atomicBoolean, c3621Lw2.A0T, z2);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r9 = (2Vu) this.A07;
                r7 = (2np) this.A00;
                r4 = (1PX) this.A03;
                r5 = (1PX) this.A04;
                r8 = (2np) this.A01;
                obj = this.A08;
                z = this.A0B;
                r6 = (1PX) this.A09;
                r10 = (2Vu) this.A05;
                obj2 = this.A0A;
                obj3 = this.A02;
                obj4 = this.A06;
                i = 19;
                GYu.A03(r4, r5, r6, r7, r8, r9, r10, obj, new Fvu(i, obj4, obj3, obj2), z);
                break;
            default:
                r9 = (2Vu) this.A07;
                r7 = (2np) this.A00;
                r4 = (1PX) this.A03;
                r5 = (1PX) this.A04;
                r8 = (2np) this.A01;
                obj = this.A08;
                z = this.A0B;
                r6 = (1PX) this.A09;
                r10 = (2Vu) this.A05;
                obj2 = this.A0A;
                obj3 = this.A02;
                obj4 = this.A06;
                i = 20;
                GYu.A03(r4, r5, r6, r7, r8, r9, r10, obj, new Fvu(i, obj4, obj3, obj2), z);
                break;
        }
        return Unit.INSTANCE;
    }
}
