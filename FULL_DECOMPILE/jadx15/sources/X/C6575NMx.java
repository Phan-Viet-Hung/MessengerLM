package X;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6575NMx extends Vuw implements Function1 {
    public final /* synthetic */ String $callId;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ InterfaceC6707NSb $foaUserSession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6575NMx(Context context, InterfaceC6707NSb interfaceC6707NSb, String str) {
        super(1);
        this.$context = context;
        this.$foaUserSession = interfaceC6707NSb;
        this.$callId = str;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int recommendedTimeoutMillis;
        AccessibilityManager accessibilityManager;
        C5314MmH c5314MmH = (C5314MmH) obj;
        csz.A0n(c5314MmH);
        c5314MmH.A03 = this.$context.getString(2132029615);
        c5314MmH.A02 = this.$context.getString(2132029614);
        Context context = this.$context;
        if (Build.VERSION.SDK_INT >= 29) {
            Object systemService = context.getSystemService("accessibility");
            if (!(systemService instanceof AccessibilityManager) || (accessibilityManager = (AccessibilityManager) systemService) == null) {
                recommendedTimeoutMillis = 6000;
            } else {
                recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(6000, 6);
            }
        } else {
            recommendedTimeoutMillis = 6000;
        }
        N08 n08 = new N08();
        n08.A00 = recommendedTimeoutMillis;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5314MmH.A01 = n08;
        c5314MmH.A06 = new C6553NMb(this.$context, this.$foaUserSession, this.$callId, 2);
        return Unit.INSTANCE;
    }
}
