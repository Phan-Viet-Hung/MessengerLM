package X;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO3 extends Vuw implements Function1 {
    public final /* synthetic */ long $filmstripEndPadding;
    public final /* synthetic */ long $filmstripStartPadding;
    public final /* synthetic */ long $frameWidth;
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ 2Vu $isDragInProgress$delegate;
    public final /* synthetic */ 2Vu $isPlayHeadDragInProgress$delegate;
    public final /* synthetic */ 2Vu $leftHandlePositionPx$delegate;
    public final /* synthetic */ Function1 $onPlayHeadDragToggled;
    public final /* synthetic */ Function1 $onPlayHeadUpdate;
    public final /* synthetic */ 2Vu $playHeadPositionPx$delegate;
    public final /* synthetic */ float $playPausePaddingPx;
    public final /* synthetic */ 2Vu $rightHandlePositionPx$delegate;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3476Ltg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO3(2Gk r3, 2Vu r4, 2Vu r5, 2Vu r6, 2Vu r7, 2Vu r8, C3476Ltg c3476Ltg, Function1 function1, Function1 function2, float f, float f2, long j, long j2, long j3) {
        super(1);
        this.$filmstripStartPadding = j;
        this.$filmstripEndPadding = j2;
        this.this$0 = c3476Ltg;
        this.$handleWidthInPx = f;
        this.$frameWidth = j3;
        this.$this_render = r3;
        this.$isDragInProgress$delegate = r4;
        this.$playHeadPositionPx$delegate = r5;
        this.$onPlayHeadDragToggled = function1;
        this.$isPlayHeadDragInProgress$delegate = r6;
        this.$playPausePaddingPx = f2;
        this.$onPlayHeadUpdate = function2;
        this.$leftHandlePositionPx$delegate = r7;
        this.$rightHandlePositionPx$delegate = r8;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        8vy r8;
        2JS r38 = Fv3.A0r(obj, 0);
        2JR r40 = 2JR.A03;
        20X r9 = 1Rt.A02;
        1Rt r34 = 2QR.A04(2H1.A0i(2H1.A00(r9), 1S9.A06(this.$filmstripStartPadding), 1S9.A06(this.$filmstripEndPadding)), new Fvx(86));
        C3476Ltg c3476Ltg = this.this$0;
        long j = this.$filmstripStartPadding;
        float f = this.$handleWidthInPx;
        long j2 = this.$frameWidth;
        2Gk r15 = this.$this_render;
        2Vu r14 = this.$isDragInProgress$delegate;
        2Vu r0 = this.$playHeadPositionPx$delegate;
        Function1 function1 = this.$onPlayHeadDragToggled;
        2Vu r1 = this.$isPlayHeadDragInProgress$delegate;
        float f2 = this.$playPausePaddingPx;
        Function1 function2 = this.$onPlayHeadUpdate;
        2Vu r2 = this.$leftHandlePositionPx$delegate;
        2Vu r3 = this.$rightHandlePositionPx$delegate;
        ArrayList arrayListA0z = 001.A0z();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(Double.longBitsToDouble(c3476Ltg.A02) + Double.longBitsToDouble(2J6.A06()));
        int i = 0;
        for (Object obj2 : c3476Ltg.A0B) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            Bitmap bitmap = (Bitmap) obj2;
            if (bitmap != null) {
                8f4 r7 = 8f3.A04;
                r8 = new 8vy(bitmap);
            } else {
                r8 = 8f3.A04;
            }
            float f3 = i == 0 ? f : 0.0f;
            float f4 = i == 3Bc.A09(c3476Ltg.A0B) ? f : 0.0f;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            8f6 r24 = 8f6.A01(f3, f4, f4, f3);
            1Rt r10 = Fv6.A0N(2H1.A00(2H1.A0E(r9, j2)), jDoubleToRawLongBits);
            boolean z = c3476Ltg.A0C;
            csz.A0f(r15);
            int iA06 = AbstractC5346Mmq.A06(r15, MGY.A3i, null);
            if (!z) {
                r10 = 20Y.A0H(r10, iA06);
            }
            arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, r24, r8, (5Tr) null, r10, "TrimmerFilmstrip", 0, false, true, false, false));
            i = i2;
        }
        if (c3476Ltg.A06 != null) {
            csz.A0q(r14, 0);
            if (!001.A1V(r14.getValue())) {
                MGY mgy = MGY.A3c;
                long j3 = c3476Ltg.A04;
                long jA03 = 1S9.A03(j3);
                boolean z2 = c3476Ltg.A0C;
                1Rt r11 = 2H1.A0J(2H1.A0E(2H1.A03(r9, 90.0f), j3), 1S9.A06(j));
                long jA09 = 2J6.A09();
                ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BOUNDS;
                csz.A0b(viewOutlineProvider);
                1Rt r4 = 2QL.A06(20Y.A08(viewOutlineProvider, r11, jA09));
                csz.A0q(r0, 0);
                1Rt r12 = 20Y.A0a(20Y.A0Y(2QL.A09(r4, ANT.A0U((int) 18k.A02(r0.getValue()))), C6615NOm.A04(r1, function1, 83), z2), new SYC(function2, r2, function1, r3, f, f2, 1), z2);
                MGY mgy2 = MGY.A3q;
                C3058Lmw c3058Lmw = new C3058Lmw();
                c3058Lmw.A03 = mgy2;
                c3058Lmw.A04 = mgy;
                c3058Lmw.A00 = jA03;
                c3058Lmw.A01 = jA03;
                c3058Lmw.A06 = z2;
                c3058Lmw.A05 = null;
                c3058Lmw.A02 = r12;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3058Lmw);
            }
        }
        return new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, r38, r38, r40, (5tT) null, (String) null, arrayListA0z, false);
    }
}
