package X;

import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.Klj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0592Klj extends Vuw implements Function1 {
    public final /* synthetic */ InterfaceC0694Ko7 $callback;
    public final /* synthetic */ JLZ $deIdentifiedRequestParams;
    public final /* synthetic */ CoroutineExceptionHandler $exceptionHandler;
    public final /* synthetic */ String $oprfRequest;
    public final /* synthetic */ Integer $serverPayloadRequestForTee;
    public final /* synthetic */ String $teeQuery;
    public final /* synthetic */ Number $timeIntervalSinceLastRulesetSync;
    public final /* synthetic */ String $url;
    public final /* synthetic */ Object $urlLookUpRequest;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0592Klj(JLZ jlz, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, InterfaceC0694Ko7 interfaceC0694Ko7, Integer num, Number number, Object obj, String str, String str2, String str3, CoroutineExceptionHandler coroutineExceptionHandler) {
        super(1);
        this.this$0 = advancedSafeBrowsingUrlSyncHandler;
        this.$exceptionHandler = coroutineExceptionHandler;
        this.$url = str;
        this.$urlLookUpRequest = obj;
        this.$oprfRequest = str2;
        this.$teeQuery = str3;
        this.$timeIntervalSinceLastRulesetSync = number;
        this.$callback = interfaceC0694Ko7;
        this.$serverPayloadRequestForTee = num;
        this.$deIdentifiedRequestParams = jlz;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0u = ANR.A0u(obj);
        5zU viewModelScope = ViewModelKt.getViewModelScope(this.this$0);
        4sK r0 = 1Et.A02(1EX.A00(), this.$exceptionHandler);
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.this$0;
        String str = this.$url;
        Object obj2 = this.$urlLookUpRequest;
        String str2 = this.$oprfRequest;
        String str3 = this.$teeQuery;
        1G9.A06(r0, new C0421Kei(this.$callback, this.$serverPayloadRequestForTee, this.$timeIntervalSinceLastRulesetSync, advancedSafeBrowsingUrlSyncHandler, this.$deIdentifiedRequestParams, obj2, str, str3, strA0u, str2, null, 0), viewModelScope);
        return Unit.INSTANCE;
    }
}
