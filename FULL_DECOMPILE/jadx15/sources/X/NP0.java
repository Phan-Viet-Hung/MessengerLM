package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerState;
import app.hushmessenger.extension.TonePalette;
import com.meta.hatch.model.HatchAttachmentFile;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP0 extends Vuw implements fum {
    public final int $t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP0(Object obj, int i, Object obj2, int i2, int i3, int i4) {
        super(2);
        this.$t = i4;
        this.A04 = obj2;
        this.A02 = i;
        this.A03 = obj;
        this.A00 = i2;
        this.A01 = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                Dhg.A1I(obj2);
                Eoy.A00((PagerState) this.A04, (0T5) obj, (YhE) this.A03, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Dhg.A1I(obj2);
                EyX.A02((0T5) obj, (YhE) this.A03, (FFW) this.A04, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Dhg.A1I(obj2);
                ExB.A00((0T5) obj, (YhE) this.A03, (HatchAttachmentFile) this.A04, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            case 3:
                Dhg.A1I(obj2);
                EpY.A00((PagerState) this.A04, (0T5) obj, (YhE) this.A03, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            case 4:
                Dhg.A1I(obj2);
                ExY.A00((LazyListState) this.A04, (0T5) obj, (Function0) this.A03, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            case 5:
                Dhg.A1I(obj2);
                EzM.A0C((0T5) obj, (YhE) this.A03, (Function1) this.A04, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            case 6:
                Dhg.A1I(obj2);
                EzV.A05((0T5) obj, (YhE) this.A03, (Function0) this.A04, this.A02, EoJ.A01(this.A00 | 1), this.A01);
                break;
            default:
                1xS r2 = (1xS) obj2;
                boolean zA1S = 18m.A1S(obj, r2);
                MQ9 mq9 = (MQ9) r2.A01;
                int i = r2.A00;
                Object obj3 = this.A04;
                int i2 = this.A02;
                boolean z = i2 == zA1S || (i2 == 3 && i == 0);
                Drawable drawable = (Drawable) this.A03;
                int i3 = this.A00;
                int i4 = this.A01;
                int i5 = i4;
                if (z) {
                    i5 = i3;
                }
                Fqo fqoA04 = 8f3.A04(mq9.A09, (java.util.Map) null);
                20X r0 = 1Rt.A02;
                1Rt r35 = Fv5.A0K(drawable, 2QL.A02(2QL.A06(r0)));
                ArrayList arrayListA0z = 001.A0z();
                String str = mq9.A08;
                MGV mgv = MGV.A09;
                MGY mgy = MGY.A2X;
                long jA0G = 2J6.A0G();
                arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0X(r0, jA0G), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 4, 0, 0, false, false, false, false));
                return new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), Fv5.A0P(Fv6.A0K(r0, i4), i5), C6206N6k.A00, null, null, null, null, C6568NMq.A01(mq9, obj3, 75), null, C6568NMq.A01(mq9, obj3, 76), null, 150, jA0G, zA1S, zA1S, false);
        }
        return Unit.INSTANCE;
    }
}
