package com.meta.metaai.imagine.presets.repo;

import X.001;
import X.04M;
import X.18k;
import X.18l;
import X.18m;
import X.1HI;
import X.4HW;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Bs;
import X.8Fl;
import X.8Jm;
import X.C4430MPf;
import X.C4901MdW;
import X.C5671Mtf;
import X.EnumC4169MEn;
import X.FYC;
import X.HqC;
import X.HqD;
import X.InterfaceC6828NWx;
import X.InterfaceC6829NWy;
import X.InterfaceC6830NWz;
import X.InterfaceC6988NbH;
import X.M4F;
import X.MOF;
import X.N4E;
import X.N4F;
import X.NX0;
import X.NX1;
import X.NX2;
import X.NX3;
import X.NZ6;
import X.NZ7;
import X.QJX;
import X.afs;
import X.csz;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImaginePresetsIntentsRepository {
    public static final String A02 = 18l.A0f();
    public long A00;
    public 5tF A01;

    public static final String A00(String str) {
        String strA12;
        if (str == null || (strA12 = 4HW.A12(str)) == null || strA12.length() <= 0) {
            return null;
        }
        return strA12;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0160 A[PHI: r2
      0x0160: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v9 java.lang.String) binds: [B:81:0x013d, B:83:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c6  */
    public final Object A01(String str, 5Bx r16, boolean z) {
        FYC fyc;
        Object objA0Q;
        NZ7 nz7Dd7;
        String strBbf;
        boolean z2;
        InterfaceC6988NbH interfaceC6988NbHAGJ;
        String id;
        String strA00;
        Object obj;
        if (r16 instanceof FYC) {
            fyc = (FYC) r16;
            if (fyc.$t == 11) {
                int i = fyc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    fyc.A00 = i - Integer.MIN_VALUE;
                } else {
                    fyc = new FYC(this, r16, 11);
                }
            } else {
                fyc = new FYC(this, r16, 11);
            }
        } else {
            fyc = new FYC(this, r16, 11);
        }
        Object objA01 = fyc.A03;
        1HI r7 = 1HI.A02;
        int i2 = fyc.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            try {
                Object objA0n = 7Bs.A0n("create", C4901MdW.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.presets.repo.ImaginePresetsIntentsMediaPresetsQuery.BuilderForFirst");
                C5671Mtf c5671Mtf = (C5671Mtf) objA0n;
                GraphQlQueryParamSet graphQlQueryParamSet = c5671Mtf.A01;
                HqC.A1H(graphQlQueryParamSet, 16);
                String str2 = A02;
                csz.A0n(str2);
                graphQlQueryParamSet.A06("session_id", str2);
                graphQlQueryParamSet.A06("after", str);
                5Mf r4 = c5671Mtf.ASe();
                long j = z ? 0L : this.A00 * 3600000;
                r4.setFreshCacheAgeMs(j);
                r4.setMaxToleratedCacheAgeMs(j);
                r4.setEnsureCacheWrite(true);
                r4.setRequestPurpose(2);
                5tF r0 = this.A01;
                fyc.A01 = null;
                fyc.A02 = null;
                fyc.A05 = z;
                fyc.A00 = 1;
                objA01 = 8Fl.A01(r0, r4, fyc);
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
        if (!(afsVar instanceof M4F)) {
            if (!(afsVar instanceof 8Jm)) {
                throw 18k.A1A();
            }
            InterfaceC6830NWz interfaceC6830NWz = (InterfaceC6830NWz) HqD.A0n(afsVar);
            if (interfaceC6830NWz == null || (nz7Dd7 = interfaceC6830NWz.Dd7()) == null) {
                objA0Q = 001.A0Q("Imagine media presets query returned no response");
            } else {
                NZ6 nz6CY1 = nz7Dd7.CY1();
                ImmutableList immutableListBZF = nz7Dd7.BZF();
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = immutableListBZF.iterator();
                while (true) {
                    strBbf = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC6828NWx interfaceC6828NWxCQG = ((InterfaceC6829NWy) it.next()).CQG();
                    if (interfaceC6828NWxCQG != null && (id = (interfaceC6988NbHAGJ = interfaceC6828NWxCQG.AGJ()).getId()) != null && !QJX.A19(id) && (strA00 = A00(interfaceC6988NbHAGJ.BXn())) != null) {
                        NX2 nx2DEs = interfaceC6988NbHAGJ.DEs();
                        String strA01 = A00(nx2DEs != null ? nx2DEs.B1R() : null);
                        if (strA01 != null) {
                            NX1 nx1D64 = interfaceC6988NbHAGJ.D64();
                            String strA02 = A00(nx1D64 != null ? nx1D64.getUri() : null);
                            if (strA02 == null) {
                                NX3 nx3DHs = interfaceC6988NbHAGJ.DHs();
                                strA02 = A00(nx3DHs != null ? nx3DHs.getUri() : null);
                                if (strA02 == null) {
                                    NX0 nx0Ccm = interfaceC6988NbHAGJ.Ccm();
                                    strA02 = A00(nx0Ccm != null ? nx0Ccm.getUri() : null);
                                    if (strA02 == null) {
                                    }
                                }
                            }
                            Integer numValueOf = Integer.valueOf(interfaceC6988NbHAGJ.DBi());
                            if (!interfaceC6988NbHAGJ.Dpi()) {
                                numValueOf = null;
                            }
                            Boolean boolValueOf = Boolean.valueOf(interfaceC6988NbHAGJ.CKZ());
                            if (!interfaceC6988NbHAGJ.Dnq()) {
                                boolValueOf = null;
                            }
                            EnumC4169MEn enumC4169MEnB2G = interfaceC6988NbHAGJ.B2G();
                            if (enumC4169MEnB2G != null) {
                                int iOrdinal = enumC4169MEnB2G.ordinal();
                                boolean z3 = true;
                                if (iOrdinal == 5) {
                                    z3 = false;
                                } else if (iOrdinal != 4 || 18m.A1V(boolValueOf, true) || (numValueOf != null && numValueOf.intValue() != 1)) {
                                }
                                String strA03 = A00(interfaceC6988NbHAGJ.CBU());
                                C4430MPf c4430MPf = new C4430MPf();
                                c4430MPf.A02 = id;
                                c4430MPf.A00 = strA00;
                                c4430MPf.A01 = strA01;
                                c4430MPf.A03 = strA02;
                                c4430MPf.A05 = z3;
                                c4430MPf.A04 = strA03;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c4430MPf);
                            }
                        }
                    }
                }
                if (nz6CY1 != null) {
                    strBbf = nz6CY1.Bbf();
                    z2 = nz6CY1.Bqg();
                }
                MOF mof = new MOF();
                mof.A01 = arrayListA0z;
                mof.A00 = strBbf;
                mof.A02 = z2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                N4F n4f = new N4F();
                n4f.A00 = mof;
                obj = n4f;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return obj;
        }
        objA0Q = ((M4F) afsVar).A00;
        Throwable th = (Throwable) objA0Q;
        csz.A0n(th);
        N4E n4e = new N4E();
        n4e.A00 = th;
        obj = n4e;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj;
    }
}
