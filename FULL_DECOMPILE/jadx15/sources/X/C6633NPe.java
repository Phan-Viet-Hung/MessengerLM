package X;

import android.view.View;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.NPe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6633NPe extends Vuw implements Function3 {
    public final /* synthetic */ List $dragAlphaBindings;
    public final /* synthetic */ List $dragElevationBindings;
    public final /* synthetic */ 2np $dragIsEmoji;
    public final /* synthetic */ List $dragScaleBindings;
    public final /* synthetic */ 2np $dragSourceIndex;
    public final /* synthetic */ List $emojiDragAlphaBindings;
    public final /* synthetic */ List $emojiDragElevationBindings;
    public final /* synthetic */ List $emojiDragScaleBindings;
    public final /* synthetic */ 2Vu $hideRemoveButtonsWhileDragging;
    public final /* synthetic */ 2np $isDragging;
    public final /* synthetic */ 2np $trashDropView;
    public final /* synthetic */ C3633LwF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6633NPe(2np r2, 2np r3, 2np r4, 2np r5, 2Vu r6, C3633LwF c3633LwF, List list, List list2, List list3, List list4, List list5, List list6) {
        super(3);
        this.$emojiDragScaleBindings = list;
        this.$dragScaleBindings = list2;
        this.$emojiDragAlphaBindings = list3;
        this.$dragAlphaBindings = list4;
        this.$emojiDragElevationBindings = list5;
        this.$dragElevationBindings = list6;
        this.$isDragging = r2;
        this.$dragSourceIndex = r3;
        this.$dragIsEmoji = r4;
        this.this$0 = c3633LwF;
        this.$trashDropView = r5;
        this.$hideRemoveButtonsWhileDragging = r6;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        List list;
        List list2;
        List list3;
        int iA00 = 001.A00(obj);
        Boolean bool = (Boolean) obj2;
        boolean zBooleanValue = bool.booleanValue();
        View view = (View) obj3;
        csz.A0f(view);
        if (zBooleanValue) {
            list = this.$emojiDragScaleBindings;
            list2 = this.$emojiDragAlphaBindings;
            list3 = this.$emojiDragElevationBindings;
        } else {
            list = this.$dragScaleBindings;
            list2 = this.$dragAlphaBindings;
            list3 = this.$dragElevationBindings;
        }
        2np r0 = this.$isDragging;
        Boolean boolA0M = 001.A0M();
        r0.A03(boolA0M);
        AbstractC1600L6t.A1T(this.$dragSourceIndex, iA00);
        this.$dragIsEmoji.A03(bool);
        Fv4.A1G(AbstractC1600L6t.A0O(list, iA00), 1.05f);
        Fv4.A1G(AbstractC1600L6t.A0O(list2, iA00), 0.9f);
        Fv4.A1G(AbstractC1600L6t.A0O(list3, iA00), 10.0f);
        C3633LwF c3633LwF = this.this$0;
        fum fumVar = c3633LwF.A0M;
        if (fumVar != null) {
            C2518LdT c2518LdT = c3633LwF.A03;
            fumVar.invoke(boolA0M, QJb.A13(zBooleanValue ? c2518LdT.A08 : c2518LdT.A07, iA00));
        }
        this.$trashDropView.A03(view.getRootView().findViewWithTag("status_bubble_trash_drop_target"));
        C3633LwF.A08(18l.A08(view));
        this.$hideRemoveButtonsWhileDragging.A02(boolA0M);
        return Unit.INSTANCE;
    }
}
