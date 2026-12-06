package X;

import kotlin.Unit;

/* JADX INFO: renamed from: X.NOv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6624NOv extends Vuw implements fum {
    public final /* synthetic */ 62i $lazyCollectionController;
    public final /* synthetic */ 2Vu $mapMarkerClickedIndex;
    public final /* synthetic */ double $scrollOffsetPx;
    public final /* synthetic */ C2975Llb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6624NOv(2Vu r2, 62i r3, C2975Llb c2975Llb, double d) {
        super(2);
        this.$mapMarkerClickedIndex = r2;
        this.this$0 = c2975Llb;
        this.$scrollOffsetPx = d;
        this.$lazyCollectionController = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int iA00 = 001.A00(obj);
        Fv3.A1R(this.$mapMarkerClickedIndex, iA00);
        this.$lazyCollectionController.A02(iA00, 001.A00((iA00 == 0 || iA00 == 18k.A0C(this.this$0.A02.A03)) ? 18l.A0X() : Double.valueOf(this.$scrollOffsetPx)));
        return Unit.INSTANCE;
    }
}
