package com.meta.metaai.coreux.richresponse.inlineentity;

import X.04M;
import X.09E;
import X.0SF;
import X.0Uz;
import X.0V3;
import X.0YG;
import X.0fi;
import X.18k;
import X.18m;
import X.1B2;
import X.1HI;
import X.1KD;
import X.5Bx;
import X.7Bs;
import X.7HS;
import X.AbstractC1605L6y;
import X.AbstractC4347MLs;
import X.AbstractC5322MmR;
import X.C1618L7l;
import X.C4444MPt;
import X.C4831McN;
import X.C5152Mhr;
import X.C5309Mm7;
import X.C6436NGe;
import X.Hq8;
import X.InterfaceC6707NSb;
import X.LAB;
import X.LAC;
import X.LB3;
import X.M7U;
import X.MAG;
import X.MGN;
import X.NGH;
import X.NGZ;
import X.NT5;
import X.NTI;
import X.QJb;
import X.csz;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.LruCache;
import android.util.Size;
import android.util.TypedValue;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RichResponseCitationInlineEntitySpanHandler implements NT5 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Context A04;
    public final 0YG A05;
    public final InterfaceC6707NSb A06;
    public final Hq8 A07;
    public final NTI A08;
    public final Map A09;
    public final 0V3 A0A;
    public final C5309Mm7 A0B;
    public final MGN A0C;
    public final boolean A0D;
    public final LruCache A0E;
    public final Function3 A0F;

    public RichResponseCitationInlineEntitySpanHandler(Context context, 0YG r4, InterfaceC6707NSb interfaceC6707NSb, Hq8 hq8, NTI nti, Map map, Function3 function3, C5309Mm7 c5309Mm7, MGN mgn, int i, int i2, int i3, int i4, boolean z) {
        csz.A0n(context);
        csz.A0i(interfaceC6707NSb);
        csz.A0q(map, 14);
        this.A04 = context;
        this.A03 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A06 = interfaceC6707NSb;
        this.A0B = c5309Mm7;
        this.A01 = i4;
        this.A08 = nti;
        this.A0F = function3;
        this.A07 = hq8;
        this.A0D = z;
        this.A0C = mgn;
        this.A05 = r4;
        this.A09 = map;
        this.A0E = new LruCache(10);
        this.A0A = 0Uz.A01(C1618L7l.A04(this, 117));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c7  */
    private final Bitmap A00(7HS r11, String str) {
        Size size;
        Bitmap bitmapCreateBitmap;
        LruCache lruCache = this.A0E;
        Bitmap bitmap = (Bitmap) lruCache.get(str);
        if (bitmap == null) {
            NTI nti = this.A08;
            bitmap = null;
            if (nti != null) {
                Drawable drawable = this.A04.getDrawable(nti.BuO(r11));
                if (drawable != null) {
                    0V3 r7 = this.A0A;
                    int iA05 = 18m.A05(r7);
                    if (drawable instanceof BitmapDrawable) {
                        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                        if (bitmapDrawable.getBitmap() != null) {
                            Bitmap bitmap2 = bitmapDrawable.getBitmap();
                            csz.A0a(bitmap2);
                            float fMax = Math.max(bitmap2.getWidth(), bitmap2.getHeight()) / iA05;
                            if (fMax < 1.0f) {
                                fMax = 1.0f;
                            }
                            bitmapCreateBitmap = AbstractC1605L6y.A00(bitmap2, fMax);
                        } else {
                            Matrix matrix = new Matrix();
                            if (drawable.getIntrinsicWidth() > 0 || drawable.getIntrinsicHeight() <= 0) {
                                size = new Size(1, 1);
                                drawable.setBounds(0, 0, size.getWidth(), size.getHeight());
                            } else {
                                size = new Size(iA05, iA05);
                                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                                matrix.setRectToRect(new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()), new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), Matrix.ScaleToFit.CENTER);
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
                            csz.A0a(bitmapCreateBitmap);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.setMatrix(matrix);
                            drawable.draw(canvas);
                        }
                    } else {
                        Matrix matrix2 = new Matrix();
                        if (drawable.getIntrinsicWidth() > 0) {
                            size = new Size(1, 1);
                            drawable.setBounds(0, 0, size.getWidth(), size.getHeight());
                        } else {
                            size = new Size(1, 1);
                            drawable.setBounds(0, 0, size.getWidth(), size.getHeight());
                        }
                        bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
                        csz.A0a(bitmapCreateBitmap);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        canvas2.setMatrix(matrix2);
                        drawable.draw(canvas2);
                    }
                    int iA06 = 18m.A05(r7);
                    int iA07 = 18m.A05(r7);
                    0fi.A00(bitmapCreateBitmap);
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, iA06, iA07, true);
                    lruCache.put(str, bitmapCreateScaledBitmap);
                    return bitmapCreateScaledBitmap;
                }
            }
        }
        return bitmap;
    }

    private final LAC A01(Bitmap bitmap, M7U m7u) {
        C4444MPt c4444MPt = m7u.A00;
        String str = c4444MPt.A01;
        if (str == null) {
            return null;
        }
        return new LAC(this.A04, bitmap, str, 6.0f, 2.0f, this.A03, this.A00, c4444MPt.A06);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    public static final Object A02(RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler, M7U m7u, 5Bx r9) {
        NGZ ngz;
        String string;
        7HS r1;
        String strA00;
        if (r9 instanceof NGZ) {
            ngz = (NGZ) r9;
            if (ngz.$t == 9) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(richResponseCitationInlineEntitySpanHandler, r9, 9);
                }
            } else {
                ngz = new NGZ(richResponseCitationInlineEntitySpanHandler, r9, 9);
            }
        } else {
            ngz = new NGZ(richResponseCitationInlineEntitySpanHandler, r9, 9);
        }
        Object objA00 = ngz.A03;
        1HI r2 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            C4444MPt c4444MPt = m7u.A00;
            String str = c4444MPt.A01;
            if (str == null || str.length() == 0) {
                return null;
            }
            ngz.A01 = m7u;
            ngz.A02 = null;
            ngz.A00 = 1;
            objA00 = null;
            if (richResponseCitationInlineEntitySpanHandler.A08 != null) {
                C5152Mhr c5152Mhr = c4444MPt.A05;
                if (c5152Mhr == null || (strA00 = C5152Mhr.A00(c5152Mhr)) == null) {
                    string = null;
                } else {
                    try {
                        Uri uriA04 = 09E.A04(strA00);
                        if (uriA04 != null) {
                            string = uriA04.toString();
                        } else {
                            string = null;
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                C4831McN c4831McN = (C4831McN) QJb.A0y(c4444MPt.A04);
                Integer num = c4831McN != null ? c4831McN.A01 : null;
                if (string != null) {
                    objA00 = A03(richResponseCitationInlineEntitySpanHandler, string, ngz);
                } else if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        r1 = 7HS.A03;
                    } else if (iIntValue == 2) {
                        r1 = 7HS.A08;
                    } else if (iIntValue != 1) {
                        objA00 = null;
                    } else {
                        r1 = 7HS.A05;
                    }
                    objA00 = richResponseCitationInlineEntitySpanHandler.A00(r1, r1.name());
                }
                if (objA00 == r2) {
                    return r2;
                }
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            m7u = (M7U) ngz.A01;
            04M.A01(objA00);
        }
        return richResponseCitationInlineEntitySpanHandler.A01((Bitmap) objA00, m7u);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    public static final Object A03(RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler, String str, 5Bx r12) {
        C6436NGe c6436NGeA00;
        if (r12 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r12;
            if (c6436NGeA00.$t == 8) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(richResponseCitationInlineEntitySpanHandler, r12, 8);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(richResponseCitationInlineEntitySpanHandler, r12, 8);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(richResponseCitationInlineEntitySpanHandler, r12, 8);
        }
        Object objA03 = c6436NGeA00.A02;
        1HI r1 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA03);
            Context context = richResponseCitationInlineEntitySpanHandler.A04;
            long jA07 = 1KD.A01.A07();
            int iA05 = 18m.A05(richResponseCitationInlineEntitySpanHandler.A0A);
            Map map = richResponseCitationInlineEntitySpanHandler.A09;
            C6436NGe.A02(c6436NGeA00);
            objA03 = AbstractC5322MmR.A03(context, str, map, c6436NGeA00, iA05, jA07);
            if (objA03 == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA03);
        }
        Bitmap bitmap = (Bitmap) objA03;
        if (bitmap == null) {
            return null;
        }
        0V3 r0 = richResponseCitationInlineEntitySpanHandler.A0A;
        int iA06 = 18m.A05(r0);
        int iA07 = 18m.A05(r0);
        0fi.A00(bitmap);
        return Bitmap.createScaledBitmap(bitmap, iA06, iA07, true);
    }

    private final String A04(M7U m7u, int i, int i2) {
        Function3 function3;
        if (!this.A0D) {
            return null;
        }
        C4444MPt c4444MPt = m7u.A00;
        String strValueOf = c4444MPt.A01;
        if (strValueOf == null) {
            strValueOf = String.valueOf(c4444MPt.A00);
        }
        return (i <= 0 || i2 <= 0 || (function3 = this.A0F) == null) ? strValueOf : (String) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), strValueOf);
    }

    public static final boolean A05(M7U m7u) {
        String scheme;
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(m7u.A00.A03);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null || (scheme = uriA04.getScheme()) == null) {
            return false;
        }
        return scheme.equals("whatsapp");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    public Object A06(SpannableStringBuilder spannableStringBuilder, M7U m7u, 5Bx r9, int i, int i2, int i3, int i4, int i5) {
        NGH ngh;
        C5152Mhr c5152Mhr;
        if (r9 instanceof NGH) {
            ngh = (NGH) r9;
            int i6 = ngh.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ngh.label = i6 - Integer.MIN_VALUE;
            } else {
                ngh = new NGH(this, r9);
            }
        } else {
            ngh = new NGH(this, r9);
        }
        Object objA02 = ngh.result;
        1HI r4 = 1HI.A02;
        int i7 = ngh.label;
        if (i7 == 0) {
            04M.A01(objA02);
            String str = m7u.A00.A01;
            if (str != null && str.length() != 0 && !(!A05(m7u)) && (c5152Mhr = m7u.A00.A05) != null) {
                String strA00 = C5152Mhr.A00(c5152Mhr);
                Uri uriA04 = null;
                if (strA00 != null) {
                    try {
                        uriA04 = 09E.A04(strA00);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                if (uriA04 != null && uriA04.toString() != null) {
                    ngh.L$0 = null;
                    ngh.L$1 = spannableStringBuilder;
                    ngh.L$2 = m7u;
                    ngh.I$0 = i;
                    ngh.I$1 = i2;
                    ngh.I$2 = i3;
                    ngh.I$3 = i4;
                    ngh.I$4 = i5;
                    ngh.label = 1;
                    objA02 = A02(this, m7u, ngh);
                    if (objA02 == r4) {
                        return r4;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i7 != 1) {
            throw 18k.A0i();
        }
        i5 = ngh.I$4;
        i4 = ngh.I$3;
        i3 = ngh.I$2;
        i2 = ngh.I$1;
        i = ngh.I$0;
        m7u = (M7U) ngh.L$2;
        spannableStringBuilder = (SpannableStringBuilder) ngh.L$1;
        04M.A01(objA02);
        Drawable drawable = (Drawable) objA02;
        String strA04 = A04(m7u, i4, i5);
        if (drawable != null) {
            int i8 = this.A01;
            LB3 lb3 = new LB3(drawable);
            lb3.A00 = i8;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(lb3, i, i2, i3);
            spannableStringBuilder.setSpan(new MAG(this, m7u, strA04), i, i2, i3);
        }
        return Unit.INSTANCE;
    }

    @Override // X.NT5
    public /* bridge */ /* synthetic */ Object Diw(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, 5Bx r13, int i, int i2, int i3, int i4, int i5) {
        return A06(spannableStringBuilder, (M7U) abstractC4347MLs, r13, i, i2, i3, i4, i5);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x0103  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    @Override // X.NT5
    public /* bridge */ /* synthetic */ void DjS(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC4347MLs abstractC4347MLs, int i, int i2, int i3, int i4, int i5) {
        C5152Mhr c5152Mhr;
        String strA00;
        C4831McN c4831McN;
        int iIntValue;
        7HS r4;
        Bitmap bitmapA00;
        String strA01;
        Bitmap bitmapA01;
        Context context2;
        int i6;
        int i7;
        float f;
        String strA0V;
        int iA0C;
        M7U m7u = (M7U) abstractC4347MLs;
        csz.A0o(spannableStringBuilder);
        csz.A0q(m7u, 2);
        Drawable lab = null;
        if (!A05(m7u)) {
            MGN mgn = this.A0C;
            MGN mgn2 = MGN.A02;
            strA0V = (mgn == mgn2 || 18k.A1Y(1B2.A09(), 36319677977476136L) || (iA0C = 18k.A0C(m7u.A00.A04)) <= 0) ? "" : 0SF.A0V("+", iA0C);
            bitmapA01 = A00(7HS.A1T, "link_icon");
            if (bitmapA01 != null) {
                i6 = mgn == mgn2 ? this.A02 : this.A03;
                context2 = this.A04;
                i7 = this.A00;
                f = 4.0f;
                lab = new LAC(context2, bitmapA01, strA0V, f, f, i6, i7, false);
            }
        } else if (A05(m7u)) {
            bitmapA01 = A00(7HS.A0l, "arrow_right_icon");
            if (bitmapA01 != null) {
                context2 = this.A04;
                i6 = this.A03;
                i7 = this.A00;
                f = 4.0f;
                strA0V = "";
                lab = new LAC(context2, bitmapA01, strA0V, f, f, i6, i7, false);
            }
        } else {
            C4444MPt c4444MPt = m7u.A00;
            String str = c4444MPt.A01;
            if (str == null || str.length() == 0) {
                int i8 = c4444MPt.A00;
                Context context3 = this.A04;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 20.0f, 7Bs.A0D(context3));
                lab = new LAB(context3, String.valueOf(i8), this.A03, this.A00);
                lab.setBounds(0, 0, iApplyDimension, iApplyDimension);
            } else if (this.A08 == null) {
                c5152Mhr = m7u.A00.A05;
                if (c5152Mhr != null || (strA00 = C5152Mhr.A00(c5152Mhr)) == null) {
                    lab = A01(null, m7u);
                } else {
                    try {
                        Uri uriA04 = 09E.A04(strA00);
                        if (uriA04 == null || uriA04.toString() == null) {
                            lab = A01(null, m7u);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
            } else {
                C5152Mhr c5152Mhr2 = c4444MPt.A05;
                if (c5152Mhr2 == null || (strA01 = C5152Mhr.A00(c5152Mhr2)) == null) {
                    c4831McN = (C4831McN) QJb.A0y(m7u.A00.A04);
                    if (c4831McN == null) {
                        c5152Mhr = m7u.A00.A05;
                        if (c5152Mhr != null) {
                            lab = A01(null, m7u);
                        } else {
                            lab = A01(null, m7u);
                        }
                    } else {
                        iIntValue = c4831McN.A01.intValue();
                        if (iIntValue != 0) {
                            r4 = 7HS.A03;
                        } else if (iIntValue != 2) {
                            r4 = 7HS.A08;
                        } else if (iIntValue == 1) {
                            r4 = 7HS.A05;
                        } else {
                            c5152Mhr = m7u.A00.A05;
                            if (c5152Mhr != null) {
                                lab = A01(null, m7u);
                            } else {
                                lab = A01(null, m7u);
                            }
                        }
                        bitmapA00 = A00(r4, r4.name());
                        if (bitmapA00 != null) {
                            lab = A01(bitmapA00, m7u);
                        } else {
                            c5152Mhr = m7u.A00.A05;
                            if (c5152Mhr != null) {
                                lab = A01(null, m7u);
                            } else {
                                lab = A01(null, m7u);
                            }
                        }
                    }
                } else {
                    try {
                        Uri uriA05 = 09E.A04(strA01);
                        if (uriA05 == null || uriA05.toString() == null) {
                            c4831McN = (C4831McN) QJb.A0y(m7u.A00.A04);
                            if (c4831McN == null) {
                                c5152Mhr = m7u.A00.A05;
                                if (c5152Mhr != null) {
                                    lab = A01(null, m7u);
                                } else {
                                    lab = A01(null, m7u);
                                }
                            } else {
                                iIntValue = c4831McN.A01.intValue();
                                if (iIntValue != 0) {
                                    r4 = 7HS.A03;
                                } else if (iIntValue != 2) {
                                    r4 = 7HS.A08;
                                } else if (iIntValue == 1) {
                                    r4 = 7HS.A05;
                                } else {
                                    c5152Mhr = m7u.A00.A05;
                                    if (c5152Mhr != null) {
                                        lab = A01(null, m7u);
                                    } else {
                                        lab = A01(null, m7u);
                                    }
                                }
                                bitmapA00 = A00(r4, r4.name());
                                if (bitmapA00 != null) {
                                    lab = A01(bitmapA00, m7u);
                                } else {
                                    c5152Mhr = m7u.A00.A05;
                                    if (c5152Mhr != null) {
                                        lab = A01(null, m7u);
                                    } else {
                                        lab = A01(null, m7u);
                                    }
                                }
                            }
                        } else {
                            c5152Mhr = m7u.A00.A05;
                            if (c5152Mhr != null) {
                                lab = A01(null, m7u);
                            } else {
                                lab = A01(null, m7u);
                            }
                        }
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
            }
        }
        String strA04 = A04(m7u, i4, i5);
        if (lab != null) {
            int i9 = this.A01;
            LB3 lb3 = new LB3(lab);
            lb3.A00 = i9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(lb3, i, i2, i3);
            spannableStringBuilder.setSpan(new MAG(this, m7u, strA04), i, i2, i3);
        }
    }
}
