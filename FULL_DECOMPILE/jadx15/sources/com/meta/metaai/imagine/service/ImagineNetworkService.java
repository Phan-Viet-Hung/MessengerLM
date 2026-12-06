package com.meta.metaai.imagine.service;

import X.001;
import X.02y;
import X.04M;
import X.04P;
import X.072;
import X.0Rv;
import X.18k;
import X.18l;
import X.18r;
import X.1HI;
import X.1bk;
import X.1dx;
import X.1nX;
import X.39B;
import X.5Bx;
import X.5tF;
import X.7Br;
import X.7Bs;
import X.7Hy;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC1605L6y;
import X.AbstractC5295Mlp;
import X.AbstractC5342Mmm;
import X.C4368MMu;
import X.C4882MdD;
import X.C4883MdE;
import X.C4884MdF;
import X.C4889MdK;
import X.C5340Mmk;
import X.C5679Mtn;
import X.C5680Mto;
import X.C5681Mtp;
import X.C5682Mtq;
import X.C5683Mtr;
import X.C5684Mts;
import X.C5685Mtt;
import X.C5687Mtv;
import X.C5688Mtw;
import X.C5689Mtx;
import X.C5691Mtz;
import X.C6354NCd;
import X.C6434NGc;
import X.C6435NGd;
import X.C6436NGe;
import X.C6437NGf;
import X.C6564NMm;
import X.EnumC4177MEv;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6810NWf;
import X.InterfaceC6811NWg;
import X.InterfaceC6812NWh;
import X.InterfaceC6813NWi;
import X.InterfaceC6815NWk;
import X.InterfaceC6819NWo;
import X.InterfaceC6822NWr;
import X.InterfaceC6823NWs;
import X.InterfaceC6824NWt;
import X.InterfaceC6874NYr;
import X.InterfaceC6875NYs;
import X.InterfaceC6876NYt;
import X.InterfaceC6879NYw;
import X.InterfaceC6881NYy;
import X.InterfaceC6892NZj;
import X.InterfaceC6893NZk;
import X.InterfaceC6894NZl;
import X.InterfaceC6896NZn;
import X.InterfaceC6926NaH;
import X.InterfaceC6927NaI;
import X.InterfaceC6928NaJ;
import X.InterfaceC6987NbG;
import X.JvM;
import X.KHj;
import X.M4F;
import X.MGL;
import X.MTF;
import X.MTG;
import X.MTI;
import X.MTK;
import X.MTL;
import X.MTN;
import X.MTO;
import X.MU1;
import X.MZv;
import X.N4S;
import X.N4T;
import X.NGE;
import X.NGP;
import X.NGQ;
import X.NGY;
import X.NGZ;
import X.NIA;
import X.NRY;
import X.NW1;
import X.NW2;
import X.NW3;
import X.NW4;
import X.NW5;
import X.NW6;
import X.NW7;
import X.NW8;
import X.NW9;
import X.NWJ;
import X.NWK;
import X.NWL;
import X.NWM;
import X.NWN;
import X.NWR;
import X.NWS;
import X.NZ3;
import X.NZ4;
import X.QJa;
import X.QJb;
import X.QZ5;
import X.aVt;
import X.adW;
import X.afs;
import X.b0N;
import X.bsq;
import X.cAT;
import X.csz;
import X.gcC;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.model.EntrypointContextParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineNetworkService {
    public final int A00;
    public final Context A01;
    public final InterfaceC6707NSb A02;
    public final ImagineSource A03;
    public final MZv A04;
    public final String A05;
    public final String A06;
    public static final 02y A0B = new 02y(768, 768);
    public static final 02y A0A = 02y.A00(576, 1024);
    public static final 02y A09 = 02y.A00(1024, 576);
    public static final 02y A0E = new 02y(1280, 1280);
    public static final 02y A0D = 02y.A00(1080, 1920);
    public static final 02y A0C = 02y.A00(1920, 1080);
    public static final b0N A07 = aVt.A00;
    public static final bsq A08 = new bsq(100, true);

    public ImagineNetworkService(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineSource imagineSource, String str, String str2) {
        csz.A0n(context);
        csz.A0o(interfaceC6707NSb);
        this.A01 = context;
        this.A02 = interfaceC6707NSb;
        this.A03 = imagineSource;
        this.A05 = str;
        this.A06 = str2;
        this.A04 = new MZv(context, interfaceC6707NSb);
        this.A00 = C5340Mmk.A00();
    }

    public static final 1bk A00(MediaEditE2eeParams mediaEditE2eeParams) {
        if (mediaEditE2eeParams == null) {
            return null;
        }
        1bk r3 = AbstractC1600L6t.A0N(221);
        MediaEditE2eeAttachment mediaEditE2eeAttachment = mediaEditE2eeParams.A00;
        r3.A0F("attachment_message_otid", mediaEditE2eeAttachment.A03);
        Long l = mediaEditE2eeAttachment.A02;
        AbstractC1605L6y.A0A(r3, mediaEditE2eeAttachment, l != null ? 18l.A0p(l) : null);
        return r3;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d2  */
    public static final 1dx A01(EntrypointContextParams entrypointContextParams, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, String str, String str2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws Exception {
        1bk r4;
        GraphQlQueryParamSet graphQlQueryParamSet;
        String str3;
        String str4;
        04P r2 = GraphQlCallInput.A02;
        String strA01 = AbstractC5295Mlp.A01(imagineSource);
        csz.A0q(strA01, 0);
        072 r3 = 7Br.A0K(r2, strA01, "surface");
        072.A00(r3, str, "surface_string_override");
        1nX r5 = 39B.A05();
        r5.add("ICEBREAKER");
        if (z5) {
            r5.add("IMAGINE_SPOTLIGHT");
        }
        if (z) {
            r5.add("MEMU_SPOTLIGHT_NOT_ONBOARDED");
            r5.add("MEMU_SPOTLIGHT_ONBOARDED");
        }
        if (z4) {
            r5.add("MEMU_SPOTLIGHT_NON_EDITABLE");
        }
        if (z6) {
            r5.add("IMAGINE_USER_UPLOADED_IMAGE");
        }
        1nX r8 = 39B.A07(r5);
        if (entrypointContextParams != null) {
            Integer num = entrypointContextParams.A00;
            if (num == null || (str4 = entrypointContextParams.A01) == null) {
                r4 = null;
            } else {
                r4 = AbstractC1601L6u.A0M();
                r4.A0F("entrypoint_context_type", num.intValue() == 0 ? "FB_POST" : null);
                r4.A0F("entrypoint_context_id", str4);
                r4.A0F("feedback_target_id_encoded", entrypointContextParams.A02);
            }
            C5691Mtz c5691MtzA00 = MTO.A00();
            graphQlQueryParamSet = c5691MtzA00.A01;
            GraphQlQueryParamSet.A00(r3, graphQlQueryParamSet, "surface");
            graphQlQueryParamSet.A07("supported_unit_types", ImmutableList.copyOf(r8));
            graphQlQueryParamSet.A05("num_icebreakers", Integer.valueOf(i));
            graphQlQueryParamSet.A06("icebreaker_orientation", AbstractC5342Mmm.A07(imageAspectRatio));
            graphQlQueryParamSet.A01(r4, "entrypoint_params");
            graphQlQueryParamSet.A04("wa_user_is_memu_eligible", Boolean.valueOf(z));
            if (z3) {
                if (z) {
                    str3 = "MEMU_STICKERS";
                } else {
                    str3 = "IMAGINE";
                }
                graphQlQueryParamSet.A06("icebreaker_intent_filter", str3);
            } else {
                if (z) {
                    str3 = "IMAGINE";
                } else if (!z2) {
                    str3 = "MEMU";
                }
                graphQlQueryParamSet.A06("icebreaker_intent_filter", str3);
            }
            1dx r6 = C5691Mtz.A00(c5691MtzA00);
            r6.A06(0L);
            r6.setNetworkTimeoutSeconds(i2);
            return r6;
        }
        r4 = AbstractC1601L6u.A0M();
        r4.A0F("surface_session_id", str2);
        r4.A0F("surface", "INTENTS");
        C5691Mtz c5691MtzA01 = MTO.A00();
        graphQlQueryParamSet = c5691MtzA01.A01;
        GraphQlQueryParamSet.A00(r3, graphQlQueryParamSet, "surface");
        graphQlQueryParamSet.A07("supported_unit_types", ImmutableList.copyOf(r8));
        graphQlQueryParamSet.A05("num_icebreakers", Integer.valueOf(i));
        graphQlQueryParamSet.A06("icebreaker_orientation", AbstractC5342Mmm.A07(imageAspectRatio));
        graphQlQueryParamSet.A01(r4, "entrypoint_params");
        graphQlQueryParamSet.A04("wa_user_is_memu_eligible", Boolean.valueOf(z));
        if (z3) {
            if (z) {
                str3 = "MEMU_STICKERS";
            } else {
                str3 = "IMAGINE";
            }
            graphQlQueryParamSet.A06("icebreaker_intent_filter", str3);
        } else {
            if (z) {
                str3 = "IMAGINE";
            } else if (!z2) {
                str3 = "MEMU";
            }
            graphQlQueryParamSet.A06("icebreaker_intent_filter", str3);
        }
        1dx r7 = C5691Mtz.A00(c5691MtzA01);
        r7.A06(0L);
        r7.setNetworkTimeoutSeconds(i2);
        return r7;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x005c A[SYNTHETIC] */
    public static final NRY A02(InterfaceC6824NWt interfaceC6824NWt) {
        List listA08;
        ArrayList arrayListA02;
        C4368MMu c4368MMu;
        NRY nry;
        Iterator it;
        InterfaceC6822NWr interfaceC6822NWrALG;
        ImmutableList immutableListDO3;
        InterfaceC6823NWs interfaceC6823NWsDcx;
        ImmutableList immutableListDO4 = null;
        if (interfaceC6824NWt == null || (interfaceC6823NWsDcx = interfaceC6824NWt.Dcx()) == null || (immutableListDO4 = interfaceC6823NWsDcx.DO3()) == null) {
            listA08 = QJa.A00;
            if (immutableListDO4 != null) {
                it = immutableListDO4.iterator();
                while (true) {
                    if (it.hasNext()) {
                        interfaceC6822NWrALG = ((NZ4) it.next()).ALG();
                        if (interfaceC6822NWrALG == null && (immutableListDO3 = interfaceC6822NWrALG.DO3()) != null) {
                            arrayListA02 = 39B.A02(immutableListDO3);
                            Iterator it2 = immutableListDO3.iterator();
                            while (it2.hasNext()) {
                                AbstractC5342Mmm.A0D(arrayListA02, it2);
                            }
                            break;
                        }
                    }
                }
            }
            c4368MMu = new C4368MMu();
            c4368MMu.A00 = arrayListA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (listA08.isEmpty() || !arrayListA02.isEmpty()) {
                N4S n4s = new N4S();
                n4s.A01 = listA08;
                n4s.A00 = c4368MMu;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                nry = n4s;
            } else {
                nry = N4T.A00;
            }
            return nry;
        }
        Iterator it3 = immutableListDO4.iterator();
        while (true) {
            if (!it3.hasNext()) {
                listA08 = QJa.A00;
                if (immutableListDO4 != null) {
                }
                c4368MMu = new C4368MMu();
                c4368MMu.A00 = arrayListA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (listA08.isEmpty()) {
                    N4S n4s2 = new N4S();
                    n4s2.A01 = listA08;
                    n4s2.A00 = c4368MMu;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    nry = n4s2;
                } else {
                    N4S n4s3 = new N4S();
                    n4s3.A01 = listA08;
                    n4s3.A00 = c4368MMu;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    nry = n4s3;
                }
                return nry;
            }
            InterfaceC6819NWo interfaceC6819NWoALF = ((NZ4) it3.next()).ALF();
            if (interfaceC6819NWoALF != null) {
                listA08 = AbstractC5342Mmm.A08(interfaceC6819NWoALF);
            }
            it = immutableListDO4.iterator();
            while (true) {
                if (it.hasNext()) {
                    interfaceC6822NWrALG = ((NZ4) it.next()).ALG();
                    if (interfaceC6822NWrALG == null) {
                    }
                }
            }
            c4368MMu = new C4368MMu();
            c4368MMu.A00 = arrayListA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (listA08.isEmpty()) {
                N4S n4s4 = new N4S();
                n4s4.A01 = listA08;
                n4s4.A00 = c4368MMu;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                nry = n4s4;
            } else {
                N4S n4s5 = new N4S();
                n4s5.A01 = listA08;
                n4s5.A00 = c4368MMu;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                nry = n4s5;
            }
            return nry;
        }
        arrayListA02 = QJa.A00;
        c4368MMu = new C4368MMu();
        c4368MMu.A00 = arrayListA02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (listA08.isEmpty()) {
            N4S n4s6 = new N4S();
            n4s6.A01 = listA08;
            n4s6.A00 = c4368MMu;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            nry = n4s6;
        } else {
            N4S n4s7 = new N4S();
            n4s7.A01 = listA08;
            n4s7.A00 = c4368MMu;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            nry = n4s7;
        }
        return nry;
    }

    private final String A03(String str) {
        if (str != null) {
            return "INTENTS_EDIT";
        }
        ImagineSource imagineSource = ImagineSource.A0B;
        ImagineSource imagineSource2 = ImagineSource.A0D;
        ImagineSource imagineSource3 = ImagineSource.A0F;
        ImagineSource imagineSource4 = ImagineSource.A0Z;
        ImagineSource imagineSource5 = ImagineSource.A0O;
        ImagineSource imagineSource6 = ImagineSource.A0c;
        ImagineSource imagineSource7 = ImagineSource.A0a;
        Set setA0O = 18r.A0O(new ImagineSource[]{imagineSource, imagineSource2, imagineSource3, imagineSource4, imagineSource5, imagineSource6, imagineSource7});
        ImagineSource imagineSource8 = this.A03;
        if (setA0O.contains(imagineSource8)) {
            return "USER_UPLOADED_IMG_MSG";
        }
        if (18r.A0O(new ImagineSource[]{ImagineSource.A0E, ImagineSource.A0A, ImagineSource.A0C, imagineSource7, ImagineSource.A0Y, ImagineSource.A0N, ImagineSource.A0b}).contains(imagineSource8)) {
            return "GENERATED_IMAGE_MSG";
        }
        return null;
    }

    public static void A04(GraphQlQueryParamSet graphQlQueryParamSet, ImagineNetworkService imagineNetworkService) {
        graphQlQueryParamSet.A06("surface", AbstractC5295Mlp.A00(imagineNetworkService.A03).toString());
        graphQlQueryParamSet.A06("surface_string_override", imagineNetworkService.A05);
    }

    public final C6354NCd A05(MGL mgl, ImageAspectRatio imageAspectRatio, String str, String str2, String str3, int i, boolean z) {
        csz.A0h(str2);
        if (z && i != 1) {
            throw 001.A0O("Only 1 image at a time supported for StreamU");
        }
        QZ5 qz5 = new QZ5((1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 524286, 88);
        AbstractC5342Mmm.A0C(qz5, imageAspectRatio);
        qz5.A0F("intent", mgl.value);
        qz5.A0E("num_images", Integer.valueOf(i));
        qz5.A0C("is_streamu_request", Boolean.valueOf(z));
        C5688Mtw c5688MtwA00 = MTL.A00();
        GraphQlQueryParamSet graphQlQueryParamSet = c5688MtwA00.A01;
        graphQlQueryParamSet.A01(qz5, "params");
        A04(graphQlQueryParamSet, this);
        graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", str2);
        1dx r1 = C5688Mtw.A00(c5688MtwA00);
        r1.setNetworkTimeoutSeconds(this.A00);
        return new C6354NCd(imageAspectRatio, str, str3, str2, MU1.A00(this.A04.A00(str), r1), 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    public final Object A06(int i, 5Bx r12) throws Exception {
        NGE nge;
        Object objA01;
        NW3 nw3Dck;
        ImmutableList immutableListDBn;
        if (r12 instanceof NGE) {
            nge = (NGE) r12;
            if (nge.$t == 1) {
                int i2 = nge.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    nge.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    nge = new NGE(this, r12, 1);
                }
            } else {
                nge = new NGE(this, r12, 1);
            }
        } else {
            nge = new NGE(this, r12, 1);
        }
        Object objA02 = nge.A03;
        1HI r6 = 1HI.A02;
        int i3 = nge.A01;
        if (i3 == 0) {
            04M.A01(objA02);
            04P r2 = GraphQlCallInput.A02;
            072 r9 = 7Br.A0K(r2, Integer.valueOf(i), "prompt_num");
            String strA01 = AbstractC5295Mlp.A01(this.A03);
            csz.A0n(strA01);
            072 r7 = 7Br.A0K(r2, strA01, "surface");
            072.A00(r7, this.A05, "surface_string_override");
            try {
                Object objA13 = AbstractC1602L6v.A13(C4882MdD.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditBackdropSuggestionsMutation.BuilderForParams");
                C5680Mto c5680Mto = (C5680Mto) objA13;
                1bk r0 = c5680Mto.A01.A00;
                AbstractC1601L6u.A1P(r9, r0, "params");
                AbstractC1601L6u.A1P(r7, r0, "surface");
                1dx r1 = C5680Mto.A00(c5680Mto);
                r1.setNetworkTimeoutSeconds(this.A00);
                5tF r3 = this.A04.A00;
                nge.A02 = null;
                nge.A00 = i;
                nge.A01 = 1;
                objA02 = 8Fl.A01(r3, r1, nge);
                if (objA02 == r6) {
                    return r6;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NW4 nw4 = (NW4) HqD.A0n(afsVar);
            if (nw4 != null && (nw3Dck = nw4.Dck()) != null && (immutableListDBn = nw3Dck.DBn()) != null) {
                return AbstractC1600L6t.A0e(immutableListDBn);
            }
            objA01 = new ImagineError.Unknown(null, false);
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final Object A07(Bitmap bitmap, 5Bx r8) {
        boolean z;
        C6436NGe c6436NGeA00;
        if (r8 instanceof C6436NGe) {
            z = ((C6436NGe) r8).$t == 13;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r8;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r8, 13);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r8, 13);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA01);
                NIA niaA01 = NIA.A01(bitmap, this, null, 83);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA01 = 7Hy.A01(c6436NGeA00, niaA01, 30000L);
                if (objA01 == r4) {
                    return r4;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
            }
            return (String) objA01;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0161  */
    /* JADX WARN: Code duplicated, block: B:56:0x0168 A[PHI: r2
      0x0168: PHI (r2v15 X.NaJ) = (r2v13 X.NaJ), (r2v16 X.NaJ) binds: [B:41:0x009f, B:57:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x016c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:65:0x018e  */
    public final Object A08(adW adw, MGL mgl, ImageAspectRatio imageAspectRatio, String str, String str2, String str3, 5Bx r41, boolean z, boolean z2) throws Exception {
        NGQ ngq;
        Object objA01;
        InterfaceC6881NYy interfaceC6881NYy;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        gcC gccBdu;
        boolean zAyz;
        InterfaceC6927NaI interfaceC6927NaIDcp;
        String strDLA;
        InterfaceC6927NaI interfaceC6927NaIDcp2;
        String id;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        ImagineGeneratedMedia imagineGeneratedMediaA05;
        NWR nwrDQN;
        InterfaceC6927NaI interfaceC6927NaIDcp3;
        ImmutableList immutableListCu4;
        String str4 = str3;
        String str5 = str2;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        String str6 = str;
        if (r41 instanceof NGQ) {
            ngq = (NGQ) r41;
            int i = ngq.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngq.label = i - Integer.MIN_VALUE;
            } else {
                ngq = new NGQ(this, r41);
            }
        } else {
            ngq = new NGQ(this, r41);
        }
        Object objA02 = ngq.result;
        1HI r9 = 1HI.A02;
        int i2 = ngq.label;
        String strDQv = null;
        if (i2 == 0) {
            04M.A01(objA02);
            String str7 = null;
            QZ5 qz5 = new QZ5((1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, str6, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 524286, 88);
            AbstractC5342Mmm.A0C(qz5, imageAspectRatio2);
            qz5.A0F("intent", mgl.value);
            qz5.A0C("is_initial_request", Boolean.valueOf(z2));
            AbstractC1603L6w.A1G(qz5, z ? 1 : 0);
            1bk r12 = AbstractC1601L6u.A0M();
            if (adw != null) {
                int iOrdinal = adw.ordinal();
                if (iOrdinal != 4) {
                    str7 = iOrdinal != 5 ? null : "RECEIVER_STICKER_MIMICRY";
                } else {
                    str7 = "SENDER_STICKER_MIMICRY";
                }
            }
            r12.A0F("sub_entrypoint", str7);
            String strA0m = AbstractC1603L6w.A0m(r12, this);
            C5687Mtv c5687MtvA00 = MTK.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5687MtvA00.A01;
            graphQlQueryParamSet.A01(qz5, "params");
            AbstractC5295Mlp.A04(graphQlQueryParamSet, this, strA0m);
            graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", str5);
            graphQlQueryParamSet.A01(r12, "entrypoint_params");
            1dx r2 = C5687Mtv.A00(c5687MtvA00);
            r2.setNetworkTimeoutSeconds(this.A00);
            5tF r1 = this.A04.A00(str6);
            ngq.L$0 = str6;
            ngq.L$1 = imageAspectRatio2;
            ngq.L$2 = null;
            ngq.L$3 = str5;
            ngq.L$4 = str4;
            ngq.L$5 = null;
            ngq.L$6 = null;
            ngq.L$7 = null;
            ngq.L$8 = null;
            ngq.L$9 = null;
            ngq.Z$0 = z;
            ngq.Z$1 = z2;
            ngq.label = 1;
            objA02 = 8Fl.A01(r1, r2, ngq);
            if (objA02 == r9) {
                return r9;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            str4 = (String) ngq.L$4;
            str5 = (String) ngq.L$3;
            imageAspectRatio2 = (ImageAspectRatio) ngq.L$1;
            str6 = (String) ngq.L$0;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NWS nws = (NWS) HqD.A0n(afsVar);
            if (nws == null || (interfaceC6927NaIDcp3 = nws.Dcp()) == null || (immutableListCu4 = interfaceC6927NaIDcp3.Cu4()) == null) {
                interfaceC6881NYy = null;
            } else {
                interfaceC6881NYy = (InterfaceC6881NYy) QJb.A0y(immutableListCu4);
                if (interfaceC6881NYy != null) {
                    interfaceC6928NaJAFz = interfaceC6881NYy.AFz();
                }
                interfaceC6927NaIDcp = nws.Dcp();
                if (interfaceC6927NaIDcp != null) {
                    strDLA = interfaceC6927NaIDcp.DLA();
                } else {
                    strDLA = null;
                }
                interfaceC6927NaIDcp2 = nws.Dcp();
                if (interfaceC6927NaIDcp2 != null || (nwrDQN = interfaceC6927NaIDcp2.DQN()) == null) {
                    id = null;
                } else {
                    id = nwrDQN.getId();
                }
                if (interfaceC6881NYy != null && (interfaceC6815NWkAG0 = interfaceC6881NYy.AG0()) != null) {
                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, imageAspectRatio2, null, str6, str4, strDLA, id, str5, null);
                    if (imagineGeneratedMediaA05 != null) {
                        return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                    }
                }
                if (interfaceC6928NaJAFz != null) {
                    gccBdu = interfaceC6928NaJAFz.Bdu();
                } else {
                    gccBdu = null;
                }
                if (gccBdu == gcC.A02) {
                    objA01 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                } else {
                    if (interfaceC6928NaJAFz != null) {
                        strDQv = interfaceC6928NaJAFz.DQv();
                        zAyz = interfaceC6928NaJAFz.Ayz();
                    } else {
                        zAyz = true;
                    }
                    objA01 = new ImagineError.Unknown(strDQv, zAyz);
                }
            }
            interfaceC6928NaJAFz = null;
            if (nws != null) {
                interfaceC6927NaIDcp = nws.Dcp();
                if (interfaceC6927NaIDcp != null) {
                    strDLA = interfaceC6927NaIDcp.DLA();
                } else {
                    strDLA = null;
                }
                interfaceC6927NaIDcp2 = nws.Dcp();
                if (interfaceC6927NaIDcp2 != null) {
                    id = null;
                } else {
                    id = null;
                }
                if (interfaceC6881NYy != null) {
                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, imageAspectRatio2, null, str6, str4, strDLA, id, str5, null);
                    if (imagineGeneratedMediaA05 != null) {
                        return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                    }
                }
                if (interfaceC6928NaJAFz != null) {
                    gccBdu = interfaceC6928NaJAFz.Bdu();
                } else {
                    gccBdu = null;
                }
            } else {
                gccBdu = null;
            }
            if (gccBdu == gcC.A02) {
                objA01 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
            } else {
                if (interfaceC6928NaJAFz != null) {
                    strDQv = interfaceC6928NaJAFz.DQv();
                    zAyz = interfaceC6928NaJAFz.Ayz();
                } else {
                    zAyz = true;
                }
                objA01 = new ImagineError.Unknown(strDQv, zAyz);
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0131  */
    public final Object A09(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, ImagineGeneratedMedia imagineGeneratedMedia2, 5Bx r27) {
        C6435NGd c6435NGd;
        String strA0p;
        int i;
        072 r11;
        String str;
        String str2;
        MediaEditE2eeParams mediaEditE2eeParams;
        Long l;
        Object objA01;
        ImmutableList immutableListCu4;
        NZ3 nz3;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        ImmutableList immutableListCu5;
        NZ3 nz4;
        ImagineGeneratedMedia imagineGeneratedMedia3 = imagineGeneratedMedia;
        if (r27 instanceof C6435NGd) {
            c6435NGd = (C6435NGd) r27;
            if (c6435NGd.$t == 2) {
                int i2 = c6435NGd.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c6435NGd.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    c6435NGd = new C6435NGd(this, r27, 2);
                }
            } else {
                c6435NGd = new C6435NGd(this, r27, 2);
            }
        } else {
            c6435NGd = new C6435NGd(this, r27, 2);
        }
        Object objA02 = c6435NGd.A07;
        1HI r6 = 1HI.A02;
        int i3 = c6435NGd.A01;
        String message = null;
        if (i3 == 0) {
            04M.A01(objA02);
            1bk r12 = A00(imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A03 : null);
            if (imagineGeneratedMedia2 == null || (mediaEditE2eeParams = imagineGeneratedMedia2.A03) == null || (l = mediaEditE2eeParams.A01) == null) {
                strA0p = null;
            } else {
                strA0p = 18l.A0p(l);
                i = 1;
                if (r12 == null) {
                }
                r11 = 7Br.A0K(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
                072.A00(r11, (Object) null, "orientation");
                072.A00(r11, (Object) null, "previous_media_id");
                072.A00(r11, (Object) null, "server_thread_key");
                if (i == 0 || imagineGeneratedMedia2 == null) {
                    str = null;
                } else {
                    str = imagineGeneratedMedia2.A08;
                }
                072.A00(r11, str, "previous_media_id");
                str2 = null;
                if (i != 0) {
                    str2 = strA0p;
                }
                072.A00(r11, str2, "server_thread_key");
                if (i != 0 && r12 != null) {
                    AbstractC1600L6t.A1Q(r11, r12, "previous_media_e2ee_attachment");
                }
                072.A00(r11, AbstractC5342Mmm.A07(imageAspectRatio), "orientation");
                1bk r9 = AbstractC1601L6u.A0M();
                String strA0m = AbstractC1603L6w.A0m(r9, this);
                C5689Mtx c5689MtxA00 = MTN.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c5689MtxA00.A01;
                GraphQlQueryParamSet.A00(r11, graphQlQueryParamSet, "params");
                AbstractC5295Mlp.A04(graphQlQueryParamSet, this, strA0m);
                graphQlQueryParamSet.A01(r9, "entrypoint_params");
                1dx r2 = C5689Mtx.A00(c5689MtxA00);
                r2.setNetworkTimeoutSeconds(this.A00);
                5tF r0 = this.A04.A00(imagineGeneratedMedia3.A09);
                c6435NGd.A02 = imagineGeneratedMedia3;
                c6435NGd.A03 = null;
                C6435NGd.A01(c6435NGd, i);
                objA02 = 8Fl.A01(r0, r2, c6435NGd);
                if (objA02 == r6) {
                    return r6;
                }
            }
            i = 0;
            r11 = 7Br.A0K(GraphQlCallInput.A02, imagineGeneratedMedia3.A08, "media_id");
            072.A00(r11, (Object) null, "orientation");
            072.A00(r11, (Object) null, "previous_media_id");
            072.A00(r11, (Object) null, "server_thread_key");
            if (i == 0) {
                str = null;
            } else {
                str = null;
            }
            072.A00(r11, str, "previous_media_id");
            str2 = null;
            if (i != 0) {
                str2 = strA0p;
            }
            072.A00(r11, str2, "server_thread_key");
            if (i != 0) {
                AbstractC1600L6t.A1Q(r11, r12, "previous_media_e2ee_attachment");
            }
            072.A00(r11, AbstractC5342Mmm.A07(imageAspectRatio), "orientation");
            1bk r10 = AbstractC1601L6u.A0M();
            String strA0m2 = AbstractC1603L6w.A0m(r10, this);
            C5689Mtx c5689MtxA01 = MTN.A00();
            GraphQlQueryParamSet graphQlQueryParamSet2 = c5689MtxA01.A01;
            GraphQlQueryParamSet.A00(r11, graphQlQueryParamSet2, "params");
            AbstractC5295Mlp.A04(graphQlQueryParamSet2, this, strA0m2);
            graphQlQueryParamSet2.A01(r10, "entrypoint_params");
            1dx r3 = C5689Mtx.A00(c5689MtxA01);
            r3.setNetworkTimeoutSeconds(this.A00);
            5tF r1 = this.A04.A00(imagineGeneratedMedia3.A09);
            c6435NGd.A02 = imagineGeneratedMedia3;
            c6435NGd.A03 = null;
            C6435NGd.A01(c6435NGd, i);
            objA02 = 8Fl.A01(r1, r3, c6435NGd);
            if (objA02 == r6) {
                return r6;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            imagineGeneratedMedia3 = (ImagineGeneratedMedia) c6435NGd.A02;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            InterfaceC6813NWi interfaceC6813NWi = (InterfaceC6813NWi) HqD.A0n(afsVar);
            if (interfaceC6813NWi != null) {
                InterfaceC6812NWh interfaceC6812NWhDcz = interfaceC6813NWi.Dcz();
                InterfaceC6928NaJ interfaceC6928NaJAFz = (interfaceC6812NWhDcz == null || (immutableListCu5 = interfaceC6812NWhDcz.Cu4()) == null || (nz4 = (NZ3) QJb.A0y(immutableListCu5)) == null) ? null : nz4.AFz();
                InterfaceC6812NWh interfaceC6812NWhDcz2 = interfaceC6813NWi.Dcz();
                if (interfaceC6812NWhDcz2 != null && (immutableListCu4 = interfaceC6812NWhDcz2.Cu4()) != null && (nz3 = (NZ3) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = nz3.AG0()) != null) {
                    ImagineGeneratedMedia imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia3.A01, interfaceC6815NWkAG0, null, null, imagineGeneratedMedia3.A09, null, null, null, null, imagineGeneratedMedia3.A0K);
                    if (imagineGeneratedMediaA05 != null) {
                        return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                    }
                }
                if (interfaceC6928NaJAFz != null) {
                    message = interfaceC6928NaJAFz.getMessage();
                }
            }
            objA01 = new ImagineError.Unknown(message, true);
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    public final Object A0A(ImageAspectRatio imageAspectRatio, ImagineGeneratedMedia imagineGeneratedMedia, 5Bx r23) throws Exception {
        C6434NGc c6434NGc;
        Object objA01;
        ImmutableList immutableListCu4;
        InterfaceC6874NYr interfaceC6874NYr;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        NW1 nw1DQI;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        if (r23 instanceof C6434NGc) {
            c6434NGc = (C6434NGc) r23;
            if (c6434NGc.$t == 2) {
                int i = c6434NGc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6434NGc.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6434NGc = new C6434NGc(this, r23, 2);
                }
            } else {
                c6434NGc = new C6434NGc(this, r23, 2);
            }
        } else {
            c6434NGc = new C6434NGc(this, r23, 2);
        }
        Object objA02 = c6434NGc.A06;
        1HI r7 = 1HI.A02;
        int i2 = c6434NGc.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            072 r11 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "actor_id");
            072.A00(r11, (Object) null, "client_mutation_id");
            072.A00(r11, (Object) null, "previous_image_id");
            072.A00(r11, (Object) null, "previous_media_id_source");
            072.A00(r11, imagineGeneratedMedia2.A08, "previous_image_id");
            072.A00(r11, 18l.A0f(), "client_mutation_id");
            String strA03 = A03(imagineGeneratedMedia2.A0D);
            if (strA03 != null) {
                072.A00(r11, strA03, "previous_media_id_source");
            }
            1bk r9 = AbstractC1601L6u.A0M();
            String strA0m = AbstractC1603L6w.A0m(r9, this);
            C5679Mtn c5679MtnA00 = MTF.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5679MtnA00.A01;
            GraphQlQueryParamSet.A00(r11, graphQlQueryParamSet, "params");
            AbstractC5295Mlp.A04(graphQlQueryParamSet, this, strA0m);
            graphQlQueryParamSet.A01(r9, "entrypoint_params");
            1dx r2 = C5679Mtn.A00(c5679MtnA00);
            r2.setNetworkTimeoutSeconds(this.A00);
            5tF r0 = this.A04.A00(imagineGeneratedMedia2.A09);
            c6434NGc.A01 = imagineGeneratedMedia2;
            c6434NGc.A02 = imageAspectRatio2;
            c6434NGc.A03 = null;
            c6434NGc.A04 = null;
            c6434NGc.A05 = null;
            c6434NGc.A00 = 1;
            objA02 = 8Fl.A01(r0, r2, c6434NGc);
            if (objA02 == r7) {
                return r7;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            imageAspectRatio2 = (ImageAspectRatio) c6434NGc.A02;
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) c6434NGc.A01;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NW2 nw2 = (NW2) HqD.A0n(afsVar);
            ImagineGeneratedMedia imagineGeneratedMediaA05 = null;
            if (nw2 != null) {
                InterfaceC6892NZj interfaceC6892NZjDcg = nw2.Dcg();
                String strDLA = interfaceC6892NZjDcg != null ? interfaceC6892NZjDcg.DLA() : null;
                InterfaceC6892NZj interfaceC6892NZjDcg2 = nw2.Dcg();
                String id = (interfaceC6892NZjDcg2 == null || (nw1DQI = interfaceC6892NZjDcg2.DQI()) == null) ? null : nw1DQI.getId();
                InterfaceC6892NZj interfaceC6892NZjDcg3 = nw2.Dcg();
                if (interfaceC6892NZjDcg3 != null && (immutableListCu4 = interfaceC6892NZjDcg3.Cu4()) != null && (interfaceC6874NYr = (InterfaceC6874NYr) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = interfaceC6874NYr.AG0()) != null) {
                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia2.A01, interfaceC6815NWkAG0, imageAspectRatio2, null, imagineGeneratedMedia2.A09, null, strDLA, id, null, null);
                }
            }
            C6564NMm c6564NMmA05 = C6564NMm.A05(45);
            if (imagineGeneratedMediaA05 != null) {
                return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
            }
            objA01 = c6564NMmA05.invoke();
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:58:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x0176  */
    public final Object A0B(ImageAspectRatio imageAspectRatio, String str, String str2, 5Bx r39, int i) throws Exception {
        NGY ngy;
        Object objA01;
        Object obj;
        ImmutableList immutableListCu4;
        NWL nwl;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        ImagineGeneratedMedia imagineGeneratedMediaA05;
        NWM nwmDQL;
        ImmutableList immutableListCu5;
        NWL nwl2;
        InterfaceC6815NWk interfaceC6815NWkAG1;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        String str3 = str;
        if (r39 instanceof NGY) {
            ngy = (NGY) r39;
            if (ngy.$t == 6) {
                int i2 = ngy.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ngy.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    ngy = new NGY(this, r39, 6);
                }
            } else {
                ngy = new NGY(this, r39, 6);
            }
        } else {
            ngy = new NGY(this, r39, 6);
        }
        Object objA02 = ngy.A07;
        1HI r6 = 1HI.A02;
        int i3 = ngy.A01;
        if (i3 == 0) {
            04M.A01(objA02);
            QZ5 qz5 = new QZ5((1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 524286, 88);
            qz5.A0E("seed", 7Br.A0v(i));
            AbstractC5342Mmm.A0C(qz5, imageAspectRatio2);
            qz5.A0F("enhancer", str2);
            1bk r10 = AbstractC1601L6u.A0M();
            String strA0m = AbstractC1603L6w.A0m(r10, this);
            try {
                Object objA13 = AbstractC1602L6v.A13(C4889MdK.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineGenerateFlashMutation.BuilderForParams");
                C5685Mtt c5685Mtt = (C5685Mtt) objA13;
                GraphQlQueryParamSet graphQlQueryParamSet = c5685Mtt.A01;
                graphQlQueryParamSet.A01(qz5, "params");
                AbstractC5295Mlp.A04(graphQlQueryParamSet, this, strA0m);
                graphQlQueryParamSet.A01(r10, "entrypoint_params");
                1dx r2 = C5685Mtt.A00(c5685Mtt);
                r2.A06(5000L);
                r2.setNetworkTimeoutSeconds(this.A00);
                5tF r0 = this.A04.A00(str3);
                ngy.A02 = str3;
                ngy.A03 = imageAspectRatio2;
                ngy.A04 = null;
                ngy.A05 = null;
                ngy.A06 = null;
                ngy.A00 = i;
                ngy.A01 = 1;
                objA02 = 8Fl.A01(r0, r2, ngy);
                if (objA02 == r6) {
                    return r6;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            imageAspectRatio2 = (ImageAspectRatio) ngy.A03;
            str3 = (String) ngy.A02;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NWN nwn = (NWN) HqD.A0n(afsVar);
            if (nwn == null) {
                ImagineError.InvalidResponse invalidResponse = new ImagineError.InvalidResponse();
                invalidResponse.A00 = null;
                obj = invalidResponse;
            } else {
                InterfaceC6894NZl interfaceC6894NZlDco = nwn.Dco();
                InterfaceC6987NbG interfaceC6987NbGBxD = (interfaceC6894NZlDco == null || (immutableListCu5 = interfaceC6894NZlDco.Cu4()) == null || (nwl2 = (NWL) QJb.A0y(immutableListCu5)) == null || (interfaceC6815NWkAG1 = nwl2.AG0()) == null) ? null : interfaceC6815NWkAG1.BxD();
                InterfaceC6894NZl interfaceC6894NZlDco2 = nwn.Dco();
                String strDLA = interfaceC6894NZlDco2 != null ? interfaceC6894NZlDco2.DLA() : null;
                InterfaceC6894NZl interfaceC6894NZlDco3 = nwn.Dco();
                String id = (interfaceC6894NZlDco3 == null || (nwmDQL = interfaceC6894NZlDco3.DQL()) == null) ? null : nwmDQL.getId();
                String strBwa = interfaceC6987NbGBxD != null ? interfaceC6987NbGBxD.Bwa() : null;
                InterfaceC6894NZl interfaceC6894NZlDco4 = nwn.Dco();
                if (interfaceC6894NZlDco4 != null && (immutableListCu4 = interfaceC6894NZlDco4.Cu4()) != null && (nwl = (NWL) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = nwl.AG0()) != null && (imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(MGL.IMAGINE, interfaceC6815NWkAG0, imageAspectRatio2, null, str3, null, strDLA, id, null, null)) != null && strBwa != null) {
                    return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                }
                if (interfaceC6987NbGBxD != null) {
                    ImagineError.IgnoreMEmu ignoreMEmu = new ImagineError.IgnoreMEmu();
                    ignoreMEmu.A00 = null;
                    ignoreMEmu.A01 = false;
                    obj = ignoreMEmu;
                } else {
                    ImagineError.InvalidResponse invalidResponse2 = new ImagineError.InvalidResponse();
                    invalidResponse2.A00 = null;
                    obj = invalidResponse2;
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA01 = obj;
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    public final Object A0C(MediaEditE2eeParams mediaEditE2eeParams, String str, 5Bx r15) {
        NGY ngy;
        String strA0p;
        int i;
        072 r8;
        String str2;
        Long l;
        Object objA01;
        NW7 nw7Dcm;
        ImmutableList immutableListDC9;
        if (r15 instanceof NGY) {
            ngy = (NGY) r15;
            if (ngy.$t == 5) {
                int i2 = ngy.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ngy.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    ngy = new NGY(this, r15, 5);
                }
            } else {
                ngy = new NGY(this, r15, 5);
            }
        } else {
            ngy = new NGY(this, r15, 5);
        }
        Object objA02 = ngy.A07;
        1HI r6 = 1HI.A02;
        int i3 = ngy.A01;
        if (i3 == 0) {
            04M.A01(objA02);
            1bk r11 = A00(mediaEditE2eeParams);
            try {
                if (mediaEditE2eeParams == null || (l = mediaEditE2eeParams.A01) == null) {
                    strA0p = null;
                } else {
                    strA0p = 18l.A0p(l);
                    i = 1;
                    if (r11 == null) {
                    }
                    r8 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "imagine_image_ent");
                    072.A00(r8, (Object) null, "photo_handle");
                    072.A00(r8, (Object) null, "server_thread_key");
                    if (i != 0) {
                        str = null;
                    }
                    072.A00(r8, str, "imagine_image_ent");
                    str2 = null;
                    if (i != 0) {
                        str2 = strA0p;
                    }
                    072.A00(r8, str2, "server_thread_key");
                    if (i != 0 && r11 != null) {
                        AbstractC1600L6t.A1Q(r8, r11, "e2ee_attachment");
                    }
                    Object objA13 = AbstractC1602L6v.A13(C4884MdF.class);
                    csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditSuggestionsMutation.BuilderForParams");
                    C5682Mtq c5682Mtq = (C5682Mtq) objA13;
                    GraphQlQueryParamSet graphQlQueryParamSet = c5682Mtq.A01;
                    GraphQlQueryParamSet.A00(r8, graphQlQueryParamSet, "params");
                    A04(graphQlQueryParamSet, this);
                    1dx r1 = C5682Mtq.A00(c5682Mtq);
                    r1.setNetworkTimeoutSeconds(this.A00);
                    5tF r0 = this.A04.A00;
                    ngy.A02 = null;
                    ngy.A03 = null;
                    ngy.A04 = null;
                    ngy.A05 = null;
                    ngy.A06 = null;
                    ngy.A00 = i;
                    ngy.A01 = 1;
                    objA02 = 8Fl.A01(r0, r1, ngy);
                    if (objA02 == r6) {
                        return r6;
                    }
                }
                Object objA14 = AbstractC1602L6v.A13(C4884MdF.class);
                csz.A0t(objA14, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditSuggestionsMutation.BuilderForParams");
                C5682Mtq c5682Mtq2 = (C5682Mtq) objA14;
                GraphQlQueryParamSet graphQlQueryParamSet2 = c5682Mtq2.A01;
                GraphQlQueryParamSet.A00(r8, graphQlQueryParamSet2, "params");
                A04(graphQlQueryParamSet2, this);
                1dx r2 = C5682Mtq.A00(c5682Mtq2);
                r2.setNetworkTimeoutSeconds(this.A00);
                5tF r3 = this.A04.A00;
                ngy.A02 = null;
                ngy.A03 = null;
                ngy.A04 = null;
                ngy.A05 = null;
                ngy.A06 = null;
                ngy.A00 = i;
                ngy.A01 = 1;
                objA02 = 8Fl.A01(r3, r2, ngy);
                if (objA02 == r6) {
                    return r6;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
            i = 0;
            r8 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "imagine_image_ent");
            072.A00(r8, (Object) null, "photo_handle");
            072.A00(r8, (Object) null, "server_thread_key");
            if (i != 0) {
                str = null;
            }
            072.A00(r8, str, "imagine_image_ent");
            str2 = null;
            if (i != 0) {
                str2 = strA0p;
            }
            072.A00(r8, str2, "server_thread_key");
            if (i != 0) {
                AbstractC1600L6t.A1Q(r8, r11, "e2ee_attachment");
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NW8 nw8 = (NW8) HqD.A0n(afsVar);
            if (nw8 != null && (nw7Dcm = nw8.Dcm()) != null && (immutableListDC9 = nw7Dcm.DC9()) != null) {
                return AbstractC1600L6t.A0e(immutableListDC9);
            }
            objA01 = new ImagineError.Unknown(null, false);
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x015b  */
    /* JADX WARN: Code duplicated, block: B:78:0x015e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0165  */
    /* JADX WARN: Code duplicated, block: B:88:0x017f  */
    /* JADX WARN: Code duplicated, block: B:91:0x018d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x018f  */
    /* JADX WARN: Code duplicated, block: B:94:0x019d  */
    /* JADX WARN: Code duplicated, block: B:95:0x019f A[PHI: r3
      0x019f: PHI (r3v8 X.NaJ) = (r3v7 X.NaJ), (r3v10 X.NaJ) binds: [B:45:0x009a, B:84:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    public final Object A0D(ImagineGeneratedMedia imagineGeneratedMedia, String str, List list, 5Bx r18, boolean z, boolean z2) throws Exception {
        NGP ngp;
        String strA0p;
        int i;
        QZ5 qz5;
        String str2;
        String strA03;
        MZv mZv;
        5tF r1;
        Long l;
        Object objA01;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        gcC gccBdu;
        String strDQv;
        ImmutableList immutableListCu4;
        InterfaceC6879NYw interfaceC6879NYw;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        NWJ nwjDQK;
        InterfaceC6926NaH interfaceC6926NaHDcl;
        ImmutableList immutableListCu5;
        InterfaceC6879NYw interfaceC6879NYw2;
        if (r18 instanceof NGP) {
            ngp = (NGP) r18;
            int i2 = ngp.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ngp.label = i2 - Integer.MIN_VALUE;
            } else {
                ngp = new NGP(this, r18);
            }
        } else {
            ngp = new NGP(this, r18);
        }
        Object objA02 = ngp.result;
        1HI r5 = 1HI.A02;
        int i3 = ngp.label;
        boolean zAyz = true;
        if (i3 == 0) {
            04M.A01(objA02);
            MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia.A03;
            1bk r7 = A00(mediaEditE2eeParams);
            if (mediaEditE2eeParams == null || (l = mediaEditE2eeParams.A01) == null) {
                strA0p = null;
            } else {
                strA0p = 18l.A0p(l);
                i = 1;
                if (r7 == null) {
                }
                qz5 = new QZ5(87);
                qz5.A0K(str, "prompt");
                if (i != 0) {
                    str2 = null;
                } else {
                    str2 = imagineGeneratedMedia.A08;
                }
                qz5.A0F("previous_image_id", str2);
                qz5.A0F("client_mutation_id", 18l.A0f());
                qz5.A0F("server_thread_key", i != 0 ? strA0p : null);
                qz5.A0H(i != 0 ? r7 : null, "e2ee_attachment");
                strA03 = A03(imagineGeneratedMedia.A0D);
                if (strA03 != null) {
                    qz5.A0F("previous_media_id_source", strA03);
                }
                if (list != null) {
                    qz5.A0G("prompt_piece_ent_ids", list);
                }
                1bk r9 = AbstractC1601L6u.A0M();
                String strA0m = AbstractC1603L6w.A0m(r9, this);
                C5684Mts c5684MtsA00 = MTI.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c5684MtsA00.A01;
                graphQlQueryParamSet.A01(qz5, "params");
                AbstractC5295Mlp.A04(graphQlQueryParamSet, this, strA0m);
                graphQlQueryParamSet.A01(r9, "entrypoint_params");
                1dx r3 = C5684Mts.A00(c5684MtsA00);
                r3.setNetworkTimeoutSeconds(this.A00);
                mZv = this.A04;
                if (z) {
                    r1 = mZv.A01;
                } else if (z2) {
                    r1 = mZv.A00(str);
                } else {
                    r1 = mZv.A00;
                }
                ngp.L$0 = imagineGeneratedMedia;
                ngp.L$1 = null;
                ngp.L$2 = null;
                ngp.L$3 = null;
                ngp.L$4 = null;
                ngp.L$5 = null;
                ngp.L$6 = null;
                ngp.L$7 = null;
                ngp.L$8 = null;
                ngp.Z$0 = z;
                ngp.Z$1 = z2;
                ngp.I$0 = i;
                ngp.label = 1;
                objA02 = 8Fl.A01(r1, r3, ngp);
                if (objA02 == r5) {
                    return r5;
                }
            }
            i = 0;
            qz5 = new QZ5(87);
            qz5.A0K(str, "prompt");
            if (i != 0) {
                str2 = null;
            } else {
                str2 = imagineGeneratedMedia.A08;
            }
            qz5.A0F("previous_image_id", str2);
            qz5.A0F("client_mutation_id", 18l.A0f());
            qz5.A0F("server_thread_key", i != 0 ? strA0p : null);
            qz5.A0H(i != 0 ? r7 : null, "e2ee_attachment");
            strA03 = A03(imagineGeneratedMedia.A0D);
            if (strA03 != null) {
                qz5.A0F("previous_media_id_source", strA03);
            }
            if (list != null) {
                qz5.A0G("prompt_piece_ent_ids", list);
            }
            1bk r10 = AbstractC1601L6u.A0M();
            String strA0m2 = AbstractC1603L6w.A0m(r10, this);
            C5684Mts c5684MtsA01 = MTI.A00();
            GraphQlQueryParamSet graphQlQueryParamSet2 = c5684MtsA01.A01;
            graphQlQueryParamSet2.A01(qz5, "params");
            AbstractC5295Mlp.A04(graphQlQueryParamSet2, this, strA0m2);
            graphQlQueryParamSet2.A01(r10, "entrypoint_params");
            1dx r4 = C5684Mts.A00(c5684MtsA01);
            r4.setNetworkTimeoutSeconds(this.A00);
            mZv = this.A04;
            if (z) {
                r1 = mZv.A01;
            } else if (z2) {
                r1 = mZv.A00(str);
            } else {
                r1 = mZv.A00;
            }
            ngp.L$0 = imagineGeneratedMedia;
            ngp.L$1 = null;
            ngp.L$2 = null;
            ngp.L$3 = null;
            ngp.L$4 = null;
            ngp.L$5 = null;
            ngp.L$6 = null;
            ngp.L$7 = null;
            ngp.L$8 = null;
            ngp.Z$0 = z;
            ngp.Z$1 = z2;
            ngp.I$0 = i;
            ngp.label = 1;
            objA02 = 8Fl.A01(r1, r4, ngp);
            if (objA02 == r5) {
                return r5;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            imagineGeneratedMedia = (ImagineGeneratedMedia) ngp.L$0;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NWK nwk = (NWK) HqD.A0n(afsVar);
            if (nwk == null || (interfaceC6926NaHDcl = nwk.Dcl()) == null || (immutableListCu5 = interfaceC6926NaHDcl.Cu4()) == null || (interfaceC6879NYw2 = (InterfaceC6879NYw) QJb.A0y(immutableListCu5)) == null) {
                interfaceC6928NaJAFz = null;
                if (nwk == null) {
                    gccBdu = null;
                }
                if (gccBdu == gcC.A02) {
                    objA01 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                } else {
                    if (interfaceC6928NaJAFz != null) {
                        strDQv = interfaceC6928NaJAFz.DQv();
                        zAyz = interfaceC6928NaJAFz.Ayz();
                    } else {
                        strDQv = null;
                    }
                    objA01 = new ImagineError.Unknown(strDQv, zAyz);
                }
            } else {
                interfaceC6928NaJAFz = interfaceC6879NYw2.AFz();
            }
            InterfaceC6926NaH interfaceC6926NaHDcl2 = nwk.Dcl();
            String strDLA = interfaceC6926NaHDcl2 != null ? interfaceC6926NaHDcl2.DLA() : null;
            InterfaceC6926NaH interfaceC6926NaHDcl3 = nwk.Dcl();
            String id = (interfaceC6926NaHDcl3 == null || (nwjDQK = interfaceC6926NaHDcl3.DQK()) == null) ? null : nwjDQK.getId();
            InterfaceC6926NaH interfaceC6926NaHDcl4 = nwk.Dcl();
            if (interfaceC6926NaHDcl4 != null && (immutableListCu4 = interfaceC6926NaHDcl4.Cu4()) != null && (interfaceC6879NYw = (InterfaceC6879NYw) QJb.A0y(immutableListCu4)) != null && (interfaceC6815NWkAG0 = interfaceC6879NYw.AG0()) != null) {
                ImagineGeneratedMedia imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia.A01, interfaceC6815NWkAG0, null, null, imagineGeneratedMedia.A09, null, strDLA, id, null, imagineGeneratedMedia.A0K);
                if (imagineGeneratedMediaA05 != null) {
                    return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                }
            }
            if (interfaceC6928NaJAFz != null) {
                gccBdu = interfaceC6928NaJAFz.Bdu();
            } else {
                gccBdu = null;
            }
            if (gccBdu == gcC.A02) {
                objA01 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
            } else {
                if (interfaceC6928NaJAFz != null) {
                    strDQv = interfaceC6928NaJAFz.DQv();
                    zAyz = interfaceC6928NaJAFz.Ayz();
                } else {
                    strDQv = null;
                }
                objA01 = new ImagineError.Unknown(strDQv, zAyz);
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    public final Object A0E(ImagineGeneratedMedia imagineGeneratedMedia, String str, 5Bx r22, boolean z) throws Exception {
        cAT cat;
        Object objA01;
        InterfaceC6875NYs interfaceC6875NYs;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        InterfaceC6893NZk interfaceC6893NZkDcj;
        String strDLA;
        InterfaceC6893NZk interfaceC6893NZkDcj2;
        String id;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        ImagineGeneratedMedia imagineGeneratedMediaA05;
        NW5 nw5DQJ;
        ImmutableList immutableListCu4;
        ImagineGeneratedMedia imagineGeneratedMedia2 = imagineGeneratedMedia;
        String str2 = str;
        if (r22 instanceof cAT) {
            cat = (cAT) r22;
            if (cat.$t == 7) {
                int i = cat.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cat.A00 = i - Integer.MIN_VALUE;
                } else {
                    cat = new cAT(this, r22, 7);
                }
            } else {
                cat = new cAT(this, r22, 7);
            }
        } else {
            cat = new cAT(this, r22, 7);
        }
        Object objA02 = cat.A07;
        1HI r6 = 1HI.A02;
        int i2 = cat.A00;
        boolean zAyz = true;
        if (i2 == 0) {
            04M.A01(objA02);
            String str3 = z ? "USER_UPLOADED_IMG_FROM_DEVICE" : "INTENTS_EDIT";
            04P r1 = GraphQlCallInput.A02;
            072 r12 = 7Br.A0K(r1, imagineGeneratedMedia2.A08, "previous_image_id");
            csz.A0n(str2);
            072.A00(r12, str2, "prompt");
            072.A00(r12, str3, "previous_media_id_source");
            String strA01 = AbstractC5295Mlp.A01(this.A03);
            csz.A0n(strA01);
            072 r9 = 7Br.A0K(r1, strA01, "surface");
            072.A00(r9, this.A05, "surface_string_override");
            try {
                Object objA13 = AbstractC1602L6v.A13(C4883MdE.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIEditImageBackdropMutation.BuilderForParams");
                C5681Mtp c5681Mtp = (C5681Mtp) objA13;
                1bk r0 = c5681Mtp.A01.A00;
                AbstractC1601L6u.A1P(r12, r0, "params");
                AbstractC1601L6u.A1P(r9, r0, "surface");
                1dx r2 = C5681Mtp.A00(c5681Mtp);
                r2.setNetworkTimeoutSeconds(this.A00);
                5tF r3 = this.A04.A00(str2);
                cat.A01 = imagineGeneratedMedia2;
                cat.A02 = str2;
                cat.A03 = null;
                cat.A04 = null;
                cat.A05 = null;
                cat.A06 = null;
                cat.A08 = z;
                cat.A00 = 1;
                objA02 = 8Fl.A01(r3, r2, cat);
                if (objA02 == r6) {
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
            str2 = (String) cat.A02;
            imagineGeneratedMedia2 = (ImagineGeneratedMedia) cat.A01;
            04M.A01(objA02);
        }
        afs afsVar = (afs) objA02;
        if (afsVar instanceof 8Jm) {
            NW6 nw6 = (NW6) HqD.A0n(afsVar);
            String strDQv = null;
            if (nw6 != null) {
                InterfaceC6893NZk interfaceC6893NZkDcj3 = nw6.Dcj();
                if (interfaceC6893NZkDcj3 == null || (immutableListCu4 = interfaceC6893NZkDcj3.Cu4()) == null) {
                    interfaceC6875NYs = null;
                } else {
                    interfaceC6875NYs = (InterfaceC6875NYs) QJb.A0y(immutableListCu4);
                    if (interfaceC6875NYs != null) {
                        interfaceC6928NaJAFz = interfaceC6875NYs.AFz();
                    }
                    interfaceC6893NZkDcj = nw6.Dcj();
                    if (interfaceC6893NZkDcj != null) {
                        strDLA = interfaceC6893NZkDcj.DLA();
                    } else {
                        strDLA = null;
                    }
                    interfaceC6893NZkDcj2 = nw6.Dcj();
                    if (interfaceC6893NZkDcj2 != null || (nw5DQJ = interfaceC6893NZkDcj2.DQJ()) == null) {
                        id = null;
                    } else {
                        id = nw5DQJ.getId();
                    }
                    if (interfaceC6875NYs == null && (interfaceC6815NWkAG0 = interfaceC6875NYs.AG0()) != null && (imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(imagineGeneratedMedia2.A01, interfaceC6815NWkAG0, null, null, str2, null, strDLA, id, null, imagineGeneratedMedia2.A0K)) != null) {
                        return AbstractC1600L6t.A0e(imagineGeneratedMediaA05);
                    }
                    if (interfaceC6928NaJAFz != null) {
                        strDQv = interfaceC6928NaJAFz.DQv();
                        zAyz = interfaceC6928NaJAFz.Ayz();
                    }
                }
                interfaceC6928NaJAFz = null;
                interfaceC6893NZkDcj = nw6.Dcj();
                if (interfaceC6893NZkDcj != null) {
                    strDLA = interfaceC6893NZkDcj.DLA();
                } else {
                    strDLA = null;
                }
                interfaceC6893NZkDcj2 = nw6.Dcj();
                if (interfaceC6893NZkDcj2 != null) {
                    id = null;
                } else {
                    id = null;
                }
                if (interfaceC6875NYs == null) {
                }
                if (interfaceC6928NaJAFz != null) {
                    strDQv = interfaceC6928NaJAFz.DQv();
                    zAyz = interfaceC6928NaJAFz.Ayz();
                }
            }
            objA01 = new ImagineError.Unknown(strDQv, zAyz);
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            objA01 = M4F.A01(afsVar);
        }
        return M4F.A00(objA01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    public final Object A0F(String str, 5Bx r10) throws Exception {
        C6437NGf c6437NGfA00;
        InterfaceC6876NYt interfaceC6876NYtDd3;
        EnumC4177MEv enumC4177MEvD7S;
        InterfaceC6876NYt interfaceC6876NYtDd4;
        if (r10 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r10;
            if (c6437NGfA00.$t == 26) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r10, 26);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r10, 26);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r10, 26);
        }
        Object objA01 = c6437NGfA00.A04;
        1HI r4 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            csz.A0n(str);
            072 r2 = 7Br.A0K(GraphQlCallInput.A02, str, "photo_handle");
            C5683Mtr c5683MtrA00 = MTG.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5683MtrA00.A01;
            GraphQlQueryParamSet.A00(r2, graphQlQueryParamSet, "params");
            A04(graphQlQueryParamSet, this);
            5tF r3 = this.A04.A00;
            1dx r1 = C5683Mtr.A00(c5683MtrA00);
            r1.setNetworkTimeoutSeconds(this.A00);
            C6437NGf.A02(c6437NGfA00, 1);
            objA01 = 8Fl.A01(r3, r1, c6437NGfA00);
            if (objA01 == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (!(afsVar instanceof 8Jm)) {
            if (afsVar instanceof M4F) {
                return null;
            }
            throw 18k.A1A();
        }
        NW9 nw9 = (NW9) HqD.A0n(afsVar);
        if (nw9 == null || (interfaceC6876NYtDd3 = nw9.Dd3()) == null || (enumC4177MEvD7S = interfaceC6876NYtDd3.D7S()) == null || enumC4177MEvD7S.ordinal() != 2 || (interfaceC6876NYtDd4 = nw9.Dd3()) == null) {
            return null;
        }
        return interfaceC6876NYtDd4.Bx9();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    public final Object A0G(String str, 5Bx r9) throws Exception {
        NGZ ngz;
        Object unknown;
        InterfaceC6810NWf interfaceC6810NWfDd2;
        ImmutableList immutableListCu4;
        InterfaceC6896NZn interfaceC6896NZn;
        if (r9 instanceof NGZ) {
            ngz = (NGZ) r9;
            if (ngz.$t == 14) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r9, 14);
                }
            } else {
                ngz = new NGZ(this, r9, 14);
            }
        } else {
            ngz = new NGZ(this, r9, 14);
        }
        Object objA01 = ngz.A03;
        1HI r6 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            try {
                Object objA0n = 7Bs.A0n("create", JvM.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImaginePromptSummarizationMutation.BuilderForPrompt");
                KHj kHj = (KHj) objA0n;
                csz.A0n(str);
                kHj.A01.A06("prompt", str);
                1dx r2 = KHj.A00(kHj);
                r2.A06(30000L);
                5tF r0 = this.A04.A00(str);
                ngz.A01 = null;
                ngz.A02 = null;
                ngz.A00 = 1;
                objA01 = 8Fl.A01(r0, r2, ngz);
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
        if (afsVar instanceof M4F) {
            unknown = M4F.A01(afsVar);
        } else {
            if (!(afsVar instanceof 8Jm)) {
                throw 18k.A1A();
            }
            InterfaceC6811NWg interfaceC6811NWg = (InterfaceC6811NWg) HqD.A0n(afsVar);
            if (interfaceC6811NWg != null && (interfaceC6810NWfDd2 = interfaceC6811NWg.Dd2()) != null && (immutableListCu4 = interfaceC6810NWfDd2.Cu4()) != null && (interfaceC6896NZn = (InterfaceC6896NZn) QJb.A0y(immutableListCu4)) != null) {
                String strDCE = interfaceC6896NZn.DCE();
                String strCsh = interfaceC6896NZn.Csh();
                String strCuN = interfaceC6896NZn.CuN();
                if (strDCE != null) {
                    Integer num = 0Rv.A00;
                    PromptSummaryData promptSummaryData = new PromptSummaryData();
                    promptSummaryData.A00 = num;
                    promptSummaryData.A03 = strDCE;
                    promptSummaryData.A01 = strCsh;
                    promptSummaryData.A02 = strCuN;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return AbstractC1600L6t.A0e(promptSummaryData);
                }
            }
            unknown = new ImagineError.Unknown(null, false);
        }
        return M4F.A00(unknown);
    }
}
