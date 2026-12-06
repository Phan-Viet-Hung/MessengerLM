package com.meta.metaai.shared.soccerrefresh;

import X.04M;
import X.18k;
import X.1HI;
import X.1HX;
import X.5Bx;
import X.Fuk;
import X.MPW;
import X.Pyz;
import X.Yoq;
import X.csz;
import X.fum;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SoccerRefreshSource {
    public Object A00;
    public String A01;
    public fum A02;
    public Yoq A03;
    public Fuk A04;
    public long A05;

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final Object A00(5Bx r10) {
        boolean z;
        Pyz pyz;
        long j;
        Unit unit;
        if (r10 instanceof Pyz) {
            z = ((Pyz) r10).$t == 7;
        }
        if (z) {
            pyz = (Pyz) r10;
            int i = pyz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                pyz.A00 = i - Integer.MIN_VALUE;
            } else {
                pyz = new Pyz(this, r10, 7);
            }
        } else {
            pyz = new Pyz(this, r10, 7);
        }
        Object objInvoke = pyz.A02;
        1HI r6 = 1HI.A02;
        int i2 = pyz.A00;
        if (i2 == 0) {
            04M.A01(objInvoke);
            synchronized (this.A00) {
                j = this.A05 + 1;
                this.A05 = j;
            }
            fum fumVar = this.A02;
            String str = this.A01;
            pyz.A01 = j;
            pyz.A00 = 1;
            objInvoke = fumVar.invoke(str, pyz);
            if (objInvoke == r6) {
                return r6;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            j = pyz.A01;
            04M.A01(objInvoke);
        }
        MPW mpw = (MPW) objInvoke;
        1HX.A05(pyz.getContext());
        synchronized (this.A00) {
            if (j == this.A05) {
                if (csz.areEqual(mpw != null ? mpw.A03 : null, this.A01)) {
                    this.A03.Fpa(mpw);
                }
            }
            unit = Unit.INSTANCE;
        }
        return unit;
    }
}
