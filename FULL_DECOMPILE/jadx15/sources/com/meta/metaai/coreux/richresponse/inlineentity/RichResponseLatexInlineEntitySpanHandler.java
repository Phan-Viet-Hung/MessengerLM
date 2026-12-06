package com.meta.metaai.coreux.richresponse.inlineentity;

import X.001;
import X.04M;
import X.0Rv;
import X.0fi;
import X.18k;
import X.1Eu;
import X.1G9;
import X.1HI;
import X.1KD;
import X.5Bx;
import X.5Oq;
import X.7Bs;
import X.7Yu;
import X.ANT;
import X.AbstractC4347MLs;
import X.AbstractC5322MmR;
import X.C3984M7h;
import X.C4658MYg;
import X.C4800Mbr;
import X.C4834McQ;
import X.C5229Mk8;
import X.C5426Mph;
import X.C6434NGc;
import X.FZ3;
import X.L89;
import X.LB4;
import X.LB5;
import X.LBC;
import X.MNO;
import X.MNP;
import X.MNQ;
import X.MOE;
import X.NGN;
import X.NHk;
import X.NT5;
import X.csz;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ReplacementSpan;
import android.util.LruCache;
import java.util.Map;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RichResponseLatexInlineEntitySpanHandler implements NT5 {
    public static final LruCache A06 = new LruCache(100);
    public float A00;
    public int A01;
    public int A02;
    public C4658MYg A03;
    public Float A04;
    public Map A05;

    private final MOE A00(Context context, MNQ mnq) {
        String str = mnq.A01;
        int i = 7Bs.A0D(context.getApplicationContext()).heightPixels;
        Map map = this.A05;
        csz.A0n(str);
        csz.A0f(map);
        MOE moe = new MOE();
        moe.A01 = str;
        moe.A00 = i;
        moe.A02 = map;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return moe;
    }

    public static final MNQ A01(C3984M7h c3984M7h) {
        String string;
        C4800Mbr c4800MbrA00 = C4800Mbr.A00(c3984M7h);
        C4834McQ c4834McQ = c3984M7h.A00;
        Uri uri = c4834McQ.A00;
        if (uri == null || (string = uri.toString()) == null) {
            return null;
        }
        Long l = c4834McQ.A06;
        long jLongValue = l != null ? l.longValue() : 1KD.A01.A07();
        MNQ mnq = new MNQ();
        mnq.A01 = string;
        mnq.A00 = jLongValue;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c4800MbrA00 == null) {
            return mnq;
        }
        LruCache lruCache = A06;
        synchronized (lruCache) {
            MNQ mnq2 = (MNQ) lruCache.get(c4800MbrA00);
            if (mnq2 == null) {
                lruCache.put(c4800MbrA00, mnq);
            } else {
                mnq = mnq2;
            }
        }
        return mnq;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    private final C5229Mk8 A02(MNP mnp, C3984M7h c3984M7h, int i) {
        int iIntValue;
        int iIntValue2;
        float fFloatValue;
        float fMin;
        float fMin2;
        Float f;
        Float f2 = this.A04;
        if (f2 == null) {
            return null;
        }
        float fFloatValue2 = f2.floatValue();
        C4834McQ c4834McQ = c3984M7h.A00;
        Integer num = c4834McQ.A05;
        if (num == null || (iIntValue = num.intValue()) <= 0) {
            iIntValue = 1;
        }
        Integer num2 = c4834McQ.A04;
        if (num2 == null || (iIntValue2 = num2.intValue()) <= 0) {
            iIntValue2 = 1;
        }
        Float f3 = c4834McQ.A02;
        float f4 = 0.0f;
        if (f3 != null) {
            fFloatValue = f3.floatValue();
            if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
                fFloatValue = 1.0f;
            }
        } else {
            fFloatValue = 1.0f;
        }
        Float f5 = c4834McQ.A03;
        if (f5 != null) {
            float fFloatValue3 = f5.floatValue();
            if (Math.abs(fFloatValue3) <= Float.MAX_VALUE && fFloatValue3 > 0.0f) {
                float f6 = iIntValue2;
                if (fFloatValue3 < f6 / 2.0f && (f = c4834McQ.A01) != null) {
                    float fFloatValue4 = f.floatValue();
                    if (Math.abs(fFloatValue4) <= Float.MAX_VALUE && fFloatValue4 >= 0.0f && fFloatValue4 <= f6) {
                        f4 = fFloatValue3;
                    }
                }
            }
        }
        Float f7 = c4834McQ.A01;
        int i2 = mnp != null ? mnp.A01 : 0;
        if (i <= 0 || f4 <= 0.0f) {
            fMin = 0.0f;
        } else {
            float f8 = iIntValue2 / i;
            fMin = Math.min(f4, i2 * f8) - f8;
            if (fMin < 0.0f) {
                fMin = 0.0f;
            }
        }
        int i3 = mnp != null ? mnp.A00 : 0;
        if (i <= 0 || f4 <= 0.0f) {
            fMin2 = 0.0f;
        } else {
            float f9 = iIntValue2 / i;
            fMin2 = Math.min(f4, i3 * f9) - f9;
            if (fMin2 < 0.0f) {
                fMin2 = 0.0f;
            }
        }
        C5229Mk8 c5229Mk8 = new C5229Mk8();
        c5229Mk8.A05 = iIntValue;
        c5229Mk8.A04 = iIntValue2;
        c5229Mk8.A01 = fFloatValue;
        c5229Mk8.A00 = fFloatValue2;
        c5229Mk8.A06 = f7;
        c5229Mk8.A03 = fMin;
        c5229Mk8.A02 = fMin2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5229Mk8;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    public static /* synthetic */ Object A03(Context context, SpannableStringBuilder spannableStringBuilder, RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler, C3984M7h c3984M7h, 5Bx r18, int i, int i2, int i3, int i4, int i5) {
        NGN ngn;
        int i6 = i;
        int i7 = i2;
        int i8 = i3;
        C3984M7h c3984M7h2 = c3984M7h;
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        Context context2 = context;
        RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler2 = richResponseLatexInlineEntitySpanHandler;
        if (r18 instanceof NGN) {
            ngn = (NGN) r18;
            if (ngn.$t == 1) {
                int i9 = ngn.A01;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    ngn.A01 = i9 - Integer.MIN_VALUE;
                } else {
                    ngn = new NGN(richResponseLatexInlineEntitySpanHandler2, r18, 1);
                }
            } else {
                ngn = new NGN(richResponseLatexInlineEntitySpanHandler2, r18, 1);
            }
        } else {
            ngn = new NGN(richResponseLatexInlineEntitySpanHandler2, r18, 1);
        }
        Object objA06 = ngn.A0A;
        1HI r1 = 1HI.A02;
        int i10 = ngn.A01;
        if (i10 == 0) {
            04M.A01(objA06);
            ngn.A06 = richResponseLatexInlineEntitySpanHandler2;
            ngn.A07 = context;
            ngn.A08 = spannableStringBuilder;
            ngn.A09 = c3984M7h2;
            ngn.A02 = i6;
            ngn.A03 = i7;
            ngn.A04 = i8;
            ngn.A05 = i4;
            ngn.A00 = i5;
            ngn.A01 = 1;
            objA06 = richResponseLatexInlineEntitySpanHandler2.A06(context, c3984M7h2, ngn);
            if (objA06 == r1) {
                return r1;
            }
        } else {
            if (i10 != 1) {
                throw 18k.A0i();
            }
            i8 = ngn.A04;
            i7 = ngn.A03;
            i6 = ngn.A02;
            c3984M7h2 = (C3984M7h) ngn.A09;
            spannableStringBuilder2 = (SpannableStringBuilder) ngn.A08;
            context2 = (Context) ngn.A07;
            richResponseLatexInlineEntitySpanHandler2 = (RichResponseLatexInlineEntitySpanHandler) ngn.A06;
            04M.A01(objA06);
        }
        Bitmap bitmap = (Bitmap) objA06;
        if (bitmap != null) {
            richResponseLatexInlineEntitySpanHandler2.A05(context2, bitmap, spannableStringBuilder2, c3984M7h2, i6, i7, i8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public static /* synthetic */ Object A04(Context context, RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler, String str, 5Bx r13, long j) {
        boolean z;
        Map map = richResponseLatexInlineEntitySpanHandler.A05;
        if (richResponseLatexInlineEntitySpanHandler.A03 == null) {
            z = richResponseLatexInlineEntitySpanHandler.A04 != null;
        }
        return AbstractC5322MmR.A04(context, str, map, r13, 7Bs.A0D(context).heightPixels, j, z, 001.A1T(richResponseLatexInlineEntitySpanHandler.A04));
    }

    private final void A05(Context context, Bitmap bitmap, SpannableStringBuilder spannableStringBuilder, C3984M7h c3984M7h, int i, int i2, int i3) {
        int iFloatValue;
        int i4;
        int iIntValue;
        int iFloatValue2;
        int iIntValue2;
        int iFloatValue3;
        Integer numValueOf;
        float f;
        MNQ mnqA01;
        Float f2 = this.A04;
        if (f2 != null) {
            Object[] spans = spannableStringBuilder.getSpans(i, i2, ReplacementSpan.class);
            csz.A0a(spans);
            for (Object obj : spans) {
                if (((obj instanceof LBC) || (obj instanceof LB5) || (obj instanceof LB4)) && spannableStringBuilder.getSpanStart(obj) == i && spannableStringBuilder.getSpanEnd(obj) == i2) {
                    spannableStringBuilder.removeSpan(obj);
                }
            }
        }
        C4658MYg c4658MYg = this.A03;
        MNP mnp = null;
        Bitmap bitmapCreateScaledBitmap = bitmap;
        if (c4658MYg != null && (mnqA01 = A01(c3984M7h)) != null) {
            MOE moeA00 = A00(context, mnqA01);
            synchronized (c4658MYg.A00) {
                MNO mnoA00 = C4658MYg.A00(moeA00, c4658MYg);
                if (mnoA00 != null && mnoA00.A00 == bitmapCreateScaledBitmap) {
                    mnp = mnoA00.A01;
                }
            }
        }
        C5229Mk8 c5229Mk8A02 = A02(mnp, c3984M7h, bitmapCreateScaledBitmap.getHeight());
        if (c5229Mk8A02 != null) {
            numValueOf = Integer.valueOf(this.A02);
            f = this.A00;
            i4 = 0;
        } else {
            csz.A0n(c3984M7h);
            Float f3 = c3984M7h.A00.A02;
            if (f3 == null || (iFloatValue = (int) f3.floatValue()) <= 0) {
                iFloatValue = 1;
            }
            i4 = 0 / iFloatValue;
            C4834McQ c4834McQ = c3984M7h.A00;
            Integer num = c4834McQ.A05;
            if (num == null || (iIntValue = num.intValue()) <= 0) {
                iIntValue = 1;
            }
            int i5 = iIntValue * this.A01;
            Float f4 = c4834McQ.A02;
            if (f4 == null || (iFloatValue2 = (int) f4.floatValue()) <= 0) {
                iFloatValue2 = 1;
            }
            int i6 = i5 / iFloatValue2;
            C4834McQ c4834McQ2 = c3984M7h.A00;
            Integer num2 = c4834McQ2.A04;
            if (num2 == null || (iIntValue2 = num2.intValue()) <= 0) {
                iIntValue2 = 1;
            }
            int i7 = iIntValue2 * this.A01;
            Float f5 = c4834McQ2.A02;
            if (f5 == null || (iFloatValue3 = (int) f5.floatValue()) <= 0) {
                iFloatValue3 = 1;
            }
            0fi.A00(bitmapCreateScaledBitmap);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, i6, i7 / iFloatValue3, true);
            numValueOf = Integer.valueOf(this.A02);
            f = this.A00;
            c5229Mk8A02 = null;
        }
        spannableStringBuilder.setSpan(new LB5(context, bitmapCreateScaledBitmap, c5229Mk8A02, numValueOf, f, i4), i, i2, i3);
        if (f2 != null) {
            C5426Mph.A02(spannableStringBuilder, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.MNQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    public final Object A06(Context context, C3984M7h c3984M7h, 5Bx r22) {
        boolean z;
        C6434NGc c6434NGc;
        Object objA00;
        Object objA01;
        if (r22 instanceof C6434NGc) {
            z = ((C6434NGc) r22).$t == 0;
        }
        if (z) {
            c6434NGc = (C6434NGc) r22;
            int i = c6434NGc.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6434NGc.A00 = i - Integer.MIN_VALUE;
            } else {
                c6434NGc = new C6434NGc(this, r22, 0);
            }
        } else {
            c6434NGc = new C6434NGc(this, r22, 0);
        }
        Object objA04 = c6434NGc.A06;
        1HI r4 = 1HI.A02;
        int i2 = c6434NGc.A00;
        if (i2 == 0) {
            04M.A01(objA04);
            objA00 = C4800Mbr.A00(c3984M7h);
            objA01 = A01(c3984M7h);
            if (objA01 == 0) {
                return null;
            }
            C4658MYg c4658MYg = this.A03;
            if (c4658MYg != null) {
                Context applicationContext = context.getApplicationContext();
                MOE moeA00 = A00(context, objA01);
                FZ3 fz3 = new FZ3(applicationContext, (Object) objA01, this, (5Bx) null, 13);
                c6434NGc.A01 = null;
                c6434NGc.A02 = null;
                c6434NGc.A03 = objA00;
                c6434NGc.A04 = objA01;
                c6434NGc.A05 = null;
                c6434NGc.A00 = 1;
                synchronized (c4658MYg.A00) {
                    MNO mnoA00 = C4658MYg.A00(moeA00, c4658MYg);
                    if (mnoA00 != null) {
                        objA04 = mnoA00.A00;
                    } else {
                        Map map = c4658MYg.A02;
                        7Yu r1 = (5Oq) map.get(moeA00);
                        if (r1 == null) {
                            r1 = 1G9.A01(0Rv.A01, 1Eu.A00, new NHk(moeA00, c4658MYg, fz3, null, 1), c4658MYg.A03);
                            map.put(moeA00, r1);
                            r1.DtN(L89.A00(moeA00, c4658MYg, r1, 76));
                        }
                        objA04 = r1.AQi(c6434NGc);
                    }
                }
            } else {
                String str = objA01.A01;
                long j = objA01.A00;
                c6434NGc.A01 = null;
                c6434NGc.A02 = null;
                c6434NGc.A03 = objA00;
                c6434NGc.A04 = objA01;
                c6434NGc.A00 = 2;
                objA04 = A04(context, this, str, c6434NGc, j);
            }
            if (objA04 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw 18k.A0i();
            }
            objA01 = c6434NGc.A04;
            objA00 = c6434NGc.A03;
            04M.A01(objA04);
        }
        if (objA04 != null || objA00 == null) {
            return objA04;
        }
        LruCache lruCache = A06;
        synchronized (lruCache) {
            if (csz.areEqual(lruCache.get(objA00), objA01)) {
                lruCache.remove(objA00);
            }
        }
        return objA04;
    }

    @Override // X.NT5
    public /* bridge */ /* synthetic */ Object Diw(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, 5Bx r14, int i, int i2, int i3, int i4, int i5) {
        return A03(context, spannableStringBuilder, this, (C3984M7h) abstractC4347MLs, r14, i, i2, i3, i4, i5);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        Integer num;
        int iIntValue;
        int iFloatValue;
        int iIntValue2;
        int iFloatValue2;
        LBC lbc;
        MNQ mnqA01;
        Bitmap bitmap;
        C3984M7h c3984M7h = (C3984M7h) abstractC4347MLs;
        ?? A1a = ANT.A1a(context, spannableStringBuilder, c3984M7h);
        C4658MYg c4658MYg = this.A03;
        if (c4658MYg != null && (mnqA01 = A01(c3984M7h)) != null) {
            MOE moeA00 = A00(context, mnqA01);
            synchronized (c4658MYg.A00) {
                MNO mnoA00 = C4658MYg.A00(moeA00, c4658MYg);
                bitmap = mnoA00 != null ? mnoA00.A00 : null;
            }
            if (bitmap != null) {
                A05(context, bitmap, spannableStringBuilder, c3984M7h, i, i2, i3);
                return;
            }
        }
        C4834McQ c4834McQ = c3984M7h.A00;
        Integer num2 = c4834McQ.A04;
        if (num2 == null || num2.intValue() < A1a || (num = c4834McQ.A05) == null || num.intValue() < A1a) {
            return;
        }
        C5229Mk8 c5229Mk8A02 = A02(null, c3984M7h, 0);
        if (c5229Mk8A02 != null) {
            lbc = new LBC();
            lbc.A01 = null;
            lbc.A03 = null;
            lbc.A02 = null;
            lbc.A00 = c5229Mk8A02;
        } else {
            C4834McQ c4834McQ2 = c3984M7h.A00;
            Integer num3 = c4834McQ2.A05;
            if (num3 == null || (iIntValue = num3.intValue()) <= 0) {
                iIntValue = 1;
            }
            int i6 = iIntValue * this.A01;
            Float f = c4834McQ2.A02;
            if (f == null || (iFloatValue = (int) f.floatValue()) <= 0) {
                iFloatValue = 1;
            }
            int i7 = i6 / iFloatValue;
            C4834McQ c4834McQ3 = c3984M7h.A00;
            Integer num4 = c4834McQ3.A04;
            if (num4 == null || (iIntValue2 = num4.intValue()) <= 0) {
                iIntValue2 = 1;
            }
            int i8 = iIntValue2 * this.A01;
            Float f2 = c4834McQ3.A02;
            if (f2 == null || (iFloatValue2 = (int) f2.floatValue()) <= 0) {
                iFloatValue2 = 1;
            }
            Integer numValueOf = Integer.valueOf(i7);
            Integer numValueOf2 = Integer.valueOf(i8 / iFloatValue2);
            lbc = new LBC();
            lbc.A01 = null;
            lbc.A03 = numValueOf;
            lbc.A02 = numValueOf2;
            lbc.A00 = null;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Float f3 = this.A04;
        if (f3 != null) {
            Object[] spans = spannableStringBuilder.getSpans(i, i2, LBC.class);
            csz.A0a(spans);
            for (Object obj : spans) {
                if (spannableStringBuilder.getSpanStart(obj) == i && spannableStringBuilder.getSpanEnd(obj) == i2) {
                    spannableStringBuilder.removeSpan(obj);
                }
            }
        }
        spannableStringBuilder.setSpan(lbc, i, i2, i3);
        if (f3 != null) {
            C5426Mph.A02(spannableStringBuilder, i);
        }
    }
}
