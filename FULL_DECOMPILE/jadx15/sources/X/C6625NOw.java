package X;

import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NOw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6625NOw extends Vuw implements fum {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6625NOw(int i, long j, Object obj, Object obj2) {
        super(2);
        this.$t = i;
        this.A00 = j;
        this.A02 = obj;
        this.A01 = obj2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        switch (this.$t) {
            case 0:
                0TC r9 = (0T5) obj;
                if ((001.A00(obj2) & 3) == 2 && r9.D45()) {
                    r9.Fug();
                } else {
                    EQ4.A00(r9, ((3ki) XQu.A01(EUr.A00, 0TC.A0A(r9))).A09, XYn.A00(r9, new DiF(this.A02, this.A01, 0), 1327513942), 384, this.A00);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                7LK r7 = (7LK) this.A02;
                long j = this.A00;
                List listA1O = QJa.A00;
                synchronized (r7) {
                    Set set = r7.A05;
                    if (set.remove(Long.valueOf(j))) {
                        r7.A00++;
                        if (set.isEmpty()) {
                            List list = r7.A04;
                            listA1O = QJb.A1O(list);
                            list.clear();
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                }
                Iterator it = listA1O.iterator();
                while (it.hasNext()) {
                    4HW.A1R(it.next());
                }
                if (z) {
                    ((fum) this.A01).invoke(obj, obj2);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                XPh xPh = (XPh) obj;
                csz.A0n(xPh);
                xPh.A01();
                ((Function1) this.A01).invoke(Long.valueOf((long) (Dhg.A00(Float.intBitsToFloat((int) (xPh.A04 >> 32)), (int) (((Yj3) this.A02).A00 >> 32)) * this.A00)));
                break;
            default:
                Gx3 gx3 = (Gx3) obj2;
                boolean zA1S = 18m.A1S(obj, gx3);
                NRO nro = gx3.A01;
                1Rt r3 = (1Rt) 001.A0W((java.util.Map) this.A01, gx3.A00);
                long j2 = this.A00;
                Fqo fqoA04 = nro instanceof N3T ? 8f3.A04(((N3T) nro).A00.A02, (java.util.Map) null) : null;
                20X r6 = 1Rt.A02;
                1Rt r25 = 2H1.A08(r6, 100.0f).A00(r3);
                2JS r30 = 2JS.A04;
                2JR r31 = 2JR.A03;
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, null, Fv5.A0T(2QL.A05(2H1.A0G(r6, Fv5.A0t())), 100.0f), fqoA04 != null ? C6206N6k.A00 : C6205N6j.A00, null, null, null, 400, null, null, null, C6613NOk.A04(nro, 125), 150, j2, zA1S, false, false));
                return new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0z, false);
        }
        return Unit.INSTANCE;
    }
}
