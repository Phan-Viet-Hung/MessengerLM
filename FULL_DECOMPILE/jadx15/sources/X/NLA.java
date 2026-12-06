package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLA extends Vuw implements Function0 {
    public final /* synthetic */ float $density;
    public final /* synthetic */ boolean $isRtl;
    public final /* synthetic */ int $played;
    public final /* synthetic */ int $playedBars;
    public final /* synthetic */ int $unplayed;
    public final /* synthetic */ C3587LvU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLA(C3587LvU c3587LvU, float f, int i, int i2, int i3, boolean z) {
        super(0);
        this.this$0 = c3587LvU;
        this.$playedBars = i;
        this.$played = i2;
        this.$unplayed = i3;
        this.$density = f;
        this.$isRtl = z;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        C3587LvU c3587LvU = this.this$0;
        List list = c3587LvU.A01;
        int i = this.$playedBars;
        int i2 = this.$played;
        int i3 = this.$unplayed;
        ME8 me8 = c3587LvU.A00;
        float f = me8.barWidthDp;
        float f2 = this.$density;
        float f3 = f * f2;
        float f4 = me8.barGapDp * f2;
        float f5 = me8.minBarHeightDp * f2;
        float f6 = me8.maxBarHeightDp * f2;
        boolean z = this.$isRtl;
        csz.A0n(list);
        LA5 la5 = new LA5();
        la5.A0B = list;
        la5.A05 = i;
        la5.A06 = i2;
        la5.A08 = i3;
        la5.A01 = f3;
        la5.A00 = f4;
        la5.A03 = f5;
        la5.A02 = f6;
        la5.A0D = z;
        la5.A09 = AbstractC1601L6u.A0A();
        la5.A0A = AbstractC1600L6t.A0H();
        la5.A04 = 255;
        la5.A0C = list;
        la5.A07 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return la5;
    }
}
