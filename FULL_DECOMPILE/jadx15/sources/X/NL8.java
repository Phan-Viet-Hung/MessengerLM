package X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL8 extends Vuw implements Function0 {
    public final /* synthetic */ MsgrQuicksnapArchive $archive;
    public final /* synthetic */ Function0 $isBound;
    public final /* synthetic */ R9m $this_runReactionBurst;
    public final /* synthetic */ float $xEnd;
    public final /* synthetic */ float $xStart;
    public final /* synthetic */ float $y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL8(R9m r9m, MsgrQuicksnapArchive msgrQuicksnapArchive, Function0 function0, float f, float f2, float f3) {
        super(0);
        this.$isBound = function0;
        this.$this_runReactionBurst = r9m;
        this.$archive = msgrQuicksnapArchive;
        this.$xStart = f;
        this.$xEnd = f2;
        this.$y = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Boolean bool = (Boolean) this.$isBound.invoke();
        if (bool.booleanValue()) {
            RJg.A00(this.$this_runReactionBurst, this.$archive, this.$xStart, this.$xEnd, this.$y);
        }
        return bool;
    }
}
