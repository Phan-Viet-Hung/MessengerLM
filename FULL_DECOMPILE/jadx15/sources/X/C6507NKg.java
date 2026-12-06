package X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NKg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6507NKg extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6507NKg(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Application applicationA00;
        Object obj;
        switch (this.$t) {
            case 0:
                return 18m.A0E().A0K((Fragment) this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                190.A03(82242);
                4xl r1 = (4xl) this.A00;
                FragmentActivity activity = r1.getActivity();
                if (activity == null || (applicationA00 = activity.getApplication()) == null) {
                    applicationA00 = 0ZN.A00();
                }
                FbUserSession fbUserSessionA0E = Fv3.A0E(r1.A06);
                MigColorScheme migColorSchemeA0W = ANS.A0W(r1.A03);
                csz.A0o(fbUserSessionA0E);
                C1748LDc c1748LDc = new C1748LDc(applicationA00);
                c1748LDc.A00 = applicationA00;
                c1748LDc.A01 = fbUserSessionA0E;
                c1748LDc.A02 = migColorSchemeA0W;
                obj = c1748LDc;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C5985Mym c5985Mym = (C5985Mym) this.A00;
                int i = C5985Mym.A0l;
                391 r2 = c5985Mym.A08;
                csz.A0o(r2);
                return r2.A01(131292);
            case 3:
                C5985Mym c5985Mym2 = (C5985Mym) this.A00;
                int i2 = C5985Mym.A0l;
                if (!c5985Mym2.A0J.A0B) {
                    return null;
                }
                Context context = c5985Mym2.A00;
                csz.A0q(context, 1);
                return 1FV.A01(context, 100353);
            case 4:
                C5985Mym c5985Mym3 = (C5985Mym) this.A00;
                int i3 = C5985Mym.A0l;
                return new 1wq(c5985Mym3.A00, false);
            case 5:
                C5985Mym c5985Mym4 = (C5985Mym) this.A00;
                int i4 = C5985Mym.A0l;
                FbUserSession fbUserSession = c5985Mym4.A06;
                38y r3 = c5985Mym4.A07;
                C6610NOh c6610NOhA03 = C6610NOh.A03(c5985Mym4, 165);
                C1629L7w c1629L7wA03 = C1629L7w.A03(fbUserSession, 10);
                csz.A0n(fbUserSession);
                csz.A0o(r3);
                ML5 ml5 = new ML5();
                ml5.A01 = fbUserSession;
                ml5.A00 = r3;
                ml5.A02 = c1629L7wA03;
                ml5.A03 = c6610NOhA03;
                obj = ml5;
                break;
            case 6:
                C5985Mym c5985Mym5 = (C5985Mym) this.A00;
                int i5 = C5985Mym.A0l;
                return new H86(c5985Mym5.A06, C1629L7w.A03(c5985Mym5, 18), LifecycleOwnerKt.getLifecycleScope(c5985Mym5.A07));
            case 7:
                C5984Myl c5984Myl = (C5984Myl) this.A00;
                int i6 = C5984Myl.A0a;
                391 r4 = c5984Myl.A06;
                csz.A0o(r4);
                return r4.A01(131292);
            case 8:
                C5984Myl c5984Myl2 = (C5984Myl) this.A00;
                int i7 = C5984Myl.A0a;
                if (!c5984Myl2.A0E.A0B) {
                    return null;
                }
                Context context2 = c5984Myl2.A00;
                csz.A0q(context2, 1);
                return 1FV.A01(context2, 100353);
            case 9:
                C5984Myl c5984Myl3 = (C5984Myl) this.A00;
                int i8 = C5984Myl.A0a;
                return new 1wq(c5984Myl3.A00, false);
            default:
                return MYL.A00(((AiBotThreadNullStateCreator) this.A00).A04);
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj;
    }
}
