package com.meta.metaai.imagine.unifiedintent;

import X.001;
import X.002;
import X.04M;
import X.0sS;
import X.18k;
import X.1G9;
import X.1GE;
import X.1HI;
import X.3CK;
import X.5Bx;
import X.5zU;
import X.7Mr;
import X.8Jm;
import X.C5129MhT;
import X.C6436NGe;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.M4F;
import X.NI9;
import X.Yoq;
import X.afs;
import android.app.Application;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEmuProfileManager {
    public Application A00;
    public InterfaceC6707NSb A01;
    public 5zU A02;
    public Yoq A03;
    public Fuk A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    public static final Object A00(InterfaceC6707NSb interfaceC6707NSb, MEmuProfileManager mEmuProfileManager, 5Bx r7) {
        C6436NGe c6436NGeA00;
        if (r7 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r7;
            if (c6436NGeA00.$t == 14) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(mEmuProfileManager, r7, 14);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(mEmuProfileManager, r7, 14);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(mEmuProfileManager, r7, 14);
        }
        Object objA00 = c6436NGeA00.A02;
        1HI r1 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            FoaImagineMemuProfileChecker foaImagineMemuProfileChecker = new FoaImagineMemuProfileChecker();
            C6436NGe.A02(c6436NGeA00);
            objA00 = foaImagineMemuProfileChecker.A00(interfaceC6707NSb, c6436NGeA00);
            if (objA00 == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        8Jm r3 = (afs) objA00;
        if (r3 instanceof M4F) {
            0sS.A0F("MEmuProfileManager", 002.A0N("fetchHasMEmuProfile failed: ", ((M4F) r3).A00));
        }
        return Boolean.valueOf((r3 instanceof 8Jm) && 001.A1V(r3.A00));
    }

    public final void A01() {
        Object value;
        C5129MhT c5129MhT;
        Yoq yoq = this.A03;
        do {
            value = yoq.getValue();
            c5129MhT = (C5129MhT) value;
        } while (!yoq.AYl(value, C5129MhT.A00(c5129MhT.A00, c5129MhT.A01, true, c5129MhT.A02)));
        5zU r3 = this.A02;
        3CK r0 = 1GE.A00;
        1G9.A06(7Mr.A01, new NI9(this, null, 26), r3);
    }
}
