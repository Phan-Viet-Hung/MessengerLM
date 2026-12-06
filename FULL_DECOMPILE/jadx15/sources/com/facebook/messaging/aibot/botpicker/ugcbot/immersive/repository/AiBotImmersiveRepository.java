package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository;

import X.001;
import X.04M;
import X.0MK;
import X.0ZN;
import X.18k;
import X.18l;
import X.18m;
import X.1Dn;
import X.1HI;
import X.2Cx;
import X.2Cy;
import X.2FU;
import X.39B;
import X.39F;
import X.4li;
import X.5Bx;
import X.5Jf;
import X.5jn;
import X.7Bs;
import X.AbstractC4574MUz;
import X.C2495Ld6;
import X.C6367NCr;
import X.Fuk;
import X.KeI;
import X.MO5;
import X.NGC;
import X.NGZ;
import X.QJZ;
import X.QJb;
import X.Yoq;
import X.csz;
import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiBotImmersiveRepository {
    public FbUserSession A00;
    public 0MK A01;
    public 0MK A02;
    public MO5 A03;
    public AiBotImmersivePreviewFetchService A04;
    public String A05;
    public Map A06;
    public Set A07;
    public Set A08;
    public 5Jf A09;
    public Yoq A0A;
    public Fuk A0B;

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    public static final Object A00(C2495Ld6 c2495Ld6, AiBotImmersiveRepository aiBotImmersiveRepository, 5Bx r10) {
        KeI keI;
        if (r10 instanceof KeI) {
            keI = (KeI) r10;
            if (keI.$t == 1) {
                int i = keI.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    keI.A00 = i - Integer.MIN_VALUE;
                } else {
                    keI = new KeI(aiBotImmersiveRepository, r10, 1);
                }
            } else {
                keI = new KeI(aiBotImmersiveRepository, r10, 1);
            }
        } else {
            keI = new KeI(aiBotImmersiveRepository, r10, 1);
        }
        Object objA00 = keI.A03;
        1HI r7 = 1HI.A02;
        int i2 = keI.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            String str = c2495Ld6.A0D;
            if (str == null) {
                throw 001.A0O("activityId is null");
            }
            long j = Long.parseLong(str);
            SettableFuture settableFutureA05 = ((2FU) aiBotImmersiveRepository.A01.DRE()).A05(ImmutableList.copyOf(c2495Ld6.A0S), c2495Ld6.A0H, j);
            keI.A02 = null;
            keI.A01 = j;
            keI.A00 = 1;
            objA00 = 4li.A00(settableFutureA05, keI);
            if (objA00 == r7) {
                return r7;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        return ThreadKey.A05(001.A04(objA00));
    }

    public static final List A01(AiBotImmersiveRepository aiBotImmersiveRepository, List list) {
        Set set = aiBotImmersiveRepository.A07;
        String strA0s = 7Bs.A0s(18m.A0K(), 1Dn.A02(AbstractC4574MUz.A00, aiBotImmersiveRepository.A00.A00));
        set.addAll(strA0s.length() > 0 ? QJb.A1Z(39F.A0D(strA0s, ",", 0)) : QJZ.A00);
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (!QJb.A1f(set, ((C2495Ld6) obj).A0I)) {
                arrayListA0z.add(obj);
            }
        }
        return QJb.A1O(arrayListA0z);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    public final Object A02(String str, 5Bx r9) {
        NGZ ngz;
        Object obj;
        if (r9 instanceof NGZ) {
            ngz = (NGZ) r9;
            if (ngz.$t == 0) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r9, 0);
                }
            } else {
                ngz = new NGZ(this, r9, 0);
            }
        } else {
            ngz = new NGZ(this, r9, 0);
        }
        Object obj2 = ngz.A03;
        1HI r5 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(obj2);
            if (this.A07.add(str)) {
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.A04;
                FbUserSession fbUserSession = this.A00;
                ngz.A01 = null;
                ngz.A02 = str;
                ngz.A00 = 1;
                Object objA0C = aiBotImmersivePreviewFetchService.A0C(fbUserSession, str, ngz);
                obj = str;
                if (objA0C == r5) {
                    return r5;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        Object obj3 = ngz.A02;
        04M.A01(obj2);
        obj = obj3;
        1Dn r0 = AbstractC4574MUz.A00;
        String str2 = this.A00.A00;
        csz.A0n(obj);
        1Dn r1 = AbstractC4574MUz.A00;
        1Dn r4 = 1Dn.A02(r1, str2);
        FbSharedPreferences fbSharedPreferencesA0K = 18m.A0K();
        String strA0s = 7Bs.A0s(18m.A0K(), 1Dn.A02(r1, str2));
        Set setA1Y = QJb.A1Y(strA0s.length() > 0 ? QJb.A1Z(39F.A0D(strA0s, ",", 0)) : QJZ.A00);
        setA1Y.add(obj);
        String strA01 = 39B.A01(",", setA1Y);
        5jn r2 = fbSharedPreferencesA0K.edit();
        r2.FOy(r4, strA01);
        r2.commitImmediately();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    public final Object A03(5Bx r16, boolean z, boolean z2) {
        NGC ngc;
        boolean z3 = z2;
        boolean z4 = z;
        boolean z5 = false;
        if (r16 instanceof NGC) {
            ngc = (NGC) r16;
            int i = ngc.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngc.label = i - Integer.MIN_VALUE;
            } else {
                ngc = new NGC(this, r16);
            }
        } else {
            ngc = new NGC(this, r16);
        }
        Object obj = ngc.result;
        1HI r3 = 1HI.A02;
        int i2 = ngc.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z3 = ngc.Z$2;
                z5 = ngc.Z$1;
                z4 = ngc.Z$0;
                04M.A01(obj);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        5Jf r0 = this.A09;
        if (r0 != null) {
            ngc.Z$0 = z4;
            ngc.Z$1 = false;
            ngc.Z$2 = z3;
            ngc.label = 1;
            if (r0.E80(ngc) == r3) {
                return r3;
            }
        }
        this.A05 = 18l.A0f();
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.A04;
        Application applicationA00 = 0ZN.A00();
        FbUserSession fbUserSession = this.A00;
        String str = this.A05;
        csz.A0q(fbUserSession, 1);
        csz.A0q(str, 2);
        2Cy r1 = 2Cx.A00(new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(applicationA00, fbUserSession, aiBotImmersivePreviewFetchService, str, null, null, z3, z5, z4));
        C6367NCr c6367NCrA00 = C6367NCr.A00(this, 3);
        ngc.Z$0 = z4;
        ngc.Z$1 = z5;
        ngc.Z$2 = z3;
        ngc.label = 2;
        if (r1.collect(c6367NCrA00, ngc) == r3) {
            return r3;
        }
        return Unit.INSTANCE;
    }
}
