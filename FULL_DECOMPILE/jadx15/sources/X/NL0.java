package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL0 extends Vuw implements Function0 {
    public final /* synthetic */ float $cornerRadiusDip$inlined;
    public final /* synthetic */ boolean $isPhotoWithoutRing$inlined;
    public final /* synthetic */ 3DF $photoComponent$inlined;
    public final /* synthetic */ 3DF $profileComponent$inlined;
    public final /* synthetic */ AbstractC1831LGx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL0(AbstractC1831LGx abstractC1831LGx, 3DF r3, 3DF r4, float f, boolean z) {
        super(0);
        this.this$0 = abstractC1831LGx;
        this.$profileComponent$inlined = r3;
        this.$cornerRadiusDip$inlined = f;
        this.$isPhotoWithoutRing$inlined = z;
        this.$photoComponent$inlined = r4;
    }

    public final Object invoke() {
        AbstractC1831LGx abstractC1831LGx = this.this$0;
        if (abstractC1831LGx.A0D == null) {
            3DF r1 = this.$profileComponent$inlined;
            r1.A1m(AbstractC1831LGx.A06(abstractC1831LGx));
            return r1;
        }
        C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(((LH3) abstractC1831LGx).A02);
        3DF r2 = this.$profileComponent$inlined;
        2J8 r3 = 2J8.A02;
        int i = 44 - this.this$0.A02;
        r2.A1c(r3, i > 0 ? i / 2 : 0);
        c1839LHrA00.A04 = r2;
        AbstractC1831LGx abstractC1831LGx2 = this.this$0;
        c1839LHrA00.A06 = abstractC1831LGx2.A0D;
        c1839LHrA00.A0A = AbstractC1831LGx.A06(abstractC1831LGx2);
        1PS r4 = ((LH3) this.this$0).A02;
        csz.A0n(r4);
        LGO lgo = new LGO(MDT.A05, r4);
        lgo.A01 = EnumC4056MAb.RECTANGLE;
        lgo.A01(this.$cornerRadiusDip$inlined);
        c1839LHrA00.A0X(lgo);
        3DF r0 = this.$isPhotoWithoutRing$inlined ? this.$profileComponent$inlined : this.$photoComponent$inlined;
        if (r0 != null) {
            ((AbstractC1820LGm) c1839LHrA00).A03 = r0;
        }
        c1839LHrA00.A08 = null;
        return c1839LHrA00.A0W();
    }
}
