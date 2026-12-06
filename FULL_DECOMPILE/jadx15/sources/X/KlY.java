package X;

import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlY extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlY(Object obj, Object obj2, Object obj3, String str, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A03 = str;
        this.A01 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                fpi fpiVar = (fpi) this.A00;
                if (fpiVar != null) {
                    fpiVar.AUs(this.A03);
                }
                2Ec r3 = Fv6.A0E(((Jro) this.A02).A01);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A01;
                Jnk jnk = new Jnk();
                jnk.A06 = false;
                jnk.A05 = true;
                HqB.A0t(mutableLiveData, r3, jnk);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (!001.A1V(obj)) {
                    ((Function1) this.A01).invoke(this.A03);
                } else {
                    0YG r1 = (0YG) this.A00;
                    if (r1.A1W() || r1.A0B) {
                        ((Function1) this.A01).invoke(this.A03);
                    } else {
                        fum fumVar = (fum) this.A02;
                        String str = this.A03;
                        fumVar.invoke(str, new C0575Kks(str, this.A01, 5));
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String strA0u = ANR.A0u(obj);
                try {
                    625 r4 = (625) this.A02;
                    98l r5 = 625.A01(r4).A0U((Number) null, 625.A02(r4).A03((ThreadKey) this.A01), strA0u);
                    r5.A01(new KUL((77L) this.A00, r4, this.A03, 21));
                    return r5;
                } catch (Exception e) {
                    625.A07((77L) this.A00, (625) this.A02, e, this.A03, (AtomicBoolean) null);
                    return Unit.INSTANCE;
                }
            default:
                Dhg.A1L(this.A03, this.A01, (Function3) this.A00, ((Ivf) this.A02).A00);
                break;
        }
        return Unit.INSTANCE;
    }
}
