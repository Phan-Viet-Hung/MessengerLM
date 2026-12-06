package X;

import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.text.BreakIterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMS extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMS(StatusElementModel statusElementModel, C2451LcI c2451LcI, Function1 function1, Function1 function2, fum fumVar, int i, int i2) {
        super(0);
        this.$t = i2;
        if (i2 != 0) {
            this.A02 = function1;
            this.A00 = i;
            this.A04 = fumVar;
            this.A03 = c2451LcI;
            this.A01 = statusElementModel;
        } else {
            this.A03 = function1;
            this.A00 = i;
            this.A01 = fumVar;
            this.A04 = c2451LcI;
            this.A02 = statusElementModel;
        }
        this.A05 = function2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a A[PHI: r2
      0x011a: PHI (r2v4 java.lang.Integer) = (r2v0 java.lang.Integer), (r2v6 java.lang.Integer) binds: [B:34:0x010a, B:30:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke() {
        Integer numValueOf;
        fum fumVar;
        Object obj;
        Object obj2;
        int iA0C;
        boolean z;
        switch (this.$t) {
            case 0:
                Function1 function1 = (Function1) this.A03;
                numValueOf = Integer.valueOf(this.A00);
                if (18n.A1W(numValueOf, function1)) {
                    fumVar = (fum) this.A01;
                    obj = this.A04;
                    obj2 = this.A02;
                    fumVar.invoke(obj, obj2);
                } else {
                    ANR.A1M(this.A05, numValueOf);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                ((Function1) this.A05).invoke(new NLJ(this.A00, 0, this.A01, this.A02, this.A04, this.A03));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Function1 function2 = (Function1) this.A02;
                numValueOf = Integer.valueOf(this.A00);
                if (18n.A1W(numValueOf, function2)) {
                    fumVar = (fum) this.A04;
                    obj = this.A03;
                    obj2 = this.A01;
                    fumVar.invoke(obj, obj2);
                } else {
                    ANR.A1M(this.A05, numValueOf);
                }
                return Unit.INSTANCE;
            case 3:
                HCo.A03((5Hh) this.A02, (77w) this.A03, (Gs9) this.A05, (Hl7) this.A04, this.A00);
                return Unit.INSTANCE;
            case 4:
                List list = AbstractC4599MVy.A00;
                String str = ((C2818Lj4) this.A05).A02;
                int i = this.A00;
                float f = ((DisplayMetrics) this.A03).density;
                Paint paint = (Paint) this.A04;
                Locale locale = (Locale) this.A02;
                csz.A0p(locale);
                List list2 = (List) this.A01;
                csz.A0q(str, 0);
                csz.A0q(paint, 3);
                csz.A0i(list2);
                if (list2.isEmpty()) {
                    throw 001.A0N();
                }
                if (i > 0) {
                    TextPaint textPaint = new TextPaint(paint);
                    BreakIterator lineInstance = BreakIterator.getLineInstance(locale);
                    lineInstance.setText(str);
                    int size = list2.size();
                    iA0C = 0;
                    while (iA0C < size) {
                        textPaint.setTextSize(18k.A02(list2.get(iA0C)) * f);
                        int iFirst = lineInstance.first();
                        while (true) {
                            int next = lineInstance.next();
                            int i2 = iFirst;
                            iFirst = next;
                            if (next == -1) {
                                z = true;
                            } else if (textPaint.measureText(4HW.A12(str.substring(i2, next))) > i) {
                                z = false;
                            }
                        }
                        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setBreakStrategy(1).setHyphenationFrequency(0).build();
                        csz.A0a(staticLayoutBuild);
                        if (!z || staticLayoutBuild.getLineCount() > 3) {
                            iA0C++;
                        }
                    }
                    iA0C = 18k.A0C(list2);
                } else {
                    iA0C = 18k.A0C(list2);
                }
                return Integer.valueOf(iA0C);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMS(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A05 = obj3;
        this.A00 = i;
        this.A03 = obj2;
        this.A04 = obj;
        this.A02 = obj5;
        this.A01 = obj4;
    }
}
