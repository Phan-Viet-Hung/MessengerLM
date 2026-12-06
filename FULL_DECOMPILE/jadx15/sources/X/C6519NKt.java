package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6519NKt extends Vuw implements Function0 {
    public final /* synthetic */ float $filmstripStartPaddingPx;
    public final /* synthetic */ float $maxSelectionWindowWidthPx;
    public final /* synthetic */ float $playPausePaddingPx;
    public final /* synthetic */ int $screenWidthPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6519NKt(int i, float f, float f2, float f3) {
        super(0);
        this.$screenWidthPx = i;
        this.$playPausePaddingPx = f;
        this.$filmstripStartPaddingPx = f2;
        this.$maxSelectionWindowWidthPx = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        return Float.valueOf(((this.$screenWidthPx - this.$playPausePaddingPx) - this.$filmstripStartPaddingPx) - this.$maxSelectionWindowWidthPx);
    }
}
