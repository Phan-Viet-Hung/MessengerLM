package com.meta.metaai.shared.soccerrefresh;

import X.001;
import X.04M;
import X.0Rv;
import X.18k;
import X.1HI;
import X.1HX;
import X.4HW;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Bs;
import X.8Fl;
import X.8Jm;
import X.C4909Mde;
import X.C5674Mti;
import X.EnumC4181MEz;
import X.EnumC4207MFz;
import X.HqD;
import X.InterfaceC6840NXj;
import X.InterfaceC6841NXk;
import X.InterfaceC6939NaU;
import X.InterfaceC6954Naj;
import X.InterfaceC6968Nax;
import X.M4F;
import X.MF0;
import X.MG0;
import X.MPA;
import X.MPW;
import X.NGZ;
import X.afs;
import X.csz;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAISoccerRefreshService {
    public 5tF A00;

    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:76:0x0151  */
    public final Object A00(String str, 5Bx r15) {
        NGZ ngz;
        InterfaceC6939NaU interfaceC6939NaUDdY;
        EnumC4181MEz enumC4181MEzD7U;
        Integer num;
        InterfaceC6954Naj interfaceC6954NajALi;
        String strCdv;
        String strA12;
        MF0 mf0DEX;
        Integer num2;
        Integer numValueOf;
        Integer numValueOf2;
        if (r15 instanceof NGZ) {
            ngz = (NGZ) r15;
            if (ngz.$t == 18) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r15, 18);
                }
            } else {
                ngz = new NGZ(this, r15, 18);
            }
        } else {
            ngz = new NGZ(this, r15, 18);
        }
        Object objA01 = ngz.A03;
        1HI r5 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            try {
                Object objA0n = 7Bs.A0n("create", C4909Mde.class);
                csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.shared.soccerrefresh.MetaAISoccerRefreshQuery.BuilderForGameId");
                C5674Mti c5674Mti = (C5674Mti) objA0n;
                csz.A0n(str);
                c5674Mti.A01.A06("game_id", str);
                5Mf r2 = c5674Mti.ASe();
                r2.setFreshCacheAgeMs(0L);
                r2.setMaxToleratedCacheAgeMs(0L);
                r2.setNetworkTimeoutSeconds(10);
                5tF r0 = this.A00;
                ngz.A01 = str;
                ngz.A02 = null;
                ngz.A00 = 1;
                objA01 = 8Fl.A01(r0, r2, ngz);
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
            if (i2 != 1) {
                throw 18k.A0i();
            }
            str = (String) ngz.A01;
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        1HX.A05(ngz.getContext());
        if (!(afsVar instanceof 8Jm)) {
            if (afsVar instanceof M4F) {
                return null;
            }
            throw 18k.A1A();
        }
        InterfaceC6841NXk interfaceC6841NXk = (InterfaceC6841NXk) HqD.A0n(afsVar);
        csz.A0n(str);
        if (interfaceC6841NXk == null || (interfaceC6939NaUDdY = interfaceC6841NXk.DdY()) == null || !str.equals(interfaceC6939NaUDdY.BnV()) || interfaceC6939NaUDdY.C3Y() != MG0.WORLD_CUP || (enumC4181MEzD7U = interfaceC6939NaUDdY.D7U()) == null) {
            return null;
        }
        int iOrdinal = enumC4181MEzD7U.ordinal();
        if (iOrdinal == 2) {
            num = 0Rv.A01;
        } else {
            if (iOrdinal != 1) {
                return null;
            }
            num = 0Rv.A0C;
        }
        InterfaceC6840NXj interfaceC6840NXjBMC = interfaceC6939NaUDdY.BMC();
        if (interfaceC6840NXjBMC == null || (interfaceC6954NajALi = interfaceC6840NXjBMC.ALi()) == null || !interfaceC6954NajALi.Dm3() || !interfaceC6954NajALi.DkX() || interfaceC6954NajALi.Bse() < 0 || interfaceC6954NajALi.B6I() < 0) {
            return null;
        }
        ImmutableList<InterfaceC6968Nax> immutableListBeW = interfaceC6954NajALi.BeW();
        ArrayList arrayListA0z = 001.A0z();
        for (InterfaceC6968Nax interfaceC6968Nax : immutableListBeW) {
            if (interfaceC6968Nax.DMg() == EnumC4207MFz.GOAL && (strCdv = interfaceC6968Nax.Cdv()) != null && (strA12 = 4HW.A12(strCdv)) != null && strA12.length() > 0 && (mf0DEX = interfaceC6968Nax.DEX()) != null) {
                int iOrdinal2 = mf0DEX.ordinal();
                if (iOrdinal2 == 2) {
                    num2 = 0Rv.A00;
                } else if (iOrdinal2 == 1) {
                    num2 = 0Rv.A01;
                }
                if (interfaceC6968Nax.Dno()) {
                    int iCIX = interfaceC6968Nax.CIX();
                    numValueOf = Integer.valueOf(iCIX);
                    if (iCIX < 0) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                if (interfaceC6968Nax.Dpd()) {
                    int iD8b = interfaceC6968Nax.D8b();
                    numValueOf2 = Integer.valueOf(iD8b);
                    if (iD8b <= 0) {
                        numValueOf2 = null;
                    }
                } else {
                    numValueOf2 = null;
                }
                MPA mpa = new MPA();
                mpa.A03 = strA12;
                mpa.A00 = numValueOf;
                mpa.A02 = numValueOf2;
                mpa.A01 = num2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(mpa);
            }
        }
        int iBse = interfaceC6954NajALi.Bse();
        int iB6I = interfaceC6954NajALi.B6I();
        MPW mpw = new MPW();
        mpw.A03 = str;
        mpw.A02 = num;
        mpw.A01 = iBse;
        mpw.A00 = iB6I;
        mpw.A04 = arrayListA0z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mpw;
    }
}
