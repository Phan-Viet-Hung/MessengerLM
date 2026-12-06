package X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLW extends Vuw implements Function0 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLW(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.$t = i;
        this.A05 = obj4;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A04 = obj5;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Object next;
        RecyclerView recyclerViewA00;
        long jA04;
        float f;
        if (this.$t == 0) {
            An7.A00(CZP.A03, (An7) this.A05, (1BH) this.A04, (1BH) this.A03, (AtomicReference) this.A02, (Function1) this.A01, this.A00);
            return Unit.INSTANCE;
        }
        MusicData musicData = ((TkS) this.A05).A06;
        List listA0L = 18r.A0L(new Long[]{musicData.A02, musicData.A03, musicData.A04});
        float fA01 = AbstractC1600L6t.A01(2ZT.A01((2Gk) this.A03, 2132410380));
        C4695Ma2 c4695Ma2 = (C4695Ma2) this.A04;
        long j = this.A00;
        Iterator it = listA0L.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jA04 = 001.A04(next);
            f = c4695Ma2.A04;
        } while (ANR.A00(j * f, jA04 * f) >= fA01);
        Number number = (Number) next;
        if (number != null) {
            Number number2 = (Number) Fv3.A0w(this.A02);
            long jLongValue = number.longValue();
            if ((number2 == null || number2.longValue() != jLongValue) && (recyclerViewA00 = ((62i) this.A01).A00()) != null) {
                AbstractC5180MiP.A01(recyclerViewA00, 3);
            }
        }
        Fv3.A1Y(this.A02, number);
        return null;
    }
}
