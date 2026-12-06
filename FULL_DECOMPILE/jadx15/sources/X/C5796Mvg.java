package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mvg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5796Mvg implements Hm2 {
    public final int $t;
    public final Object A00;

    public C5796Mvg(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void FAv(int i) {
        Function1 function1;
        Object objValueOf;
        switch (this.$t) {
            case 0:
                C3871M1d c3871M1d = (C3871M1d) this.A00;
                boolean zA1Y = 18k.A1Y(1B2.A06(), 72340542189869551L);
                if (i != 0 ? !zA1Y : zA1Y) {
                    c3871M1d.A04.setVisibility(8);
                    LithoView lithoView = c3871M1d.A05;
                    if (lithoView != null) {
                        lithoView.setVisibility(0);
                    }
                    MV2.A00(c3871M1d.A02, "msgr_games_discovery_horizon_tab");
                    return;
                }
                c3871M1d.A04.setVisibility(0);
                LithoView lithoView2 = c3871M1d.A05;
                if (lithoView2 != null) {
                    lithoView2.setVisibility(8);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
            default:
                function1 = (Function1) this.A00;
                objValueOf = Integer.valueOf(i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3629LwB c3629LwB = (C3629LwB) this.A00;
                1Rt r0 = C3629LwB.A0C;
                function1 = c3629LwB.A07;
                objValueOf = MD9.A00.get(i);
                break;
        }
        function1.invoke(objValueOf);
    }
}
