package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNT extends Vuw implements Function1 {
    public final /* synthetic */ float $filmstripStartPaddingPx;
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ 2Vu $leftHandlePositionPx$delegate;
    public final /* synthetic */ float $maxSelectionWindowWidthPx;
    public final /* synthetic */ Function1 $onDragToggled;
    public final /* synthetic */ Function1 $onRightHandleUpdate;
    public final /* synthetic */ float $playPausePaddingPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNT(2Vu r2, Function1 function1, Function1 function2, float f, float f2, float f3, float f4) {
        super(1);
        this.$playPausePaddingPx = f;
        this.$filmstripStartPaddingPx = f2;
        this.$handleWidthInPx = f3;
        this.$maxSelectionWindowWidthPx = f4;
        this.$onDragToggled = function1;
        this.$onRightHandleUpdate = function2;
        this.$leftHandlePositionPx$delegate = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1PO r5 = (1PO) obj;
        csz.A0n(r5);
        return Boolean.valueOf(MTY.A00(r5, this.$onDragToggled, this.$onRightHandleUpdate, this.$playPausePaddingPx + this.$filmstripStartPaddingPx + this.$handleWidthInPx + AbstractC1602L6v.A0z(this.$leftHandlePositionPx$delegate).floatValue(), this.$filmstripStartPaddingPx + this.$playPausePaddingPx + this.$maxSelectionWindowWidthPx));
    }
}
