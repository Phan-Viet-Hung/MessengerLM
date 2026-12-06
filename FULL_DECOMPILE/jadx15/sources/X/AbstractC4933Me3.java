package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: X.Me3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4933Me3 {
    public static final G1P A00(551 r18) {
        EnumC4093MBn enumC4093MBn;
        int i;
        int i2;
        Bundle bundleRequireArguments = r18.requireArguments();
        19I r3 = 19H.A00(131409);
        18w r2 = 18w.A00(99851);
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        boolean z = bundleRequireArguments.getBoolean("IsMetaAiExtraKey");
        Serializable serializableA00 = 081.A00(bundleRequireArguments, EnumC4093MBn.class, "BlockTypeExtraKey");
        C6615NOm c6615NOmA04 = C6615NOm.A04(r3, r18, 2);
        C6611NOi c6611NOiA03 = C6611NOi.A03(r18, 155);
        Object objA03 = C6611NOi.A03(r18, 154);
        Resources resourcesA0A = 7Bs.A0A(r18);
        if (z && serializableA00 == (enumC4093MBn = EnumC4093MBn.HARD_BLOCK)) {
            i = 2132031425;
        } else {
            enumC4093MBn = EnumC4093MBn.HARD_BLOCK;
            if (serializableA00 == enumC4093MBn) {
                i = 2132031424;
            } else {
                i = 2132037194;
                if (z) {
                    i = 2132037195;
                }
            }
        }
        CharSequence charSequenceA0i = 18l.A0i(resourcesA0A, i);
        if (serializableA00 != enumC4093MBn) {
            String strA0i = 18l.A0i(7Bs.A0A(r18), 2132037192);
            SmX smXA01 = ((FvI) r2.get()).A01(r18.requireContext(), new ViewOnClickListenerC5443Mpy(objA03, 32), migColorSchemeA0H);
            0BZ r4 = Fv7.A0J(r18.requireContext());
            r4.A02(18n.A0W(" ", strA0i, 18m.A0m(charSequenceA0i)));
            r4.A06(strA0i, strA0i, 33, smXA01);
            charSequenceA0i = 4HW.A0H(r4);
        }
        Resources resourcesA0A2 = 7Bs.A0A(r18);
        if (z && serializableA00 == enumC4093MBn) {
            i2 = 2132031427;
        } else if (serializableA00 == enumC4093MBn) {
            i2 = 2132031426;
        } else {
            i2 = 2132037196;
            if (z) {
                i2 = 2132037197;
            }
        }
        String string = resourcesA0A2.getString(i2);
        GiX giX = new GiX(Gs2.A08, (Integer) null);
        String strA0i2 = 18l.A0i(7Bs.A0A(r18), 2132031428);
        ViewOnClickListenerC5443Mpy viewOnClickListenerC5443Mpy = new ViewOnClickListenerC5443Mpy(c6611NOiA03, 32);
        String string2 = 7Bs.A0A(r18).getString(serializableA00 == enumC4093MBn ? 2132037192 : 2132037193);
        if (serializableA00 != enumC4093MBn) {
            objA03 = c6615NOmA04;
        }
        return new G1P(new G1N(viewOnClickListenerC5443Mpy, new ViewOnClickListenerC5443Mpy(objA03, 32), strA0i2, string2), giX, charSequenceA0i, (CharSequence) null, string, (List) null, false, true);
    }

    public static final void A01(551 r21, String str) {
        Context context = r21.getContext();
        if (context != null) {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParamA00 = UsI.A00((Bundle) null, (ZonePolicy) null, 4uX.A1K, MessengerInAppBrowserLaunchParam.A0J, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, true);
                MessengerBrowserLauncher.A0B(context, uriA04, BR6.A02(r21, "MsgrRUPBlockFragment"), (MessengerBrowserLauncher) 190.A03(166016), (Message) null, messengerInAppBrowserLaunchParamA00, Hso.A00);
            }
        }
    }
}
