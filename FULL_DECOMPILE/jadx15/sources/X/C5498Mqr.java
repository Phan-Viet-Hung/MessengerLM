package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5498Mqr implements ViewModelProvider.Factory {
    public Context A00;
    public InterfaceC6707NSb A01;
    public M9B A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    public ViewModel create(Class cls) {
        ?? A0z;
        Context context = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        M9B m9b = this.A02;
        ThreadPromptSheetAIRepository threadPromptSheetAIRepository = new ThreadPromptSheetAIRepository(interfaceC6707NSb);
        C5328MmY c5328MmY = new C5328MmY(interfaceC6707NSb, m9b.A05, m9b.A04, m9b.A03, m9b.A08);
        C5279Ml6 c5279Ml6 = new C5279Ml6();
        csz.A0q(context, 0);
        DeterministicThreadAIViewModel deterministicThreadAIViewModel = new DeterministicThreadAIViewModel();
        deterministicThreadAIViewModel.A01 = context;
        deterministicThreadAIViewModel.A02 = interfaceC6707NSb;
        deterministicThreadAIViewModel.A06 = m9b;
        deterministicThreadAIViewModel.A05 = threadPromptSheetAIRepository;
        deterministicThreadAIViewModel.A03 = c5328MmY;
        deterministicThreadAIViewModel.A04 = c5279Ml6;
        C5143Mhi c5143Mhi = new C5143Mhi(null, null, null, null, null, null);
        M79 m79 = new M79();
        m79.A00 = c5143Mhi;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5142Mhh c5142Mhh = new C5142Mhh();
        c5142Mhh.A00 = m79;
        c5142Mhh.A05 = false;
        c5142Mhh.A01 = null;
        c5142Mhh.A02 = null;
        c5142Mhh.A03 = false;
        c5142Mhh.A04 = false;
        3Bf r0 = Dhh.A0y(c5142Mhh);
        deterministicThreadAIViewModel.A09 = r0;
        deterministicThreadAIViewModel.A0G = r0;
        String strA0k = 18m.A0k(AbstractC1603L6w.A0T(deterministicThreadAIViewModel.A02), 72903848627077449L);
        if (strA0k.length() == 0) {
            A0z = Arrays.asList(MC7.DISCLAIMER, MC7.SUMMARIZE, MC7.SUGGESTED_ACTIONS, MC7.IMAGES, MC7.SUGGESTED_PROMPTS);
        } else {
            List listA0D = 39F.A0D(strA0k, ",", 0);
            A0z = 001.A0z();
            Iterator it = listA0D.iterator();
            while (it.hasNext()) {
                Integer numA1Q = Skh.A1Q(39F.A0B(it));
                if (numA1Q != null) {
                    Object objA13 = QJb.A13(MC7.A00, numA1Q.intValue());
                    if (objA13 != null) {
                        A0z.add(objA13);
                    }
                }
            }
        }
        deterministicThreadAIViewModel.A08 = A0z;
        deterministicThreadAIViewModel.A0S = 001.A1W(QJb.A10((List) A0z), MC7.SUMMARIZE);
        deterministicThreadAIViewModel.A07 = deterministicThreadAIViewModel.A01.getString(18k.A1Y(AbstractC1600L6t.A0V(deterministicThreadAIViewModel.A02), 72340898677857663L) ? 2132029227 : 2132029226);
        deterministicThreadAIViewModel.A0B = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, Boolean.valueOf(((C5142Mhh) deterministicThreadAIViewModel.A0G.getValue()).A00 instanceof M7A), C6607NOe.A02(24));
        deterministicThreadAIViewModel.A0A = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, DeterministicThreadAIViewModel.A00(deterministicThreadAIViewModel, (C5142Mhh) deterministicThreadAIViewModel.A0G.getValue()), C6612NOj.A03(deterministicThreadAIViewModel, 58));
        deterministicThreadAIViewModel.A0D = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, Boolean.valueOf(((C5142Mhh) deterministicThreadAIViewModel.A0G.getValue()).A05), C6607NOe.A02(25));
        C5143Mhi c5143MhiA02 = DeterministicThreadAIViewModel.A02((C5142Mhh) deterministicThreadAIViewModel.A0G.getValue());
        deterministicThreadAIViewModel.A0F = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, c5143MhiA02 != null ? c5143MhiA02.A00 : null, C6612NOj.A03(deterministicThreadAIViewModel, 61));
        C5143Mhi c5143MhiA03 = DeterministicThreadAIViewModel.A02((C5142Mhh) deterministicThreadAIViewModel.A0G.getValue());
        deterministicThreadAIViewModel.A0E = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, c5143MhiA03 != null ? c5143MhiA03.A04 : null, C6612NOj.A03(deterministicThreadAIViewModel, 60));
        C5143Mhi c5143MhiA04 = DeterministicThreadAIViewModel.A02((C5142Mhh) deterministicThreadAIViewModel.A0G.getValue());
        deterministicThreadAIViewModel.A0C = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, c5143MhiA04 != null ? c5143MhiA04.A03 : null, C6612NOj.A03(deterministicThreadAIViewModel, 59));
        C5143Mhi c5143MhiA05 = DeterministicThreadAIViewModel.A02((C5142Mhh) deterministicThreadAIViewModel.A0G.getValue());
        deterministicThreadAIViewModel.A0H = DeterministicThreadAIViewModel.A04(deterministicThreadAIViewModel, c5143MhiA05 != null ? c5143MhiA05.A05 : null, C6612NOj.A03(deterministicThreadAIViewModel, 62));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return deterministicThreadAIViewModel;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
