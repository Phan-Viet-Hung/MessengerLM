package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO9 implements InterfaceC0674Knn {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KO9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0674Knn
    public final void EtP(Object obj, View view) {
        switch (this.$t) {
            case 0:
                csz.A0o(obj);
                if (obj instanceof 5gb) {
                    51b r1 = (51b) ANS.A0j(this.A00);
                    5jn r2 = 18m.A0K().edit();
                    r2.FOt(r1.A00, ((5gb) obj).value);
                    r2.commit();
                    Fv3.A1Y(this.A01, obj);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0o(obj);
                ((2Vu) this.A01).A04(Km1.A04(obj, 90));
                ((Jgc) this.A00).A00.A0A = (String) obj;
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(obj, 1);
                Jgs jgs = (Jgs) this.A01;
                int iA00 = 001.A00(obj);
                int i = ((Io6) this.A00).A00;
                I0f i0f = jgs.A00;
                MigColorScheme migColorSchemeA0W = ANS.A0W(i0f.A0D);
                Context contextRequireContext = i0f.requireContext();
                String str = i0f.A07;
                if (str == null) {
                    throw 001.A0Q("groupId shouldn't be null");
                }
                LithoView lithoViewA0K = Fv8.A0K(i0f);
                2Qm r8 = 2Qk.A04(lithoViewA0K.A0B, 0);
                r8.A2T(contextRequireContext.getString(2132021275));
                r8.A2U(true);
                r8.A1z(true);
                r8.A2S(migColorSchemeA0W);
                r8.A27();
                r8.A2A();
                2QH r9 = 2QH.A06;
                r8.A0o(ANR.A01(r9) + ANR.A01(2QH.A09));
                2J8 r4 = 2J8.A06;
                float fA01 = ANR.A01(r9);
                2QH r6 = 2QH.A07;
                r8.A1Z(r4, fA01 + ANR.A01(r6));
                r8.A1Z(2J8.A07, ANR.A01(r9) + ANR.A01(r6));
                r8.A0B();
                lithoViewA0K.A12(r8.A01);
                Context contextRequireContext2 = i0f.requireContext();
                if (migColorSchemeA0W == null) {
                    throw 001.A0P();
                }
                HvU hvUA00 = HvU.A00(contextRequireContext2, migColorSchemeA0W);
                ((Vv3) hvUA00).A00.A0C = lithoViewA0K;
                hvUA00.A03(2132021274);
                hvUA00.A0J(new K6q(i0f, str, iA00, i, 0), contextRequireContext.getString(2132021276));
                hvUA00.A0H(new K6q(i0f, str, i, iA00, 1), contextRequireContext.getString(2132021273));
                Fv4.A12(hvUA00);
                return;
            case 3:
                csz.A0o(obj);
                Fv3.A1Y(this.A00, obj);
                IvA ivA = (IvA) this.A01;
                Function1 function1 = ivA.A02.A00;
                if (function1 != null) {
                    function1.invoke(obj);
                }
                ivA.A04.invoke();
                return;
            default:
                csz.A0n(view);
                csz.A0o(obj);
                JVV jvv = (JVV) this.A01;
                jvv.A01.A00((FbUserSession) this.A00, 001.A00(obj), jvv.A00);
                return;
        }
    }
}
