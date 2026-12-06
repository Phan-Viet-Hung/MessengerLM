package X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.PromptParams;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mlk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5291Mlk {
    public static final C5291Mlk A00 = new C5291Mlk();

    public static final boolean A00(Context context, InterfaceC6707NSb interfaceC6707NSb) {
        FbUserSession fbUserSession = (FbUserSession) interfaceC6707NSb;
        ThreadKey threadKeyA01 = K1F.A00.A01(fbUserSession);
        if (threadKeyA01 != null) {
            1Cs.A02(98868);
            if (!1y8.A0F(fbUserSession)) {
                Intent intentPutExtra = MsysThreadViewActivity.A1H(context, fbUserSession, threadKeyA01, HeterogeneousMap.A02()).putExtra(4HV.A00(4), "imagine_intents_meta_ai_chat_promotion");
                csz.A0a(intentPutExtra);
                return 4HX.A0T().A06().A0A(context, intentPutExtra);
            }
            HoA hoAA01 = 5Mb.A01(fbUserSession);
            if (hoAA01 != null) {
                new Hix(context, fbUserSession, hoAA01, "imagine_intents_meta_ai_chat_promotion", 0).invoke(6VC.A02);
                return true;
            }
        }
        return false;
    }

    public static final boolean A01(boolean z) {
        if (!z) {
            return false;
        }
        C3916M4g c3916M4g = C3916M4g.A00;
        return 18k.A1Y(1B2.A06(), 72345120623642704L);
    }

    public final MB3 A02(InterfaceC6707NSb interfaceC6707NSb, boolean z) {
        csz.A0n(interfaceC6707NSb);
        if (z) {
            C3916M4g c3916M4g = C3916M4g.A00;
            if (18k.A1Y(1B2.A06(), 72345120623577167L)) {
                return MB3.CANONICAL_CHAT;
            }
        }
        return MB3.META_AI_APP_UPSELL;
    }

    public final List A03(Context context, List list, Function0 function0, boolean z) {
        if (!z) {
            return list;
        }
        Integer num = 0Rv.A00;
        7HS r3 = 7HS.A1Y;
        String string = context.getString(2132029414);
        L7H l7hA02 = L7H.A02(function0, 107);
        return QJb.A1E(new C4838McU(r3, MGY.A2b, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, num, string, l7hA02, true), list);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final boolean A04(ImagineCanvasParams imagineCanvasParams) {
        boolean z;
        csz.A0n(imagineCanvasParams);
        String str = imagineCanvasParams.A0H;
        4So r2 = imagineCanvasParams.A02;
        List list = imagineCanvasParams.A0Q;
        if (list == null || list.isEmpty()) {
            z = imagineCanvasParams.A0D != null;
        }
        if (imagineCanvasParams.A0V) {
            return ((str != null && !QJX.A19(str)) || r2 == 4So.A02 || z) ? false : true;
        }
        return false;
    }

    public final boolean A05(ImagineCreateParams imagineCreateParams) {
        csz.A0n(imagineCreateParams);
        PromptParams promptParams = imagineCreateParams.A0A;
        String str = promptParams != null ? promptParams.A01 : null;
        return ((str != null && !QJX.A19(str)) || imagineCreateParams.A01 == 4So.A02 || 001.A1T(imagineCreateParams.A08)) ? false : true;
    }
}
