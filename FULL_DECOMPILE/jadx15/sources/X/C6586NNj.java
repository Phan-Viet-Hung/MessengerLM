package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6586NNj extends Vuw implements Function1 {
    public final /* synthetic */ int $activeColor;
    public final /* synthetic */ int $inactiveColor;
    public final /* synthetic */ MQQ $range;
    public final /* synthetic */ int $strokeWidth;
    public final /* synthetic */ int $thumbColor;
    public final /* synthetic */ int $thumbHeight;
    public final /* synthetic */ int $thumbWidth;
    public final /* synthetic */ int $trackHeight;
    public final /* synthetic */ C3664Lwk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6586NNj(C3664Lwk c3664Lwk, MQQ mqq, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(1);
        this.$activeColor = i;
        this.$inactiveColor = i2;
        this.$thumbColor = i3;
        this.$trackHeight = i4;
        this.$thumbWidth = i5;
        this.$thumbHeight = i6;
        this.$strokeWidth = i7;
        this.this$0 = c3664Lwk;
        this.$range = mqq;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1RE r1 = AbstractC1601L6u.A0j(obj);
        int i = this.$activeColor;
        Integer numValueOf = Integer.valueOf(i);
        int i2 = this.$inactiveColor;
        Integer numValueOf2 = Integer.valueOf(i2);
        int i3 = this.$thumbColor;
        Integer numValueOf3 = Integer.valueOf(i3);
        int i4 = this.$trackHeight;
        Integer numValueOf4 = Integer.valueOf(i4);
        int i5 = this.$thumbWidth;
        Integer numValueOf5 = Integer.valueOf(i5);
        int i6 = this.$thumbHeight;
        Integer numValueOf6 = Integer.valueOf(i6);
        int i7 = this.$strokeWidth;
        r1.A02(new VdF(i2, i4, i, i3, i5, i6, i7), new Object[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, Integer.valueOf(i7)});
        C3664Lwk c3664Lwk = this.this$0;
        Integer numValueOf7 = Integer.valueOf(c3664Lwk.A03);
        MQQ mqq = this.$range;
        L81.A0L(r1, mqq, c3664Lwk, new Object[]{numValueOf7, mqq, Boolean.valueOf(c3664Lwk.A07), c3664Lwk.A06, c3664Lwk.A05}, 41);
        return Unit.INSTANCE;
    }
}
