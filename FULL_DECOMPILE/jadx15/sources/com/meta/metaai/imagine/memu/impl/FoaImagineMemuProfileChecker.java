package com.meta.metaai.imagine.memu.impl;

import X.04M;
import X.18k;
import X.1HI;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.C5340Mmk;
import X.HqD;
import X.InterfaceC6707NSb;
import X.M4F;
import X.MTM;
import X.NGa;
import X.NWX;
import X.afs;
import X.cnf;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FoaImagineMemuProfileChecker {
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    public Object A00(InterfaceC6707NSb interfaceC6707NSb, 5Bx r9) {
        NGa nGa;
        cnf cnfVarDdo;
        if (r9 instanceof NGa) {
            nGa = (NGa) r9;
            if (nGa.$t == 5) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(this, r9, 5);
                }
            } else {
                nGa = new NGa(this, r9, 5);
            }
        } else {
            nGa = new NGa(this, r9, 5);
        }
        Object objA01 = nGa.A05;
        1HI r5 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r3 = AbstractC1601L6u.A0N(interfaceC6707NSb);
            5Mf r2 = MTM.A00().ASe();
            r2.setMaxToleratedCacheAgeMs(0L);
            r2.setNetworkTimeoutSeconds(C5340Mmk.A00());
            NGa.A01(nGa, 1);
            objA01 = 8Fl.A01(r3, r2, nGa);
            if (objA01 == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            NWX nwx = (NWX) HqD.A0n(afsVar);
            return AbstractC1600L6t.A0e(Boolean.valueOf((nwx == null || (cnfVarDdo = nwx.Ddo()) == null) ? false : cnfVarDdo.BqY()));
        }
        if (afsVar instanceof M4F) {
            return M4F.A00(M4F.A01(afsVar));
        }
        throw 18k.A1A();
    }
}
