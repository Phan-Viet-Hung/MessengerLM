package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPC extends Vuw implements fum {
    public final /* synthetic */ 2Vu $isDownloadingInProgress;
    public final /* synthetic */ float $itemHalfHeightDp;
    public final /* synthetic */ float $itemMaxHeightDp;
    public final /* synthetic */ int $maxGridItems = 4;
    public final /* synthetic */ List $mediaPreviewItems;
    public final /* synthetic */ int $numColumns;
    public final /* synthetic */ int $overFlowCount;
    public final /* synthetic */ int $previewItemCount;
    public final /* synthetic */ C3594Lvb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPC(2Vu r2, C3594Lvb c3594Lvb, List list, float f, float f2, int i, int i2, int i3) {
        super(2);
        this.this$0 = c3594Lvb;
        this.$previewItemCount = i;
        this.$itemMaxHeightDp = f;
        this.$itemHalfHeightDp = f2;
        this.$mediaPreviewItems = list;
        this.$numColumns = i2;
        this.$overFlowCount = i3;
        this.$isDownloadingInProgress = r2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        java.util.Map mapA0N;
        fum fumVar;
        8em r6 = (8em) obj;
        1xS r8 = (1xS) obj2;
        boolean zA1S = 18m.A1S(r6, r8);
        C3594Lvb c3594Lvb = this.this$0;
        int i = this.$previewItemCount;
        int i2 = r8.A00;
        float f = (i <= 2 || (i == 3 && i2 == 0)) ? this.$itemMaxHeightDp : this.$itemHalfHeightDp;
        if (i2 == this.$maxGridItems - (zA1S ? 1 : 0)) {
            z = c3594Lvb.A05.size() > this.$maxGridItems;
        }
        8f6 r9 = C3594Lvb.A03(r6, i2, this.$mediaPreviewItems.size(), this.$numColumns);
        C6403NEb c6403NEb = this.this$0.A04;
        C3266LqI c3266LqI = null;
        String str = (c6403NEb == null || c6403NEb.A1W != zA1S || (fumVar = c6403NEb.A0c) == null) ? null : (String) fumVar.invoke(Integer.valueOf(i2), 7Bs.A0i(this.$mediaPreviewItems));
        if (z) {
            int i3 = this.$overFlowCount;
            c3266LqI = new C3266LqI();
            c3266LqI.A00 = i3;
            c3266LqI.A01 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        N6F n6f = (N6F) r8.A01;
        C3594Lvb c3594Lvb2 = this.this$0;
        InterfaceC6707NSb interfaceC6707NSb = c3594Lvb2.A02;
        C6403NEb c6403NEb2 = c3594Lvb2.A04;
        if (c6403NEb2 == null || (mapA0N = c6403NEb2.A0V) == null) {
            mapA0N = 4NS.A0N();
        }
        return new C3564Lv7(r9, c3266LqI, interfaceC6707NSb, n6f, Float.valueOf(f), null, str, mapA0N, new NNO(this.$isDownloadingInProgress, c3594Lvb2, AbstractC5256Mki.A00(r6), i2, 2, z), c3594Lvb2.A06);
    }
}
