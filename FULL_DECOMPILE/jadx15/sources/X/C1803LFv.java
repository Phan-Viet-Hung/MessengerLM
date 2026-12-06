package X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import com.facebook.litho.LithoView;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LFv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1803LFv extends AbstractC1732LCb {
    public static final String __redex_internal_original_name = "SessionReplaySheet";
    public LithoView A00;

    public static final d7B A03() {
        try {
            return (d7B) QJb.A0y(EvA.A00().A02(d7B.class));
        } catch (Exception e) {
            0sS.A0N(__redex_internal_original_name, e, "failed to resolve SessionReplayListener");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0110  */
    public static final 2IP A06(C1803LFv c1803LFv, 1PS r58) {
        String strA0j;
        boolean z;
        int size;
        String str;
        File[] fileArrListFiles;
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        1js r15 = 1js.A0M;
        File file = null;
        AbstractC5343Mmn.A0H(gradientDrawableA09, r15, r58);
        gradientDrawableA09.setCornerRadius(4MF.A01(r58).A06(r58.A0B, 4MH.A08));
        d7B d7bA03 = A03();
        Integer num = d7bA03 != null ? d7bA03.A0I : null;
        Integer num2 = 0Rv.A01;
        boolean zA1W = 001.A1W(num, num2);
        if (d7bA03 != null) {
            synchronized (d7bA03.A06) {
                size = QJb.A1O(7Bs.A0z(d7bA03.A03.A00)).size();
            }
            file = new File(d7bA03.A05, d7bA03.A0A);
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                file = null;
            }
            if (zA1W) {
                str = "Recording · ";
            } else if (file != null) {
                str = "Stopped · ";
            } else {
                strA0j = "Not recording";
            }
            strA0j = 0SF.A0j(str, " page(s) captured", size);
        } else {
            strA0j = "Unavailable in this session";
        }
        20X r10 = 1Rt.A02;
        long jA0T = 2J6.A0T();
        1S9 r14 = 1S9.A06(jA0T);
        long jA0W = 2J6.A0W();
        1Rt r49 = 2H1.A0j(r10, r14, 1S9.A06(jA0W));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r38 = 20Y.A02(gradientDrawableA09, AbstractC1603L6w.A0M(Fv6.A0N(r10, jA0T), jA0W, jA0T));
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num3 = 0Rv.A00;
        C5078Mgb c5078MgbA00 = C5078Mgb.A00(zA1W ? "Stop recording" : "Start recording", null, num3);
        C5072MgU c5072MgU = new C5072MgU(strA0j, null);
        ady adyVar = zA1W ? ady.AJo : ady.AGT;
        EnumC4250MHz enumC4250MHz = EnumC4250MHz.OUTLINE;
        EnumC4106MCa enumC4106MCa = EnumC4106MCa.A02;
        C5593MsP c5593MsP = new C5593MsP(adyVar, enumC4250MHz, enumC4106MCa);
        boolean zA1T = 001.A1T(d7bA03);
        fcp fcpVar = new fcp(c1803LFv, d7bA03, zA1W);
        EnumC4107MCb enumC4107MCb = EnumC4107MCb.A02;
        CallerContext callerContext = CallerContext.A08;
        arrayListA0z2.add(new FDSListCell(callerContext, null, enumC4107MCb, c5593MsP, null, r15, null, c5072MgU, c5078MgbA00, null, null, null, num3, num3, num3, num3, num3, fcpVar, null, zA1T));
        C5078Mgb c5078MgbA01 = C5078Mgb.A00("Share recording", null, num3);
        C5072MgU c5072MgU2 = new C5072MgU("Send the journal to another app", null);
        C2454LcL c2454LcL = new C2454LcL("Internal only. Recordings stay on this device until you share them.", num2);
        C5593MsP c5593MsP2 = new C5593MsP(ady.AIV, enumC4250MHz, enumC4106MCa);
        if (file != null) {
            z = zA1W ? false : true;
        }
        arrayListA0z2.add(new FDSListCell(callerContext, null, enumC4107MCb, c5593MsP2, null, r15, null, c5072MgU2, c5078MgbA01, c2454LcL, null, null, num3, num3, num3, num3, num3, new QKn(r58, c1803LFv, 4), null, z));
        arrayListA0z.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public Dialog A1N(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            return super.A1N(bundle);
        }
        if (bundle != null) {
            A1P();
            return super.A1N(bundle);
        }
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A00 = lithoView;
        lithoView.A11(A06(this, new 1PS(context, (1uG) null, (1Pk) null)));
        DialogC1679L9v dialogC1679L9vA1Q = A1Q(lithoView, "[DEV] Session Replay", false);
        return dialogC1679L9vA1Q == null ? super.A1N(bundle) : dialogC1679L9vA1Q;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-355543828);
        this.A00 = null;
        super.onDestroyView();
        05s.A08(1290683397, iA02);
    }
}
