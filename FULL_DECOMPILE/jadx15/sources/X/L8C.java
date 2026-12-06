package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8C extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8C(int i, long j, Object obj, Object obj2) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                if (((AtomicLong) this.A02).get() == this.A00) {
                    ANR.A1M(this.A01, obj);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Function1 function1 = (Function1) obj;
                csz.A0n(function1);
                if (!AtS.A00(((OnThreadOpened) this.A01).A01)) {
                    function1.invoke((Object) null);
                } else {
                    ((Gjj) 18k.A0n(((AtS) this.A02).A01)).A00(new NdF(function1, 25), 50, this.A00);
                }
                break;
            default:
                String str = (String) obj;
                csz.A0q(str, 0);
                Context context = (Context) this.A01;
                AxE axE = (AxE) this.A02;
                FragmentActivity fragmentActivityRequireActivity = axE.A01.requireActivity();
                FbUserSession fbUserSession = axE.A00;
                String strValueOf = String.valueOf(this.A00);
                C5164Mi3 c5164Mi3 = new C5164Mi3(0.0f, 1983, true, false);
                MUO.A00(context, fragmentActivityRequireActivity, new N51(4), new M9G(fbUserSession, null, new C5175MiF(4Sn.A00(axE.A02), MCN.XMA, c5164Mi3, strValueOf, null, null, str, null, 1038971, false, false, false)));
                break;
        }
        return Unit.INSTANCE;
    }
}
