package com.facebook.messaging.marketplace.plugins.folder.musepromo.viewbinder;

import X.0Rv;
import X.0Up;
import X.0V3;
import X.18k;
import X.18m;
import X.19I;
import X.1Jx;
import X.2QH;
import X.391;
import X.3P7;
import X.4G2;
import X.7Bs;
import X.AbstractC1600L6t;
import X.C2460LcS;
import X.C2465LcZ;
import X.C2672Lgi;
import X.C2929Lkr;
import X.C4631MXf;
import X.C5023MfX;
import X.Lc7;
import X.MV3;
import X.Rjc;
import X.Zy2;
import X.aXq;
import X.csz;
import X.fum;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MarketplaceInboxMusePromoViewBinderImplementation {
    public Context A00;
    public FbUserSession A01;
    public 391 A02;
    public 19I A03;
    public 19I A04;
    public 19I A05;
    public 19I A06;
    public 19I A07;
    public 19I A08;
    public Rjc A09;
    public C4631MXf A0A;
    public C5023MfX A0B;
    public 0V3 A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function1 A0F;
    public fum A0G;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final 1Jx A00(4G2 r18, MigColorScheme migColorScheme) throws 0Up {
        Integer num;
        if (!(r18 instanceof 3P7)) {
            return AbstractC1600L6t.A0P();
        }
        3P7 r1 = (3P7) r18;
        FbUserSession fbUserSession = this.A01;
        Zy2 zy2 = r1.A02;
        aXq axq = r1.A01;
        Context context = this.A00;
        ImmutableList immutableList = MV3.A00;
        18m.A0r(1, zy2, axq, context);
        int iOrdinal = axq.ordinal();
        if (iOrdinal == 0) {
            num = 0Rv.A00;
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            num = 0Rv.A01;
        }
        String str = zy2.A08;
        ImmutableList immutableList2 = zy2.A01;
        String str2 = zy2.A02;
        String str3 = zy2.A05;
        String str4 = zy2.A03;
        String str5 = zy2.A04;
        C2460LcS c2460LcS = new C2460LcS();
        c2460LcS.A00 = str4;
        c2460LcS.A01 = str5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableList3 = MV3.A00;
        String string = context.getString(2132027936);
        Integer numValueOf = Integer.valueOf(2QH.A05.A00() * 2);
        Integer numValueOf2 = Integer.valueOf(2QH.A03.A00());
        C2465LcZ c2465LcZ = new C2465LcZ();
        c2465LcZ.A00 = 56;
        c2465LcZ.A01 = numValueOf;
        c2465LcZ.A02 = numValueOf2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        7Bs.A17(1, str, immutableList2, str2);
        csz.A0h(str3);
        csz.A0j(immutableList3);
        Lc7 lc7 = new Lc7();
        lc7.A04 = num;
        lc7.A08 = str;
        lc7.A02 = immutableList2;
        lc7.A05 = str2;
        lc7.A06 = str3;
        lc7.A00 = c2460LcS;
        lc7.A03 = immutableList3;
        lc7.A07 = string;
        lc7.A0A = "marketplace_muse_promo_avatar";
        lc7.A09 = "MarketplaceMusePromoMuseMark";
        lc7.A01 = c2465LcZ;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4631MXf c4631MXf = this.A0A;
        if (c4631MXf == null || !c4631MXf.A00.equals(zy2)) {
            c4631MXf = new C4631MXf(zy2, this);
            this.A0A = c4631MXf;
        }
        C5023MfX c5023MfX = this.A0B;
        csz.A0q(fbUserSession, 0);
        csz.A0h(c5023MfX);
        C2929Lkr c2929Lkr = new C2929Lkr();
        c2929Lkr.A00 = fbUserSession;
        c2929Lkr.A04 = migColorScheme;
        c2929Lkr.A03 = lc7;
        c2929Lkr.A01 = c4631MXf;
        c2929Lkr.A02 = c5023MfX;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!18m.A1a(this.A0C)) {
            return c2929Lkr;
        }
        Function0 function0 = this.A0E;
        csz.A0q(function0, 1);
        C2672Lgi c2672Lgi = new C2672Lgi();
        c2672Lgi.A00 = c2929Lkr;
        c2672Lgi.A01 = function0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2672Lgi;
    }
}
