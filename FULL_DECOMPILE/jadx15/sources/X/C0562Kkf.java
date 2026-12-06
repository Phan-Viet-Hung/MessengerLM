package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.analytics.ttrc.surface.threadsettings.event.ThreadSettingsRowRenderEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadsettings.event.ThreadSettingsRowRenderStart;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kkf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0562Kkf extends ct3 implements Function3 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0562Kkf(Object obj, int i) {
        Class<gm8> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = IxQ.class;
                str = "onRowRenderStart(Ljava/lang/String;Lcom/facebook/messaging/threadsettings/interfaces/ThreadSettingViewType;I)V";
                i2 = 0;
                i3 = 3;
                str2 = "onRowRenderStart";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = IxQ.class;
                str = "onRowRenderComplete(Ljava/lang/String;Lcom/facebook/messaging/threadsettings/interfaces/ThreadSettingViewType;I)V";
                i2 = 0;
                i3 = 3;
                str2 = "onRowRenderComplete";
                break;
            default:
                cls = gm8.class;
                str = "fetchFromServer(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V";
                i2 = 0;
                i3 = 3;
                str2 = "fetchFromServer";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        5mG r4;
        ThreadSettingsRowRenderStart threadSettingsRowRenderEnd;
        switch (this.$t) {
            case 0:
                ((Number) obj3).intValue();
                csz.A0n(obj);
                IxQ ixQ = (IxQ) ((ct1) this).receiver;
                r4 = 1KK.A00(ixQ.A01);
                int i = ixQ.A00;
                threadSettingsRowRenderEnd = new ThreadSettingsRowRenderStart("thread_settings/row_render", "_start");
                threadSettingsRowRenderEnd.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4.FOQ(threadSettingsRowRenderEnd);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((Number) obj3).intValue();
                csz.A0n(obj);
                IxQ ixQ2 = (IxQ) ((ct1) this).receiver;
                r4 = 1KK.A00(ixQ2.A01);
                int i2 = ixQ2.A00;
                threadSettingsRowRenderEnd = new ThreadSettingsRowRenderEnd("thread_settings/row_render", "_end");
                ((ThreadSettingsRowRenderEnd) threadSettingsRowRenderEnd).A00 = i2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4.FOQ(threadSettingsRowRenderEnd);
                break;
            default:
                String str = (String) obj;
                int iA00 = HqD.A00(str, obj2, obj3);
                gm8 gm8Var = (gm8) ((ct1) this).receiver;
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A06(4HV.A00(25), str);
                1ck r7 = 7Bu.A0K(graphQlQueryParamSetA0Q, new 1cj(IkH.class, "HorizonChallengeRankingQuery", (String) null, "fbandroid", KkX.A00, 1962630888, 0, 3470437379L, 3470437379L, false));
                r7.A0H(false);
                r7.A0C(60);
                ((3D3) r7).A01 = iA00;
                5tF r6 = (5tF) 1DJ.A04(gm8Var.A00, 65620);
                Executor executorA1B = 7Br.A1B(16417);
                r6.Ank(new KGf(obj3, 13), new KGh(gm8Var, obj2, 9), r7, executorA1B);
                break;
        }
        return Unit.INSTANCE;
    }
}
