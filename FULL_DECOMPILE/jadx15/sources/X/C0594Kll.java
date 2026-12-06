package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0594Kll extends Vuw implements Function1 {
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ PH8 $componentHelper;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 2Bn $impressionTracker;
    public final /* synthetic */ boolean $isConnectedToInternet;
    public final /* synthetic */ AtomicBoolean $isShowingLoadingShimmer;
    public final /* synthetic */ 1IX $listItemBuilder;
    public final /* synthetic */ String $query;
    public final /* synthetic */ AtomicInteger $searchResultCount;
    public final /* synthetic */ OdE $searchSurface;
    public final /* synthetic */ String $threadFbId;
    public final /* synthetic */ ThreadSummary $threadSummary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0594Kll(FbUserSession fbUserSession, OdE odE, 2Bn r4, ThreadSummary threadSummary, PH8 ph8, MigColorScheme migColorScheme, 1IX r8, String str, String str2, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, boolean z) {
        super(1);
        this.$fbUserSession = fbUserSession;
        this.$threadFbId = str;
        this.$query = str2;
        this.$threadSummary = threadSummary;
        this.$componentHelper = ph8;
        this.$colorScheme = migColorScheme;
        this.$isConnectedToInternet = z;
        this.$impressionTracker = r4;
        this.$listItemBuilder = r8;
        this.$searchSurface = odE;
        this.$searchResultCount = atomicInteger;
        this.$isShowingLoadingShimmer = atomicBoolean;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        2Ae r16 = (2Ae) obj;
        2CX r11 = new 2CX();
        Tni tni = new Tni();
        FbUserSession fbUserSession = this.$fbUserSession;
        tni.A03 = fbUserSession;
        String str = this.$threadFbId;
        String str2 = this.$query;
        tni.A05 = new KIO(str, str2);
        tni.A01 = 0L;
        ThreadSummary threadSummary = this.$threadSummary;
        PH8 ph8 = this.$componentHelper;
        MigColorScheme migColorScheme = this.$colorScheme;
        boolean z = this.$isConnectedToInternet;
        2Bn r5 = this.$impressionTracker;
        1IX r4 = this.$listItemBuilder;
        tni.A04 = new 2LP((1PS) null, (Function0) null, new C0595Klm(fbUserSession, r16, this.$searchSurface, r5, threadSummary, ph8, migColorScheme, r4, str2, str, this.$isShowingLoadingShimmer, this.$searchResultCount, z));
        ((3DI) tni).A01 = new 2LP((1PS) null, (Function0) null, new C0599Klq(2, r16, this.$fbUserSession, this.$searchResultCount, this.$isConnectedToInternet));
        r11.A01(tni);
        return r11;
    }
}
