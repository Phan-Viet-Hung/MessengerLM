package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWE implements InterfaceC0709KoM {
    public final Context A00;
    public final FbUserSession A01;
    public final 19I A02;
    public final 19I A03;
    public final 19I A04;
    public final MigColorScheme A05;
    public final Function0 A06;
    public final boolean A07;
    public final boolean A08;

    public /* synthetic */ KWE(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme, int i, boolean z, boolean z2) {
        z2 = (i & 16) != 0 ? false : z2;
        HqO hqOA0G = HqO.A0G(fbUserSession, 60);
        csz.A0f(migColorScheme);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = migColorScheme;
        this.A07 = z;
        this.A08 = z2;
        this.A06 = hqOA0G;
        this.A03 = HqA.A0D();
        this.A02 = 1DJ.A01(fbUserSession, 65755);
        this.A04 = 19H.A00(98895);
    }

    public static final ThreadThemeInfo A00(ISU isu, KWE kwe) {
        String cachedNullableStringDef = isu.getCachedNullableStringDef(549259248, 4HV.A00(206), "UNSET_OR_UNRECOGNIZED_ENUM_VALUE", GraphQLStringDefUtil.A00());
        if (!kwe.A07 && ("AI_GENERATED_THEME".equals(cachedNullableStringDef) || "AI_SCROLLABLE_THEME".equals(cachedNullableStringDef))) {
            return null;
        }
        CompositeThreadThemeInfo compositeThreadThemeInfoA00 = 3l8.A00(isu);
        ThreadThemeInfo threadThemeInfo = compositeThreadThemeInfoA00.A00;
        if (threadThemeInfo == null) {
            return compositeThreadThemeInfoA00.A00();
        }
        1cf r2 = new 1cf();
        ThreadThemeInfo threadThemeInfoA00 = compositeThreadThemeInfoA00.A00();
        csz.A0a(threadThemeInfoA00);
        r2.A01 = threadThemeInfoA00;
        r2.A00 = threadThemeInfo;
        return (ThreadThemeInfo) kwe.A05.FZH(r2.A00());
    }

    public static final 5E3 A01(ThreadKey threadKey, KWE kwe, String str, long j) {
        long jA0J;
        0MK r8 = HqA.A09(kwe.A04);
        if (!18k.A1Y(1B2.A09(), 36319540535507853L)) {
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            csz.A0q(str, 0);
            graphQlQueryParamSetA0Q.A06("thread_id", str);
            graphQlQueryParamSetA0Q.A04("is_e2ee", Boolean.valueOf(threadKey.A1G()));
            1ck r4 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(IYH.class, "MsgrThreadThemePickerQuery", (String) null, "fbandroid", KiB.A00, -2030240691, 0, 3878198049L, 3878198049L, false));
            if (18k.A1Y(7Br.A0j(r8), 36319540535245707L)) {
                r4.A0D(18k.A0J(7Br.A0j(r8), 36601015512077882L));
                r4.A0E(18k.A0J(7Br.A0j(r8), 36601015512143419L));
                r4.A0H(true);
                ((3D3) r4).A0G = true;
            }
            5tF r0 = (5tF) kwe.A06.invoke();
            1Ip r2 = 1Ip.A01;
            SettableFuture settableFutureA01 = 34p.A01(r0, r4, r2);
            SettableFuture settableFutureA05 = 68W.A05();
            1JE.A0G(new PnI(0, j, settableFutureA05, kwe), settableFutureA01, r2);
            return settableFutureA05;
        }
        boolean zA1Y = 18k.A1Y(7Br.A0j(r8), 36319540535245707L);
        long jA0J2 = 0;
        if (zA1Y) {
            jA0J = 18k.A0J(7Br.A0j(r8), 36601015512143419L);
            jA0J2 = 18k.A0J(7Br.A0j(r8), 36601015512274492L);
        } else {
            jA0J = 0;
        }
        1ck r5 = 7Br.A0O(7Br.A0Q(), new 1cj(IYM.class, "MsgrThreadThemesCatalogQuery", (String) null, "fbandroid", KiC.A00, -2143045471, 0, 4264843531L, 4264843531L, false));
        r5.A0D(jA0J2);
        r5.A0E(jA0J);
        r5.A0H(zA1Y);
        ((3D3) r5).A0G = zA1Y;
        ((3D3) r5).A01 = 2;
        GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
        Boolean boolValueOf = Boolean.valueOf(threadKey.A1G());
        csz.A0q(str, 0);
        072 r9 = 7Br.A0K(GraphQlCallInput.A02, str, "thread_id");
        072.A00(r9, boolValueOf, "is_e2ee");
        GraphQlQueryParamSet.A00(r9, graphQlQueryParamSetA0Q2, "input");
        1ck r6 = 7Br.A0O(graphQlQueryParamSetA0Q2, new 1cj(IYD.class, "MsgrThreadSpecificThemesQuery", (String) null, "fbandroid", KiA.A00, 1661104689, 0, 2570506905L, 2570506905L, false));
        ((3D3) r6).A03 = 0L;
        r6.A0E(jA0J);
        r6.A0H(zA1Y);
        ((3D3) r6).A0G = zA1Y;
        ((3D3) r6).A01 = 2;
        5tF r10 = (5tF) kwe.A06.invoke();
        1Ip r7 = 1Ip.A01;
        SettableFuture settableFutureA02 = 34p.A01(r10, r5, r7);
        Hrc hrc = new Hrc(kwe, 7);
        0MK r11 = kwe.A03.A00;
        2OD r12 = 2FM.A03(hrc, settableFutureA02, (Executor) r11.get());
        2OD r13 = 2FM.A03(new Hrc(kwe, 8), 34p.A01(r10, r6, r7), (Executor) r11.get());
        2Nr r14 = new 2Nr(ImmutableList.copyOf(new ListenableFuture[]{r12, r13}), new SOF(1, j, r12, kwe, r13), (Executor) r11.get(), true);
        1JE.A0G(HrE.A00(kwe, 43), r14, r7);
        return r14;
    }

    @Override // X.InterfaceC0709KoM
    public ListenableFuture Aon(FbUserSession fbUserSession, ThreadKey threadKey, long j) {
        if (threadKey == null) {
            return new JDX(001.A0Q("ThreadKey is null"));
        }
        if (!threadKey.A1G()) {
            return A01(threadKey, this, 4HW.A10(threadKey), j);
        }
        return 2FM.A01(new bri(0, j, fbUserSession, threadKey, this), JZv.A00(threadKey, (95k) 19I.A0F(this.A02)), 19I.A0G(this.A03));
    }
}
