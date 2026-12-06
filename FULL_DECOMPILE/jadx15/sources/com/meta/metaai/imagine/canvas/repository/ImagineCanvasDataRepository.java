package com.meta.metaai.imagine.canvas.repository;

import X.001;
import X.02y;
import X.04M;
import X.04P;
import X.072;
import X.0Rv;
import X.0S4;
import X.0Up;
import X.18k;
import X.18l;
import X.18m;
import X.18r;
import X.1DJ;
import X.1HI;
import X.1L5;
import X.1bk;
import X.1dx;
import X.1w2;
import X.1wa;
import X.39B;
import X.3Bc;
import X.3Bd;
import X.3Bf;
import X.3CN;
import X.4NS;
import X.5Bx;
import X.5Jf;
import X.5Mf;
import X.5zU;
import X.6Ca;
import X.7Br;
import X.7Bs;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1604L6x;
import X.AbstractC4268MIr;
import X.AbstractC4956MeQ;
import X.AbstractC5342Mmm;
import X.C3916M4g;
import X.C4778MbV;
import X.C4840McX;
import X.C4894MdP;
import X.C5243MkT;
import X.C5340Mmk;
import X.C5669Mtd;
import X.C5686Mtu;
import X.C6085N1j;
import X.C6352NCb;
import X.C6355NCe;
import X.C6437NGf;
import X.Dhg;
import X.Dhq;
import X.EnumC4081MBb;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.InterfaceC6831NXa;
import X.M4F;
import X.M55;
import X.M56;
import X.MCP;
import X.MMH;
import X.MTJ;
import X.MU1;
import X.N4O;
import X.NGT;
import X.NGa;
import X.NIA;
import X.NRW;
import X.NTZ;
import X.NXZ;
import X.Nc0;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.afs;
import X.csz;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineCanvasDataRepository {
    public EnumC4081MBb A00;
    public final InterfaceC6707NSb A01;
    public final MMH A02;
    public final ImageAspectRatio A03;
    public final ImagineCanvasNetworkService A04;
    public final 5zU A05;
    public final Yoq A06;
    public final Yoq A07;
    public final Fuk A08;
    public final Fuk A09;
    public final boolean A0A;
    public final MetaAIFeedbackNetworkService A0B;
    public final String A0C;
    public final String A0D;

    public ImagineCanvasDataRepository(InterfaceC6707NSb interfaceC6707NSb, ImageAspectRatio imageAspectRatio, ImagineCanvasNetworkService imagineCanvasNetworkService, EnumC4081MBb enumC4081MBb, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, String str, String str2, List list, 5zU r20) {
        C4778MbV c4778MbV;
        this.A01 = interfaceC6707NSb;
        this.A05 = r20;
        this.A04 = imagineCanvasNetworkService;
        this.A0B = metaAIFeedbackNetworkService;
        this.A0D = str;
        this.A0C = str2;
        this.A03 = imageAspectRatio;
        this.A02 = (MMH) 1DJ.A06(interfaceC6707NSb, 131280);
        this.A0A = C5340Mmk.A07(interfaceC6707NSb);
        3Bf r0 = 3Bd.A00(N4O.A00);
        this.A06 = r0;
        this.A08 = Dhg.A10((5Jf) null, r0);
        if (str == null || list == null) {
            c4778MbV = null;
        } else {
            ArrayList arrayListA02 = 39B.A02(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA02.add(new C5243MkT((C4840McX) it.next(), null, null, 0Rv.A01, true, false));
            }
            c4778MbV = new C4778MbV(str, arrayListA02, true);
        }
        3Bf r1 = 3Bd.A00(c4778MbV);
        this.A07 = r1;
        this.A09 = Dhg.A10((5Jf) null, r1);
        this.A00 = enumC4081MBb == null ? EnumC4081MBb.UNKNOWN : enumC4081MBb;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C4778MbV A00(AbstractC4268MIr abstractC4268MIr, C4778MbV c4778MbV) throws 0S4, 0Up {
        LinkedHashMap linkedHashMapA0D;
        if (abstractC4268MIr instanceof M56) {
            List<C4840McX> list = ((M56) abstractC4268MIr).A00;
            LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(list));
            for (C4840McX c4840McX : list) {
                linkedHashMapA0m.put(c4840McX.A04, new C5243MkT(c4840McX, null, null, 0Rv.A01, true, false));
            }
            linkedHashMapA0D = new LinkedHashMap(linkedHashMapA0m);
        } else {
            if (!(abstractC4268MIr instanceof M55)) {
                throw 18k.A1A();
            }
            linkedHashMapA0D = 4NS.A0D(02y.A01("-1", new C5243MkT(null, null, ((M55) abstractC4268MIr).A00, 0Rv.A0C, true, false)));
        }
        ArrayList arrayListA1F = QJb.A1F(c4778MbV.A01);
        int i = 0;
        for (Object obj : arrayListA1F) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4840McX c4840McX2 = ((C5243MkT) obj).A00;
            String str = c4840McX2 != null ? c4840McX2.A04 : null;
            Object obj2 = linkedHashMapA0D.get(str);
            if (obj2 != null) {
                arrayListA1F.set(i, obj2);
                1w2.A03(linkedHashMapA0D).remove(str);
            }
            i = i2;
        }
        1L5 r0 = 3Bc.A0J(arrayListA1F);
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj3 : r0) {
            if (((C5243MkT) arrayListA1F.get(001.A00(obj3))).A03 == 0Rv.A00) {
                arrayListA0z.add(obj3);
            }
        }
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            int iA03 = 18m.A03(it);
            Object objA0p = QJb.A0p(linkedHashMapA0D.keySet());
            Object obj4 = linkedHashMapA0D.get(objA0p);
            if (obj4 != null) {
                arrayListA1F.set(iA03, obj4);
                1w2.A03(linkedHashMapA0D).remove(objA0p);
            }
        }
        if (!linkedHashMapA0D.isEmpty()) {
            arrayListA1F.addAll(linkedHashMapA0D.values());
        }
        String str2 = c4778MbV.A00;
        boolean z = c4778MbV.A02;
        csz.A0o(arrayListA1F);
        return new C4778MbV(str2, arrayListA1F, z);
    }

    public static final void A01(ImagineCanvasDataRepository imagineCanvasDataRepository, Integer num, String str) {
        Object value;
        C4778MbV c4778MbV;
        Yoq yoq = imagineCanvasDataRepository.A07;
        do {
            value = yoq.getValue();
            C4778MbV c4778MbV2 = (C4778MbV) value;
            c4778MbV = null;
            if (c4778MbV2 != null) {
                List<C5243MkT> list = c4778MbV2.A01;
                ArrayList arrayListA02 = 39B.A02(list);
                for (C5243MkT c5243MkT : list) {
                    C4840McX c4840McX = c5243MkT.A00;
                    arrayListA02.add(new C5243MkT(c4840McX, c5243MkT.A01, c5243MkT.A02, csz.areEqual(c4840McX != null ? c4840McX.A04 : null, str) ? num : c5243MkT.A03, c5243MkT.A04, c5243MkT.A05));
                }
                String str2 = c4778MbV2.A00;
                boolean z = c4778MbV2.A02;
                csz.A0o(arrayListA02);
                c4778MbV = new C4778MbV(str2, arrayListA02, z);
            }
        } while (!yoq.AYl(value, c4778MbV));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    public final Enum A02(5Bx r6) {
        NGT ngt;
        if (r6 instanceof NGT) {
            ngt = (NGT) r6;
            if (ngt.$t == 3) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(this, r6, 3);
                }
            } else {
                ngt = new NGT(this, r6, 3);
            }
        } else {
            ngt = new NGT(this, r6, 3);
        }
        Object objA00 = ngt.A01;
        1HI r2 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            ImagineCanvasNetworkService imagineCanvasNetworkService = this.A04;
            ngt.A00 = 1;
            objA00 = new FoaImagineMemuProfileChecker().A00(imagineCanvasNetworkService.A02, ngt);
            if (objA00 == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        8Jm r3 = (afs) objA00;
        if (r3 instanceof 8Jm) {
            return 001.A1V(r3.A00) ? EnumC4081MBb.CREATED : EnumC4081MBb.NOT_CREATED;
        }
        return EnumC4081MBb.UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    public final Object A03(Bitmap bitmap, NTZ ntz, String str, 5Bx r21) throws Exception {
        C6437NGf c6437NGfA00;
        NTZ ntz2 = ntz;
        String str2 = str;
        if (r21 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r21;
            if (c6437NGfA00.$t == 11) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r21, 11);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r21, 11);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r21, 11);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r9 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            Yoq yoq = this.A07;
            while (!yoq.AYl(yoq.getValue(), new C4778MbV(str2, QJa.A00, false))) {
            }
            c6437NGfA00.A01 = str2;
            c6437NGfA00.A02 = null;
            c6437NGfA00.A03 = ntz2;
            c6437NGfA00.A00 = 1;
            objA00 = bitmap == null ? null : this.A04.A00(bitmap, c6437NGfA00);
            if (objA00 == r9) {
                return r9;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            ntz2 = (NTZ) c6437NGfA00.A03;
            str2 = (String) c6437NGfA00.A01;
            04M.A01(objA00);
        }
        C6085N1j c6085N1j = (C6085N1j) ntz2;
        if (objA00 == null) {
            C6085N1j.A01(c6085N1j);
            C6085N1j.A02(c6085N1j, "image_upload_failed");
            return new 3CN((5Jf) null);
        }
        C6085N1j.A01(c6085N1j);
        C6085N1j.A03(c6085N1j, "image_upload_success", "suggested", false);
        ImagineCanvasNetworkService imagineCanvasNetworkService = this.A04;
        ImageAspectRatio imageAspectRatio = ImageAspectRatio.SQUARE;
        C3916M4g c3916M4g = C3916M4g.A00;
        String strA0f = 18l.A0f();
        csz.A0q(str2, 1);
        04P r5 = GraphQlCallInput.A02;
        072 r11 = 7Br.A0K(r5, objA00, "image_handle");
        072.A00(r11, str2, "prompt");
        072.A00(r11, (Object) null, "client_request_index");
        072.A00(r11, (Object) null, "intent");
        072.A00(r11, (Object) null, "is_initial_request");
        072.A00(r11, (Object) null, "num_images");
        072.A00(r11, (Object) null, "orientation");
        072.A00(r11, (Object) null, "prompt_id");
        AbstractC1600L6t.A1R(r11, "num_images", 4);
        072.A00(r11, AbstractC5342Mmm.A07(imageAspectRatio), "orientation");
        1bk r10 = AbstractC1604L6x.A0A(imagineCanvasNetworkService);
        r10.A0F("surface", "INTENTS");
        boolean z = imagineCanvasNetworkService.A08;
        csz.A0n(imagineCanvasNetworkService.A02);
        List listA0L = 18r.A0L(new String[]{z ? "IMAGE_MODELS_3P_ENABLED" : null, null, null});
        if (listA0L.isEmpty()) {
            listA0L = null;
        }
        r10.A0G("wa_client_capabilities", listA0L);
        String str3 = imagineCanvasNetworkService.A04;
        csz.A0q(str3, 0);
        072 r8 = 7Br.A0K(r5, str3, "surface");
        String str4 = imagineCanvasNetworkService.A05;
        if (str4 != null) {
            072.A00(r8, str4, "surface_string_override");
        }
        C5686Mtu c5686MtuA00 = MTJ.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = c5686MtuA00.A01;
        1bk r0 = graphQlQueryParamSet.A00;
        AbstractC1601L6u.A1P(r11, r0, "params");
        AbstractC1601L6u.A1P(r8, r0, "surface");
        graphQlQueryParamSet.A01(r10, "entrypoint_params");
        graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0f);
        1dx r1 = C5686Mtu.A00(c5686MtuA00);
        r1.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
        return 1wa.A03(this.A05, new 6Ca(new NIA(this, null, 35), new C6355NCe(imageAspectRatio, str2, strA0f, MU1.A00(imagineCanvasNetworkService.A03.A00, r1), 2), 4));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final Object A04(MCP mcp, String str, String str2, 5Bx r15) {
        NGa nGa;
        if (r15 instanceof NGa) {
            nGa = (NGa) r15;
            if (nGa.$t == 4) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(this, r15, 4);
                }
            } else {
                nGa = new NGa(this, r15, 4);
            }
        } else {
            nGa = new NGa(this, r15, 4);
        }
        Object objA00 = nGa.A05;
        1HI r2 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A0B;
            if (metaAIFeedbackNetworkService != null && str != null && str2 != null) {
                String strA00 = AbstractC4956MeQ.A00(mcp);
                NGa.A01(nGa, 1);
                objA00 = metaAIFeedbackNetworkService.A00(str, str2, strA00, "IMAGINE", "FOA_INTENTS", null, nGa);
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

    public final void A05() {
        MMH mmh = this.A02;
        C4778MbV c4778MbV = (C4778MbV) this.A09.getValue();
        String str = this.A0D;
        EnumC4081MBb enumC4081MBb = this.A00;
        NRW nrw = (NRW) this.A08.getValue();
        String str2 = this.A0C;
        mmh.A02 = c4778MbV;
        mmh.A07 = str;
        mmh.A06 = enumC4081MBb;
        mmh.A04 = nrw;
        mmh.A08 = str2;
    }

    public final void A06(List list) {
        Yoq yoq = this.A06;
        while (!yoq.AYl(yoq.getValue(), N4O.A00)) {
        }
        ImagineCanvasNetworkService imagineCanvasNetworkService = this.A04;
        1bk r6 = AbstractC1604L6x.A0A(imagineCanvasNetworkService);
        AbstractC1604L6x.A0s(r6, imagineCanvasNetworkService);
        try {
            Object objA0n = 7Bs.A0n("create", C4894MdP.class);
            csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineInspirationCanvasAPIQuery.BuilderForEntrypointParams");
            C5669Mtd c5669Mtd = (C5669Mtd) objA0n;
            GraphQlQueryParamSet graphQlQueryParamSet = c5669Mtd.A01;
            graphQlQueryParamSet.A01(r6, "entrypoint_params");
            graphQlQueryParamSet.A05(Nc0.A00(465), AbstractC1600L6t.A0v());
            graphQlQueryParamSet.A07("supported_suggestion_styles", list);
            5Mf r2 = c5669Mtd.ASe();
            r2.setFreshCacheAgeMs(500L);
            r2.setMaxToleratedCacheAgeMs(3000L);
            1wa.A03(this.A05, AbstractC1601L6u.A0g(new NIA(this, null, 32), new C6352NCb(imagineCanvasNetworkService, MU1.A00(imagineCanvasNetworkService.A03.A00, r2), 3)));
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw 001.A0Y(e);
        }
    }
}
