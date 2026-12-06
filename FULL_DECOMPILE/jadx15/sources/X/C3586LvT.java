package X;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: X.LvT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3586LvT extends 1NX {
    public static final java.util.Map A04 = 18k.A13();
    public static final AtomicLong A05 = new AtomicLong(0);
    public static final String A06 = 3C9.A0F(" ", 200);
    public N6E A00;
    public String A01;
    public C5309Mm7 A02;
    public boolean A03;

    public static final 2IP A03() {
        20X r24 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        String str = A06;
        MGV mgv = MGV.A05;
        arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A3c, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2IP A04(Bitmap bitmap, 65P r35, float f, float f2) {
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setShape(0);
        AbstractC5346Mmq.A0O(gradientDrawableA09, r35, MGY.A2w);
        gradientDrawableA09.setCornerRadius(f);
        if (bitmap == null) {
            return new 2IP(20Y.A02(gradientDrawableA09, Fv5.A0Q(AbstractC1603L6w.A0F(1Rt.A02), 100.0f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        8f6 r13 = 8f6.A00(f);
        C2346LaV c2346LaV = new C2346LaV(5, 2.0f, 0);
        20X r4 = 1Rt.A02;
        1Rt r23 = 20Y.A0C(4bK.A01(r35.BMg(), 20Y.A02(gradientDrawableA09, Fv5.A0Q(AbstractC1603L6w.A0F(r4), 100.0f)), "blurred_thumbnail"), f2);
        ArrayList arrayListA0z = 001.A0z();
        8f4 r0 = 8f3.A04;
        arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r13, new 8vy(bitmap), c2346LaV, Fv5.A0Q(r4, 100.0f), "MetaAIVideoResultComponent", 0, false, true, false, false));
        return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03a7, code lost:
    
        r4 = X.Fv7.A04(r27);
        r55 = X.Fv3.A0x(r26);
        r7 = (android.graphics.Bitmap) r18.getValue();
        r5 = (android.graphics.Bitmap) r24.getValue();
        r18 = X.L81.A0K(r27, r26, 64);
        r17 = new X.C6605NOc(17, r58, r57, r6);
        r54 = X.C6563NMl.A03(r25, 162);
        r11 = X.Fv7.A02(r22);
        r52 = X.C6612NOj.A03(r24, 125);
        r8 = X.AbstractC5346Mmq.A07(r58, X.MGT.A0M);
        r10 = r58.A0D;
        r14 = X.AbstractC1601L6u.A00(r10.A0E, r8);
        r6 = r57.A00;
        r2 = r6.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x03f4, code lost:
    
        if (r2 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x03f6, code lost:
    
        r22 = r2.A06.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03fc, code lost:
    
        r8 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03fe, code lost:
    
        if (r5 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0400, code lost:
    
        r8 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0401, code lost:
    
        r16 = X.C5309Mm7.A02(X.InterfaceC7026Nbv.class, r21, r57.A02);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x040d, code lost:
    
        if (r16.hasNext() == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x040f, code lost:
    
        r9 = X.001.A1A(r16);
        r2 = X.Fv3.A15(r9);
        r15 = r9.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x041f, code lost:
    
        if (X.Fv4.A1b(X.InterfaceC7026Nbv.class, r2) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0423, code lost:
    
        if ((r15 instanceof X.InterfaceC7026Nbv) != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0425, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0427, code lost:
    
        r9 = X.1Rt.A02;
        r13 = X.AbstractC1604L6x.A0I(r9, 100.0f, r11);
        r11 = X.001.A0z();
        r11.add(A04(r7, r58, r14, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x043a, code lost:
    
        if (r5 == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x043c, code lost:
    
        r31 = X.8f6.A00(r14);
        r41 = X.4bK.A01(r10, X.Fv5.A0Q(X.AbstractC1603L6w.A0F(r9), 100.0f), "hq_thumbnail");
        r8 = X.001.A0z();
        r7 = X.8f3.A04;
        r8.add(new X.TlG((android.graphics.ColorFilter) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, android.widget.ImageView.ScaleType.CENTER_CROP, (X.InterfaceC6733NTb) null, r31, new X.8vy(r5), (X.5Tr) null, X.Fv5.A0Q(r9, 100.0f), "MetaAIVideoResultComponent", 0, false, true, false, false));
        r11.add(new X.2IP(r41, (X.1S9) null, (X.1S9) null, (X.2JS) null, (X.2JS) null, (X.2JR) null, (X.5tT) null, (java.lang.String) null, r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0497, code lost:
    
        r11.add(A03());
        r5 = r6.A04;
        r7 = X.0Rv.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x04a2, code lost:
    
        if (r5 != r7) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x04a4, code lost:
    
        r21 = X.Fv5.A0Q(X.AbstractC1603L6w.A0F(r9), 100.0f);
        r25 = X.2JS.A04;
        r26 = X.2JR.A03;
        r5 = X.001.A0z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x04b6, code lost:
    
        if (r57.A03 == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x04b8, code lost:
    
        if (r53 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x04ba, code lost:
    
        if (r20 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x04bc, code lost:
    
        if (r15 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x04be, code lost:
    
        r0 = new X.C3525LuU(r23, r6.A02, null, new X.NOU(r58, r57, r15, r20, r53, 4), 0.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x04e2, code lost:
    
        r5.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x04e5, code lost:
    
        r11.add(new X.2IP(r21, (X.1S9) null, (X.1S9) null, (X.2JS) null, r25, r26, (X.5tT) null, (java.lang.String) null, r5, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0511, code lost:
    
        return new X.2IP(r13, (X.1S9) null, (X.1S9) null, (X.2JS) null, (X.2JS) null, (X.2JR) null, (X.5tT) null, (java.lang.String) null, r11, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0512, code lost:
    
        if (r51 == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0515, code lost:
    
        if (r4 != (-1)) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0517, code lost:
    
        if (r55 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0519, code lost:
    
        r0 = new X.C3525LuU(r23, r6.A02, null, new X.C6603NOa(r58, r15, r57, r55, 7), 0.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x053d, code lost:
    
        if (r4 != (-2)) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x053f, code lost:
    
        r0 = new X.C3525LuU(X.0Rv.A0N, null, null, new X.NNZ(r57, r18, r52, r17, r54, r22, 2), 0.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0562, code lost:
    
        if (r4 < 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0564, code lost:
    
        r0 = new X.C3525LuU(r19, null, X.C6563NMl.A03(r18, 160), null, r4, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0580, code lost:
    
        r49 = new X.NNZ(r57, r18, r52, r17, r54, r22, 3);
        r0 = r6.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0591, code lost:
    
        if (r0 == null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0593, code lost:
    
        r1 = r0.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0598, code lost:
    
        r0 = new X.C3525LuU(r7, null, null, r49, 0.0f, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x05ad, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x05b0, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x05b4, code lost:
    
        r22 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0277, code lost:
    
        if (r51 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x031b, code lost:
    
        if (r4 != false) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.1Jx render(X.2Gk r58) {
        /*
            Method dump skipped, instruction units count: 1469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3586LvT.render(X.2Gk):X.1Jx");
    }
}
