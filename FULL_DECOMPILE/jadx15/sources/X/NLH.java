package X;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.DisplayMetrics;
import java.text.Format;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLH extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLH(Object obj, Object obj2, Object obj3, float f, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A04 = obj2;
        this.A02 = obj3;
        this.A01 = i;
        this.A00 = f;
        this.A03 = obj;
    }

    public final Object invoke() {
        if (this.$t != 0) {
            String strA0z = "".equals(((C3589LvW) this.A04).A03.A0D) ? "" : Fv5.A0z((Format) this.A02, this.A01);
            SpannableString spannableStringA0I = AbstractC1600L6t.A0I(strA0z);
            spannableStringA0I.setSpan(new AbsoluteSizeSpan(Dhg.A02(Math.min(this.A00 * 100.0f, 400.0f / Math.max(2, strA0z.length())), ((DisplayMetrics) this.A03).density)), 0, spannableStringA0I.length(), 33);
            return spannableStringA0I;
        }
        AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A04;
        1PS r4 = ((LH3) abstractC1831LGx).A02;
        int i = this.A01;
        3DF r3 = (3DF) this.A03;
        MDL mdl = abstractC1831LGx.A08;
        EnumC4154MDx enumC4154MDx = abstractC1831LGx.A09;
        int i2 = abstractC1831LGx.A02;
        return AbstractC1831LGx.A04((1kA) this.A02, mdl, enumC4154MDx, r3, r4, this.A00, i, i2, i2);
    }
}
