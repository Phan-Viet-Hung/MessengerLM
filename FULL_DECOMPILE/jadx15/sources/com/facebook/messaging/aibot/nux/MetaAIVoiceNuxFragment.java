package com.facebook.messaging.aibot.nux;

import X.0BZ;
import X.18k;
import X.18l;
import X.18m;
import X.18r;
import X.19H;
import X.19I;
import X.1B2;
import X.1DJ;
import X.1Jx;
import X.1PS;
import X.1bz;
import X.1i4;
import X.20V;
import X.2QF;
import X.4HW;
import X.5LF;
import X.5zE;
import X.7Bs;
import X.C4668MYq;
import X.C5176MiH;
import X.Fv4;
import X.Fv6;
import X.Fv7;
import X.Fv8;
import X.G1H;
import X.G1N;
import X.GEe;
import X.GiV;
import X.MCR;
import X.ViewOnClickListenerC5443Mpy;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIVoiceNuxFragment extends MigNuxBottomSheet {
    public C4668MYq A00;

    public void A1u() {
        C4668MYq c4668MYq = this.A00;
        if (c4668MYq != null) {
            FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger = c4668MYq.A06;
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointConsentFlowCancel();
                fOAMessagingAiVoiceLogger.onEndFlowCancel("consent_flow_cancel");
            }
            19I.A0H(c4668MYq.A04);
            5zE.A0G(c4668MYq.A02, c4668MYq.A03, "cancel");
            if (c4668MYq.A08) {
                18l.A1V(true, c4668MYq.A07);
            }
        }
    }

    public GEe A26(1PS r24) {
        FbUserSession fbUserSessionA0E = Fv8.A0E(this);
        19H.A02(98868);
        if (18k.A1Y(18l.A0N(fbUserSessionA0E, 0), 36321808277914945L)) {
            19H.A02(81950);
            boolean z = false;
            MobileConfigUnsafeContext mobileConfigUnsafeContextA09 = 1B2.A09();
            if (mobileConfigUnsafeContextA09.BA3(36321808277914945L) && mobileConfigUnsafeContextA09.BA3(36321808277980482L)) {
                z = true;
            }
            1i4 r8 = 1i4.A3m;
            String string = getString(2132029942);
            String string2 = getString(2132029941);
            2QF r9 = 2QF.A0B;
            20V r10 = 20V.A0D;
            return new GEe((1Jx) null, new G1N(new ViewOnClickListenerC5443Mpy(this, 8), (View.OnClickListener) null, Fv4.A0m(this, 2132029928), (CharSequence) null), (G1N) null, new GiV(ImageView.ScaleType.FIT_CENTER, (Float) null, 88, C5176MiH.A01.A02(MCR.RingPreloadBold, true)), getString(2132029940), (CharSequence) null, (CharSequence) null, 0, 0, 18r.A0L(new G1H[]{new G1H(r8, r9, r10, string, string2, (String) null, false), new G1H(1i4.A2W, r9, r10, getString(2132029946), getString(2132029945), (String) null, false), new G1H(1i4.A4j, r9, r10, getString(2132029944), getString(2132029943), (String) null, false), z ? new G1H(1i4.A56, r9, r10, getString(2132029939), getString(2132029938), (String) null, false) : null}), true, true);
        }
        1i4 r11 = 1i4.A6Y;
        String string3 = getString(2132029927);
        String string4 = getString(2132029926);
        2QF r12 = 2QF.A0B;
        20V r13 = 20V.A0D;
        List listAsList = Arrays.asList(new G1H(r11, r12, r13, string3, string4, (String) null, false), new G1H(1i4.A3m, r12, r13, getString(2132029932), getString(2132029931), (String) null, false), new G1H(1i4.A4j, r12, r13, getString(2132029930), getString(2132029929), (String) null, false));
        5LF r4 = Fv7.A0i();
        0BZ r3 = Fv6.A0F(r24);
        r3.A02(getString(2132029924));
        Context context = r24.A0B;
        A1r();
        5LF.A0G(context, fbUserSessionA0E, r3, r4);
        return new GEe((1Jx) null, new G1N(new ViewOnClickListenerC5443Mpy(this, 8), (View.OnClickListener) null, Fv4.A0m(this, 2132029928), (CharSequence) null), (G1N) null, new GiV(ImageView.ScaleType.CENTER_CROP, (Float) null, Integer.valueOf((int) (((7Bs.A0D(context).widthPixels / 18m.A00(context)) * 240.0f) / 394.0f)), ((1bz) 1DJ.A06(fbUserSessionA0E, 81967)).A00() ? 2132478497 : 2132478498), getString(2132029925), (CharSequence) null, 4HW.A0H(r3), 0, 0, listAsList, true, true);
    }
}
