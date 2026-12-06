package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLC extends Vuw implements Function0 {
    public final /* synthetic */ boolean $shouldApplyBlockFormatters;
    public final /* synthetic */ boolean $shouldApplyMarkdownURLFormatter;
    public final /* synthetic */ C5303Mly this$0;
    public final /* synthetic */ boolean $shouldApplyMonospaceFormatter = true;
    public final /* synthetic */ boolean $shouldApplyCodeFormatters = true;
    public final /* synthetic */ boolean $shouldApplyRawURLFormatter = false;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLC(C5303Mly c5303Mly, boolean z, boolean z2) {
        super(0);
        this.this$0 = c5303Mly;
        this.$shouldApplyBlockFormatters = z;
        this.$shouldApplyMarkdownURLFormatter = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        C5303Mly c5303Mly = this.this$0;
        boolean z = this.$shouldApplyMonospaceFormatter;
        boolean z2 = this.$shouldApplyCodeFormatters;
        boolean z3 = this.$shouldApplyBlockFormatters;
        return 18r.A0L(new N13[]{(N13) c5303Mly.A0A.getValue(), (N13) c5303Mly.A0B.getValue(), (N13) c5303Mly.A09.getValue(), (N13) c5303Mly.A0C.getValue(), (N13) c5303Mly.A0J.getValue(), (N13) c5303Mly.A0K.getValue(), (N13) c5303Mly.A0U.getValue(), (N13) (c5303Mly.A0d ? c5303Mly.A0X.getValue() : null), (N13) (c5303Mly.A0Z ? c5303Mly.A0H.getValue() : null), (N13) (c5303Mly.A0c ? c5303Mly.A0W.getValue() : null), (N13) ((c5303Mly.A0b && c5303Mly.A0f) ? c5303Mly.A0V.getValue() : null), (N13) (z ? c5303Mly.A0M.getValue() : null), (N13) (z2 ? c5303Mly.A0P.getValue() : null), (N13) (z2 ? c5303Mly.A0E.getValue() : null), (N13) (z3 ? c5303Mly.A0O.getValue() : null), (N13) (z3 ? c5303Mly.A0N.getValue() : null), (N13) (this.$shouldApplyMarkdownURLFormatter ? c5303Mly.A0L.getValue() : null), (N13) (this.$shouldApplyRawURLFormatter ? c5303Mly.A0T.getValue() : null)});
    }
}
