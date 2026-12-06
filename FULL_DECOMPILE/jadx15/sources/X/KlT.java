package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlT extends Vuw implements Function1 {
    public final /* synthetic */ 2Vu $isExpanded;
    public final /* synthetic */ String $postId;
    public final /* synthetic */ List $quickReplyItems;
    public final /* synthetic */ 65P $this_renderTray;
    public final /* synthetic */ 4xE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlT(65P r2, 2Vu r3, 4xE r4, String str, List list) {
        super(1);
        this.this$0 = r4;
        this.$postId = str;
        this.$this_renderTray = r2;
        this.$isExpanded = r3;
        this.$quickReplyItems = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        csz.A0q(obj, 0);
        JMt jMt = (JMt) 1DJ.A06(this.this$0.A00, 115671);
        String str = this.$postId;
        csz.A0q(str, 0);
        String str2 = jMt.A00.A02;
        1bk r5 = new 1bk(192);
        r5.A0F("feature_name", "POST_ID");
        r5.A0F("feature_value", str);
        1bk r6 = new 1bk((Boolean) null, str2, (String) null, (String) null, (String) null, Collections.singletonList(r5), (DefaultConstructorMarker) null, 60, 168);
        r6.A0F(18j.A00(821), "TIMELINE");
        5tF r3 = (5tF) jMt.A01.DRE();
        csz.A0a(r3);
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        graphQlQueryParamSetA0Q.A01(r6, "input");
        1dx r0 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(ISx.class, "SocialCuesHideMemoryMutation", (String) null, "input", "fbandroid", Kj7.A00, -636029226, 64, 644439649L, 644439649L, false));
        1Ip r4 = 1Ip.A01;
        2OD r7 = 2FM.A03(C0253KXd.A00, 34p.A01(r3, r0, r4), r4);
        4xE r8 = this.this$0;
        65P r9 = this.$this_renderTray;
        1JE.A0G(new 6wc(this.$isExpanded, obj, this.$quickReplyItems, r8, r9, this.$postId, 1), r7, Fv3.A05(r9).getMainExecutor());
        return Unit.INSTANCE;
    }
}
