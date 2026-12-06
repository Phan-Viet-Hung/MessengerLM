package com.meta.metaai.imagine.video.data;

import X.001;
import X.02y;
import X.04M;
import X.04P;
import X.072;
import X.09E;
import X.0J1;
import X.0Rv;
import X.0sS;
import X.18k;
import X.1HI;
import X.1dx;
import X.3CN;
import X.4NS;
import X.5Bx;
import X.5Jf;
import X.5tF;
import X.5zU;
import X.7Br;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC5191Mib;
import X.C3916M4g;
import X.C4898MdT;
import X.C5692Mu0;
import X.EnumC4135MDe;
import X.FY1;
import X.Fuk;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6899NZq;
import X.InterfaceC6960Nap;
import X.JvP;
import X.KHl;
import X.M4F;
import X.MB4;
import X.N17;
import X.N4W;
import X.N4X;
import X.NGJ;
import X.NGX;
import X.NGa;
import X.NX7;
import X.NX8;
import X.NXN;
import X.NXO;
import X.NXP;
import X.NXQ;
import X.NXR;
import X.QJX;
import X.QJb;
import X.QZ5;
import X.Yoq;
import X.aVr;
import X.aVt;
import X.afs;
import X.b0N;
import X.bFi;
import X.bLw;
import X.bso;
import X.csz;
import X.iN7;
import X.idn;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineVideoRepository {
    public static final b0N A0K = aVr.A00;
    public Context A00;
    public 0J1 A01;
    public 5tF A02;
    public InterfaceC6707NSb A03;
    public ImagineSource A04;
    public ImagineSharedNetworkService A05;
    public String A06;
    public 5zU A07;
    public Yoq A08;
    public Yoq A09;
    public Yoq A0A;
    public Yoq A0B;
    public Yoq A0C;
    public Fuk A0D;
    public Fuk A0E;
    public Fuk A0F;
    public Fuk A0G;
    public Fuk A0H;
    public boolean A0I;
    public boolean A0J;

    public static /* synthetic */ void A00() {
        Arrays.asList(MB4.VideoGenReachedLimitC50, MB4.VideoGenXVideoLeft);
        new 3CN((5Jf) null);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0095 A[PHI: r6
      0x0095: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:32:0x0077, B:15:0x002f, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:20:0x003e->B:41:?, LOOP_END, SYNTHETIC] */
    public final Object A01(Bitmap bitmap, 5Bx r11) {
        NGa nGa;
        String str;
        Object n4w;
        String str2;
        if (r11 instanceof NGa) {
            nGa = (NGa) r11;
            if (nGa.$t == 8) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(this, r11, 8);
                }
            } else {
                nGa = new NGa(this, r11, 8);
            }
        } else {
            nGa = new NGa(this, r11, 8);
        }
        Object objA00 = nGa.A05;
        1HI r5 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) nGa.A02;
                04M.A01(objA00);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                str = (String) nGa.A02;
                04M.A01(objA00);
            }
            str2 = (String) objA00;
            if (str2 != null || QJX.A19(str2)) {
                n4w = new N4W(str);
            } else {
                n4w = new N4X(str2);
            }
            while (!AbstractC1601L6u.A1b(n4w, this.A0B)) {
            }
            return Unit.INSTANCE;
        }
        04M.A01(objA00);
        Yoq yoq = this.A0B;
        while (!yoq.AYl(yoq.getValue(), idn.A00)) {
        }
        ImagineSharedNetworkService imagineSharedNetworkService = this.A05;
        nGa.A01 = null;
        str = "Failed to upload image";
        nGa.A02 = "Failed to upload image";
        nGa.A00 = 1;
        C3916M4g c3916M4g = C3916M4g.A00;
        objA00 = imagineSharedNetworkService.A00(bitmap, aVt.A00, nGa);
        if (objA00 == r5) {
            return r5;
        }
        String str3 = (String) objA00;
        if (str3 != null) {
            ImagineSharedNetworkService imagineSharedNetworkService2 = this.A05;
            int iMax = Math.max(30, 2000);
            nGa.A01 = null;
            nGa.A02 = str;
            nGa.A03 = null;
            nGa.A04 = null;
            nGa.A00 = 2;
            objA00 = imagineSharedNetworkService2.A01(str3, nGa, iMax);
            if (objA00 == r5) {
                return r5;
            }
            str2 = (String) objA00;
            if (str2 != null) {
                n4w = new N4W(str);
            } else {
                n4w = new N4W(str);
            }
        } else {
            n4w = new N4W(str);
        }
        while (!AbstractC1601L6u.A1b(n4w, this.A0B)) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    public final Object A02(String str, String str2, String str3, String str4, String str5, String str6, String str7, 5Bx r18, boolean z) throws Exception {
        NGJ ngj;
        List listSingletonList;
        String strBdh;
        InterfaceC6899NZq interfaceC6899NZqDcs;
        ImagineVideoGeneration imagineVideoGenerationA00;
        ImmutableList immutableListBZF;
        NXO nxo;
        NXN nxnCQN;
        InterfaceC6960Nap interfaceC6960NapAG1;
        if (r18 instanceof NGJ) {
            ngj = (NGJ) r18;
            if (ngj.$t == 3) {
                int i = ngj.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngj.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngj = new NGJ(this, r18, 3);
                }
            } else {
                ngj = new NGJ(this, r18, 3);
            }
        } else {
            ngj = new NGJ(this, r18, 3);
        }
        Object objA01 = ngj.A03;
        1HI r6 = 1HI.A02;
        int i2 = ngj.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            try {
                if (str4 != null && !QJX.A19(str4)) {
                    if (str5 == null) {
                        listSingletonList = null;
                    }
                    QZ5 qz5 = new QZ5(str, str4, str3);
                    qz5.A0G("prompt_piece_ent_ids", listSingletonList);
                    qz5.A0C("is_audio_passthrough", Boolean.valueOf(z));
                    qz5.A0F("client_mutation_id", str7);
                    qz5.A0F("src_video_ent_id", str6);
                    Object objA13 = AbstractC1602L6v.A13(JvP.class);
                    csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoSceneMutation.BuilderForInput");
                    KHl kHl = (KHl) objA13;
                    kHl.A01.A01(qz5, "input");
                    5tF r3 = this.A02;
                    1dx r2 = KHl.A00(kHl);
                    r2.setNetworkTimeoutSeconds(Math.max(30, 2000));
                    ngj.A01 = null;
                    ngj.A02 = str2;
                    ngj.A05 = str3;
                    ngj.A06 = null;
                    ngj.A07 = null;
                    ngj.A04 = null;
                    ngj.A08 = z;
                    ngj.A00 = 1;
                    objA01 = 8Fl.A01(r3, r2, ngj);
                    if (objA01 == r6) {
                        return r6;
                    }
                } else if (str5 == null || QJX.A19(str5)) {
                    throw 001.A0O("Either prompt or promptPieceIds must be provided");
                }
                Object objA14 = AbstractC1602L6v.A13(JvP.class);
                csz.A0t(objA14, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoSceneMutation.BuilderForInput");
                KHl kHl2 = (KHl) objA14;
                kHl2.A01.A01(qz5, "input");
                5tF r4 = this.A02;
                1dx r5 = KHl.A00(kHl2);
                r5.setNetworkTimeoutSeconds(Math.max(30, 2000));
                ngj.A01 = null;
                ngj.A02 = str2;
                ngj.A05 = str3;
                ngj.A06 = null;
                ngj.A07 = null;
                ngj.A04 = null;
                ngj.A08 = z;
                ngj.A00 = 1;
                objA01 = 8Fl.A01(r4, r5, ngj);
                if (objA01 == r6) {
                    return r6;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
            listSingletonList = Collections.singletonList(str5);
            if (str4 == null) {
                str4 = "";
            }
            QZ5 qz6 = new QZ5(str, str4, str3);
            qz6.A0G("prompt_piece_ent_ids", listSingletonList);
            qz6.A0C("is_audio_passthrough", Boolean.valueOf(z));
            qz6.A0F("client_mutation_id", str7);
            qz6.A0F("src_video_ent_id", str6);
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            str3 = (String) ngj.A05;
            str2 = (String) ngj.A02;
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            NXR nxr = (NXR) HqD.A0n(afsVar);
            if (nxr != null && (interfaceC6899NZqDcs = nxr.Dcs()) != null) {
                NXQ nxqCJo = interfaceC6899NZqDcs.CJo();
                if (nxqCJo != null) {
                    csz.A0q(str2, 1);
                    csz.A0f(str3);
                    NXP nxpDRc = nxqCJo.DRc();
                    if (nxpDRc == null || (immutableListBZF = nxpDRc.BZF()) == null || (nxo = (NXO) QJb.A0y(immutableListBZF)) == null || (nxnCQN = nxo.CQN()) == null || (interfaceC6960NapAG1 = nxnCQN.AG1()) == null) {
                        imagineVideoGenerationA00 = null;
                    } else {
                        imagineVideoGenerationA00 = AbstractC5191Mib.A00(interfaceC6960NapAG1, str2, str3);
                    }
                } else {
                    imagineVideoGenerationA00 = null;
                }
                if (interfaceC6899NZqDcs.DBa() && imagineVideoGenerationA00 != null) {
                    return AbstractC1600L6t.A0e(imagineVideoGenerationA00);
                }
                strBdh = interfaceC6899NZqDcs.Bdh();
                if (strBdh == null || QJX.A19(strBdh)) {
                }
            }
            return M4F.A00(strBdh);
        }
        if (!(afsVar instanceof M4F)) {
            throw 18k.A1A();
        }
        0sS.A0H("ImagineVideoRepository", "Failed to update scene and start video generation", (Throwable) ((M4F) afsVar).A00);
        strBdh = null;
        return M4F.A00(strBdh);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 A[PHI: r1
      0x0038: PHI (r1v2 int) = (r1v19 int), (r1v18 int) binds: [B:7:0x0010, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0171  */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:52:0x013e->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: int
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:59)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:32)
    	at jadx.core.dex.nodes.RootNode.resolveClass(RootNode.java:509)
    	at jadx.core.dex.nodes.utils.TypeUtils.getClassTypeVars(TypeUtils.java:53)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:175)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object A03(String str, 5Bx r17) {
        boolean z;
        int i;
        NGX ngx;
        ?? r1;
        String str2;
        ?? r2;
        ?? r0;
        Object n4w;
        Yoq yoq;
        Object value;
        iN7 in7;
        String str3;
        Map map;
        String strA0h;
        if (r17 instanceof NGX) {
            i = ((NGX) r17).$t;
            z = i == 2;
        }
        if (z) {
            ngx = (NGX) r17;
            int i2 = ngx.A00;
            i = Integer.MIN_VALUE;
            r1 = -2147483648;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ngx.A00 = i2 - Integer.MIN_VALUE;
            } else {
                ngx = new NGX(this, r17, 2);
                r1 = i;
            }
        } else {
            ngx = new NGX(this, r17, 2);
            r1 = i;
        }
        Object objA04 = ngx.A06;
        1HI r6 = 1HI.A02;
        ?? r3 = ngx.A00;
        try {
            if (r3 != 0) {
                if (r3 == 1) {
                    String str4 = (String) ngx.A03;
                    Map map2 = (Map) ngx.A02;
                    04M.A01(objA04);
                    map = map2;
                    str3 = str4;
                } else {
                    if (r3 != 2) {
                        throw 18k.A0i();
                    }
                    String str5 = (String) ngx.A03;
                    Map map3 = (Map) ngx.A02;
                    04M.A01(objA04);
                    str2 = ((N17) objA04).A01;
                    r0 = map3;
                    r2 = str5;
                }
                if (str2 != null || QJX.A19(str2)) {
                    n4w = new N4W(r2);
                } else {
                    n4w = new N4X(str2);
                }
                while (!AbstractC1601L6u.A1b(n4w, this.A0B)) {
                }
                yoq = this.A08;
                do {
                    value = yoq.getValue();
                    Integer num = 0Rv.A00;
                    r0.put(EnumC4135MDe.UploadEndTime, String.valueOf(this.A01.now()));
                    in7 = new iN7();
                    in7.A00 = num;
                    in7.A02 = n4w instanceof N4X;
                    in7.A01 = r0;
                } while (!AbstractC1600L6t.A1a(value, in7, yoq));
                return Unit.INSTANCE;
            }
            04M.A01(objA04);
            Yoq yoq2 = this.A0B;
            while (!yoq2.AYl(yoq2.getValue(), idn.A00)) {
            }
            LinkedHashMap linkedHashMapA0D = 4NS.A0D(02y.A01(EnumC4135MDe.UploadStartTime, String.valueOf(this.A01.now())));
            String str6 = "Failed to upload video";
            bso bsoVar = new bso();
            bsoVar.A00 = -1L;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context context = this.A00;
            InterfaceC6707NSb interfaceC6707NSb = this.A03;
            b0N b0n = A0K;
            Uri uriA04 = 09E.A04(str);
            ngx.A01 = str;
            ngx.A02 = linkedHashMapA0D;
            ngx.A03 = "Failed to upload video";
            ngx.A04 = bsoVar;
            ngx.A00 = 1;
            objA04 = bLw.A04(context, uriA04, interfaceC6707NSb, b0n, bsoVar, ngx);
            map = linkedHashMapA0D;
            str3 = str6;
            if (objA04 == r6) {
                return r6;
            }
            N17 n17 = (N17) objA04;
            bFi bfi = n17.A00;
            02y r8 = 02y.A00(EnumC4135MDe.UploadResponse, bfi.A03);
            EnumC4135MDe enumC4135MDe = EnumC4135MDe.UploadDomain;
            String str7 = bfi.A06;
            if (str7 == null) {
                str7 = "";
            }
            02y r9 = 02y.A00(enumC4135MDe, str7);
            02y r10 = 02y.A00(EnumC4135MDe.StatusCode, String.valueOf(bfi.A00));
            EnumC4135MDe enumC4135MDe2 = EnumC4135MDe.UploadSize;
            Collection collection = bfi.A08;
            02y r11 = 02y.A00(enumC4135MDe2, String.valueOf(collection != null ? 7Br.A0v(collection.size()) : null));
            02y r12 = 02y.A00(EnumC4135MDe.UploadId, String.valueOf(bfi.A07));
            02y r13 = 02y.A00(EnumC4135MDe.UploadSuccessfulResult, bfi.A05);
            EnumC4135MDe enumC4135MDe3 = EnumC4135MDe.ConnectionQuality;
            Map map4 = bfi.A0A;
            if (map4 == null || (strA0h = 001.A0h("x-fb-connection-quality", map4)) == null) {
                strA0h = "UNKNOWN";
            }
            map.putAll(4NS.A0M(new 02y[]{r8, r9, r10, r11, r12, r13, 02y.A00(enumC4135MDe3, strA0h)}));
            str2 = n17.A01;
            QJX.A19(str2);
            r0 = map;
            r2 = str3;
        } catch (Exception e) {
            0sS.A0H("ImagineVideoRepository", (String) r1, e);
            EnumC4135MDe enumC4135MDe4 = EnumC4135MDe.UploadExceptionMessage;
            String message = e.getMessage();
            ?? r4 = message;
            if (message == null) {
                r4 = r1;
            }
            r3.put(enumC4135MDe4, r4);
            str2 = null;
            r0 = r3;
            r2 = r1;
        }
        if (str2 != null) {
            n4w = new N4W(r2);
        } else {
            n4w = new N4W(r2);
        }
        while (!AbstractC1601L6u.A1b(n4w, this.A0B)) {
        }
        yoq = this.A08;
        do {
            value = yoq.getValue();
            Integer num2 = 0Rv.A00;
            r0.put(EnumC4135MDe.UploadEndTime, String.valueOf(this.A01.now()));
            in7 = new iN7();
            in7.A00 = num2;
            in7.A02 = n4w instanceof N4X;
            in7.A01 = r0;
        } while (!AbstractC1600L6t.A1a(value, in7, yoq));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final Object A04(String str, 5Bx r10, boolean z) {
        boolean z2;
        FY1 fy1;
        NX7 nx7Dcn;
        if (r10 instanceof FY1) {
            z2 = ((FY1) r10).$t == 4;
        }
        if (z2) {
            fy1 = (FY1) r10;
            int i = fy1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                fy1.A00 = i - Integer.MIN_VALUE;
            } else {
                fy1 = new FY1(this, r10, 4);
            }
        } else {
            fy1 = new FY1(this, r10, 4);
        }
        Object objA01 = fy1.A04;
        1HI r6 = 1HI.A02;
        int i2 = fy1.A00;
        boolean z3 = true;
        if (i2 == 0) {
            04M.A01(objA01);
            04P r1 = GraphQlCallInput.A02;
            csz.A0n(str);
            072 r7 = 7Br.A0K(r1, str, "response_id");
            072.A00(r7, z ? "BOT_FEEDBACK_POSITIVE" : "BOT_FEEDBACK_NEGATIVE", "feedback_kind");
            try {
                Object objA13 = AbstractC1602L6v.A13(C4898MdT.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoFeedbackMutation.BuilderForParams");
                C5692Mu0 c5692Mu0 = (C5692Mu0) objA13;
                GraphQlQueryParamSet.A00(r7, c5692Mu0.A01, "params");
                5tF r2 = this.A02;
                1dx r0 = C5692Mu0.A00(c5692Mu0);
                fy1.A01 = null;
                fy1.A02 = null;
                fy1.A03 = null;
                fy1.A06 = z;
                fy1.A00 = 1;
                objA01 = 8Fl.A01(r2, r0, fy1);
                if (objA01 == r6) {
                    return r6;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            NX8 nx8 = (NX8) HqD.A0n(afsVar);
            if (nx8 == null || (nx7Dcn = nx8.Dcn()) == null || !nx7Dcn.DAs()) {
            }
            return Boolean.valueOf(z3);
        }
        if (!(afsVar instanceof M4F)) {
            throw 18k.A1A();
        }
        0sS.A0I("ImagineVideoRepository", "Failed to submit metagen feedback", (Throwable) ((M4F) afsVar).A00);
        z3 = false;
        return Boolean.valueOf(z3);
    }
}
