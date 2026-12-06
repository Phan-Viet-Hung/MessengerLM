package X;

import android.graphics.Path;
import com.facebook.litho.ComponentTree;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOD extends Vuw implements Function1 {
    public final /* synthetic */ Function0 $acknowledge;
    public final /* synthetic */ 1PX $alpha;
    public final /* synthetic */ 1PX $backRotation;
    public final /* synthetic */ 1PX $backScale;
    public final /* synthetic */ 1PX $backTranslationX;
    public final /* synthetic */ 1PX $backTranslationY;
    public final /* synthetic */ int $cardIndex;
    public final /* synthetic */ 1PX $fingerTranslationY;
    public final /* synthetic */ 2np $flyoutAnimator;
    public final /* synthetic */ 1Jx $reactionImage;
    public final /* synthetic */ boolean $reduceMotion;
    public final /* synthetic */ 1PX $rotation;
    public final /* synthetic */ 1PX $scale;
    public final /* synthetic */ Path $shapePath;
    public final /* synthetic */ MC0 $step;
    public final /* synthetic */ 1Jx $tapThroughImage;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ int $tileLengthPx;
    public final /* synthetic */ 1Rt $tileStyle;
    public final /* synthetic */ 1PX $translationX;
    public final /* synthetic */ 1PX $translationY;
    public final /* synthetic */ C3538Luh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOD(Path path, 1Jx r3, 1Jx r4, 2Gk r5, 1PX r6, 1PX r7, 1PX r8, 1PX r9, 1PX r10, 1PX r11, 1PX r12, 1PX r13, 1PX r14, 1PX r15, 2np r16, 1Rt r17, MC0 mc0, C3538Luh c3538Luh, Function0 function0, int i, int i2, boolean z) {
        super(1);
        this.$step = mc0;
        this.$tileStyle = r17;
        this.$translationX = r6;
        this.$translationY = r7;
        this.$rotation = r8;
        this.$scale = r9;
        this.$alpha = r10;
        this.$this_render = r5;
        this.this$0 = c3538Luh;
        this.$backRotation = r11;
        this.$backScale = r12;
        this.$backTranslationX = r13;
        this.$backTranslationY = r14;
        this.$shapePath = path;
        this.$acknowledge = function0;
        this.$flyoutAnimator = r16;
        this.$reduceMotion = z;
        this.$cardIndex = i;
        this.$tileLengthPx = i2;
        this.$tapThroughImage = r3;
        this.$reactionImage = r4;
        this.$fingerTranslationY = r15;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1Rt r1;
        Function1 no7;
        2J3 r4 = (2J3) obj;
        csz.A0q(r4, 0);
        MC0 mc0 = this.$step;
        MC0 mc1 = MC0.INTRO;
        if (mc0 == mc1) {
            1Rt r14 = this.$tileStyle;
            C3538Luh c3538Luh = this.this$0;
            1PX r10 = this.$backRotation;
            1PX r9 = this.$backScale;
            1PX r8 = this.$backTranslationX;
            1PX r6 = this.$backTranslationY;
            Path path = this.$shapePath;
            1Jx r11 = this.$tapThroughImage;
            1Jx r12 = this.$reactionImage;
            1PX r13 = this.$fingerTranslationY;
            Fuk fuk = C3538Luh.A07;
            r4.A00(new Qr9(path, new 2IM(r14, (2JS) null, (2JR) null, new YUF(r11, r12, r13, r14, c3538Luh, 2, false, false)), (ComponentTree) null, (3bF) null, 2Jv.A01(5H5.A06(r6, 5H5.A05(r8, Fv4.A0N(r9, 5H5.A02(r10, r14))))), (RWr) null, false), "practice", 1);
        }
        MC0 mc2 = this.$step;
        String str = mc2.ordinal() == 0 ? "intro" : "practice";
        1Rt r15 = this.$tileStyle;
        1PX r16 = this.$translationX;
        1PX r17 = this.$translationY;
        1PX r18 = this.$rotation;
        1PX r19 = this.$scale;
        1PX r20 = this.$alpha;
        2Gk r21 = this.$this_render;
        C3538Luh c3538Luh2 = this.this$0;
        1PX r2 = this.$backRotation;
        1PX r3 = this.$backScale;
        1PX r5 = this.$backTranslationX;
        1PX r7 = this.$backTranslationY;
        Path path2 = this.$shapePath;
        Function0 function0 = this.$acknowledge;
        2np r22 = this.$flyoutAnimator;
        boolean z = this.$reduceMotion;
        int i = this.$cardIndex;
        int i2 = this.$tileLengthPx;
        1Jx r23 = this.$tapThroughImage;
        1Jx r24 = this.$reactionImage;
        1PX r0 = this.$fingerTranslationY;
        Fuk fuk2 = C3538Luh.A07;
        1Rt r110 = 5H5.A00(r20, Fv4.A0N(r19, 5H5.A02(r18, 5H5.A06(r17, 5H5.A05(r16, r15)))));
        int iOrdinal = mc2.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 3) {
                String str2 = c3538Luh2.A04;
                r1 = 2Jv.A09(2Jv.A07(r110, QJX.A19(str2) ? 2ZT.A0I(r21, 2132020894) : 2ZT.A0J(r21, str2, 2132020892)), "android.widget.Button");
                no7 = new NO5(r21, r2, r3, r5, r7, r16, r17, r18, r19, r20, r22, c3538Luh2, i, i2, z);
            }
            r4.A00(new Qr9(path2, new 2IM(r15, (2JS) null, (2JR) null, new YUF(r23, r24, r0, r15, c3538Luh2, 2, 001.A1W(mc2, mc1), true)), (ComponentTree) null, (3bF) null, 2QR.A04(r110, C6614NOl.A03(c3538Luh2, 73)), (RWr) null, false), str, 2);
            return Unit.INSTANCE;
        }
        r1 = 2Jv.A09(Fv4.A0V(r110, r21, 2132020887), "android.widget.Button");
        no7 = new NO7(r21, r2, r3, r5, r7, r16, r17, r18, r19, r20, r22, c3538Luh2, function0, i, i2, z);
        r110 = 20Y.A0T(r1, no7);
        r4.A00(new Qr9(path2, new 2IM(r15, (2JS) null, (2JR) null, new YUF(r23, r24, r0, r15, c3538Luh2, 2, 001.A1W(mc2, mc1), true)), (ComponentTree) null, (3bF) null, 2QR.A04(r110, C6614NOl.A03(c3538Luh2, 73)), (RWr) null, false), str, 2);
        return Unit.INSTANCE;
    }
}
