package com.meta.metaai.writewithai.service;

import X.001;
import X.04M;
import X.04P;
import X.072;
import X.0Up;
import X.18k;
import X.1HI;
import X.1HQ;
import X.1bk;
import X.1cu;
import X.1dx;
import X.3D3;
import X.4HW;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Br;
import X.7Bs;
import X.7Bt;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1847LIa;
import X.AbstractC1848LIb;
import X.AbstractC1849LIc;
import X.AbstractC1850LId;
import X.AbstractC1851LIe;
import X.AbstractC1852LIf;
import X.AbstractC1853LIg;
import X.AbstractC1854LIh;
import X.C4437MPm;
import X.C4846Mcd;
import X.C4912Mdh;
import X.C4913Mdi;
import X.C5700Mu8;
import X.C5701Mu9;
import X.C6230N7i;
import X.C6436NGe;
import X.C6437NGf;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6719NSn;
import X.JLZ;
import X.Jvh;
import X.KGJ;
import X.KH2;
import X.LIH;
import X.LII;
import X.M4F;
import X.MO2;
import X.MU1;
import X.Yor;
import X.Yp5;
import X.afs;
import X.csz;
import X.e4p;
import X.hrL;
import android.app.Application;
import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class WriteWithAINetworkService {
    public Application A00;
    public Yp5 A01;
    public 5tF A02;
    public InterfaceC6707NSb A03;

    public static final 1bk A00(InterfaceC6719NSn interfaceC6719NSn, C4437MPm c4437MPm) {
        MO2 mo2 = c4437MPm.A01;
        if (mo2 == null) {
            return null;
        }
        1bk r4 = new 1bk((LIH) null, (LII) null, (AbstractC1847LIa) null, (AbstractC1848LIb) null, (AbstractC1849LIc) null, (AbstractC1850LId) null, (AbstractC1851LIe) null, (AbstractC1852LIf) null, (AbstractC1853LIg) null, (AbstractC1854LIh) null, (DefaultConstructorMarker) null, 1023, 236);
        String str = mo2.A00;
        csz.A0n(str);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str, "feedback_id_encoded");
        072.A00(r2, (Object) null, "prompt_id");
        072.A00(r2, interfaceC6719NSn instanceof C6230N7i ? ((C6230N7i) interfaceC6719NSn).A02 : null, "prompt_id");
        AbstractC1601L6u.A1P(r2, r4, "fb_comments_context");
        return r4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 1bk A01(C4437MPm c4437MPm) throws 0Up {
        MO2 mo2 = c4437MPm.A01;
        if (mo2 == null) {
            throw 18k.A1A();
        }
        1bk r5 = AbstractC1600L6t.A0N(242);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, 0, Yor.A00(4));
        String str = mo2.A00;
        csz.A0q(str, 0);
        072.A00(r2, str, "feedback_id_encoded");
        072.A00(r2, 0, "prompt_id");
        AbstractC1601L6u.A1P(r2, r5, "fb_comments_context");
        return r5;
    }

    public static final String A02(Integer num) {
        String str;
        switch (num.intValue()) {
            case 0:
                str = "FB_COMMENTS_CREATION";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "FB_POST_CREATION";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "FB_POST_CREATION_CAPTIONS";
                break;
            case 3:
                str = "FB_STORIES_CREATION";
                break;
            case 4:
                str = "FB_STORIES_REPLY";
                break;
            case 5:
                str = "FB_STORIES_TEXT_TOOL";
                break;
            case 6:
                str = "FB_MARKETPLACE_COMPOSER";
                break;
            case 7:
                str = "FB_MARKETPLACE_JOBS_SEEKER_PROFILE_SUMMARY";
                break;
            case 8:
                str = "IG_STORIES_CREATION";
                break;
            case 9:
                str = "IG_STORIES_IMAGE_CAPTION";
                break;
            case 10:
                str = "IG_PROFILE_BIO";
                break;
            case 11:
                str = "IG_COMMENTS";
                break;
            case 12:
                str = "IG_COLD_START_COMMENTS";
                break;
            case 13:
                str = "IG_COLD_START_COMMENTS_FEED";
                break;
            case 14:
                str = "IG_COLD_START_COMMENTS_STORIES";
                break;
            case 15:
                str = "IG_AI_CHARACTERS_CAPTION";
                break;
            case 16:
                str = "IG_REELS_CREATION";
                break;
            case 17:
                str = "IG_FEED_CREATION";
                break;
            case 18:
                str = "FB_VIDEO_CREATION";
                break;
            case 19:
                str = "bloks_unknown";
                break;
            case 20:
                str = "IG_STORIES_REPLY";
                break;
            case 21:
                str = "IG_DIRECT";
                break;
            case 22:
                str = "MBS_POST_CREATION";
                break;
            case 23:
                str = "MSGR_THREAD";
                break;
            case 24:
                str = "IG_POST_CAPTIONS";
                break;
            case 25:
                str = "FB_MARKETPLACE_JOBS_EMPLOYER_PROFILE_SUMMARY";
                break;
            default:
                throw 18k.A1A();
        }
        return 4HW.A15(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x00a9  */
    public final Object A03(InterfaceC6719NSn interfaceC6719NSn, C4846Mcd c4846Mcd, String str, 5Bx r13) throws Exception {
        C6437NGf c6437NGfA00;
        Object obj;
        if (r13 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r13;
            if (c6437NGfA00.$t == 39) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r13, 39);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r13, 39);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r13, 39);
        }
        Object objA01 = c6437NGfA00.A04;
        1HI r6 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r3 = this.A02;
            try {
                Object objA0n = 7Bs.A0n("create", C4913Mdi.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAIGenerateSuggestionMutation.BuilderForContext");
                C5701Mu9 c5701Mu9 = (C5701Mu9) objA0n;
                C4437MPm c4437MPm = c4846Mcd.A02;
                1bk r1 = A01(c4437MPm);
                GraphQlQueryParamSet graphQlQueryParamSet = c5701Mu9.A01;
                graphQlQueryParamSet.A01(r1, "context");
                String strA02 = A02(c4846Mcd.A05);
                csz.A0n(strA02);
                graphQlQueryParamSet.A06("target_surface", strA02);
                graphQlQueryParamSet.A06("surface_session_id", c4846Mcd.A0A);
                graphQlQueryParamSet.A06("initial_content", c4437MPm.A02);
                graphQlQueryParamSet.A06("prompt", interfaceC6719NSn.DFP());
                graphQlQueryParamSet.A05("output_quantity", 7Br.A0v(c4846Mcd.A00));
                graphQlQueryParamSet.A06("prompt_request_id", str);
                1dx r2 = C5701Mu9.A00(c5701Mu9);
                r2.A06(0L);
                C6437NGf.A02(c6437NGfA00, 1);
                objA01 = 8Fl.A01(r3, r2, c6437NGfA00);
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
            Object objA0n2 = HqD.A0n(afsVar);
            if (objA0n2 != null) {
                return AbstractC1600L6t.A0e(objA0n2);
            }
            obj = null;
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            obj = ((M4F) afsVar).A00;
        }
        return M4F.A00(obj);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    public final Object A04(InterfaceC6719NSn interfaceC6719NSn, C4846Mcd c4846Mcd, String str, 5Bx r10) throws Exception {
        C6437NGf c6437NGfA00;
        Object obj;
        if (r10 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r10;
            if (c6437NGfA00.$t == 40) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r10, 40);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r10, 40);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r10, 40);
        }
        Object objA0F = c6437NGfA00.A04;
        1HI r5 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA0F);
            c6437NGfA00.A01 = c4846Mcd;
            c6437NGfA00.A02 = str;
            c6437NGfA00.A03 = interfaceC6719NSn;
            c6437NGfA00.A00 = 1;
            1HQ r4 = 7Bt.A17(c6437NGfA00, 1);
            this.A01.A02(new KGJ(r4, 4), (e4p) null, (Integer) null, "MG_WriteWithAI");
            objA0F = r4.A0F();
            obj = str;
            if (objA0F == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            interfaceC6719NSn = (InterfaceC6719NSn) c6437NGfA00.A03;
            Object obj2 = c6437NGfA00.A02;
            c4846Mcd = (C4846Mcd) c6437NGfA00.A01;
            04M.A01(objA0F);
            obj = obj2;
        }
        JLZ jlz = (JLZ) objA0F;
        04P r6 = GraphQlCallInput.A02;
        072 r7 = null;
        C4437MPm c4437MPm = c4846Mcd.A02;
        1bk r1 = A00(interfaceC6719NSn, c4437MPm);
        if (r1 != null) {
            r7 = r6.A02();
            AbstractC1600L6t.A1Q(r7, r1, "context");
        }
        String str2 = c4437MPm.A02;
        if (r7 == null) {
            r7 = r6.A02();
        }
        072.A00(r7, str2, "initial_content");
        072.A00(r7, 7Br.A0v(c4846Mcd.A00), "output_quantity");
        csz.A0n(obj);
        C4846Mcd.A00(r7, interfaceC6719NSn, c4846Mcd, obj);
        try {
            Object objA13 = AbstractC1602L6v.A13(C4912Mdh.class);
            csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAIE2EESuggestionsStreamMutation.BuilderForInput");
            C5700Mu8 c5700Mu8 = (C5700Mu8) objA13;
            GraphQlQueryParamSet.A00(r7, c5700Mu8.A01, "input");
            1dx r2 = C5700Mu8.A00(c5700Mu8);
            r2.A06(0L);
            if (jlz != null) {
                r2.setAcsToken(jlz.A00);
                r2.setOhaiConfig(jlz.A01);
            }
            if (c4846Mcd.A0I) {
                ((3D3) r2).A07 = 1cu.A03;
            }
            return new hrL(MU1.A00(this.A02, r2), 22);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    public final Object A05(C4846Mcd c4846Mcd, 5Bx r11) throws Exception {
        C6436NGe c6436NGeA00;
        Object obj;
        if (r11 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r11;
            if (c6436NGeA00.$t == 31) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r11, 31);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r11, 31);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r11, 31);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r7 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r4 = this.A02;
            try {
                Object objA0n = 7Bs.A0n("create", Jvh.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.writewithai.graphql.model.MetaAIWriteWithAiSuggestedPromptsQuery.BuilderForTargetSurface");
                KH2 kh2 = (KH2) objA0n;
                String strA02 = A02(c4846Mcd.A05);
                csz.A0n(strA02);
                GraphQlQueryParamSet graphQlQueryParamSet = kh2.A01;
                graphQlQueryParamSet.A06("target_surface", strA02);
                graphQlQueryParamSet.A01(A01(c4846Mcd.A02), "context");
                5Mf r2 = kh2.ASe();
                r2.setMaxToleratedCacheAgeMs(0L);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA01 = 8Fl.A01(r4, r2, c6436NGeA00);
                if (objA01 == r7) {
                    return r7;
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
            Object objA0n2 = HqD.A0n(afsVar);
            if (objA0n2 != null) {
                return AbstractC1600L6t.A0e(objA0n2);
            }
            obj = null;
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            obj = ((M4F) afsVar).A00;
        }
        return M4F.A00(obj);
    }
}
