package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPH extends Vuw implements fum {
    public final /* synthetic */ InterfaceC6739NTh $c50GrowthUpsellHelper;
    public final /* synthetic */ Function1 $createImageClickedCallback;
    public final /* synthetic */ 1Rt $imageStyle;
    public final /* synthetic */ java.util.Map $itemStyles;
    public final /* synthetic */ 2Vu $longPressedItem;
    public final /* synthetic */ Function1 $onCreateImageTileVisibleCallback;
    public final /* synthetic */ Function1 $onRestyleTileVisibleCallback;
    public final /* synthetic */ Function1 $onUsePhotoTileVisibleCallback;
    public final /* synthetic */ Function1 $restyleClickedCallback;
    public final /* synthetic */ Function3 $spotlightItemClickedCallback;
    public final /* synthetic */ Function1 $usePhotoClickedCallback;
    public final /* synthetic */ C3580LvN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPH(2Vu r2, 1Rt r3, C3580LvN c3580LvN, InterfaceC6739NTh interfaceC6739NTh, java.util.Map map, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function3 function7) {
        super(2);
        this.$longPressedItem = r2;
        this.this$0 = c3580LvN;
        this.$imageStyle = r3;
        this.$itemStyles = map;
        this.$spotlightItemClickedCallback = function7;
        this.$createImageClickedCallback = function1;
        this.$restyleClickedCallback = function2;
        this.$usePhotoClickedCallback = function3;
        this.$onCreateImageTileVisibleCallback = function4;
        this.$onRestyleTileVisibleCallback = function5;
        this.$onUsePhotoTileVisibleCallback = function6;
        this.$c50GrowthUpsellHelper = interfaceC6739NTh;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Code duplicated, block: B:6:0x0034  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        boolean z;
        boolean z2;
        Object obj3;
        8em r8 = (8em) obj;
        AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) obj2;
        boolean zA1Q = 18m.A1Q(r8, abstractC4684MZl);
        boolean zA1T = 001.A1T(abstractC4684MZl.A00());
        boolean zA1T2 = 001.A1T(this.$longPressedItem.getValue());
        Number number = (Number) this.$longPressedItem.getValue();
        int i = abstractC4684MZl.A00;
        if (number != null) {
            z = number.intValue() == i;
        }
        if (zA1T && zA1T2) {
            z2 = z ? false : true;
        }
        if ((abstractC4684MZl instanceof C3936M5b) || (abstractC4684MZl instanceof C3935M5a)) {
            return C3580LvN.A03(r8, this.$imageStyle, (1Rt) 001.A0W(this.$itemStyles, i), this.this$0, abstractC4684MZl, new C6631NPc(4, this.this$0, abstractC4684MZl, this.$longPressedItem), z2, false);
        }
        if (abstractC4684MZl instanceof M5Y) {
            List list = ((M5Y) abstractC4684MZl).A00;
            C3580LvN c3580LvN = this.this$0;
            float f = c3580LvN.A02 == ImageAspectRatio.PORTRAIT ? 0.9f : 1.25f;
            Function3 function3 = this.$spotlightItemClickedCallback;
            fum fumVar = c3580LvN.A0J;
            Function0 function0 = c3580LvN.A09;
            1Rt r0 = Fv3.A0T();
            4HX.A1O(list, function3, fumVar);
            C3021LmL c3021LmL = new C3021LmL();
            c3021LmL.A02 = list;
            c3021LmL.A00 = f;
            c3021LmL.A05 = function3;
            c3021LmL.A04 = fumVar;
            c3021LmL.A03 = function0;
            c3021LmL.A01 = r0;
            obj3 = c3021LmL;
        } else if (abstractC4684MZl instanceof M5Z) {
            M5Z m5z = (M5Z) abstractC4684MZl;
            String str = m5z.A01;
            String str2 = m5z.A00;
            1Rt r1 = 2H1.A0U(Fv3.A0T(), Fv5.A0m());
            csz.A0n(str);
            csz.A0o(str2);
            C2799Lil c2799Lil = new C2799Lil();
            c2799Lil.A02 = str;
            c2799Lil.A01 = str2;
            c2799Lil.A00 = r1;
            obj3 = c2799Lil;
        } else {
            if (!(abstractC4684MZl instanceof M5W)) {
                if (!(abstractC4684MZl instanceof M5X)) {
                    throw 18k.A1A();
                }
                int iOrdinal = ((M5X) abstractC4684MZl).A00.ordinal();
                if (iOrdinal == zA1Q) {
                    C3580LvN c3580LvN2 = this.this$0;
                    return new C3284Lqa(c3580LvN2.A06, c3580LvN2.A07, c3580LvN2.A05);
                }
                if (iOrdinal != 0) {
                    throw 18k.A1A();
                }
                csz.A0n(this.this$0.A01);
                C3916M4g c3916M4g = C3916M4g.A00;
                C3580LvN c3580LvN3 = this.this$0;
                Function0 function1 = c3580LvN3.A05;
                boolean zE1N = this.$c50GrowthUpsellHelper.E1N(r8.A00.A0B, c3580LvN3.A01, "meta-ai://chat");
                InterfaceC6739NTh interfaceC6739NTh = this.$c50GrowthUpsellHelper;
                C3580LvN c3580LvN4 = this.this$0;
                C6561NMj c6561NMj = new C6561NMj(r8, c3580LvN4, interfaceC6739NTh, 6);
                C6561NMj c6561NMj2 = new C6561NMj(r8, c3580LvN4, interfaceC6739NTh, 7);
                InterfaceC6707NSb interfaceC6707NSb = c3580LvN4.A01;
                String strA0I = 2ZT.A0I(r8, 2132029170);
                String strA0k = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb), 1225827401930572337L);
                if (strA0k.length() != 0) {
                    strA0I = strA0k;
                }
                InterfaceC6707NSb interfaceC6707NSb2 = this.this$0.A01;
                String strA0I2 = 2ZT.A0I(r8, 2132029169);
                String strA0k2 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb2), 1225827401930637874L);
                if (strA0k2.length() != 0) {
                    strA0I2 = strA0k2;
                }
                InterfaceC6707NSb interfaceC6707NSb3 = this.this$0.A01;
                String strA0I3 = 2ZT.A0I(r8, 2132029168);
                String strA0k3 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb3), 1225827401930768947L);
                if (strA0k3.length() != 0) {
                    strA0I3 = strA0k3;
                }
                InterfaceC6707NSb interfaceC6707NSb4 = this.this$0.A01;
                String strA0I4 = 2ZT.A0I(r8, 2132029167);
                String strA0k4 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb4), 1225827401930834484L);
                if (strA0k4.length() != 0) {
                    strA0I4 = strA0k4;
                }
                return new C3444LtA(C5340Mmk.A02(this.this$0.A01), strA0I, strA0I2, strA0I3, strA0I4, function1, c6561NMj, c6561NMj2, zA1Q ? 1 : 0, zE1N);
            }
            Function1 function2 = this.$createImageClickedCallback;
            Function1 function4 = this.$restyleClickedCallback;
            Function1 function5 = this.$onCreateImageTileVisibleCallback;
            Function1 function6 = this.$onRestyleTileVisibleCallback;
            MGY mgy = MGY.A2d;
            MGV mgv = MGV.A1k;
            MGY mgy2 = MGY.A0M;
            csz.A0q(function2, 0);
            C3137LoD c3137LoD = new C3137LoD();
            c3137LoD.A06 = function2;
            c3137LoD.A08 = function4;
            c3137LoD.A07 = function5;
            c3137LoD.A09 = function6;
            c3137LoD.A0A = zA1Q;
            c3137LoD.A04 = mgy;
            c3137LoD.A05 = mgv;
            c3137LoD.A03 = mgy2;
            c3137LoD.A00 = 2132029210;
            c3137LoD.A01 = 2132029735;
            c3137LoD.A02 = 2132029886;
            obj3 = c3137LoD;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj3;
    }
}
