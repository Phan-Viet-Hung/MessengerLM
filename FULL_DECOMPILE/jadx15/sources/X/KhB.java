package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KhB extends ct3 implements Function1 {
    public static final KhB A00 = new KhB();

    public KhB() {
        super(1, JHd.class, "softReportMissingBubbleColor", "softReportMissingBubbleColor(Ljava/lang/String;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        7Bt.A0T().Fuu("app_theme_missing_bubble_color", 0SF.A0b("No bubble color for app theme ", ANR.A0u(obj)));
        return Unit.INSTANCE;
    }
}
