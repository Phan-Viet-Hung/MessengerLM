package com.meta.metaai.imagine.creation.impl.data;

import X.001;
import X.02y;
import X.04M;
import X.18k;
import X.18m;
import X.1DJ;
import X.1G9;
import X.1HI;
import X.39B;
import X.3Bd;
import X.3Bf;
import X.5Bx;
import X.5zU;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1603L6w;
import X.AbstractC4956MeQ;
import X.C4330MLb;
import X.C5104Mh4;
import X.C5139Mhe;
import X.C5310MmB;
import X.C6086N1k;
import X.C6437NGf;
import X.Dhg;
import X.Dhh;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.InterfaceC6831NXa;
import X.M4F;
import X.M5J;
import X.MCP;
import X.NGE;
import X.NGZ;
import X.NI3;
import X.NIA;
import X.NRF;
import X.NXZ;
import X.QJa;
import X.Yoq;
import X.afs;
import X.csz;
import X.fum;
import android.app.Application;
import android.graphics.Bitmap;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineEditRepository {
    public final Application A00;
    public final InterfaceC6707NSb A01;
    public final C5310MmB A02;
    public final M5J A03;
    public final ImageAspectRatio A04;
    public final ImagineNetworkService A05;
    public final 5zU A06;
    public final Yoq A07;
    public final Yoq A08;
    public final Fuk A09;
    public final Fuk A0A;
    public final Fuk A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final MetaAIFeedbackNetworkService A0E;
    public final Function0 A0F;
    public final Yoq A0G;

    public ImagineEditRepository(Application application, InterfaceC6707NSb interfaceC6707NSb, C5310MmB c5310MmB, ImageAspectRatio imageAspectRatio, ImagineNetworkService imagineNetworkService, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, Function0 function0, 5zU r13, boolean z, boolean z2) {
        C5104Mh4 c5104Mh4;
        csz.A0i(c5310MmB);
        this.A01 = interfaceC6707NSb;
        this.A00 = application;
        this.A05 = imagineNetworkService;
        this.A06 = r13;
        this.A04 = imageAspectRatio;
        this.A02 = c5310MmB;
        this.A0C = z;
        this.A0D = z2;
        this.A0F = function0;
        this.A0E = metaAIFeedbackNetworkService;
        M5J m5j = new M5J();
        this.A03 = m5j;
        3Bf r0 = Dhg.A11(new C5104Mh4(001.A0z(), -1));
        this.A08 = r0;
        this.A0B = r0;
        3Bf r1 = 3Bd.A00((Object) null);
        this.A0G = r1;
        this.A0A = r1;
        3Bf r2 = 3Bd.A00(QJa.A00);
        this.A07 = r2;
        this.A09 = r2;
        application.registerComponentCallbacks(m5j);
        if (!this.A0D || (c5104Mh4 = ((C4330MLb) 1DJ.A06(this.A01, 131281)).A01) == null) {
            return;
        }
        Dhh.A1I(this.A08, c5104Mh4);
    }

    public static C5139Mhe A00(C5139Mhe c5139Mhe, ImagineGeneratedMedia imagineGeneratedMedia) {
        boolean z = c5139Mhe.A04;
        boolean z2 = c5139Mhe.A05;
        String str = c5139Mhe.A03;
        return new C5139Mhe(c5139Mhe.A00, imagineGeneratedMedia, c5139Mhe.A02, str, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public static final Object A01(Bitmap bitmap, NRF nrf, ImagineEditRepository imagineEditRepository, 5Bx r9) throws Exception {
        C6437NGf c6437NGfA00;
        if (r9 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r9;
            if (c6437NGfA00.$t == 13) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(imagineEditRepository, r9, 13);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(imagineEditRepository, r9, 13);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(imagineEditRepository, r9, 13);
        }
        Object objA07 = c6437NGfA00.A04;
        1HI r4 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA07);
            c6437NGfA00.A01 = null;
            c6437NGfA00.A02 = nrf;
            c6437NGfA00.A00 = 1;
            objA07 = bitmap == null ? null : imagineEditRepository.A05.A07(bitmap, c6437NGfA00);
            if (objA07 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objA07);
                return objA07;
            }
            nrf = (NRF) c6437NGfA00.A02;
            04M.A01(objA07);
        }
        String str = (String) objA07;
        if (str == null) {
            if (nrf != null) {
                C6086N1k.A00((C6086N1k) nrf, "image_upload_failure");
            }
            return null;
        }
        if (nrf != null) {
            C6086N1k.A00((C6086N1k) nrf, "image_upload_success");
        }
        ImagineNetworkService imagineNetworkService = imagineEditRepository.A05;
        C6437NGf.A02(c6437NGfA00, 2);
        Object objA0F = imagineNetworkService.A0F(str, c6437NGfA00);
        return objA0F == r4 ? r4 : objA0F;
    }

    public static final void A02(ImagineEditRepository imagineEditRepository, ImagineError imagineError) {
        while (!AbstractC1601L6u.A1b(imagineError, imagineEditRepository.A0G)) {
        }
        imagineEditRepository.A02.A06(imagineError != null ? imagineError.toString() : null);
        ImagineError imagineError2 = null;
        if (!(imagineError instanceof ImagineError.NoMEmuProfile)) {
            imagineError2 = imagineError;
        }
        C5139Mhe c5139MheA04 = imagineEditRepository.A04();
        if (c5139MheA04 != null) {
            imagineEditRepository.A0C(new C5139Mhe(imagineError2, c5139MheA04.A01, null, null, false, false), null);
        }
    }

    public static final void A03(ImagineEditRepository imagineEditRepository, String str, List list) {
        Object value;
        C5104Mh4 c5104Mh4;
        ArrayList arrayListA02;
        Yoq yoq = imagineEditRepository.A08;
        do {
            value = yoq.getValue();
            c5104Mh4 = (C5104Mh4) value;
            List list2 = c5104Mh4.A01;
            arrayListA02 = 39B.A02(list2);
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C5139Mhe c5139MheA00 = (C5139Mhe) it.next();
                ImagineGeneratedMedia imagineGeneratedMedia = c5139MheA00.A01;
                if (csz.areEqual(imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null, str)) {
                    c5139MheA00 = A00(c5139MheA00, ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, null, list, null, 8257535));
                }
                arrayListA02.add(c5139MheA00);
            }
        } while (!yoq.AYl(value, new C5104Mh4(001.A11(arrayListA02), c5104Mh4.A00)));
    }

    public final C5139Mhe A04() {
        Yoq yoq = this.A08;
        List list = AbstractC1603L6w.A0e(yoq).A01;
        int i = AbstractC1603L6w.A0e(yoq).A00;
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return (C5139Mhe) list.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    public final Object A05(Bitmap bitmap, NRF nrf, String str, 5Bx r11, int i) throws Exception {
        NGE nge;
        Object obj;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (r11 instanceof NGE) {
            nge = (NGE) r11;
            if (nge.$t == 0) {
                int i2 = nge.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    nge.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    nge = new NGE(this, r11, 0);
                }
            } else {
                nge = new NGE(this, r11, 0);
            }
        } else {
            nge = new NGE(this, r11, 0);
        }
        Object objA01 = nge.A03;
        1HI r2 = 1HI.A02;
        int i3 = nge.A01;
        if (i3 == 0) {
            04M.A01(objA01);
            nge.A02 = str;
            nge.A00 = i;
            nge.A01 = 1;
            objA01 = A01(bitmap, nrf, this, nge);
            obj = str;
            if (objA01 == r2) {
                return r2;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            i = nge.A00;
            Object obj2 = nge.A02;
            04M.A01(objA01);
            obj = obj2;
        }
        String str2 = (String) objA01;
        if (str2 != null) {
            Yoq yoq = this.A08;
            List list = AbstractC1603L6w.A0e(yoq).A01;
            if (i >= 0 && i < list.size() && (imagineGeneratedMedia = ((C5139Mhe) list.get(i)).A01) != null && imagineGeneratedMedia.A0G.equals(obj)) {
                AbstractC1603L6w.A0e(yoq).A01.set(i, A00((C5139Mhe) list.get(i), ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, str2, null, null, 8388605)));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    public final Object A06(Bitmap bitmap, NRF nrf, 5Bx r10) {
        NGZ ngz;
        C5139Mhe c5139MheA04;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (r10 instanceof NGZ) {
            ngz = (NGZ) r10;
            if (ngz.$t == 11) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r10, 11);
                }
            } else {
                ngz = new NGZ(this, r10, 11);
            }
        } else {
            ngz = new NGZ(this, r10, 11);
        }
        Object objA01 = ngz.A03;
        1HI r1 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            NGZ.A01(ngz, 1);
            objA01 = A01(bitmap, nrf, this, ngz);
            if (objA01 == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        String str = (String) objA01;
        if (str == null || (c5139MheA04 = A04()) == null || (imagineGeneratedMedia = c5139MheA04.A01) == null) {
            return false;
        }
        C5139Mhe c5139MheA00 = A00(c5139MheA04, ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, str, null, null, 8388605));
        Dhg.A1K(this.A08, (Object) null, new C5104Mh4(001.A0z(), -1));
        A0C(c5139MheA00, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    public final Object A07(MCP mcp, String str, String str2, 5Bx r15) {
        C6437NGf c6437NGfA00;
        if (r15 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r15;
            if (c6437NGfA00.$t == 12) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r15, 12);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r15, 12);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r15, 12);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r2 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            if (str != null && str2 != null) {
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A0E;
                String strA00 = AbstractC4956MeQ.A00(mcp);
                C6437NGf.A02(c6437NGfA00, 1);
                objA00 = metaAIFeedbackNetworkService.A00(str, str2, strA00, "IMAGINE", "FOA_INTENTS", null, c6437NGfA00);
                if (objA00 == r2) {
                    return r2;
                }
            }
            return 001.A0L();
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA00);
        8Jm r3 = (afs) objA00;
        if (r3 instanceof 8Jm) {
            NXZ nxzDfM = ((InterfaceC6831NXa) r3.A00).DfM();
            r3 = AbstractC1600L6t.A0e(Boolean.valueOf(nxzDfM != null && nxzDfM.DAs()));
        } else if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r3 instanceof 8Jm) {
            return r3.A00;
        }
        if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        return 001.A0L();
    }

    public final void A08() {
        Yoq yoq = this.A08;
        int i = AbstractC1603L6w.A0e(yoq).A00;
        if (i > 0) {
            List list = AbstractC1603L6w.A0e(yoq).A01;
            if (((C5139Mhe) list.get(i)).A00 != null) {
                list.remove(i);
                yoq.getValue();
                Dhh.A1I(yoq, new C5104Mh4(list, i - 1));
            }
        }
    }

    public final void A09() {
        A08();
        Yoq yoq = this.A08;
        int i = AbstractC1603L6w.A0e(yoq).A00;
        if (i > 0) {
            List list = AbstractC1603L6w.A0e(yoq).A01;
            csz.A0n(list);
            Dhh.A1I(yoq, new C5104Mh4(list, i - 1));
        }
    }

    public final void A0A() {
        Yoq yoq = this.A08;
        int i = AbstractC1603L6w.A0e(yoq).A00;
        if (i < AbstractC1603L6w.A0e(yoq).A01.size()) {
            int i2 = i + 1;
            List list = AbstractC1603L6w.A0e(yoq).A01;
            csz.A0n(list);
            Dhh.A1I(yoq, new C5104Mh4(list, i2));
        }
    }

    public final void A0B() {
        5zU r2;
        fum fumVarA01;
        ImagineGeneratedMedia imagineGeneratedMedia;
        C5139Mhe c5139MheA04 = A04();
        if (c5139MheA04 != null) {
            if (c5139MheA04.A04) {
                ImagineGeneratedMedia imagineGeneratedMedia2 = c5139MheA04.A01;
                if (imagineGeneratedMedia2 == null || (imagineGeneratedMedia = c5139MheA04.A02) == null) {
                    return;
                }
                String str = c5139MheA04.A03;
                r2 = this.A06;
                fumVarA01 = new NI3(this, imagineGeneratedMedia2, imagineGeneratedMedia, str, null, 3);
            } else {
                ImagineGeneratedMedia imagineGeneratedMedia3 = c5139MheA04.A01;
                if (imagineGeneratedMedia3 == null) {
                    return;
                }
                r2 = this.A06;
                fumVarA01 = NIA.A01(imagineGeneratedMedia3, this, null, 44);
            }
            1G9.A07(fumVarA01, r2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    public final void A0C(C5139Mhe c5139Mhe, Integer num) {
        A08();
        3Bf r4 = this.A08;
        List listSubList = AbstractC1603L6w.A0e(r4).A01;
        int i = AbstractC1603L6w.A0e(r4).A00 + 1;
        if (num != null) {
            int size = listSubList.size();
            int iIntValue = num.intValue();
            if (iIntValue < 0 || iIntValue >= size) {
                if (i != listSubList.size()) {
                    listSubList = listSubList.subList(0, i);
                }
                listSubList.add(c5139Mhe);
            } else {
                listSubList.add(iIntValue, c5139Mhe);
            }
        } else {
            if (i != listSubList.size()) {
                listSubList = listSubList.subList(0, i);
            }
            listSubList.add(c5139Mhe);
        }
        r4.getValue();
        3Bf.A00((Object) null, new C5104Mh4(listSubList, i), r4);
        ImagineGeneratedMedia imagineGeneratedMedia = c5139Mhe.A01;
        if (imagineGeneratedMedia != null) {
            String str = imagineGeneratedMedia.A08;
            if (str.length() == 0 || !18m.A1b(this.A0F)) {
                return;
            }
            MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia.A03;
            1G9.A07(new NI3(mediaEditE2eeParams, this, str, null, 2), this.A06);
        }
    }

    public final void A0D(02y r11) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value;
        int i;
        List list;
        C5139Mhe c5139MheA04 = A04();
        if (c5139MheA04 == null || (imagineGeneratedMedia = c5139MheA04.A01) == null || imagineGeneratedMedia.A0K.equals(r11)) {
            return;
        }
        C5139Mhe c5139MheA00 = A00(c5139MheA04, ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, null, null, r11, 8388479));
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
            C5104Mh4 c5104Mh4 = (C5104Mh4) value;
            i = c5104Mh4.A00;
            list = c5104Mh4.A01;
            list.set(i, c5139MheA00);
        } while (!yoq.AYl(value, new C5104Mh4(list, i)));
    }
}
