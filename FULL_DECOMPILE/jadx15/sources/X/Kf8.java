package X;

import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf8 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf8(Object obj, Object obj2, 5Bx r4, Object obj3, int i) {
        super(2, r4);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = obj3;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        int i2;
        Object obj7;
        Object obj8;
        Object obj9;
        int i3;
        switch (this.$t) {
            case 0:
                obj2 = this.A04;
                obj5 = this.A01;
                obj4 = this.A02;
                obj3 = this.A03;
                i = 0;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case TonePalette.NEUTRAL /* 1 */:
                return new Kf8(this.A04, r13, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new Kf8(this.A01, this.A02, r13, this.A03, 2);
            case 3:
                obj6 = this.A04;
                i2 = 3;
                Kf8 kf8 = new Kf8(obj6, r13, i2);
                kf8.A01 = obj;
                return kf8;
            case 4:
                obj6 = this.A04;
                i2 = 4;
                Kf8 kf9 = new Kf8(obj6, r13, i2);
                kf9.A01 = obj;
                return kf9;
            case 5:
                obj6 = this.A04;
                i2 = 5;
                Kf8 kf10 = new Kf8(obj6, r13, i2);
                kf10.A01 = obj;
                return kf10;
            case 6:
                obj3 = this.A03;
                obj5 = this.A01;
                obj4 = this.A02;
                obj2 = this.A04;
                i = 6;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 7:
                return new Kf8(this.A01, this.A02, r13, this.A03, 7);
            case 8:
                obj2 = this.A04;
                obj4 = this.A02;
                obj5 = this.A01;
                obj3 = this.A03;
                i = 8;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 9:
                obj2 = this.A04;
                obj4 = this.A02;
                obj5 = this.A01;
                obj3 = this.A03;
                i = 9;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 10:
                obj2 = this.A04;
                obj4 = this.A02;
                obj3 = this.A03;
                obj5 = this.A01;
                i = 10;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 11:
                Kf8 kf11 = new Kf8(this.A01, this.A02, r13, this.A03, 11);
                kf11.A04 = obj;
                return kf11;
            case 12:
                obj2 = this.A04;
                obj4 = this.A02;
                obj3 = this.A03;
                obj5 = this.A01;
                i = 12;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 13:
                obj7 = this.A02;
                obj8 = this.A01;
                obj9 = this.A04;
                i3 = 13;
                return new Kf8(obj8, obj7, obj9, r13, i3);
            case 14:
                obj2 = this.A04;
                obj5 = this.A01;
                obj3 = this.A03;
                obj4 = this.A02;
                i = 14;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 15:
                return new Kf8(this.A04, this.A01, r13, 15);
            case 16:
                Kf8 kf12 = new Kf8(this.A04, this.A01, r13, 16);
                kf12.A02 = obj;
                return kf12;
            case 17:
                obj2 = this.A04;
                obj4 = this.A02;
                obj3 = this.A03;
                obj5 = this.A01;
                i = 17;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 18:
                obj4 = this.A02;
                obj5 = this.A01;
                obj3 = this.A03;
                obj2 = this.A04;
                i = 18;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 19:
                obj2 = this.A04;
                obj3 = this.A03;
                obj4 = this.A02;
                obj5 = this.A01;
                i = 19;
                return new Kf8(obj5, obj4, obj3, obj2, r13, i);
            case 20:
                obj7 = this.A02;
                obj8 = this.A01;
                obj9 = this.A04;
                i3 = 20;
                return new Kf8(obj8, obj7, obj9, r13, i3);
            default:
                obj7 = this.A02;
                obj8 = this.A01;
                obj9 = this.A04;
                i3 = 21;
                return new Kf8(obj8, obj7, obj9, r13, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Kf8 kf8;
        if (1 - this.$t != 0) {
            kf8 = (Kf8) 18k.A1C(obj2, obj, this);
        } else {
            kf8 = new Kf8(this.A04, (5Bx) obj2, 1);
        }
        return kf8.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:235:0x05e8 A[Catch: Exception -> 0x074b, CancellationException -> 0x07a5, all -> 0x07ae, TryCatch #9 {CancellationException -> 0x07a5, Exception -> 0x074b, blocks: (B:257:0x06cd, B:258:0x06d0, B:260:0x06e6, B:261:0x06f9, B:263:0x06ff, B:265:0x070f, B:269:0x0721, B:271:0x073d, B:227:0x05bd, B:229:0x05d2, B:233:0x05e2, B:235:0x05e8, B:239:0x0600, B:242:0x0617, B:246:0x062f, B:250:0x066e, B:254:0x06b1, B:232:0x05df, B:238:0x05fd, B:245:0x062c, B:249:0x066b, B:253:0x06ae), top: B:369:0x05ab, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x05fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:244:0x062b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:248:0x066a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:252:0x06ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:256:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:260:0x06e6 A[Catch: Exception -> 0x074b, CancellationException -> 0x07a5, all -> 0x07ae, TryCatch #9 {CancellationException -> 0x07a5, Exception -> 0x074b, blocks: (B:257:0x06cd, B:258:0x06d0, B:260:0x06e6, B:261:0x06f9, B:263:0x06ff, B:265:0x070f, B:269:0x0721, B:271:0x073d, B:227:0x05bd, B:229:0x05d2, B:233:0x05e2, B:235:0x05e8, B:239:0x0600, B:242:0x0617, B:246:0x062f, B:250:0x066e, B:254:0x06b1, B:232:0x05df, B:238:0x05fd, B:245:0x062c, B:249:0x066b, B:253:0x06ae), top: B:369:0x05ab, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x06ff A[Catch: Exception -> 0x074b, CancellationException -> 0x07a5, all -> 0x07ae, TryCatch #9 {CancellationException -> 0x07a5, Exception -> 0x074b, blocks: (B:257:0x06cd, B:258:0x06d0, B:260:0x06e6, B:261:0x06f9, B:263:0x06ff, B:265:0x070f, B:269:0x0721, B:271:0x073d, B:227:0x05bd, B:229:0x05d2, B:233:0x05e2, B:235:0x05e8, B:239:0x0600, B:242:0x0617, B:246:0x062f, B:250:0x066e, B:254:0x06b1, B:232:0x05df, B:238:0x05fd, B:245:0x062c, B:249:0x066b, B:253:0x06ae), top: B:369:0x05ab, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x070f A[Catch: Exception -> 0x074b, CancellationException -> 0x07a5, all -> 0x07ae, TryCatch #9 {CancellationException -> 0x07a5, Exception -> 0x074b, blocks: (B:257:0x06cd, B:258:0x06d0, B:260:0x06e6, B:261:0x06f9, B:263:0x06ff, B:265:0x070f, B:269:0x0721, B:271:0x073d, B:227:0x05bd, B:229:0x05d2, B:233:0x05e2, B:235:0x05e8, B:239:0x0600, B:242:0x0617, B:246:0x062f, B:250:0x066e, B:254:0x06b1, B:232:0x05df, B:238:0x05fd, B:245:0x062c, B:249:0x066b, B:253:0x06ae), top: B:369:0x05ab, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x0721 A[Catch: Exception -> 0x074b, CancellationException -> 0x07a5, all -> 0x07ae, TryCatch #9 {CancellationException -> 0x07a5, Exception -> 0x074b, blocks: (B:257:0x06cd, B:258:0x06d0, B:260:0x06e6, B:261:0x06f9, B:263:0x06ff, B:265:0x070f, B:269:0x0721, B:271:0x073d, B:227:0x05bd, B:229:0x05d2, B:233:0x05e2, B:235:0x05e8, B:239:0x0600, B:242:0x0617, B:246:0x062f, B:250:0x066e, B:254:0x06b1, B:232:0x05df, B:238:0x05fd, B:245:0x062c, B:249:0x066b, B:253:0x06ae), top: B:369:0x05ab, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x073d A[Catch: Exception -> 0x074b, CancellationException -> 0x07a5, all -> 0x07ae, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x07a5, Exception -> 0x074b, blocks: (B:257:0x06cd, B:258:0x06d0, B:260:0x06e6, B:261:0x06f9, B:263:0x06ff, B:265:0x070f, B:269:0x0721, B:271:0x073d, B:227:0x05bd, B:229:0x05d2, B:233:0x05e2, B:235:0x05e8, B:239:0x0600, B:242:0x0617, B:246:0x062f, B:250:0x066e, B:254:0x06b1, B:232:0x05df, B:238:0x05fd, B:245:0x062c, B:249:0x066b, B:253:0x06ae), top: B:369:0x05ab, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x081a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:325:0x088d A[PHI: r4
      0x088d: PHI (r4v5 java.lang.Number) = (r4v7 java.lang.Number), (r4v9 java.lang.Number) binds: [B:324:0x088b, B:314:0x0866] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:332:0x08a1  */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0859, code lost:
    
        if (r10 == r1) goto L311;
     */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x024b: IGET (r2 I:java.lang.Object) = (r7 I:X.1G5) X.1G5.element java.lang.Object, block:B:106:0x0243 */
    /* JADX WARN: Type inference failed for: r7v13, types: [X.1G5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kf8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf8(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A04 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public Kf8(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A04 = obj4;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf8(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A04 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf8(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A04 = obj;
    }
}
