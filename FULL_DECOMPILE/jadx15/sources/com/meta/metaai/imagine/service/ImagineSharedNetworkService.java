package com.meta.metaai.imagine.service;

import X.04M;
import X.072;
import X.18k;
import X.1HI;
import X.1dx;
import X.5Bx;
import X.5tF;
import X.7Br;
import X.7Hy;
import X.8Fl;
import X.8Jm;
import X.AbstractC5295Mlp;
import X.C5683Mtr;
import X.C6437NGf;
import X.EnumC4177MEv;
import X.HqD;
import X.InterfaceC6707NSb;
import X.InterfaceC6876NYt;
import X.M4F;
import X.MTG;
import X.NGE;
import X.NI9;
import X.NW9;
import X.afs;
import X.b0N;
import X.bsq;
import X.csz;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.ImagineSource;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineSharedNetworkService {
    public Context A00;
    public 5tF A01;
    public InterfaceC6707NSb A02;
    public ImagineSource A03;
    public String A04;

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final Object A00(Bitmap bitmap, b0N b0n, 5Bx r15) {
        boolean z;
        C6437NGf c6437NGfA00;
        if (r15 instanceof C6437NGf) {
            z = ((C6437NGf) r15).$t == 32;
        }
        if (z) {
            c6437NGfA00 = (C6437NGf) r15;
            int i = c6437NGfA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6437NGfA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r15, 32);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r15, 32);
        }
        Object objA01 = c6437NGfA00.A04;
        1HI r2 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA01);
                NI9 ni9 = new NI9(bitmap, b0n, new bsq(100, true), this, null, 25);
                C6437NGf.A02(c6437NGfA00, 1);
                objA01 = 7Hy.A01(c6437NGfA00, ni9, 30000L);
                if (objA01 == r2) {
                    return r2;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
            }
            return (String) objA01;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    public final Object A01(String str, 5Bx r11, int i) {
        NGE nge;
        InterfaceC6876NYt interfaceC6876NYtDd3;
        EnumC4177MEv enumC4177MEvD7S;
        InterfaceC6876NYt interfaceC6876NYtDd4;
        if (r11 instanceof NGE) {
            nge = (NGE) r11;
            if (nge.$t == 2) {
                int i2 = nge.A01;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    nge.A01 = i2 - Integer.MIN_VALUE;
                } else {
                    nge = new NGE(this, r11, 2);
                }
            } else {
                nge = new NGE(this, r11, 2);
            }
        } else {
            nge = new NGE(this, r11, 2);
        }
        Object objA01 = nge.A03;
        1HI r6 = 1HI.A02;
        int i3 = nge.A01;
        if (i3 == 0) {
            04M.A01(objA01);
            csz.A0n(str);
            072 r1 = 7Br.A0K(GraphQlCallInput.A02, str, "photo_handle");
            C5683Mtr c5683MtrA00 = MTG.A00();
            GraphQlQueryParamSet graphQlQueryParamSet = c5683MtrA00.A01;
            GraphQlQueryParamSet.A00(r1, graphQlQueryParamSet, "params");
            graphQlQueryParamSet.A06("surface", AbstractC5295Mlp.A01(this.A03));
            graphQlQueryParamSet.A06("surface_string_override", this.A04);
            5tF r2 = this.A01;
            1dx r0 = C5683Mtr.A00(c5683MtrA00);
            r0.setNetworkTimeoutSeconds(i);
            nge.A02 = null;
            nge.A00 = i;
            nge.A01 = 1;
            objA01 = 8Fl.A01(r2, r0, nge);
            if (objA01 == r6) {
                return r6;
            }
        } else {
            if (i3 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            NW9 nw9 = (NW9) HqD.A0n(afsVar);
            if (nw9 != null && (interfaceC6876NYtDd3 = nw9.Dd3()) != null && (enumC4177MEvD7S = interfaceC6876NYtDd3.D7S()) != null && enumC4177MEvD7S.ordinal() == 2 && (interfaceC6876NYtDd4 = nw9.Dd3()) != null) {
                return interfaceC6876NYtDd4.Bx9();
            }
        } else if (!(afsVar instanceof M4F)) {
            throw 18k.A1A();
        }
        return null;
    }
}
