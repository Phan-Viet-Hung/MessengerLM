package X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSUnitHeader;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFR extends 38y {
    public static final String __redex_internal_original_name = "OfflineExperimentDetailFragment";
    public R6I A00;
    public Rcm A01;
    public QOl A02;

    public static LI4 A01(Context context, AbstractC1830LGw abstractC1830LGw, LI5 li5, int i) {
        li5.A02 = context.getString(i);
        abstractC1830LGw.A09 = new LI8(li5);
        return new LI4();
    }

    public static void A02(LFR lfr) {
        ViewGroup viewGroup = (ViewGroup) 08k.A01(((Fragment) lfr).mView, 2131430691);
        viewGroup.removeAllViews();
        QOl qOl = lfr.A02;
        R6I r6i = lfr.A00;
        int i = 0;
        int iA01 = QOl.A01(qOl, r6i);
        if (iA01 != -1) {
            QOl.A05(qOl, r6i);
        }
        1PS r0 = new 1PS(lfr.getContext());
        LithoView lithoView = new LithoView(r0, (AttributeSet) null);
        LGM lgm = new LGM(r0);
        EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_4;
        lgm.A07 = enumC4090MBk;
        lgm.A0Y(0SF.A0b(r0.A0B.getString(2132033474), iA01 == -1 ? " ✓" : ""));
        lgm.A0B = iA01 != -1 ? new 2LP((1PS) null, (Function0) null, new YK5(lfr, 144)) : null;
        CallerContext callerContext = CallerContext.A08;
        AbstractC5347Mmr.A0P(callerContext, lgm, lithoView);
        viewGroup.addView(lithoView);
        while (i < lfr.A00.groupCount) {
            1PS r1 = new 1PS(lfr.getContext());
            2LP r9 = null;
            LithoView lithoView2 = new LithoView(r1, (AttributeSet) null);
            LGM lgm2 = new LGM(r1);
            lgm2.A07 = enumC4090MBk;
            lgm2.A0Y(0SF.A0b(lfr.A00.A01(i), iA01 == i ? " ✓" : ""));
            if (iA01 != i) {
                r9 = new 2LP((1PS) null, (Function0) null, new YJm(lfr, i, 3));
            }
            lgm2.A0B = r9;
            AbstractC5347Mmr.A0P(callerContext, lgm2, lithoView2);
            viewGroup.addView(lithoView2);
            i++;
        }
    }

    public void A1e(Bundle bundle) {
        this.A02 = (QOl) 190.A03(165154);
        this.A01 = (Rcm) 190.A03(166377);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(2076617418);
        View viewInflate = layoutInflater.inflate(2132804667, viewGroup, false);
        05s.A08(-453738031, iA02);
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            this.A00 = R6I.valueOf(bundle2.getString("offline_experiment_selected"));
            LithoView lithoViewA01 = 08k.A01(((Fragment) this).mView, 2131430692);
            String string = A1c().getString(2132033480);
            Integer num = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(string, null, num);
            CallerContext callerContext = CallerContext.A08;
            lithoViewA01.A11(new FDSUnitHeader(callerContext, null, null, c5078MgbA00, num, num, num, false));
            08k.A01(((Fragment) this).mView, 2131430690).A11(new FDSUnitHeader(callerContext, null, null, C5078Mgb.A00(A1c().getString(2132033475), null, num), num, num, num, false));
            1PS r7 = new 1PS(getContext());
            LithoView lithoViewA02 = 08k.A01(((Fragment) this).mView, 2131430693);
            LGM lgm = new LGM(r7);
            EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_4;
            lgm.A07 = enumC4090MBk;
            LI4 li4A01 = A01(A1c(), lgm, new LI5(), 2132033477);
            li4A01.A02 = this.A00.name;
            lgm.A0W(li4A01);
            AbstractC5347Mmr.A0P(callerContext, lgm, lithoViewA02);
            LithoView lithoViewA03 = 08k.A01(((Fragment) this).mView, 2131430694);
            int i = (this.A00.groupSize * 100) / 10000;
            LGM lgm2 = new LGM(r7);
            lgm2.A07 = enumC4090MBk;
            LI4 li4A02 = A01(A1c(), lgm2, new LI5(), 2132033478);
            li4A02.A02 = Integer.toString(i);
            lgm2.A0W(li4A02);
            AbstractC5347Mmr.A0P(callerContext, lgm2, lithoViewA03);
            LithoView lithoViewA04 = 08k.A01(((Fragment) this).mView, 2131430695);
            LGM lgm3 = new LGM(r7);
            lgm3.A07 = enumC4090MBk;
            LI4 li4A03 = A01(A1c(), lgm3, new LI5(), 2132033479);
            li4A03.A02 = this.A00.startDate.toString();
            lgm3.A0W(li4A03);
            AbstractC5347Mmr.A0P(callerContext, lgm3, lithoViewA04);
            LithoView lithoViewA05 = 08k.A01(((Fragment) this).mView, 2131430689);
            LGM lgm4 = new LGM(r7);
            lgm4.A07 = enumC4090MBk;
            LI4 li4A04 = A01(A1c(), lgm4, new LI5(), 2132033476);
            li4A04.A02 = this.A00.endDate.toString();
            lgm4.A0W(li4A04);
            AbstractC5347Mmr.A0P(callerContext, lgm4, lithoViewA05);
            A02(this);
        }
    }
}
