package X;

import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kkt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0576Kkt extends Vuw implements Function0 {
    public final /* synthetic */ boolean $isCreatorAssistant;
    public final /* synthetic */ boolean $isMarketplaceAssistant;
    public final /* synthetic */ boolean $isMetaAiBot;
    public final /* synthetic */ J3M this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0576Kkt(J3M j3m, boolean z, boolean z2, boolean z3) {
        super(0);
        this.this$0 = j3m;
        this.$isMetaAiBot = z;
        this.$isCreatorAssistant = z2;
        this.$isMarketplaceAssistant = z3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Hvw hvwA0O = HqB.A0O(this.this$0);
        String strValueOf = String.valueOf(this.this$0.A00);
        boolean z = this.$isMetaAiBot;
        boolean z2 = this.$isCreatorAssistant;
        boolean z3 = this.$isMarketplaceAssistant;
        1G9.A07(new C0420Kea(hvwA0O, strValueOf, null, 1, z, z2, z3), ViewModelKt.getViewModelScope(hvwA0O));
        return Unit.INSTANCE;
    }
}
