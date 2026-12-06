package com.meta.metaai.imagine.creation.impl.data;

import X.04M;
import X.0SF;
import X.18k;
import X.1HI;
import X.1KD;
import X.1Zw;
import X.5Bx;
import X.8Jm;
import X.AbstractC5322MmR;
import X.C5310MmB;
import X.M4F;
import X.M5I;
import X.MOG;
import X.MOH;
import X.NGb;
import X.afs;
import X.csz;
import android.app.Application;
import android.graphics.Bitmap;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EmuFlashRepository {
    public Application A00;
    public C5310MmB A01;
    public M5I A02;
    public ImageAspectRatio A03;
    public ImagineNetworkService A04;

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00da  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
    public final Object A00(MOH moh, 5Bx r16) {
        NGb nGb;
        int iA05;
        Object obj;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object obj2;
        Bitmap bitmap;
        if (r16 instanceof NGb) {
            nGb = (NGb) r16;
            if (nGb.$t == 5) {
                int i = nGb.A01;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGb.A01 = i - Integer.MIN_VALUE;
                } else {
                    nGb = new NGb(this, r16, 5);
                }
            } else {
                nGb = new NGb(this, r16, 5);
            }
        } else {
            nGb = new NGb(this, r16, 5);
        }
        Object objA0B = nGb.A05;
        1HI r7 = 1HI.A02;
        int i2 = nGb.A01;
        if (i2 != 0) {
            if (i2 == 1) {
                iA05 = nGb.A00;
                Object obj3 = nGb.A02;
                04M.A01(objA0B);
                obj = obj3;
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                iA05 = nGb.A00;
                imagineGeneratedMedia = (ImagineGeneratedMedia) nGb.A04;
                Object obj4 = nGb.A02;
                04M.A01(objA0B);
                obj2 = obj4;
            }
            bitmap = (Bitmap) objA0B;
            if (bitmap == null) {
                return null;
            }
            csz.A0n(imagineGeneratedMedia);
            MOG mog = new MOG();
            mog.A02 = imagineGeneratedMedia;
            mog.A01 = bitmap;
            mog.A00 = iA05;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02.A00.put(obj2, mog);
            return mog;
        }
        04M.A01(objA0B);
        iA05 = 1Zw.A05(1KD.A00, 1Zw.A0G(Integer.MAX_VALUE));
        C5310MmB c5310MmB = this.A01;
        C5310MmB.A00(c5310MmB).markerStart(325725822, iA05);
        C5310MmB.A00(c5310MmB).markerPoint(325725822, iA05, "query_begin");
        c5310MmB.A0A("entry_point", c5310MmB.A02, iA05);
        c5310MmB.A0A("surface_session_id", c5310MmB.A04, iA05);
        c5310MmB.A0A("bottom_sheet_session_id", c5310MmB.A01, iA05);
        ImagineNetworkService imagineNetworkService = this.A04;
        String str = moh.A01;
        int i3 = moh.A00;
        ImageAspectRatio imageAspectRatio = this.A03;
        String str2 = moh.A02;
        nGb.A02 = moh;
        nGb.A00 = iA05;
        nGb.A01 = 1;
        objA0B = imagineNetworkService.A0B(imageAspectRatio, str, str2, nGb, i3);
        obj = moh;
        if (objA0B == r7) {
            return r7;
        }
        8Jm r9 = (afs) objA0B;
        if (!(r9 instanceof 8Jm)) {
            if (!(r9 instanceof M4F)) {
                throw 18k.A1A();
            }
            Object obj5 = ((M4F) r9).A00;
            if (obj5 instanceof ImagineError.IgnoreMEmu) {
                return null;
            }
            C5310MmB c5310MmB2 = this.A01;
            ImagineError imagineError = (ImagineError) obj5;
            csz.A0n(imagineError);
            String strA00 = imagineError.A00();
            c5310MmB2.A06(strA00 != null ? 0SF.A0o(imagineError.A01(), ": ", strA00) : imagineError.A01());
            return null;
        }
        C5310MmB c5310MmB3 = this.A01;
        imagineGeneratedMedia = (ImagineGeneratedMedia) r9.A00;
        c5310MmB3.A0A("request_id", imagineGeneratedMedia.A0C, iA05);
        c5310MmB3.A0A("response_id", imagineGeneratedMedia.A0D, iA05);
        C5310MmB.A00(c5310MmB3).markerPoint(325725822, iA05, "query_end");
        String str3 = imagineGeneratedMedia.A08;
        String str4 = imagineGeneratedMedia.A0G;
        Application application = this.A00;
        long j = Long.parseLong(str3);
        nGb.A02 = obj;
        nGb.A03 = null;
        nGb.A04 = imagineGeneratedMedia;
        nGb.A00 = iA05;
        nGb.A01 = 2;
        objA0B = AbstractC5322MmR.A05(application, str4, nGb, j);
        obj2 = obj;
        if (objA0B == r7) {
            return r7;
        }
        bitmap = (Bitmap) objA0B;
        if (bitmap == null) {
            return null;
        }
        csz.A0n(imagineGeneratedMedia);
        MOG mog2 = new MOG();
        mog2.A02 = imagineGeneratedMedia;
        mog2.A01 = bitmap;
        mog2.A00 = iA05;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02.A00.put(obj2, mog2);
        return mog2;
    }
}
