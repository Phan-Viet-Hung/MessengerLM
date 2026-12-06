package X;

import android.graphics.Path;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6514NKo extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final int A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6514NKo(int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        if (i3 != 0) {
            this.A01 = i;
            this.A00 = i2;
        } else {
            this.A00 = i;
            this.A01 = i2;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                int i = this.A00;
                int i2 = this.A01;
                gradientDrawableA09.setColor(i);
                gradientDrawableA09.setCornerRadius(i2);
                return gradientDrawableA09;
            case TonePalette.NEUTRAL /* 1 */:
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                int i3 = this.A01;
                int i4 = this.A00;
                gradientDrawableA010.setShape(1);
                gradientDrawableA010.setStroke(i3, i4);
                return gradientDrawableA010;
            default:
                Path pathA00 = Rln.A00(this.A01);
                int i5 = this.A00;
                if (i5 > 0) {
                    float f = i5;
                    pathA00.offset(f, f);
                }
                return pathA00;
        }
    }
}
