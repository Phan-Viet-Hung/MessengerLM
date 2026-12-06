package X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.icu.text.NumberFormat;
import android.os.Bundle;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import com.facebook.fds.FDSListCell;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LFu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1802LFu extends AbstractC1732LCb {
    public static final String __redex_internal_original_name = "TextSizeSheet";
    public Erl A00;
    public LithoView A01;
    public Function1 A02 = C6608NOf.A01(1);

    public static final 2IP A03(Erl erl, C1802LFu c1802LFu) {
        boolean z;
        Context contextRequireContext = c1802LFu.requireContext();
        String str = NumberFormat.getPercentInstance(Locale.getDefault()).format(((double) erl.A00) / 100.0d);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        1js r6 = 1js.A0M;
        gradientDrawableA09.setColor(Fv3.A01(contextRequireContext, r6));
        1PS r0 = new 1PS(contextRequireContext, (1uG) null, (1Pk) null);
        gradientDrawableA09.setCornerRadius(4MF.A01(r0).A06(r0.A0B, 4MH.A08));
        20X r5 = 1Rt.A02;
        long jA0E = 2J6.A0E();
        1Rt r48 = Fv6.A0h(r5, 1S9.A06(jA0E), 1S9.A06(jA0E), jA0E);
        ArrayList arrayListA0z = 001.A0z();
        long jA09 = 2J6.A09();
        1Rt r38 = 20Y.A02(gradientDrawableA09, Fv6.A0N(r5, jA09));
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num = 0Rv.A01;
        String strA0x = 4HW.A0x(contextRequireContext, str, 2132017212);
        Integer num2 = 0Rv.A00;
        C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0x, null, num2);
        arrayListA0z2.add(new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, new C5593MsP(ady.ALL, EnumC4250MHz.OUTLINE, EnumC4106MCa.A02), null, r6, null, null, c5078MgbA00, null, null, null, num, 0Rv.A0C, num2, num2, num2, null, null, true));
        arrayListA0z.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r26 = ANS.A0P(r5, 2J6.A0J());
        ArrayList arrayListA0z3 = 001.A0z();
        String string = contextRequireContext.getString(2132017210);
        ady adyVar = ady.ADy;
        Integer num3 = 0Rv.A0Y;
        int i = erl.A00;
        int[] iArr = Erl.A03;
        int i2 = 8;
        while (true) {
            int i3 = i2 - 1;
            if (iArr[i2] < i) {
                z = true;
                break;
            }
            if (i3 < 0) {
                z = false;
                break;
            }
            i2 = i3;
        }
        boolean z2 = true;
        arrayListA0z3.add(new FDSButton(adyVar, (C1836LHj) AbstractC1610L7d.A09(C1836LHj.A00, 1S9.A06(jA09)), num3, num, num2, string, new Dic(erl, c1802LFu, 10), true, z, false));
        String string2 = contextRequireContext.getString(2132017211);
        ady adyVar2 = ady.AGX;
        int i4 = erl.A00;
        int i5 = 0;
        while (iArr[i5] <= i4) {
            i5++;
            if (i5 >= 9) {
                z2 = false;
                break;
            }
        }
        arrayListA0z3.add(new FDSButton(adyVar2, null, num3, num, num2, string2, new Dic(erl, c1802LFu, 11), true, z2, false));
        arrayListA0z.add(new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public Dialog A1N(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            return super.A1N(bundle);
        }
        Erl erl = this.A00;
        if (bundle != null || erl == null) {
            A1P();
            return super.A1N(bundle);
        }
        LithoView lithoViewA0G = Fv5.A0G(context);
        this.A01 = lithoViewA0G;
        lithoViewA0G.A11(A03(erl, this));
        DialogC1679L9v dialogC1679L9vA1Q = A1Q(lithoViewA0G, context.getString(2132017213), false);
        if (dialogC1679L9vA1Q == null) {
            return super.A1N(bundle);
        }
        View viewFindViewById = dialogC1679L9vA1Q.findViewById(2131427451);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = dialogC1679L9vA1Q.findViewById(2131427449);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById3 = dialogC1679L9vA1Q.findViewById(2131427450);
        if (viewFindViewById3 == null) {
            return dialogC1679L9vA1Q;
        }
        viewFindViewById3.setBackgroundColor(Fv3.A01(context, 1js.A0L));
        return dialogC1679L9vA1Q;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1589519003);
        this.A01 = null;
        super.onDestroyView();
        05s.A08(98097474, iA02);
    }
}
