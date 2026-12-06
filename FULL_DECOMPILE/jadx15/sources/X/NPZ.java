package X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPZ extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPZ(Object obj, int i) {
        super(3);
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x02b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [X.M8B] */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.fragment.app.Fragment] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        Function0 function0;
        WVw wVw;
        Function1 function1A00;
        04J n3g;
        int iA00;
        int iA0C;
        Function3 function3;
        ?? r4;
        NTQ ntq;
        switch (this.$t) {
            case 0:
                int iA01 = 001.A00(obj2);
                Dhg.A1I(obj3);
                function1A00 = ((C3152LoS) this.A00).A07;
                n3g = Integer.valueOf(iA01);
                function1A00.invoke(n3g);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                Iterable iterable = (Iterable) obj;
                boolean zA1V = 001.A1V(obj2);
                String str = (String) obj3;
                csz.A0q(iterable, 0);
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A00;
                ConcurrentHashMap concurrentHashMap = MessageRepliesBottomSheetFragment.A0O;
                synchronized (messageRepliesBottomSheetFragment.A0G) {
                    messageRepliesBottomSheetFragment.A04 = QJb.A1D(iterable, messageRepliesBottomSheetFragment.A04);
                    messageRepliesBottomSheetFragment.A06 = zA1V;
                    messageRepliesBottomSheetFragment.A01 = str;
                    messageRepliesBottomSheetFragment.A09 = false;
                }
                MessageRepliesBottomSheetFragment.A09(messageRepliesBottomSheetFragment);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                18m.A1A(obj, obj2, obj3);
                ((QqK) this.A00).A0N.invoke(obj, obj2, obj3);
                return Unit.INSTANCE;
            case 3:
                int iA02 = 001.A00(obj2);
                KeyEvent keyEvent = (KeyEvent) obj3;
                csz.A0f(keyEvent);
                z = true;
                if (keyEvent.getAction() == 1 && 18m.A1Y(C3382LsA.A06, iA02)) {
                    wVw = (WVw) this.A00;
                    function0 = wVw.A07;
                    function0.invoke();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                HqD.A1O(obj2, obj3);
                ((MMF) this.A00).A02 = Long.valueOf(SystemClock.uptimeMillis());
                return Unit.INSTANCE;
            case 5:
                int iA03 = 001.A00(obj2);
                KeyEvent keyEvent2 = (KeyEvent) obj3;
                csz.A0f(keyEvent2);
                z = true;
                if (keyEvent2.getAction() == 1 && (iA03 == 66 || iA03 == 62 || iA03 == 160 || iA03 == 23)) {
                    wVw = ((C3533Luc) this.A00).A03;
                    function0 = wVw.A07;
                    function0.invoke();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 6:
                int iA04 = 001.A00(obj2);
                KeyEvent keyEvent3 = (KeyEvent) obj3;
                csz.A0f(keyEvent3);
                z = true;
                if (keyEvent3.getAction() == 1 && (iA04 == 66 || iA04 == 62 || iA04 == 160 || iA04 == 23)) {
                    function0 = ((C3050Lmo) this.A00).A02.A03;
                    function0.invoke();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                String str2 = (String) obj;
                boolean zA1V2 = 001.A1V(obj2);
                csz.A0n(str2);
                M8B m8b = (M8B) this.A00;
                MQG mqgA09 = ((C1739LCk) m8b.A02.getValue()).A01.A09(str2);
                if (mqgA09 != null && (ntq = C4004M8b.A01(m8b).A00) != null) {
                    ntq.Dig(mqgA09, zA1V2);
                }
                return Unit.INSTANCE;
            case 8:
                String strA0u = ANR.A0u(obj);
                r4 = (M8B) this.A00;
                Collection collectionValues = ((C5241MkN) ((C1739LCk) r4.A02.getValue()).A01.A05.getValue()).A02.values();
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    QJc.A1p(((C5289Mld) it.next()).A05, arrayListA0z);
                }
                for (Object obj4 : arrayListA0z) {
                    if (strA0u.equals(((MOA) obj4).A00)) {
                        if (obj4 != null) {
                            C4004M8b.A01(r4);
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            case 9:
                18m.A1A(obj, obj2, obj3);
                r4 = (Fragment) this.A00;
                C4004M8b.A01(r4);
                return Unit.INSTANCE;
            case 10:
                ((Number) obj).longValue();
                4HW.A1R(this.A00);
                return Unit.INSTANCE;
            case 11:
                ((Number) obj).longValue();
                Function1 function1 = ((C1730LBy) this.A00).A01;
                if (function1 != null) {
                    function1.invoke(obj3);
                }
                return Unit.INSTANCE;
            case 12:
                iA00 = 001.A00(obj2);
                iA0C = Dhh.A0C(obj3, obj);
                function3 = ((C3580LvN) this.A00).A0K;
                function3.invoke(obj, Integer.valueOf(iA00), Integer.valueOf(iA0C));
                return Unit.INSTANCE;
            case 13:
                iA00 = 001.A00(obj2);
                iA0C = Dhh.A0C(obj3, obj);
                function3 = ((C3581LvO) this.A00).A0J;
                function3.invoke(obj, Integer.valueOf(iA00), Integer.valueOf(iA0C));
                return Unit.INSTANCE;
            case 14:
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                int iA05 = 001.A00(obj2);
                int iA0C2 = Dhh.A0C(obj3, spotlightItem);
                function1A00 = ((C3055Lmt) this.A00).A05;
                n3g = new N2S();
                n3g.A02 = spotlightItem;
                n3g.A00 = iA05;
                n3g.A01 = iA0C2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A00.invoke(n3g);
                return Unit.INSTANCE;
            case 15:
                EnumC4208MGa enumC4208MGa = (EnumC4208MGa) obj;
                MQ2 mq2 = (MQ2) obj2;
                String str3 = (String) obj3;
                18m.A1A(enumC4208MGa, mq2, str3);
                function1A00 = ((C2964LlQ) this.A00).A03;
                n3g = new N3G();
                n3g.A01 = enumC4208MGa;
                n3g.A00 = mq2;
                n3g.A02 = str3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A00.invoke(n3g);
                return Unit.INSTANCE;
            case 16:
                EnumC4208MGa enumC4208MGa2 = (EnumC4208MGa) obj;
                MQ2 mq3 = (MQ2) obj2;
                String str4 = (String) obj3;
                18m.A1A(enumC4208MGa2, mq3, str4);
                C3584LvR c3584LvR = (C3584LvR) this.A00;
                long j = C3584LvR.A02;
                c3584LvR.A01.A08(mq3, enumC4208MGa2, str4);
                return Unit.INSTANCE;
            case 17:
                EnumC4208MGa enumC4208MGa3 = (EnumC4208MGa) obj;
                MQ2 mq4 = (MQ2) obj2;
                String str5 = (String) obj3;
                18m.A1A(enumC4208MGa3, mq4, str5);
                C3584LvR c3584LvR2 = (C3584LvR) this.A00;
                long j2 = C3584LvR.A02;
                c3584LvR2.A01.A08(mq4, enumC4208MGa3, str5);
                return Unit.INSTANCE;
            case 18:
                Bitmap bitmap = (Bitmap) obj2;
                if (bitmap != this.A00 && bitmap != null) {
                    bitmap.recycle();
                }
                return Unit.INSTANCE;
            case 19:
                int iA06 = 001.A00(obj2);
                int iA07 = 001.A00(obj3);
                Calendar calendar = Calendar.getInstance();
                AbstractC1602L6v.A1V(calendar, iA06, iA07);
                C3033LmX c3033LmX = (C3033LmX) this.A00;
                C5030Mfh c5030Mfh = c3033LmX.A02.A02;
                C5030Mfh.A01(C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_MUTATION, EnumC4234MHj.TIME_WIDGET, c5030Mfh);
                TaskViewModel taskViewModel = c3033LmX.A02;
                long timeInMillis = calendar.getTimeInMillis();
                C4816Mc8 c4816Mc8A00 = TaskViewModel.A00(taskViewModel);
                Yoq yoq = taskViewModel.A07;
                do {
                } while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(new C4816Mc8(c4816Mc8A00.A01, c4816Mc8A00.A02, c4816Mc8A00.A03, c4816Mc8A00.A04, c4816Mc8A00.A05, timeInMillis), null, null, null, null, AbstractC1600L6t.A0q(yoq), null, null, 1019, false)));
                return Unit.INSTANCE;
            case 20:
                String str6 = (String) obj;
                String str7 = (String) obj2;
                csz.A0n(str6);
                csz.A0o(str7);
                function1A00 = N0U.A00((AbstractC1735LCe) this.A00);
                MA3 ma3 = new MA3();
                ma3.A02 = str6;
                ma3.A01 = str7;
                ma3.A00 = (5MI) obj3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                n3g = new 04J(new C5212Mjo(C4041M9m.A00, ma3));
                function1A00.invoke(n3g);
                return Unit.INSTANCE;
            default:
                InterfaceC6719NSn interfaceC6719NSn = (InterfaceC6719NSn) obj;
                csz.A0n(interfaceC6719NSn);
                ((C2983Llj) this.A00).A00.A0D(interfaceC6719NSn, (Boolean) obj3, (String) obj2);
                return Unit.INSTANCE;
        }
    }
}
