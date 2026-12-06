package com.meta.metaai.shared.nux.service;

import X.001;
import X.04M;
import X.0Up;
import X.18k;
import X.1HI;
import X.1dx;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Br;
import X.7Bs;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.C4905Mda;
import X.C4906Mdb;
import X.C4907Mdc;
import X.C5672Mtg;
import X.C5697Mu5;
import X.C5698Mu6;
import X.C6436NGe;
import X.EnumC4132MDb;
import X.HqD;
import X.InterfaceC6707NSb;
import X.M4F;
import X.NGZ;
import X.afs;
import X.csz;
import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAINuxNetworkService {
    public 5tF A00;
    public InterfaceC6707NSb A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A00(EnumC4132MDb enumC4132MDb) throws 0Up {
        switch (enumC4132MDb.ordinal()) {
            case 0:
                return "IMAGINE";
            case TonePalette.NEUTRAL /* 1 */:
                return "RESPONSE_CARD";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "WRITE_WITH_AI";
            case 3:
                return "WRITE_WITH_AI_MMLLM";
            case 4:
                return "EDIT_WITH_AI";
            case 5:
                return "EDIT_BACKDROP";
            case 6:
                return "WRITE_WITH_AI_E2EE";
            case 7:
                return "IG_STORIES_AI_CREATIVE_TOOLS";
            case 8:
                return "MUSIC_ASSISTANT";
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 16:
            case 17:
            case 18:
                return "";
            case 13:
                return "IG_STORIES_LIPSYNC";
            case 15:
                return "AIR_1444";
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    public final Object A01(EnumC4132MDb enumC4132MDb, 5Bx r10) throws Exception {
        NGZ ngz;
        Object obj;
        if (r10 instanceof NGZ) {
            ngz = (NGZ) r10;
            if (ngz.$t == 17) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r10, 17);
                }
            } else {
                ngz = new NGZ(this, r10, 17);
            }
        } else {
            ngz = new NGZ(this, r10, 17);
        }
        Object objA01 = ngz.A03;
        1HI r7 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            try {
                Object objA0n = 7Bs.A0n("create", C4907Mdc.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.nux.graphql.MetaAIIntentCardNuxImpresionQuery.BuilderForIntentCardType");
                C5672Mtg c5672Mtg = (C5672Mtg) objA0n;
                c5672Mtg.A01.A06("intent_card_type", A00(enumC4132MDb));
                5Mf r1 = c5672Mtg.ASe();
                r1.setNetworkTimeoutSeconds(3);
                5tF r0 = this.A00;
                ngz.A01 = null;
                ngz.A02 = null;
                ngz.A00 = 1;
                objA01 = 8Fl.A01(r0, r1, ngz);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final Object A02(EnumC4132MDb enumC4132MDb, 5Bx r11) throws Exception {
        boolean z;
        C6436NGe c6436NGeA00;
        if (r11 instanceof C6436NGe) {
            z = ((C6436NGe) r11).$t == 23;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r11;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r11, 23);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r11, 23);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r8 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r5 = this.A00;
            try {
                Object objA0n = 7Bs.A0n("create", C4906Mdb.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.nux.graphql.MetaAIIntentCardNuxImpresionMutation.BuilderForIntentCardType");
                C5698Mu6 c5698Mu6 = (C5698Mu6) objA0n;
                String strA00 = A00(enumC4132MDb);
                GraphQlQueryParamSet graphQlQueryParamSet = c5698Mu6.A01;
                graphQlQueryParamSet.A06("intent_card_type", strA00);
                graphQlQueryParamSet.A03("has_seen");
                1dx r0 = C5698Mu6.A00(c5698Mu6);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA01 = 8Fl.A01(r5, r0, c6436NGeA00);
                if (objA01 == r8) {
                    return r8;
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
        return Boolean.valueOf(objA01 instanceof 8Jm);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    public final Object A03(EnumC4132MDb enumC4132MDb, 5Bx r11) throws Exception {
        C6436NGe c6436NGeA00;
        Object obj;
        if (r11 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r11;
            if (c6436NGeA00.$t == 24) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r11, 24);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r11, 24);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r11, 24);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r8 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r5 = this.A00;
            try {
                Object objA0n = 7Bs.A0n("create", C4905Mda.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.nux.graphql.MetaAIIntentCardNuxEligibilityResetMutation.BuilderForData");
                C5697Mu5 c5697Mu5 = (C5697Mu5) objA0n;
                GraphQlQueryParamSet.A00(7Br.A0K(GraphQlCallInput.A02, A00(enumC4132MDb), "intent_card_type"), c5697Mu5.A01, "data");
                1dx r0 = C5697Mu5.A00(c5697Mu5);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA01 = 8Fl.A01(r5, r0, c6436NGeA00);
                if (objA01 == r8) {
                    return r8;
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
