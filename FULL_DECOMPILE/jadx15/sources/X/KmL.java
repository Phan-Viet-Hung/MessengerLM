package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmL extends Vuw implements 1X4 {
    public final /* synthetic */ AtomicBoolean $activeCollection;
    public final /* synthetic */ 62i $controller;
    public final /* synthetic */ int $currentIndex;
    public final /* synthetic */ HwK $impressions;
    public final /* synthetic */ Function0 $isLifecycleActive;
    public final /* synthetic */ JkV $restoredPosition;
    public final /* synthetic */ 2Vu $selectedIndex;
    public final /* synthetic */ Ixk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmL(2Vu r2, 62i r3, JkV jkV, HwK hwK, Ixk ixk, AtomicBoolean atomicBoolean, Function0 function0, int i) {
        super(5);
        this.$isLifecycleActive = function0;
        this.$activeCollection = atomicBoolean;
        this.$restoredPosition = jkV;
        this.this$0 = ixk;
        this.$selectedIndex = r2;
        this.$impressions = hwK;
        this.$controller = r3;
        this.$currentIndex = i;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        AtomicBoolean atomicBoolean;
        JkV jkV;
        int i;
        int iA00 = 001.A00(obj);
        HqD.A1O(obj2, obj3);
        int iA01 = 001.A00(obj4);
        int iA02 = 001.A00(obj5);
        if (18m.A1b(this.$isLifecycleActive) && (atomicBoolean = this.$activeCollection) != null && atomicBoolean.get() && (jkV = this.$restoredPosition) != null) {
            62i r2 = this.$controller;
            int i2 = this.$currentIndex;
            if (jkV.A01) {
                Ixk ixk = this.this$0;
                CallerContext callerContext = Ixk.A01;
                int size = ixk.A00.A04.size();
                if (size > 0 && iA02 == size - 1) {
                    i = iA02;
                    if (iA02 < 0) {
                        if (iA00 >= 0) {
                            i = iA00;
                            if (iA00 >= size) {
                                i = 0;
                            }
                        } else {
                            i = 0;
                        }
                    }
                } else if (iA01 >= 0 && iA01 < size) {
                    i = iA01;
                } else if (iA00 >= 0) {
                    i = iA00;
                    if (iA00 >= size) {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                if (i != Fv7.A04(this.$selectedIndex)) {
                    this.$selectedIndex.A02(Integer.valueOf(i));
                }
                int size2 = this.this$0.A00.A04.size();
                if (size2 <= 0 || iA02 != size2 - 1) {
                    if (iA01 < 0 || iA01 >= size2) {
                        iA01 = -1;
                    }
                    iA02 = iA01;
                }
                HwK hwK = this.$impressions;
                if (hwK != null) {
                    hwK.A00 = (IpL) QJb.A13(this.this$0.A00.A04, iA02);
                    HwK.A00(hwK);
                }
            } else if (jkV.A00) {
                jkV.A01 = true;
                if (r2 != null) {
                    r2.A02(i2, 0);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
