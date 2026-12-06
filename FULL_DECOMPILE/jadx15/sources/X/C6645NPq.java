package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.sidechat.service.MetaAISidechatNullStateNetworkService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6645NPq extends Vuw implements 1X5 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6645NPq(Object obj, int i) {
        super(6);
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        switch (this.$t) {
            case 0:
                FbUserSessionImpl fbUserSessionImpl = (FbUserSession) obj;
                ThreadKey threadKey = (ThreadKey) obj4;
                Function1 function1 = (Function1) obj6;
                csz.A0q(fbUserSessionImpl, 0);
                csz.A0h(obj5);
                csz.A0i(function1);
                19I.A0H(((Y0b) this.A00).A00);
                Long lA1S = Skh.A1S(1y8.A06(fbUserSessionImpl));
                if (threadKey == null || lA1S == null) {
                    function1.invoke(001.A0Q(002.A0J(lA1S, ", metaAiBotId=", 001.A0t(threadKey, "Failed to create Meta AI side chat thread: contextualThreadKey="))));
                } else {
                    ((Gjf) 1DJ.A06(fbUserSessionImpl, 99754)).A00(Arrays.asList(lA1S, 18l.A0Z(fbUserSessionImpl.A00)), threadKey.A13()).A9g(new C5798Mvi(new NcQ(function1, obj5, 2), 3));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                FbUserSession fbUserSession = (FbUserSession) obj;
                ThreadKey threadKey2 = (ThreadKey) obj4;
                Function1 function2 = (Function1) obj5;
                Function1 function3 = (Function1) obj6;
                csz.A0n(fbUserSession);
                csz.A0h(function2);
                csz.A0i(function3);
                Y0b y0b = (Y0b) this.A00;
                if (Y0b.A00(y0b).A01()) {
                    function2.invoke((Object) null);
                } else if (obj2 == null || threadKey2 == null) {
                    function3.invoke(001.A0Q("Failed to trigger null state nudge: context or contextual threadKey null"));
                } else {
                    5tF r4 = 1dJ.A00(fbUserSession);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA10 = 4HW.A10(threadKey2);
                    BBj bBj = (BBj) 1DJ.A06(fbUserSession, 99556);
                    1dx r3 = MetaAISidechatNullStateNetworkService.A00(strA10, (String) bBj.A04.getOrDefault(4HW.A10(threadKey2), null), null, null, Y0b.A00(y0b).A04(fbUserSession));
                    r4.Ank(new C5640MtA(function3, 1), new C5648MtI(function2, 2), r3, 1Ip.A01);
                }
                break;
            default:
                2Ae r8 = (2Ae) obj;
                5Du r9 = (5Du) obj2;
                1Jx r7 = (1Jx) obj3;
                BFb bFb = (BFb) obj4;
                int iA00 = 001.A00(obj5);
                List list = (List) obj6;
                18n.A1B(r8, r9, r7, bFb);
                csz.A0i(list);
                return ((5Gl) this.A00).Afv(r7, r8, r9, bFb, list, iA00);
        }
        return Unit.INSTANCE;
    }
}
