package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.widget.ImageView;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ls5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3377Ls5 extends 1NX {
    public 1Rt A00;
    public ImagineVideoPromptPiece A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;

    public static final GradientDrawable A03(65P r6) {
        GradientDrawable gradientDrawableA09 = Fv7.A09();
        gradientDrawableA09.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        if (Build.VERSION.SDK_INT >= 29) {
            gradientDrawableA09.setColors(new int[]{AbstractC5346Mmq.A06(r6, MGY.A0Q, null), AbstractC5346Mmq.A06(r6, MGY.A0P, null), AbstractC5346Mmq.A06(r6, MGY.A0O, null), AbstractC5346Mmq.A06(r6, MGY.A3k, null)}, new float[]{0.0f, 0.2f, 0.4f, 1.0f});
        }
        return gradientDrawableA09;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:27:0x016d  */
    public 1Jx render(2Gk r65) throws 0Up {
        1Rt r24;
        4Yc r26;
        boolean z;
        csz.A0q(r65, 0);
        r65.A09(-2052851105, 0);
        try {
            C5339Mmj c5339Mmj = (C5339Mmj) 4a9.A01(r65, this.A02.A0R);
            r65.A07();
            r65.A09(-2052851104, 0);
            Drawable drawableA06 = Fv6.A06(r65, C6570NMs.A00(r65, this, 127), new Object[0]);
            r65.A09(-2052851103, 0);
            long jA09 = 2J6.A09();
            long jA00 = iSV.A00(r65, r65.Fzs(jA09), 2J6.A0J());
            r65.A07();
            2JR r59 = 2JR.A08;
            1Rt r54 = 2H1.A03(this.A00, 100.0f);
            ArrayList arrayListA0z = 001.A0z();
            20X r5 = 1Rt.A02;
            1Rt r8 = 2QL.A06(Fv5.A0T(r5, 100.0f));
            long jA07 = ANS.A07();
            1Rt r30 = 2QL.A0K(r8, 1S9.A06(jA07), 1S9.A06(jA07), (1S9) null);
            ImagineVideoPromptPiece imagineVideoPromptPiece = this.A01;
            String str = imagineVideoPromptPiece.A05;
            if (str == null || str.length() == 0) {
                r24 = null;
                r26 = null;
                arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, 8f3.A04(imagineVideoPromptPiece.A03, (java.util.Map) null), (5Tr) null, r30, "PromptPiecePreviewComponent", 0, false, true, false, false));
            } else {
                r24 = null;
                r26 = null;
                arrayListA0z.add(new TjU((Drawable) null, r30, (Integer) null, 0Rv.A0C, str, imagineVideoPromptPiece.A02, (Function1) null, 0L, true, true, false));
            }
            Function0 function0 = this.A03;
            arrayListA0z.add(iOP.A00(r65, r5, function0));
            2JS r48 = 2JS.A04;
            1Rt r11 = 20Y.A02(drawableA06, r5);
            long jA0d = 2J6.A0d(100);
            long jA0H = 2J6.A0H();
            1Rt r44 = Fv6.A0Z(r11, 1S9.A06(jA0H), jA0d);
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = imagineVideoPromptPiece.A01;
            MGV mgv = MGV.A0a;
            MGY mgy = MGY.A1T;
            1QN r25 = 1QN.A07;
            1RT r27 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, r24, r25, r26, r27, mgy, mgv, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            String str3 = imagineVideoPromptPiece.A00;
            MGV mgv2 = MGV.A05;
            1QN r28 = 1QN.A01;
            arrayListA0z2.add(new C3489Ltt(null, null, r24, r28, r26, r27, mgy, mgv2, gqK, str3, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Rt r31 = 2H1.A08(r5, 100.0f);
            ArrayList arrayListA0z3 = 001.A0z();
            CharSequence charSequence = c5339Mmj.A07;
            int iIntValue = c5339Mmj.A0C.intValue();
            if (iIntValue == 2) {
                function0 = this.A04;
            } else if (iIntValue == 1) {
                function0 = this.A05;
            } else if (iIntValue != 0) {
                throw 18k.A1A();
            }
            1Rt r33 = ANS.A0P(2H1.A08(r5, 100.0f), jA0H);
            if (c5339Mmj.A0O) {
                z = c5339Mmj.A0Q ? false : true;
            }
            arrayListA0z3.add(new iDN(r33, MGW.A2H, charSequence, function0, z));
            arrayListA0z2.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z2.add(new C3489Ltt(null, null, Fv6.A0S(ANS.A0P(r5, jA09), jA00), r28, r26, r27, MGY.A2p, mgv2, C4035M9g.A00(2J6.A08()), c5339Mmj.A08, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r59, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r65.A07();
            throw th;
        }
    }
}
