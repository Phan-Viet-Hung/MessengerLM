package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NPh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6636NPh extends Vuw implements 1X3 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6636NPh(Object obj, Object obj2, int i) {
        super(4);
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws 0Up {
        switch (this.$t) {
            case 0:
                AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) obj;
                C5110MhA c5110MhA = (C5110MhA) obj2;
                int iA00 = 001.A00(obj3);
                Function0 function0 = (Function0) obj4;
                18m.A1B(abstractC4684MZl, c5110MhA, function0);
                C3465LtV.A03(abstractC4684MZl instanceof C3935M5a ? ((C3935M5a) abstractC4684MZl).A01 : null, (C3465LtV) this.A01, c5110MhA, Integer.valueOf(iA00), function0, abstractC4684MZl.A00, 7Br.A08(this.A00));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) obj;
                int iA01 = 001.A00(obj3);
                18m.A1B(abstractC4684MZl2, obj2, obj4);
                if (abstractC4684MZl2 instanceof C3935M5a) {
                    C3935M5a c3935M5a = (C3935M5a) abstractC4684MZl2;
                    C5127MhR c5127MhR = c3935M5a.A01;
                    1X5 r3 = ((C3138LoE) this.A01).A09;
                    ImagineGeneratedMedia imagineGeneratedMedia = c5127MhR.A01;
                    if (imagineGeneratedMedia != null) {
                        r3.invoke(imagineGeneratedMedia, obj2, Integer.valueOf(iA01), obj4, Integer.valueOf(((AbstractC4684MZl) c3935M5a).A00), 7Bs.A0i((List) this.A00));
                    }
                }
                break;
            default:
                int iA02 = 001.A00(obj2);
                int iA03 = 001.A00(obj3);
                int iA04 = 001.A00(obj4);
                Calendar calendar = Calendar.getInstance();
                C4816Mc8 c4816Mc8 = (C4816Mc8) this.A00;
                if (c4816Mc8 != null) {
                    calendar.setTime(c4816Mc8.A05);
                }
                calendar.set(iA02, iA03, iA04);
                C3033LmX c3033LmX = (C3033LmX) this.A01;
                C5030Mfh c5030Mfh = c3033LmX.A02.A02;
                C5030Mfh.A01(C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_MUTATION, EnumC4234MHj.DATE_WIDGET, c5030Mfh);
                TaskViewModel taskViewModel = c3033LmX.A02;
                Date time = calendar.getTime();
                csz.A0a(time);
                taskViewModel.A0B(time);
                break;
        }
        return Unit.INSTANCE;
    }
}
