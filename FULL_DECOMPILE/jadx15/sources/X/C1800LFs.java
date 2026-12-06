package X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import com.facebook.litho.LithoView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LFs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1800LFs extends AbstractC1732LCb {
    public static final String __redex_internal_original_name = "UrlOptionsBottomSheet";
    public FtS A00;
    public FtS A01;
    public FtQ A02;

    public Dialog A1N(Bundle bundle) {
        String strBXe;
        String strBXe2;
        Context context = getContext();
        if (context == null) {
            return super.A1N(bundle);
        }
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            bundle2.getString(css.A00(154));
        }
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        1PS r3 = new 1PS(context, (1uG) null, (1Pk) null);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        1js r10 = 1js.A0M;
        AbstractC5343Mmn.A0H(gradientDrawableA09, r10, r3);
        4MF r1 = 4MF.A01(r3);
        4MH r0 = 4MH.A08;
        Context context2 = r3.A0B;
        gradientDrawableA09.setCornerRadius(r1.A06(context2, r0));
        20X r7 = 1Rt.A02;
        long jA0W = 2J6.A0W();
        1Rt r44 = AbstractC1603L6w.A0J(r7, jA0W);
        ArrayList arrayListA0z = 001.A0z();
        long jA0T = 2J6.A0T();
        1Rt r33 = 20Y.A02(gradientDrawableA09, AbstractC1603L6w.A0M(Fv6.A0N(r7, jA0T), jA0W, jA0T));
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num = 0Rv.A00;
        FtS ftS = this.A00;
        if (ftS == null || (strBXe = ftS.BXe(context2)) == null) {
            strBXe = "Copy Link";
        }
        C5078Mgb c5078MgbA00 = C5078Mgb.A00(strBXe, null, num);
        ady adyVar = ady.AFB;
        EnumC4250MHz enumC4250MHz = EnumC4250MHz.OUTLINE;
        EnumC4106MCa enumC4106MCa = EnumC4106MCa.A02;
        C5593MsP c5593MsP = new C5593MsP(adyVar, enumC4250MHz, enumC4106MCa);
        C6610NOh c6610NOhA03 = C6610NOh.A03(this, 3);
        EnumC4107MCb enumC4107MCb = EnumC4107MCb.A02;
        CallerContext callerContext = CallerContext.A08;
        arrayListA0z2.add(new FDSListCell(callerContext, null, enumC4107MCb, c5593MsP, null, r10, null, null, c5078MgbA00, null, null, null, num, num, num, num, num, c6610NOhA03, null, true));
        FtS ftS2 = this.A01;
        if (ftS2 == null || (strBXe2 = ftS2.BXe(context2)) == null) {
            strBXe2 = "Open in External Browser";
        }
        arrayListA0z2.add(new FDSListCell(callerContext, null, enumC4107MCb, new C5593MsP(ady.ACQ, enumC4250MHz, enumC4106MCa), null, r10, null, null, C5078Mgb.A00(strBXe2, null, num), null, null, null, num, num, num, num, num, C6610NOh.A03(this, 4), null, true));
        arrayListA0z.add(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        lithoView.A11(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        DialogC1679L9v dialogC1679L9vA1Q = A1Q(lithoView, "", true);
        return dialogC1679L9vA1Q == null ? super.A1N(bundle) : dialogC1679L9vA1Q;
    }
}
