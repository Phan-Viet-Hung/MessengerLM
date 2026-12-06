package com.facebook.messaging.navigation.home.drawer.events.handlers.interop;

import X.001;
import X.04M;
import X.0V3;
import X.18j;
import X.18k;
import X.18n;
import X.19I;
import X.1EX;
import X.1G9;
import X.1HI;
import X.1L3;
import X.5Bx;
import X.5JK;
import X.FYB;
import X.InterfaceC0621Kmm;
import X.Ket;
import X.csz;
import X.dur;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ThirdPartyChatsOptInStateEventHandler implements 1L3 {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public InterfaceC0621Kmm A03;
    public 0V3 A04;
    public dur A05;
    public Boolean A06;

    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    public static final Object A00(ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler, 5Bx r10) {
        FYB fyb;
        Object obj;
        if (r10 instanceof FYB) {
            fyb = (FYB) r10;
            if (fyb.$t == 1) {
                int i = fyb.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    fyb.A00 = i - Integer.MIN_VALUE;
                } else {
                    fyb = new FYB(thirdPartyChatsOptInStateEventHandler, r10, 1);
                }
            } else {
                fyb = new FYB(thirdPartyChatsOptInStateEventHandler, r10, 1);
            }
        } else {
            fyb = new FYB(thirdPartyChatsOptInStateEventHandler, r10, 1);
        }
        Object objA05 = fyb.A02;
        Object obj2 = 1HI.A02;
        int i2 = fyb.A00;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                04M.A01(objA05);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                obj = fyb.A01;
                04M.A01(objA05);
            }
            dur durVar = (dur) objA05;
            dur durVar2 = thirdPartyChatsOptInStateEventHandler.A05;
            thirdPartyChatsOptInStateEventHandler.A05 = durVar;
            boolean zA1W = 001.A1W(durVar, dur.A04);
            if (csz.areEqual(obj, 001.A0L()) ? !zA1W || durVar2 != dur.A02 : !zA1W) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        04M.A01(objA05);
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) thirdPartyChatsOptInStateEventHandler.A04.getValue();
        fyb.A00 = 1;
        objA05 = thirdPartyAppsSettingsRepository.A05(fyb);
        if (objA05 == obj2) {
            return obj2;
        }
        Boolean bool = (Boolean) objA05;
        boolean zBooleanValue = bool.booleanValue();
        obj = thirdPartyChatsOptInStateEventHandler.A06;
        thirdPartyChatsOptInStateEventHandler.A06 = bool;
        if (zBooleanValue) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = (ThirdPartyAppsSettingsRepository) thirdPartyChatsOptInStateEventHandler.A04.getValue();
            fyb.A01 = obj;
            fyb.A03 = zBooleanValue;
            fyb.A00 = 2;
            objA05 = thirdPartyAppsSettingsRepository2.A01(fyb);
            if (objA05 == obj2) {
                return obj2;
            }
            dur durVar3 = (dur) objA05;
            dur durVar4 = thirdPartyChatsOptInStateEventHandler.A05;
            thirdPartyChatsOptInStateEventHandler.A05 = durVar3;
            boolean zA1W2 = 001.A1W(durVar3, dur.A04);
            if (csz.areEqual(obj, 001.A0L())) {
                z = false;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public String DKz() {
        return "ThirdPartyChatsOptInStateEventHandler";
    }

    public void DtC(5JK r4, String str) {
        csz.A0o(str);
        if (!str.equals(18j.A00(53))) {
            throw 18n.A0M(str);
        }
        1G9.A07(new Ket(this, null), 1EX.A08());
    }
}
