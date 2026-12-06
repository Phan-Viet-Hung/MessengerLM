package X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLI extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLI(int i, Object obj, Object obj2, Object obj3, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A04 = z;
        this.A03 = z2;
        this.A01 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:103:0x027f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0281  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ad  */
    public /* bridge */ /* synthetic */ Object invoke() throws JSONException, 0S4, 0Up {
        String str;
        Aju ajuA03;
        float f;
        boolean z;
        int[] iArr;
        Drawable drawableA08;
        Object obj;
        Bitmap bitmap;
        Integer num;
        int iIntValue;
        C3376Ls4 c3376Ls4;
        int i;
        switch (this.$t) {
            case 0:
                Zy3 zy3 = (Zy3) this.A01;
                if (zy3 != null && (((str = zy3.A06) != null || (str = zy3.A09) != null) && str.length() != 0 && (ajuA03 = ((AaG) 195.A02(65942)).A0B(TkZ.A0n, str).A03()) != null)) {
                    boolean zA00 = ajuA03.Cdy().A00();
                    if (this.A04) {
                        if (zA00) {
                            TkZ tkZ = (TkZ) this.A02;
                            if (tkZ.A0f) {
                                boolean z2 = tkZ.A0g;
                                boolean z3 = this.A03;
                                float fA0w = ajuA03.A0w();
                                if (z2) {
                                    f = z3 ? 0.0f : 1.0f;
                                }
                                if (Float.valueOf(f).floatValue() != fA0w) {
                                }
                            }
                        } else {
                            ajuA03.FL6(7tW.A09);
                        }
                        4HW.A1R(this.A00);
                    } else if (zA00) {
                        ajuA03.FKN(7tW.A09);
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (!this.A03 || !this.A04) {
                    return null;
                }
                2Vu r1 = (2Vu) this.A00;
                Function1 function1 = (Function1) this.A02;
                C5714MuM c5714MuM = new C5714MuM(r1, function1, 0);
                1PX r2 = (1PX) r1.getValue();
                1PX r3 = (1PX) this.A01;
                r2.A00(function1.invoke(r3.A00));
                r3.A01.add(c5714MuM);
                return C6569NMr.A00(r3, c5714MuM, 160);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                S5Q s5q = (S5Q) this.A01;
                boolean z4 = this.A03;
                if (((Qkq) this.A00).A06 && z4 && this.A04) {
                    Qqs qqs = (Qqs) this.A02;
                    RBw rBw = Qqs.A0s;
                    z = qqs.A0l ? false : true;
                }
                s5q.A09(z4, z);
                Qqs qqs2 = (Qqs) this.A02;
                RBw rBw2 = Qqs.A0s;
                if (qqs2.A0p && z4 && this.A04) {
                    s5q.A08();
                }
                return Fv3.A0K(L75.A04(110));
            case 3:
                C3541Luk c3541Luk = (C3541Luk) this.A02;
                Integer num2 = c3541Luk.A01;
                Drawable drawable = null;
                if (num2 == null || !this.A04) {
                    String str2 = c3541Luk.A02;
                    if (str2 == null || !this.A03) {
                        iArr = null;
                    } else {
                        List list = MVB.A00;
                        iArr = (int[]) list.get(MQV.A00(str2.hashCode(), list.size()));
                    }
                } else {
                    int iIntValue2 = num2.intValue();
                    iArr = new int[]{iIntValue2, iIntValue2};
                }
                API api = (API) this.A00;
                if (api == null || (num = api.A06) == null || (iIntValue = num.intValue()) == 0 || iArr != null) {
                    drawableA08 = null;
                    if (api != null) {
                    }
                    if (c3541Luk.A04 || drawable != null) {
                        if (iArr != null) {
                            drawableA08 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, iArr);
                        } else if (drawableA08 == null) {
                            drawableA08 = Fv3.A08(C3541Luk.A07);
                        }
                        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) 18r.A0L(new Drawable[]{drawableA08, drawable}).toArray(new Drawable[0]));
                        LA0 la0 = new LA0();
                        la0.A01 = layerDrawable;
                        la0.A00 = AbstractC1600L6t.A0G();
                        obj = la0;
                    } else {
                        BitmapDrawable bitmapDrawable = drawableA08 instanceof BitmapDrawable ? (BitmapDrawable) drawableA08 : null;
                        LA4 la4 = new LA4();
                        la4.A02 = bitmapDrawable;
                        la4.A03 = iArr;
                        Paint paintA0F = AbstractC1600L6t.A0F(3);
                        if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                            paintA0F.setColor(C3541Luk.A07);
                        } else {
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            paintA0F.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                        }
                        la4.A01 = paintA0F;
                        la4.A00 = new Matrix();
                        obj = la4;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return obj;
                }
                drawableA08 = Fv3.A06(this.A01).getDrawable(iIntValue);
                Drawable drawable2 = api.A00;
                if (drawable2 != null && c3541Luk.A05) {
                    drawable = drawable2;
                }
                if (c3541Luk.A04) {
                    if (iArr != null) {
                        drawableA08 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, iArr);
                    } else if (drawableA08 == null) {
                        drawableA08 = Fv3.A08(C3541Luk.A07);
                    }
                    LayerDrawable layerDrawable2 = new LayerDrawable((Drawable[]) 18r.A0L(new Drawable[]{drawableA08, drawable}).toArray(new Drawable[0]));
                    LA0 la1 = new LA0();
                    la1.A01 = layerDrawable2;
                    la1.A00 = AbstractC1600L6t.A0G();
                    obj = la1;
                } else {
                    if (iArr != null) {
                        drawableA08 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, iArr);
                    } else if (drawableA08 == null) {
                        drawableA08 = Fv3.A08(C3541Luk.A07);
                    }
                    LayerDrawable layerDrawable3 = new LayerDrawable((Drawable[]) 18r.A0L(new Drawable[]{drawableA08, drawable}).toArray(new Drawable[0]));
                    LA0 la2 = new LA0();
                    la2.A01 = layerDrawable3;
                    la2.A00 = AbstractC1600L6t.A0G();
                    obj = la2;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 4:
                boolean zA1a = Fv7.A1a((2np) this.A01);
                boolean z5 = ((C3605Lvm) this.A02).A07.A0M;
                boolean z6 = this.A04;
                boolean z7 = this.A03;
                if (zA1a && (!z5 || !z6 || z7)) {
                    2np r0 = (2np) this.A00;
                    AbstractC1603L6w.A1L(r0);
                    r0.A00();
                }
                return L7B.A00(64);
            case 5:
                if (!this.A03 || this.A04) {
                    Bwn bwn = (Bwn) this.A00;
                    if ((bwn instanceof 548) && bwn != null) {
                        return G0Y.A00(new HLX(0, bwn, this.A01, this.A02, this.A04));
                    }
                }
                return null;
            case 6:
                if (this.A04 && (i = (c3376Ls4 = (C3376Ls4) this.A02).A00) >= 0 && i < c3376Ls4.A04.size()) {
                    boolean z8 = this.A03;
                    62i r4 = (62i) this.A01;
                    if (z8) {
                        r4.A04(0Rv.A0C, i, 0);
                    } else {
                        r4.A02(i, 0);
                    }
                    Fv3.A1W(this.A00);
                }
                return C6567NMp.A00(98);
            case 7:
                if (!this.A03) {
                    return null;
                }
                ex6 ex6Var = (NSE) this.A00;
                if (ex6Var.A00 == 0 || this.A04) {
                    return null;
                }
                ex6Var.requestPermission();
                AbstractC4951MeL.A00(C6131N3f.A00, ((C2885Lk9) this.A02).A02);
                Fv3.A1W(this.A01);
                return null;
            case 8:
                if (!this.A03) {
                    return null;
                }
                ex6 ex6Var2 = (NSE) this.A00;
                if (ex6Var2.A00 == 0 || this.A04) {
                    return null;
                }
                ex6Var2.requestPermission();
                AbstractC4951MeL.A00(C6131N3f.A00, ((C2965LlR) this.A02).A02);
                Fv3.A1W(this.A01);
                return null;
            default:
                C3509LuD c3509LuD = (C3509LuD) this.A02;
                List list2 = (List) this.A00;
                boolean z9 = this.A03;
                boolean z10 = this.A04;
                Object obj2 = this.A01;
                1nX r5 = 39B.A05();
                NEX nex = c3509LuD.A01;
                String str3 = nex.A01;
                if (str3 != null && !QJX.A19(str3)) {
                    java.util.Map map = c3509LuD.A00.A0V;
                    long j = C3508LuC.A03;
                    18m.A1A(str3, list2, map);
                    C3508LuC c3508LuC = new C3508LuC();
                    c3508LuC.A00 = str3;
                    c3508LuC.A01 = list2;
                    c3508LuC.A02 = map;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r5.add(c3508LuC);
                }
                20X r6 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                String str4 = nex.A03;
                MGV mgv = MGV.A0e;
                MGY mgy = MGY.A2d;
                1QN r16 = 1QN.A07;
                1RT r18 = 1RT.A03;
                GqK gqK = GqK.A00;
                arrayListA0z.add(new C3489Ltt(null, null, null, r16, null, r18, mgy, mgv, gqK, str4, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                String str5 = nex.A02;
                if (str5 != null && !QJX.A19(str5)) {
                    arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0R(r6, 2J6.A06()), r16, null, r18, MGY.A2p, MGV.A02, gqK, str5, null, null, null, null, null, 3, 0, 0, false, false, false, false));
                }
                r5.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                1S9 r17 = Fv5.A0t();
                ArrayList arrayListA0z2 = 001.A0z();
                for (C5157Mhw c5157Mhw : nex.A04) {
                    boolean zA03 = C3509LuD.A03(c5157Mhw, z9, z10);
                    String str6 = c5157Mhw.A03;
                    boolean zA1W = 001.A1W(c5157Mhw.A02, 0Rv.A00);
                    C6568NMq c6568NMqA01 = C6568NMq.A01(c5157Mhw, obj2, 17);
                    C2896LkK c2896LkK = new C2896LkK();
                    c2896LkK.A00 = str6;
                    c2896LkK.A03 = zA1W;
                    c2896LkK.A02 = zA03;
                    c2896LkK.A01 = c6568NMqA01;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c2896LkK);
                }
                r5.add(new 2IP(r6, r17, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                return 39B.A07(r5);
        }
    }
}
