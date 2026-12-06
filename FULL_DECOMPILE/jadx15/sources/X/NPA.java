package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPA extends Vuw implements fum {
    public final /* synthetic */ 2np $fingerBob;
    public final /* synthetic */ float $fingerBobPx;
    public final /* synthetic */ Drawable $fingerDrawable;
    public final /* synthetic */ 1PX $fingerTranslationY;
    public final /* synthetic */ float $fontScale;
    public final /* synthetic */ int $textRoomPx;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3347Lrb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPA(Drawable drawable, 2Gk r3, 1PX r4, 2np r5, C3347Lrb c3347Lrb, float f, float f2, int i) {
        super(2);
        this.$fontScale = f;
        this.$textRoomPx = i;
        this.this$0 = c3347Lrb;
        this.$this_render = r3;
        this.$fingerDrawable = drawable;
        this.$fingerTranslationY = r4;
        this.$fingerBob = r5;
        this.$fingerBobPx = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int iA04;
        int i;
        2Gk r4 = (2Gk) obj;
        long j = ((2Zc) obj2).A00;
        csz.A0q(r4, 0);
        float fMax = this.$fontScale;
        2Gk r9 = this.$this_render;
        C3347Lrb c3347Lrb = this.this$0;
        int i2 = this.$textRoomPx;
        20X r16 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(C3347Lrb.A03(r9, c3347Lrb, fMax, i2));
        5y9 r2 = 9GH.A00(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r4, j);
        int height = r2 != null ? r2.getHeight() : 0;
        while (fMax > 1.0f && height > (i = this.$textRoomPx)) {
            fMax = Math.max(fMax - 0.071428575f, 1.0f);
            2Gk r8 = this.$this_render;
            C3347Lrb c3347Lrb2 = this.this$0;
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(C3347Lrb.A03(r8, c3347Lrb2, fMax, i));
            5y9 r3 = 9GH.A00(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r4, j);
            height = r3 != null ? r3.getHeight() : 0;
        }
        long jA09 = 2J6.A09();
        int iFzs = height + r4.Fzs(jA09);
        int iA01 = 2ZT.A01(r4, 2132410379);
        Drawable drawable = this.$fingerDrawable;
        1PX r12 = this.$fingerTranslationY;
        2np r5 = this.$fingerBob;
        float f = this.$fingerBobPx;
        2Gk r6 = this.$this_render;
        C3347Lrb c3347Lrb3 = this.this$0;
        int i3 = this.$textRoomPx;
        hVi hvi = c3347Lrb3.A03;
        if (hvi != null) {
            float f2 = hvi.A0B / 2.0f;
            float f3 = (hvi.A09 / 2.0f) + f2;
            float f4 = hvi.A0G + hvi.A07 + f2;
            float f5 = (hvi.A0p ? f4 : (((2.0f * f2) + f4) + hvi.A0A) + hvi.A0E) - (1.15f * f2);
            float fCeil = iFzs + ((float) Math.ceil(hvi.A0f.getDimension(2132410372)));
            iA04 = hvi.A0f.getDimensionPixelSize(2132410379);
            if (!hVi.A02(hvi, fCeil, f5, f3, f4, f2, iA04)) {
                iA04 = AbstractC4479MRe.A00(new NNL(hvi, fCeil, f5, f3, f4, f2), 0, iA04);
            }
        } else {
            iA04 = 1Zw.A04(c3347Lrb3.A00 - iFzs, 0, iA01);
        }
        if (iA04 <= 0) {
            drawable = null;
        }
        2JS r13 = 2JS.A04;
        ArrayList arrayListA0z3 = 001.A0z();
        if (drawable != null) {
            1Rt r19 = 2QR.A06(2QR.A07(5H5.A06(r12, 20Y.A0B(Fv6.A0M(r16, jA09))), new NOM(r5, r12, f, 1), 0.0f, 0.0f), C6616NOn.A02(r5, r12, 94), 0.0f, 0.0f);
            ArrayList arrayListA0z4 = 001.A0z();
            Fv4.A0v(drawable, Fv8.A0Q(r16, iA04), arrayListA0z4);
            arrayListA0z3.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        }
        arrayListA0z3.add(C3347Lrb.A03(r6, c3347Lrb3, fMax, i3));
        2IP r1 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        AjZ.A00(r1, "coach");
        return r1;
    }
}
