package com.facebook.messaging.homebase.customwidget;

import X.04M;
import X.18k;
import X.1HI;
import X.1X5;
import X.5Bx;
import X.5xu;
import X.7Br;
import X.NGW;
import X.WVK;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class HomebaseCustomWidgetActionQueue {
    public Function0 A00;
    public Function1 A01;
    public 1X5 A02;
    public 5xu A03;

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public final Object A00(String str, String str2, String str3, 5Bx r19, long j) throws Throwable {
        NGW ngw;
        5xu r3;
        Object obj = str;
        long j2 = j;
        Object obj2 = str3;
        Object obj3 = str2;
        if (r19 instanceof NGW) {
            ngw = (NGW) r19;
            if (ngw.$t == 1) {
                int i = ngw.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngw.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngw = new NGW(this, r19, 1);
                }
            } else {
                ngw = new NGW(this, r19, 1);
            }
        } else {
            ngw = new NGW(this, r19, 1);
        }
        Object objInvoke = ngw.A06;
        1HI r6 = 1HI.A02;
        int i2 = ngw.A00;
        try {
            if (i2 == 0) {
                04M.A01(objInvoke);
                r3 = this.A03;
                ngw.A02 = obj;
                ngw.A03 = obj3;
                ngw.A04 = obj2;
                ngw.A05 = r3;
                ngw.A01 = j2;
                ngw.A00 = 1;
                if (r3.EAo(ngw) == r6) {
                    return r6;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw 18k.A0i();
                    }
                    r3 = (5xu) ngw.A05;
                    try {
                        04M.A01(objInvoke);
                        this.A01.invoke(objInvoke);
                        WVK wvk = (WVK) objInvoke;
                        r3.G1m((Object) null);
                        return wvk;
                    } catch (Throwable th) {
                        th = th;
                        r3.G1m((Object) null);
                        throw th;
                    }
                }
                j2 = ngw.A01;
                r3 = (5xu) ngw.A05;
                obj2 = ngw.A04;
                obj3 = ngw.A03;
                obj = ngw.A02;
                04M.A01(objInvoke);
            }
            1X5 r8 = this.A02;
            Long lA0w = 7Br.A0w(j2);
            Object objInvoke2 = this.A00.invoke();
            ngw.A02 = null;
            ngw.A03 = null;
            ngw.A04 = null;
            ngw.A05 = r3;
            ngw.A01 = j2;
            ngw.A00 = 2;
            objInvoke = r8.invoke(obj, obj3, obj2, lA0w, objInvoke2, ngw);
            if (objInvoke == r6) {
                return r6;
            }
            this.A01.invoke(objInvoke);
            WVK wvk2 = (WVK) objInvoke;
            r3.G1m((Object) null);
            return wvk2;
        } catch (Throwable th2) {
            th = th2;
            r3.G1m((Object) null);
            throw th;
        }
    }
}
