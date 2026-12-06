package com.meta.metaai.imagine.edit.data;

import X.001;
import X.02y;
import X.04M;
import X.04P;
import X.072;
import X.18k;
import X.18l;
import X.1DJ;
import X.1HI;
import X.1bk;
import X.39B;
import X.3Bf;
import X.5Bx;
import X.5Mf;
import X.7Br;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC4956MeQ;
import X.AbstractC5295Mlp;
import X.C3916M4g;
import X.C5106Mh6;
import X.C5140Mhf;
import X.C5666Mta;
import X.C6086N1k;
import X.C6353NCc;
import X.C6437NGf;
import X.Dhg;
import X.Dhh;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.InterfaceC6831NXa;
import X.M4F;
import X.M5J;
import X.MCP;
import X.MKY;
import X.MTH;
import X.MU1;
import X.NGZ;
import X.NRF;
import X.NRX;
import X.NXZ;
import X.Yoq;
import X.aVt;
import X.afs;
import X.csz;
import X.fvW;
import android.app.Application;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineEditCanvasRepository {
    public final Application A00;
    public final InterfaceC6707NSb A01;
    public final M5J A02;
    public final ImagineEditCanvasNetworkService A03;
    public final Yoq A04;
    public final Fuk A05;
    public final boolean A06;
    public final boolean A07;
    public final MetaAIFeedbackNetworkService A08;

    public ImagineEditCanvasRepository(Application application, InterfaceC6707NSb interfaceC6707NSb, ImagineEditCanvasNetworkService imagineEditCanvasNetworkService, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, boolean z, boolean z2) {
        C5106Mh6 c5106Mh6;
        csz.A0f(imagineEditCanvasNetworkService);
        this.A01 = interfaceC6707NSb;
        this.A00 = application;
        this.A03 = imagineEditCanvasNetworkService;
        this.A08 = metaAIFeedbackNetworkService;
        this.A06 = z;
        this.A07 = z2;
        M5J m5j = new M5J();
        this.A02 = m5j;
        3Bf r0 = Dhg.A11(new C5106Mh6(001.A0z(), -1));
        this.A04 = r0;
        this.A05 = r0;
        application.registerComponentCallbacks(m5j);
        if (!this.A07 || (c5106Mh6 = ((MKY) 1DJ.A06(this.A01, 131282)).A01) == null) {
            return;
        }
        Dhh.A1I(this.A04, c5106Mh6);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    public static final Object A00(Bitmap bitmap, ImagineEditCanvasRepository imagineEditCanvasRepository, 5Bx r9) {
        C6437NGf c6437NGfA00;
        NRF nrf = null;
        if (r9 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r9;
            if (c6437NGfA00.$t == 18) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(imagineEditCanvasRepository, r9, 18);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(imagineEditCanvasRepository, r9, 18);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(imagineEditCanvasRepository, r9, 18);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r4 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            c6437NGfA00.A01 = null;
            c6437NGfA00.A02 = null;
            c6437NGfA00.A00 = 1;
            if (bitmap == null) {
                objA00 = null;
            } else {
                ImagineSharedNetworkService imagineSharedNetworkService = imagineEditCanvasRepository.A03.A03;
                C3916M4g c3916M4g = C3916M4g.A00;
                objA00 = imagineSharedNetworkService.A00(bitmap, aVt.A00, c6437NGfA00);
            }
            if (objA00 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
                return objA00;
            }
            nrf = (NRF) c6437NGfA00.A02;
            04M.A01(objA00);
        }
        String str = (String) objA00;
        if (str == null) {
            if (nrf != null) {
                C6086N1k.A00((C6086N1k) nrf, "image_upload_failure");
            }
            return null;
        }
        if (nrf != null) {
            C6086N1k.A00((C6086N1k) nrf, "image_upload_success");
        }
        ImagineEditCanvasNetworkService imagineEditCanvasNetworkService = imagineEditCanvasRepository.A03;
        C6437NGf.A02(c6437NGfA00, 2);
        Object objA01 = imagineEditCanvasNetworkService.A03.A01(str, c6437NGfA00, imagineEditCanvasNetworkService.A00);
        return objA01 == r4 ? r4 : objA01;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x009b  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:33:0x012a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0133  */
    /* JADX WARN: Code duplicated, block: B:36:0x0136  */
    /* JADX WARN: Code duplicated, block: B:38:0x0139  */
    public final C6353NCc A01(MediaEditE2eeParams mediaEditE2eeParams, String str, String str2, String str3, List list) {
        boolean z;
        String strA0p;
        boolean z2;
        1bk r7;
        String str4;
        String str5;
        String str6 = str3;
        csz.A0o(str2);
        ImagineEditCanvasNetworkService imagineEditCanvasNetworkService = this.A03;
        04P r14 = null;
        072 r10 = null;
        if (str3 == null) {
            str6 = imagineEditCanvasNetworkService.A07;
        }
        04P r11 = GraphQlCallInput.A02;
        String str7 = null;
        String strA01 = AbstractC5295Mlp.A01(imagineEditCanvasNetworkService.A02);
        csz.A0n(strA01);
        072 r8 = 7Br.A0K(r11, strA01, "surface");
        072.A00(r8, str6, "surface_string_override");
        if (mediaEditE2eeParams != null) {
            r14 = r11;
            MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams.A00;
            String str8 = mediaEditE2eeAttachment.A03;
            r10 = r11.A02();
            072.A00(r10, str8, "attachment_message_otid");
            Long l = mediaEditE2eeAttachment.A02;
            072.A00(r10, l != null ? 18l.A0p(l) : null, "attachment_message_timestamp");
            AbstractC1600L6t.A1R(r10, "content_type", mediaEditE2eeAttachment.A00);
            072.A00(r10, mediaEditE2eeAttachment.A04, "direct_path");
            072.A00(r10, mediaEditE2eeAttachment.A05, "encrypted_hash");
            072.A00(r10, mediaEditE2eeAttachment.A06, "media_key");
            072.A00(r10, String.valueOf(mediaEditE2eeAttachment.A01), "media_key_timestamp");
            072.A00(r10, mediaEditE2eeAttachment.A07, "plaintext_hash");
            z = true;
            Long l2 = mediaEditE2eeParams.A01;
            if (l2 != null) {
                strA0p = 18l.A0p(l2);
                z2 = true;
            }
            r7 = AbstractC1601L6u.A0M();
            r7.A0F("entrypoint_context_type", str2);
            if (z2) {
                str4 = null;
            } else {
                str4 = str;
                if (str == null) {
                    str4 = "";
                }
            }
            r7.A0F("entrypoint_context_id", str4);
            r7.A0F("surface_session_id", imagineEditCanvasNetworkService.A08);
            r7.A0F("surface", "CANVAS");
            if (!z2) {
                strA0p = null;
            }
            r7.A0F("server_thread_key", strA0p);
            if (!z2) {
                z = false;
            }
            if (z) {
                072 r0 = r7.A06();
                if (r10 == null) {
                    r10 = r14.A02();
                }
                r0.A0H(r10, "e2ee_attachment");
            }
            str5 = imagineEditCanvasNetworkService.A06;
            if ("long_press_menu".equals(str5)) {
                str7 = "EDIT_WITH_AI_LONG_PRESS";
            } else if ("three_dot_menu".equals(str5)) {
                str7 = "EDIT_WITH_AI_THREE_DOT_MENU";
            }
            r7.A0F("sub_entrypoint", str7);
            ImagineEditCanvasNetworkService.A01(r7, imagineEditCanvasNetworkService);
            r7.A0G("priority_prompt_ids", list);
            C5666Mta c5666MtaA00 = MTH.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5666MtaA00.A01;
            graphQlQueryParamSet.A06("prompt", "");
            GraphQlQueryParamSet.A00(r8, graphQlQueryParamSet, "surface");
            graphQlQueryParamSet.A06("canvas_type", "IMAGE_EDIT");
            graphQlQueryParamSet.A01(r7, "entrypoint_params");
            5Mf r2 = c5666MtaA00.ASe();
            r2.setFreshCacheAgeMs(60000L);
            r2.setMaxToleratedCacheAgeMs(86400000L);
            r2.setNetworkTimeoutSeconds(imagineEditCanvasNetworkService.A00);
            return new C6353NCc(str, str2, MU1.A00(imagineEditCanvasNetworkService.A01, r2), 0);
        }
        z = false;
        strA0p = null;
        z2 = false;
        r7 = AbstractC1601L6u.A0M();
        r7.A0F("entrypoint_context_type", str2);
        if (z2) {
            str4 = null;
        } else {
            str4 = str;
            if (str == null) {
                str4 = "";
            }
        }
        r7.A0F("entrypoint_context_id", str4);
        r7.A0F("surface_session_id", imagineEditCanvasNetworkService.A08);
        r7.A0F("surface", "CANVAS");
        if (!z2) {
            strA0p = null;
        }
        r7.A0F("server_thread_key", strA0p);
        if (!z2) {
            z = false;
        }
        if (z) {
            072 r1 = r7.A06();
            if (r10 == null) {
                r10 = r14.A02();
            }
            r1.A0H(r10, "e2ee_attachment");
        }
        str5 = imagineEditCanvasNetworkService.A06;
        if ("long_press_menu".equals(str5)) {
            str7 = "EDIT_WITH_AI_LONG_PRESS";
        } else if ("three_dot_menu".equals(str5)) {
            str7 = "EDIT_WITH_AI_THREE_DOT_MENU";
        }
        r7.A0F("sub_entrypoint", str7);
        ImagineEditCanvasNetworkService.A01(r7, imagineEditCanvasNetworkService);
        r7.A0G("priority_prompt_ids", list);
        C5666Mta c5666MtaA01 = MTH.A00();
        GraphQlQueryParamSet graphQlQueryParamSet2 = c5666MtaA01.A01;
        graphQlQueryParamSet2.A06("prompt", "");
        GraphQlQueryParamSet.A00(r8, graphQlQueryParamSet2, "surface");
        graphQlQueryParamSet2.A06("canvas_type", "IMAGE_EDIT");
        graphQlQueryParamSet2.A01(r7, "entrypoint_params");
        5Mf r3 = c5666MtaA01.ASe();
        r3.setFreshCacheAgeMs(60000L);
        r3.setMaxToleratedCacheAgeMs(86400000L);
        r3.setNetworkTimeoutSeconds(imagineEditCanvasNetworkService.A00);
        return new C6353NCc(str, str2, MU1.A00(imagineEditCanvasNetworkService.A01, r3), 0);
    }

    public final C5140Mhf A02() {
        Yoq yoq = this.A04;
        List list = ((C5106Mh6) yoq.getValue()).A01;
        int i = ((C5106Mh6) yoq.getValue()).A00;
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return (C5140Mhf) list.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    public final Object A03(Bitmap bitmap, String str, 02y r21, 5Bx r22, int i) {
        fvW fvw;
        ImagineGeneratedMedia imagineGeneratedMedia;
        int i2 = i;
        02y r12 = r21;
        Object obj = str;
        if (r22 instanceof fvW) {
            fvw = (fvW) r22;
            if (fvw.$t == 41) {
                int i3 = fvw.A01;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    fvw.A01 = i3 - Integer.MIN_VALUE;
                } else {
                    fvw = new fvW(this, r22, 41);
                }
            } else {
                fvw = new fvW(this, r22, 41);
            }
        } else {
            fvw = new fvW(this, r22, 41);
        }
        Object objA00 = fvw.A06;
        1HI r5 = 1HI.A02;
        int i4 = fvw.A01;
        if (i4 == 0) {
            04M.A01(objA00);
            fvw.A02 = null;
            fvw.A03 = obj;
            fvw.A04 = null;
            fvw.A05 = r12;
            fvw.A00 = i2;
            fvw.A01 = 1;
            objA00 = A00(bitmap, this, fvw);
            if (objA00 == r5) {
                return r5;
            }
        } else {
            if (i4 != 1) {
                throw 18k.A0i();
            }
            i2 = fvw.A00;
            r12 = (02y) fvw.A05;
            obj = fvw.A03;
            04M.A01(objA00);
        }
        String str2 = (String) objA00;
        if (str2 != null) {
            Yoq yoq = this.A04;
            List list = ((C5106Mh6) yoq.getValue()).A01;
            if (i2 >= 0 && i2 < list.size() && (imagineGeneratedMedia = ((C5140Mhf) list.get(i2)).A02) != null && imagineGeneratedMedia.A0G.equals(obj)) {
                ImagineGeneratedMedia imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, str2, null, r12, 8388477);
                C5140Mhf c5140Mhf = (C5140Mhf) list.get(i2);
                boolean z = c5140Mhf.A05;
                String str3 = c5140Mhf.A04;
                ((C5106Mh6) yoq.getValue()).A01.set(i2, new C5140Mhf(c5140Mhf.A00, c5140Mhf.A01, imagineGeneratedMediaA00, c5140Mhf.A03, str3, z));
                A01(null, str2, "CANVAS_IMAGE", null, null);
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    public final Object A04(Bitmap bitmap, 5Bx r15) {
        NGZ ngz;
        C5140Mhf c5140MhfA02;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (r15 instanceof NGZ) {
            ngz = (NGZ) r15;
            if (ngz.$t == 12) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r15, 12);
                }
            } else {
                ngz = new NGZ(this, r15, 12);
            }
        } else {
            ngz = new NGZ(this, r15, 12);
        }
        Object objA00 = ngz.A03;
        1HI r2 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            NGZ.A01(ngz, 1);
            objA00 = A00(bitmap, this, ngz);
            if (objA00 == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        String str = (String) objA00;
        if (str == null || (c5140MhfA02 = A02()) == null || (imagineGeneratedMedia = c5140MhfA02.A02) == null) {
            return null;
        }
        ImagineGeneratedMedia imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, str, null, null, 8388605);
        boolean z = c5140MhfA02.A05;
        String str2 = c5140MhfA02.A04;
        C5140Mhf c5140Mhf = new C5140Mhf(c5140MhfA02.A00, c5140MhfA02.A01, imagineGeneratedMediaA00, c5140MhfA02.A03, str2, z);
        Dhg.A1K(this.A04, (Object) null, new C5106Mh6(001.A0z(), -1));
        A07(c5140Mhf, null);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    public final Object A05(MCP mcp, String str, String str2, 5Bx r15) {
        C6437NGf c6437NGfA00;
        if (r15 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r15;
            if (c6437NGfA00.$t == 17) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r15, 17);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r15, 17);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r15, 17);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r2 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            if (str != null && str2 != null) {
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A08;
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

    public final void A06() {
        Yoq yoq = this.A04;
        int i = ((C5106Mh6) yoq.getValue()).A00;
        if (i > 0) {
            List list = ((C5106Mh6) yoq.getValue()).A01;
            if (((C5140Mhf) list.get(i)).A01 != null) {
                list.remove(i);
                while (!yoq.AYl(yoq.getValue(), new C5106Mh6(list, i - 1))) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    public final void A07(C5140Mhf c5140Mhf, Integer num) {
        A06();
        Yoq yoq = this.A04;
        List listSubList = ((C5106Mh6) yoq.getValue()).A01;
        int i = ((C5106Mh6) yoq.getValue()).A00 + 1;
        if (num != null) {
            int size = listSubList.size();
            int iIntValue = num.intValue();
            if (iIntValue < 0 || iIntValue >= size) {
                if (i != listSubList.size()) {
                    listSubList = listSubList.subList(0, i);
                }
                listSubList.add(c5140Mhf);
            } else {
                listSubList.add(iIntValue, c5140Mhf);
            }
        } else {
            if (i != listSubList.size()) {
                listSubList = listSubList.subList(0, i);
            }
            listSubList.add(c5140Mhf);
        }
        while (!yoq.AYl(yoq.getValue(), new C5106Mh6(listSubList, i))) {
        }
    }

    public final void A08(NRX nrx, String str) {
        Object value;
        csz.A0o(nrx);
        Yoq yoq = this.A04;
        List list = ((C5106Mh6) yoq.getValue()).A01;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C5140Mhf c5140Mhf = (C5140Mhf) it.next();
            ImagineGeneratedMedia imagineGeneratedMedia = c5140Mhf.A02;
            if (csz.areEqual(imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null, str)) {
                boolean z = c5140Mhf.A05;
                c5140Mhf = new C5140Mhf(nrx, c5140Mhf.A01, imagineGeneratedMedia, c5140Mhf.A03, c5140Mhf.A04, z);
            }
            arrayListA02.add(c5140Mhf);
        }
        ArrayList arrayListA11 = 001.A11(arrayListA02);
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, new C5106Mh6(arrayListA11, ((C5106Mh6) value).A00)));
    }
}
