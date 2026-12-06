package X;

import androidx.lifecycle.FlowLiveDataConversions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepositoryKt;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class C0561Kke extends ct3 implements fum {
    public static final C0561Kke A00 = new C0561Kke();

    public C0561Kke() {
        super(2, MetaAiFolderGraphQLRepositoryKt.class, "folderIdForThreadFromSptk", "folderIdForThreadFromSptk(Lcom/facebook/auth/usersession/FbUserSession;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        String str = (String) obj2;
        csz.A0n(fbUserSession);
        csz.A0o(str);
        Long lA1S = Skh.A1S(str);
        if (lA1S == null) {
            return new 39e((Object) null);
        }
        Scg scgAsFlow = FlowLiveDataConversions.asFlow(HqD.A0E(fbUserSession, ThreadKey.A0F(lA1S.longValue())));
        csz.A0n(scgAsFlow);
        return HqB.A0k(new fvC(new KdR(scgAsFlow, 1), 9));
    }
}
