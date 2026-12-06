package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.Interpolator;
import com.facebook.dsp.core.ColorData;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMX extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final boolean A08;
    public final boolean A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMX(Context context, 2Gk r3, C2631Lg2 c2631Lg2, C5283MlA c5283MlA, C5090Mgp c5090Mgp, Function0 function0, Function0 function1, boolean z, boolean z2) {
        super(0);
        this.$t = 1;
        this.A09 = z;
        this.A02 = context;
        this.A00 = null;
        this.A08 = z2;
        this.A03 = c5283MlA;
        this.A07 = c2631Lg2;
        this.A01 = c5090Mgp;
        this.A06 = r3;
        this.A05 = function0;
        this.A04 = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        boolean z;
        Number numberA0m;
        long j;
        long j2;
        if (this.$t != 0) {
            if (this.A09) {
                Szj.A04((Context) this.A02, (Interpolator) null, (ColorData) null, T1m.A08, (Integer) null);
            }
            C5283MlA.A02("aymh_profiles_loaded_after_filtering");
            ((C2631Lg2) this.A07).A00.A01.run();
            boolean z2 = this.A08;
            String str = z2 ? "SINGLE_PROFILE_AYMH_SCREEN" : "MULTI_PROFILE_AYMH_SCREEN";
            QuickPerformanceLogger quickPerformanceLoggerAsU = 7sI.A00.AsU();
            quickPerformanceLoggerAsU.markerAnnotate(896612552, "landing_page", str);
            quickPerformanceLoggerAsU.markerPoint(896612552, "launching_native_login_screen_end");
            quickPerformanceLoggerAsU.markerEnd(896612552, (short) 2);
            C5090Mgp c5090Mgp = (C5090Mgp) this.A01;
            Context context = (Context) this.A02;
            csz.A0n(context);
            001.A07().post(new RunnableC6316NAr(context, c5090Mgp));
            MSo.A00((2Gk) this.A06, (C5283MlA) this.A03, c5090Mgp, z2 ? "SINGLE_PROFILE_AYMH_SCREEN" : "MULTI_PROFILE_AYMH_SCREEN", (Function0) this.A05, (Function0) this.A04);
            return Unit.INSTANCE;
        }
        java.util.Map map = (java.util.Map) Fv4.A0k(this.A03);
        boolean z3 = this.A09;
        if (z3) {
            Fv3.A1W(this.A01);
        }
        int i = 0;
        if (!this.A08) {
            z = this.A05 == Gqa.A02;
        }
        2Vu r4 = (2Vu) this.A02;
        Object value = r4.getValue();
        Object obj = this.A00;
        if (!csz.areEqual(value, obj)) {
            r4.A02(obj);
        }
        GYj gYj = (GYj) this.A07;
        5lx r0 = GYj.A08;
        List list = gYj.A03;
        AbstractMap abstractMap = (AbstractMap) this.A04;
        java.util.Map map2 = (java.util.Map) this.A06;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            String str2 = ((GBR) obj2).A02;
            1PX r11 = (1PX) abstractMap.get(str2);
            if (r11 != null && (numberA0m = 18k.A0m(str2, map2)) != null) {
                float fFloatValue = numberA0m.floatValue();
                Animator animator = (Animator) map.remove(str2);
                if (z3) {
                    if (animator != null) {
                        animator.cancel();
                    }
                    j = i * 150;
                    j2 = 200;
                } else if (z) {
                    if (animator != null) {
                        animator.cancel();
                    }
                    r11.A00(numberA0m);
                } else {
                    if (animator != null) {
                        animator.cancel();
                    }
                    if (AbstractC1602L6v.A05(r11) != fFloatValue) {
                        j = 0;
                        j2 = 300;
                    }
                }
                ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], AbstractC1602L6v.A05(r11), fFloatValue, 1);
                valueAnimatorA09.setStartDelay(j);
                Fv7.A15(valueAnimatorA09, j2);
                L7F.A01(valueAnimatorA09, r11, 9);
                valueAnimatorA09.addListener(new C1674L9q(map, str2));
                0Hq.A00(valueAnimatorA09);
                map.put(str2, valueAnimatorA09);
            }
            i = i2;
        }
        Set setKeySet = abstractMap.keySet();
        csz.A0a(setKeySet);
        Iterator it = QJb.A1O(1F8.A02(map2.keySet(), setKeySet)).iterator();
        while (it.hasNext()) {
            abstractMap.remove(it.next());
        }
        Iterator it2 = QJb.A1O(1F8.A02(map2.keySet(), map.keySet())).iterator();
        while (it2.hasNext()) {
            Animator animator2 = (Animator) map.remove(it2.next());
            if (animator2 != null) {
                animator2.cancel();
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMX(2np r2, 2Vu r3, 2Vu r4, Gqa gqa, GYj gYj, List list, java.util.Map map, ConcurrentHashMap concurrentHashMap, boolean z, boolean z2) {
        super(0);
        this.$t = 0;
        this.A03 = r2;
        this.A09 = z;
        this.A01 = r3;
        this.A08 = z2;
        this.A05 = gqa;
        this.A02 = r4;
        this.A00 = list;
        this.A07 = gYj;
        this.A04 = concurrentHashMap;
        this.A06 = map;
    }
}
