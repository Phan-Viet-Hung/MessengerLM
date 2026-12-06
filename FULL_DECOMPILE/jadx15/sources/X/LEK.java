package X;

import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEK extends 9S6 {
    public final int $t;
    public final Object A00;

    public LEK(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void A05(RecyclerView recyclerView, int i) {
        Function0 function0;
        switch (this.$t) {
            case 0:
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(recyclerView);
                C3481Ltl c3481Ltl = (C3481Ltl) this.A00;
                List list = C3481Ltl.A0H;
                Dhg.A1N(recyclerView, c3481Ltl.A0C, i);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (i == 1) {
                    LCZ lcz = (LCZ) this.A00;
                    float f = NestedScrollView.A0T;
                    NSH nsh = lcz.A07;
                    if (nsh != null) {
                        AiBotThreadNullStateCreator aiBotThreadNullStateCreator = ((C5774MvK) nsh).A00;
                        if (18k.A1Y(18k.A0Z(AiBotThreadNullStateCreator.A00(aiBotThreadNullStateCreator)), 36316856200539452L)) {
                            ((AlP) aiBotThreadNullStateCreator).A07.AmZ(DeactivatePluginsAndSoftInputEvent.A03);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                function0 = ((C3580LvN) this.A00).A08;
                break;
            case 4:
                function0 = ((C3581LvO) this.A00).A0B;
                break;
            case 5:
                if (i == 0) {
                    C3507LuB c3507LuB = (C3507LuB) this.A00;
                    1Rt r0 = C3507LuB.A03;
                    c3507LuB.A02.A06(N2D.A00);
                    return;
                }
                return;
            default:
                if (i == 1) {
                    C3389LsH c3389LsH = (C3389LsH) this.A00;
                    long j = C3389LsH.A08;
                    function0 = c3389LsH.A02;
                    function0.invoke();
                }
                return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A06(RecyclerView recyclerView, int i, int i2) throws 0S4 {
        LinearLayoutManager linearLayoutManager;
        switch (this.$t) {
            case 0:
                csz.A0q(recyclerView, 0);
                LinearLayoutManager linearLayoutManager2 = recyclerView.A0J;
                if (!(linearLayoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = linearLayoutManager2) == null) {
                    return;
                }
                3L4 r1 = (3L4) this.A00;
                22K r0 = 3L4.A0W;
                2BG r3 = r1.A06;
                if (r3 == null) {
                    csz.A0x("sectionTree");
                    throw 0S4.createAndThrow();
                }
                r3.A0N(linearLayoutManager.A24(), linearLayoutManager.A26(), linearLayoutManager.A23(), linearLayoutManager.A25(), 0);
                return;
            case TonePalette.NEUTRAL /* 1 */:
            default:
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(recyclerView);
                LCZ lcz = (LCZ) this.A00;
                float f = NestedScrollView.A0T;
                if (!lcz.A0L || lcz.A09.A01()) {
                    return;
                }
                lcz.A0C.setVisibility(recyclerView.computeVerticalScrollOffset() > 150 ? 4 : 0);
                return;
        }
    }
}
