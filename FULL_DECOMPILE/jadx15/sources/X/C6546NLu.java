package X;

import android.content.Context;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6546NLu extends Vuw implements Function0 {
    public final /* synthetic */ int $citationBackgroundColor;
    public final /* synthetic */ int $citationSecondaryTextColor;
    public final /* synthetic */ int $citationTextColor;
    public final /* synthetic */ int $citationTintColor;
    public final /* synthetic */ int $deepLinkTextColor;
    public final /* synthetic */ Float $fontRelativeTextSize;
    public final /* synthetic */ float $fontSize;
    public final /* synthetic */ NTI $iconResolver;
    public final /* synthetic */ float $latexAlphaGain;
    public final /* synthetic */ C4658MYg $latexBitmapCache;
    public final /* synthetic */ int $latexColor;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3614Lvv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6546NLu(2Gk r2, C4658MYg c4658MYg, NTI nti, C3614Lvv c3614Lvv, Float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6) {
        super(0);
        this.this$0 = c3614Lvv;
        this.$this_render = r2;
        this.$fontSize = f2;
        this.$latexColor = i;
        this.$fontRelativeTextSize = f;
        this.$latexBitmapCache = c4658MYg;
        this.$latexAlphaGain = f3;
        this.$citationTextColor = i2;
        this.$citationBackgroundColor = i3;
        this.$citationTintColor = i4;
        this.$citationSecondaryTextColor = i5;
        this.$iconResolver = nti;
        this.$deepLinkTextColor = i6;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        NT5 n1x;
        C5309Mm7 c5309Mm7 = this.this$0.A08;
        C5309Mm7 c5309Mm8 = new C5309Mm7(c5309Mm7.A01);
        java.util.Map map = c5309Mm8.A00;
        map.putAll(c5309Mm7.A00);
        String strA00 = C5309Mm7.A00(InterfaceC7029Nby.class, c5309Mm8);
        Iterator itA17 = 001.A17(map);
        while (true) {
            if (!itA17.hasNext()) {
                break;
            }
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(InterfaceC7029Nby.class, r0)) {
                InterfaceC7029Nby interfaceC7029Nby = (InterfaceC7029Nby) (value instanceof InterfaceC7029Nby ? value : null);
                if (interfaceC7029Nby == null) {
                    break;
                }
                C5309Mm7.A03(InterfaceC7029Nby.class, map, c5309Mm8);
                C6079N1c.A00(interfaceC7029Nby, AoL.A00(C3614Lvv.A0C), AbstractC5256Mki.A00(this.$this_render), c5309Mm8);
                break;
            }
        }
        N1T n1t = new N1T();
        n1t.A00 = c5309Mm8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i = (int) this.$fontSize;
        java.util.Map map2 = this.this$0.A02.A0V;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA18 = 001.A17(map2);
        while (itA18.hasNext()) {
            java.util.Map.Entry entryA1A2 = 001.A1A(itA18);
            if (!"should_load_placeholder_image".equals(entryA1A2.getKey())) {
                002.A0j(linkedHashMapA13, entryA1A2);
            }
        }
        int i2 = this.$latexColor;
        Float f = this.$fontRelativeTextSize;
        C4658MYg c4658MYg = this.$latexBitmapCache;
        float f2 = this.$latexAlphaGain;
        RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler = new RichResponseLatexInlineEntitySpanHandler();
        richResponseLatexInlineEntitySpanHandler.A02 = i2;
        richResponseLatexInlineEntitySpanHandler.A01 = i;
        richResponseLatexInlineEntitySpanHandler.A05 = linkedHashMapA13;
        richResponseLatexInlineEntitySpanHandler.A04 = f;
        richResponseLatexInlineEntitySpanHandler.A03 = c4658MYg;
        richResponseLatexInlineEntitySpanHandler.A00 = f2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gk r1 = this.$this_render;
        Context context = r1.A0D.A0B;
        int i3 = this.$citationTextColor;
        int i4 = this.$citationBackgroundColor;
        int i5 = this.$citationSecondaryTextColor;
        InterfaceC6707NSb interfaceC6707NSb = this.this$0.A00;
        float fA03 = AbstractC5346Mmq.A03(r1, MGX.A0F);
        Context context2 = this.$this_render.A0D.A0B;
        csz.A0o(context2);
        int iA01 = 20T.A01(fA03 * 18m.A00(context2));
        C3614Lvv c3614Lvv = this.this$0;
        boolean z = c3614Lvv.A09;
        Function3 function3 = c3614Lvv.A02.A0h;
        C4713MaP c4713MaPA00 = AbstractC5256Mki.A00(this.$this_render);
        NTI nti = this.$iconResolver;
        C3614Lvv c3614Lvv2 = this.this$0;
        Hq8 hq8 = c3614Lvv2.A01;
        C6403NEb c6403NEb = c3614Lvv2.A02;
        boolean z2 = c6403NEb.A1W;
        MGN mgn = c6403NEb.A0j;
        0YG r18 = (0YG) this.$this_render.A0D.A0L(0YG.class);
        java.util.Map map3 = this.this$0.A02.A0V;
        if (z) {
            Iterator itA01 = C5309Mm7.A01(InterfaceC7025Nbu.class, strA00, map, c5309Mm8);
            while (true) {
                if (!itA01.hasNext()) {
                    break;
                }
                java.util.Map.Entry entryA1A3 = 001.A1A(itA01);
                5wd r2 = Fv3.A15(entryA1A3);
                Object value2 = entryA1A3.getValue();
                if (Fv4.A1b(InterfaceC7025Nbu.class, r2)) {
                    if (!(value2 instanceof InterfaceC7025Nbu)) {
                        value2 = null;
                    }
                    InterfaceC7025Nbu interfaceC7025Nbu = (InterfaceC7025Nbu) value2;
                    if (interfaceC7025Nbu == null) {
                        break;
                    }
                    C5309Mm7.A03(InterfaceC7025Nbu.class, map, c5309Mm8);
                    AoM aoMA00 = AoL.A00(C3614Lvv.A0C);
                    aoMA00.A05(c4713MaPA00);
                    N6M n6m = new N6M();
                    n6m.A01 = interfaceC7025Nbu;
                    n6m.A00 = aoMA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5309Mm8.A04(n6m);
                    break;
                }
            }
            Iterator itA02 = C5309Mm7.A01(InterfaceC7029Nby.class, strA00, map, c5309Mm8);
            while (itA02.hasNext()) {
                java.util.Map.Entry entryA1A4 = 001.A1A(itA02);
                5wd r3 = Fv3.A15(entryA1A4);
                Object value3 = entryA1A4.getValue();
                if (Fv4.A1b(InterfaceC7029Nby.class, r3)) {
                    InterfaceC7029Nby interfaceC7029Nby2 = (InterfaceC7029Nby) (value3 instanceof InterfaceC7029Nby ? value3 : null);
                    if (interfaceC7029Nby2 == null) {
                        break;
                    }
                    C5309Mm7.A03(InterfaceC7029Nby.class, map, c5309Mm8);
                    C6079N1c.A00(interfaceC7029Nby2, AoL.A00(C3614Lvv.A0C), c4713MaPA00, c5309Mm8);
                    break;
                }
            }
            n1x = new RichResponseCitationInlineEntitySpanHandler(context, r18, interfaceC6707NSb, hq8, nti, map3, function3, c5309Mm8, mgn, i3, i4, i5, iA01, z2);
        } else {
            n1x = new N1X(13);
        }
        NT5 nt5 = n1x;
        Context context3 = this.$this_render.A0D.A0B;
        InterfaceC6707NSb interfaceC6707NSb2 = this.this$0.A00;
        int i6 = this.$deepLinkTextColor;
        csz.A0n(context3);
        csz.A0o(interfaceC6707NSb2);
        N1Y n1y = new N1Y();
        n1y.A01 = context3;
        n1y.A02 = interfaceC6707NSb2;
        n1y.A00 = i6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context context4 = this.$this_render.A0D.A0B;
        InterfaceC6707NSb interfaceC6707NSb3 = this.this$0.A00;
        int i7 = this.$deepLinkTextColor;
        int i8 = this.$latexColor;
        csz.A0n(context4);
        csz.A0o(interfaceC6707NSb3);
        C3921M4l c3921M4l = new C3921M4l(i7, i8);
        c3921M4l.A00 = context4;
        c3921M4l.A01 = interfaceC6707NSb3;
        c3921M4l.A02 = c5309Mm8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gk r4 = this.$this_render;
        Context context5 = r4.A0D.A0B;
        int i9 = this.$deepLinkTextColor;
        C3614Lvv c3614Lvv3 = this.this$0;
        int iA06 = AbstractC5346Mmq.A06(r4, c3614Lvv3.A0A ? MGY.A2g : MGY.A2d, c3614Lvv3.A02.A0S);
        C3614Lvv c3614Lvv4 = this.this$0;
        InterfaceC6707NSb interfaceC6707NSb4 = c3614Lvv4.A00;
        boolean z3 = c3614Lvv4.A02.A1R;
        C4713MaP c4713MaPA01 = AbstractC5256Mki.A00(this.$this_render);
        csz.A0n(context5);
        csz.A0g(interfaceC6707NSb4);
        C3923M4n c3923M4n = new C3923M4n(i9, iA06);
        c3923M4n.A00 = interfaceC6707NSb4;
        c3923M4n.A02 = c5309Mm8;
        c3923M4n.A03 = z3;
        c3923M4n.A01 = c4713MaPA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gk r5 = this.$this_render;
        Context context6 = r5.A0D.A0B;
        int i10 = this.$deepLinkTextColor;
        C3614Lvv c3614Lvv5 = this.this$0;
        int iA07 = AbstractC5346Mmq.A06(r5, c3614Lvv5.A0A ? MGY.A2g : MGY.A2d, c3614Lvv5.A02.A0S);
        InterfaceC6707NSb interfaceC6707NSb5 = this.this$0.A00;
        C4713MaP c4713MaPA02 = AbstractC5256Mki.A00(this.$this_render);
        NKU nku = NKU.A00;
        L7C l7c = new L7C(9);
        csz.A0n(context6);
        csz.A0g(interfaceC6707NSb5);
        C3924M4o c3924M4o = new C3924M4o(i10, iA07);
        c3924M4o.A00 = interfaceC6707NSb5;
        c3924M4o.A04 = c5309Mm8;
        c3924M4o.A01 = c4713MaPA02;
        c3924M4o.A02 = nku;
        c3924M4o.A03 = l7c;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i11 = this.$deepLinkTextColor;
        N1U n1u = new N1U();
        n1u.A00 = i11;
        n1u.A01 = c5309Mm8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        N1V n1v = new N1V();
        n1v.A00 = i11;
        n1v.A01 = c5309Mm8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gk r14 = this.$this_render;
        Context context7 = r14.A0D.A0B;
        C3614Lvv c3614Lvv6 = this.this$0;
        int iA08 = AbstractC5346Mmq.A06(r14, c3614Lvv6.A0A ? MGY.A2g : MGY.A2d, c3614Lvv6.A02.A0S);
        InterfaceC6707NSb interfaceC6707NSb6 = this.this$0.A00;
        C4713MaP c4713MaPA03 = AbstractC5256Mki.A00(this.$this_render);
        csz.A0n(context7);
        csz.A0g(interfaceC6707NSb6);
        C3922M4m c3922M4m = new C3922M4m(i11, iA08);
        c3922M4m.A00 = interfaceC6707NSb6;
        c3922M4m.A02 = c5309Mm8;
        c3922M4m.A01 = c4713MaPA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new RichResponseInlineEntityManagerImpl(n1t, richResponseLatexInlineEntitySpanHandler, nt5, n1y, c3921M4l, c3923M4n, c3924M4o, n1u, n1v, c3922M4m, 4114);
    }
}
