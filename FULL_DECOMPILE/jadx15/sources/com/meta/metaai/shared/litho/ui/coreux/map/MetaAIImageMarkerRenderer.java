package com.meta.metaai.shared.litho.ui.coreux.map;

import X.04M;
import X.18k;
import X.1EX;
import X.1G9;
import X.1GE;
import X.1HI;
import X.3CK;
import X.3GG;
import X.5Bx;
import X.MP6;
import X.NGI;
import X.NI3;
import X.QJX;
import X.csz;
import android.content.Context;
import android.graphics.Bitmap;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIImageMarkerRenderer {
    public static final MetaAIImageMarkerRenderer A00 = new MetaAIImageMarkerRenderer();
    public static final 3GG A01 = new 3GG(30);

    public static final Object A00(5Bx r12, int i, boolean z) {
        return 1G9.A00(r12, 1GE.A00, new MapImageMarkerBitmap$createPlaceholderMarkerBitmap$2(null, null, 3.0f, 2.0f, 1.0f, 100, -5197648, -1513240, i, z));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc A[Catch: all -> 0x00c6, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x00bc, B:23:0x0056), top: B:47:0x0056 }] */
    public final Object A01(Context context, String str, 5Bx r17, float f, int i, boolean z) {
        NGI ngi;
        Bitmap bitmap;
        Object obj;
        Object obj2;
        3GG r2;
        float f2 = f;
        int i2 = i;
        boolean z2 = z;
        if (r17 instanceof NGI) {
            ngi = (NGI) r17;
            int i3 = ngi.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ngi.label = i3 - Integer.MIN_VALUE;
            } else {
                ngi = new NGI(this, r17);
            }
        } else {
            ngi = new NGI(this, r17);
        }
        Object objA00 = ngi.result;
        1HI r3 = 1HI.A02;
        int i4 = ngi.label;
        if (i4 != 0) {
            if (i4 == 1) {
                f2 = ngi.F$0;
                i2 = ngi.I$0;
                z2 = ngi.Z$0;
                Object obj3 = ngi.L$3;
                04M.A01(objA00);
                obj = obj3;
            } else {
                if (i4 != 2) {
                    throw 18k.A0i();
                }
                Object obj4 = ngi.L$3;
                04M.A01(objA00);
                obj2 = obj4;
            }
            r2 = A01;
            synchronized (r2) {
                r2.put(obj2, objA00);
            }
            return objA00;
        }
        04M.A01(objA00);
        if (str != null) {
            String str2 = null;
            if (!QJX.A19(str)) {
                str2 = str;
            }
            if (str2 != null) {
                MP6 mp6 = new MP6();
                mp6.A02 = str2;
                mp6.A03 = z2;
                mp6.A01 = i2;
                mp6.A00 = f2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                3GG r4 = A01;
                synchronized (r4) {
                    bitmap = (Bitmap) r4.get(mp6);
                }
                if (bitmap != null) {
                    return bitmap;
                }
                ngi.L$0 = null;
                ngi.L$1 = null;
                ngi.L$2 = null;
                ngi.L$3 = mp6;
                ngi.Z$0 = z2;
                ngi.I$0 = i2;
                ngi.F$0 = f2;
                ngi.label = 1;
                3CK r5 = 1EX.A01();
                csz.A0a(r5);
                objA00 = 1G9.A00(ngi, r5, new NI3(context, str2, (5Bx) null));
                obj = mp6;
                if (objA00 == r3) {
                    return r3;
                }
            }
        }
        return null;
        Bitmap bitmap2 = (Bitmap) objA00;
        if (bitmap2 == null) {
            return null;
        }
        ngi.L$0 = null;
        ngi.L$1 = null;
        ngi.L$2 = null;
        ngi.L$3 = obj;
        ngi.L$4 = null;
        ngi.Z$0 = z2;
        ngi.I$0 = i2;
        ngi.F$0 = f2;
        ngi.label = 2;
        objA00 = 1G9.A00(ngi, 1GE.A00, new MapImageMarkerBitmap$createImageMarkerBitmap$2(bitmap2, null, f2, 1.0f, i2, z2));
        obj2 = obj;
        if (objA00 == r3) {
            return r3;
        }
        r2 = A01;
        synchronized (r2) {
            r2.put(obj2, objA00);
            return objA00;
        }
    }
}
