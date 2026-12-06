package com.meta.metaai.voicecard.conversationstarters.service;

import X.001;
import X.04M;
import X.0Rv;
import X.18k;
import X.18n;
import X.1HI;
import X.4HW;
import X.5Bx;
import X.5MI;
import X.5Mf;
import X.5tF;
import X.7Bs;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.C4037M9i;
import X.C4039M9k;
import X.C4403MOe;
import X.C5112MhC;
import X.C6223N7b;
import X.EnumC4088MBi;
import X.EnumC4170MEo;
import X.EnumC4171MEp;
import X.EnumC4172MEq;
import X.EnumC4213MGg;
import X.HqB;
import X.HqD;
import X.InterfaceC6853NXw;
import X.InterfaceC6854NXx;
import X.InterfaceC6855NXy;
import X.InterfaceC6856NXz;
import X.InterfaceC6910Na1;
import X.InterfaceC6980Nb9;
import X.Jvx;
import X.KHB;
import X.M4F;
import X.MBC;
import X.MI5;
import X.MI6;
import X.MQ9;
import X.NGV;
import X.NY0;
import X.QJa;
import X.afs;
import X.csz;
import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiConversationStartersNetworkService {
    public 5tF A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:103:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:83:0x015c  */
    public final Object A00(MBC mbc, Integer num, 5Bx r31, int i) throws Exception {
        NGV ngv;
        String str;
        ImmutableList<InterfaceC6855NXy> immutableListBZF;
        ImmutableList<InterfaceC6980Nb9> immutableListDC9;
        EnumC4088MBi enumC4088MBi;
        C6223N7b c6223N7b;
        MI5 mi5;
        int iOrdinal;
        InterfaceC6856NXz interfaceC6856NXzDcZ;
        if (r31 instanceof NGV) {
            ngv = (NGV) r31;
            if (ngv.$t == 4) {
                int i2 = ngv.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ngv.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    ngv = new NGV(this, r31, 4);
                }
            } else {
                ngv = new NGV(this, r31, 4);
            }
        } else {
            ngv = new NGV(this, r31, 4);
        }
        Object objA01 = ngv.A06;
        1HI r5 = 1HI.A02;
        int i3 = ngv.A01;
        if (i3 == 0) {
            04M.A01(objA01);
            long jA01 = HqB.A01(i);
            csz.A0q(mbc, 0);
            try {
                Object objA0n = 7Bs.A0n("create", Jvx.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.voicecard.conversationstarters.graphql.UnifiedConversationStartersQuery.BuilderForUseCase");
                KHB khb = (KHB) objA0n;
                int iOrdinal2 = mbc.ordinal();
                if (iOrdinal2 == 1) {
                    str = "META_AI_TEXT_STARTERS_STATIC";
                } else {
                    if (iOrdinal2 != 0) {
                        throw 18k.A1A();
                    }
                    str = "META_AI_VOICE_AND_TEXT_STARTERS_STATIC";
                }
                String strA15 = 4HW.A15(str);
                GraphQlQueryParamSet graphQlQueryParamSet = khb.A01;
                graphQlQueryParamSet.A06("use_case", strA15);
                if (num != null) {
                    graphQlQueryParamSet.A05("prompt_size", num);
                }
                5Mf r1 = khb.ASe();
                r1.setMaxToleratedCacheAgeMs(jA01);
                r1.setFreshCacheAgeMs(jA01);
                ngv.A03 = null;
                ngv.A04 = null;
                ngv.A05 = null;
                ngv.A00 = i;
                ngv.A02 = jA01;
                ngv.A01 = 1;
                objA01 = 8Fl.A01(this.A00, r1, ngv);
                if (objA01 == r5) {
                    return r5;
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
            04M.A01(objA01);
        }
        8Jm r2 = (afs) objA01;
        if (r2 instanceof 8Jm) {
            NY0 ny0 = (NY0) HqD.A0n(r2);
            if (ny0 == null || (interfaceC6856NXzDcZ = ny0.DcZ()) == null || (immutableListBZF = interfaceC6856NXzDcZ.BZF()) == null) {
                immutableListBZF = QJa.A00;
            }
            ArrayList arrayListA0z = 001.A0z();
            long j = 0;
            for (InterfaceC6855NXy interfaceC6855NXy : immutableListBZF) {
                InterfaceC6910Na1 interfaceC6910Na1CQS = interfaceC6855NXy.CQS();
                String strBFR = interfaceC6910Na1CQS != null ? interfaceC6910Na1CQS.BFR() : null;
                InterfaceC6910Na1 interfaceC6910Na1CQS2 = interfaceC6855NXy.CQS();
                EnumC4213MGg enumC4213MGgBFJ = interfaceC6910Na1CQS2 != null ? interfaceC6910Na1CQS2.BFJ() : null;
                InterfaceC6910Na1 interfaceC6910Na1CQS3 = interfaceC6855NXy.CQS();
                if (interfaceC6910Na1CQS3 != null && (immutableListDC9 = interfaceC6910Na1CQS3.DC9()) != null && !immutableListDC9.isEmpty()) {
                    ArrayList arrayListA0z2 = 001.A0z();
                    long j2 = 0;
                    long j3 = j;
                    for (InterfaceC6980Nb9 interfaceC6980Nb9 : immutableListDC9) {
                        String strDFP = interfaceC6980Nb9.DFP();
                        String id = interfaceC6980Nb9.getId();
                        String strDFn = interfaceC6980Nb9.DFn();
                        5MI r9 = interfaceC6980Nb9.ClN();
                        EnumC4170MEo enumC4170MEoClW = interfaceC6980Nb9.ClW();
                        if (enumC4170MEoClW == null) {
                            enumC4088MBi = EnumC4088MBi.VOICE;
                        } else {
                            int iOrdinal3 = enumC4170MEoClW.ordinal();
                            if (iOrdinal3 == 2) {
                                enumC4088MBi = EnumC4088MBi.TEXT;
                            } else if (iOrdinal3 == 3) {
                                enumC4088MBi = EnumC4088MBi.VOICE;
                            } else {
                                if (iOrdinal3 != 1) {
                                    throw 18n.A0L(enumC4170MEoClW, "Unsupported prompt mode: ");
                                }
                                enumC4088MBi = EnumC4088MBi.REASONING;
                            }
                        }
                        InterfaceC6853NXw interfaceC6853NXwClS = interfaceC6980Nb9.ClS();
                        String uri = interfaceC6853NXwClS != null ? interfaceC6853NXwClS.getUri() : null;
                        InterfaceC6854NXx interfaceC6854NXxClV = interfaceC6980Nb9.ClV();
                        String uri2 = interfaceC6854NXxClV != null ? interfaceC6854NXxClV.getUri() : null;
                        EnumC4171MEp enumC4171MEpClT = interfaceC6980Nb9.ClT();
                        EnumC4172MEq enumC4172MEqC3J = interfaceC6980Nb9.C3J();
                        Integer num2 = (enumC4172MEqC3J == null || (iOrdinal = enumC4172MEqC3J.ordinal()) == 2 || iOrdinal != 1) ? 0Rv.A01 : 0Rv.A00;
                        if (strDFP != null && id != null && strDFn != null) {
                            if (uri == null || uri.length() == 0) {
                                c6223N7b = null;
                            } else {
                                c6223N7b = new C6223N7b();
                                c6223N7b.A00 = uri;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            if (enumC4171MEpClT != null) {
                                switch (enumC4171MEpClT.ordinal()) {
                                    case TonePalette.NEUTRAL /* 1 */:
                                        mi5 = MI5.A02;
                                        break;
                                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        mi5 = MI5.A03;
                                        break;
                                    case 3:
                                        mi5 = MI5.A04;
                                        break;
                                    case 4:
                                        mi5 = MI5.A05;
                                        break;
                                    case 5:
                                    default:
                                        mi5 = MI5.A06;
                                        break;
                                    case 6:
                                        mi5 = MI5.A07;
                                        break;
                                    case 7:
                                        mi5 = MI5.A08;
                                        break;
                                }
                            } else {
                                mi5 = MI5.A06;
                            }
                            j++;
                            MQ9 mq9 = new MQ9();
                            mq9.A07 = id;
                            mq9.A0A = strDFP;
                            mq9.A08 = strDFn;
                            mq9.A05 = enumC4088MBi;
                            mq9.A02 = r9;
                            mq9.A04 = c6223N7b;
                            mq9.A03 = mi5;
                            mq9.A09 = uri2;
                            mq9.A00 = j3;
                            mq9.A01 = j2;
                            mq9.A06 = num2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            j2++;
                            j3 = j;
                            arrayListA0z2.add(mq9);
                        }
                    }
                    String string = enumC4213MGgBFJ != null ? enumC4213MGgBFJ.toString() : null;
                    C4403MOe c4403MOe = new C4403MOe();
                    c4403MOe.A00 = string;
                    c4403MOe.A01 = strBFR;
                    c4403MOe.A02 = arrayListA0z2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c4403MOe);
                }
            }
            r2 = AbstractC1600L6t.A0e(arrayListA0z);
        } else if (!(r2 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r2 instanceof 8Jm) {
            return new C5112MhC(C4039M9k.A00, (List) r2.A00);
        }
        if (!(r2 instanceof M4F)) {
            throw 18k.A1A();
        }
        MI6 mi6 = new MI6(((M4F) r2).A00.toString());
        C4037M9i c4037M9i = new C4037M9i();
        c4037M9i.A00 = mi6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C5112MhC(c4037M9i, QJa.A00);
    }
}
