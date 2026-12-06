package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.ttrc.surface.threadsettings.event.ThreadSettingsRenderStart;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWR implements fko {
    public final int $t;
    public final Object A00;

    public KWR(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void Es8(Object obj) throws 0S4 {
        boolean zA1Y;
        boolean zA1Y2;
        Yoq yoq;
        if (this.$t == 0) {
            HtL htL = (HtL) this.A00;
            Object obj2 = null;
            if (obj != null) {
                JPC jpc = htL.A00;
                Boolean bool = jpc.A01;
                if (bool != null) {
                    zA1Y = bool.booleanValue();
                } else {
                    zA1Y = 18k.A1Y(1B2.A06(), 72345163573774458L);
                    jpc.A01 = Boolean.valueOf(zA1Y);
                }
                if (zA1Y) {
                    Boolean bool2 = jpc.A02;
                    if (bool2 != null) {
                        zA1Y2 = bool2.booleanValue();
                    } else {
                        zA1Y2 = 18k.A1Y(1B2.A06(), 72345163573577848L);
                        jpc.A02 = Boolean.valueOf(zA1Y2);
                    }
                    if (zA1Y2) {
                        yoq = htL.A03;
                        if (obj instanceof 4tE) {
                            obj2 = obj;
                        }
                    }
                }
                HtL.A00(htL);
                return;
            }
            yoq = htL.A03;
            yoq.Fpa(obj2);
            return;
        }
        K38 k38 = (K38) obj;
        csz.A0q(k38, 0);
        HtI htI = (HtI) this.A00;
        int i = HtI.A0S;
        FbUserSession fbUserSession = htI.A01;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        5mG r4 = 1KK.A00(fbUserSession);
        int iA03 = 18l.A03(HqB.A0Q(htI.A0M));
        ThreadSettingsRenderStart threadSettingsRenderStart = new ThreadSettingsRenderStart("thread_settings/render_start");
        threadSettingsRenderStart.A00 = iA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r4.FOQ(threadSettingsRenderStart);
        6jE r6 = (6jE) 19I.A0F(htI.A0G);
        List list = k38.A01;
        6jE.A00(r6).markerAnnotate(554175916, 18j.A00(458), list.size());
        6jE.A00(r6).markerPoint(554175916, Nc0.A00(546));
        Joa joa = htI.A0A;
        if (joa == null) {
            csz.A0x("renderer");
            throw 0S4.createAndThrow();
        }
        FbUserSession fbUserSession2 = htI.A01;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        LithoView lithoView = joa.A07;
        List<JPE> list2 = k38.A02;
        ArrayList arrayListA02 = 39B.A02(list2);
        for (JPE jpe : list2) {
            int i2 = 4zs.A00;
            1i4 r9 = jpe.A01;
            1zw r7 = 1zw.A07;
            MigColorScheme migColorSchemeA0W = ANS.A0W(joa.A04);
            String str = jpe.A02;
            View.OnClickListener onClickListener = jpe.A00;
            csz.A0q(r9, 0);
            csz.A0f(migColorSchemeA0W);
            J5r j5r = new J5r();
            j5r.A01 = r9;
            j5r.A02 = r7;
            j5r.A04 = migColorSchemeA0W;
            j5r.A05 = str;
            j5r.A00 = onClickListener;
            j5r.A03 = ANR.A0R();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(j5r);
        }
        ArrayList arrayListA11 = 001.A11(arrayListA02);
        if (!k38.A00.isEmpty()) {
            19I.A0H(joa.A05);
            arrayListA11.add(Jxj.A00(joa.A01, fbUserSession2, new C0045KOy(k38, 0), new C0046KOz(fbUserSession2, joa), (ImmutableList) null, 0, false));
        }
        ImmutableList immutableListA0c = HqA.A0c(list);
        2rM r13 = joa.A08.A01;
        MigColorScheme migColorSchemeA0W2 = ANS.A0W(joa.A04);
        InterfaceC0806Kpw interfaceC0806Kpw = joa.A0A;
        int i3 = joa.A00;
        1Jx r5 = joa.A06;
        fum fumVar = k38.A04;
        Function0 function0 = k38.A03;
        fum fumVar2 = function0 != null ? (fum) function0.invoke() : null;
        csz.A0n(fbUserSession2);
        18m.A19(immutableListA0c, r13, migColorSchemeA0W2);
        csz.A0i(interfaceC0806Kpw);
        IxQ ixQ = new IxQ();
        ixQ.A01 = fbUserSession2;
        ixQ.A08 = arrayListA11;
        ixQ.A06 = immutableListA0c;
        ixQ.A05 = r13;
        ixQ.A03 = migColorSchemeA0W2;
        ixQ.A04 = interfaceC0806Kpw;
        ixQ.A00 = i3;
        ixQ.A07 = null;
        ixQ.A0B = false;
        ixQ.A02 = r5;
        ixQ.A0A = fumVar;
        ixQ.A09 = fumVar2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A12(ixQ);
        htI.A0B = true;
        HtI.A04(htI);
    }
}
