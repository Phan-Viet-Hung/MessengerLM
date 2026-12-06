package com.facebook.messaging.closefriendsfeed.components;

import X.001;
import X.04M;
import X.18k;
import X.1HI;
import X.1wa;
import X.3Bf;
import X.5Bx;
import X.Dhi;
import X.Fuj;
import X.Fuk;
import X.Fv2;
import X.Fv4;
import X.L8I;
import X.NGZ;
import X.Yoq;
import X.csz;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CloseFriendsFeedGalleryCounterVisibilityState {
    public long A00;
    public Fuj A01;
    public Yoq A02;
    public Fuk A03;

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public final 1HI A00(5Bx r8) {
        NGZ ngz;
        if (r8 instanceof NGZ) {
            ngz = (NGZ) r8;
            if (ngz.$t == 1) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r8, 1);
                }
            } else {
                ngz = new NGZ(this, r8, 1);
            }
        } else {
            ngz = new NGZ(this, r8, 1);
        }
        Object obj = ngz.A03;
        1HI r4 = 1HI.A02;
        int i2 = ngz.A00;
        try {
            if (i2 == 0) {
                04M.A01(obj);
                3Bf.A00((Object) null, 001.A0L(), this.A02);
                Fuj fuj = this.A01;
                L8I l8iA0R = L8I.A0R(this, null, 43);
                csz.A0t(fuj, Fv2.A00(1));
                ngz.A01 = null;
                ngz.A02 = null;
                ngz.A00 = 1;
                if (1wa.A00(ngz, l8iA0R, fuj) == r4) {
                    return r4;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            throw Fv4.A0g();
        } catch (Throwable th) {
            Dhi.A1G(false, this.A02);
            throw th;
        }
    }
}
