package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO8 extends Vuw implements Function1 {
    public final /* synthetic */ List $dragAlphaBindings;
    public final /* synthetic */ List $dragElevationBindings;
    public final /* synthetic */ 2np $dragHighlightedIndex;
    public final /* synthetic */ 2np $dragIsEmoji;
    public final /* synthetic */ List $dragScaleBindings;
    public final /* synthetic */ 2np $dragSourceIndex;
    public final /* synthetic */ List $dragTranslationXBindings;
    public final /* synthetic */ List $dragTranslationYBindings;
    public final /* synthetic */ List $emojiDragAlphaBindings;
    public final /* synthetic */ List $emojiDragElevationBindings;
    public final /* synthetic */ List $emojiDragScaleBindings;
    public final /* synthetic */ List $emojiDragTranslationXBindings;
    public final /* synthetic */ List $emojiDragTranslationYBindings;
    public final /* synthetic */ 2Vu $hideRemoveButtonsWhileDragging;
    public final /* synthetic */ 2np $isDragging;
    public final /* synthetic */ 2np $isOverTrash;
    public final /* synthetic */ 2np $trashDropView;
    public final /* synthetic */ C3633LwF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO8(2np r2, 2np r3, 2np r4, 2np r5, 2np r6, 2np r7, 2Vu r8, C3633LwF c3633LwF, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10) {
        super(1);
        this.$dragSourceIndex = r2;
        this.$dragIsEmoji = r3;
        this.$emojiDragTranslationXBindings = list;
        this.$dragTranslationXBindings = list2;
        this.$emojiDragTranslationYBindings = list3;
        this.$dragTranslationYBindings = list4;
        this.$emojiDragScaleBindings = list5;
        this.$dragScaleBindings = list6;
        this.$emojiDragAlphaBindings = list7;
        this.$dragAlphaBindings = list8;
        this.$emojiDragElevationBindings = list9;
        this.$dragElevationBindings = list10;
        this.$dragHighlightedIndex = r4;
        this.$isOverTrash = r5;
        this.this$0 = c3633LwF;
        this.$isDragging = r6;
        this.$trashDropView = r7;
        this.$hideRemoveButtonsWhileDragging = r8;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        boolean zA1V = 001.A1V(obj);
        int iA0C = AbstractC1602L6v.A0C(this.$dragSourceIndex);
        boolean zA1a = Fv7.A1a(this.$dragIsEmoji);
        if (zA1a) {
            list = this.$emojiDragTranslationXBindings;
            list2 = this.$emojiDragTranslationYBindings;
            list3 = this.$emojiDragScaleBindings;
            list4 = this.$emojiDragAlphaBindings;
            list5 = this.$emojiDragElevationBindings;
        } else {
            list = this.$dragTranslationXBindings;
            list2 = this.$dragTranslationYBindings;
            list3 = this.$dragScaleBindings;
            list4 = this.$dragAlphaBindings;
            list5 = this.$dragElevationBindings;
        }
        if (iA0C >= 0 && iA0C < 3) {
            1PX r0 = AbstractC1600L6t.A0O(list, iA0C);
            Float fA0i = ANR.A0i();
            r0.A00(fA0i);
            AbstractC1600L6t.A0O(list2, iA0C).A00(fA0i);
            1PX r1 = AbstractC1600L6t.A0O(list3, iA0C);
            Float fA0d = 7Bs.A0d();
            r1.A00(fA0d);
            AbstractC1600L6t.A0O(list4, iA0C).A00(fA0d);
            AbstractC1600L6t.A0O(list5, iA0C).A00(fA0i);
        }
        int iA0C2 = AbstractC1602L6v.A0C(this.$dragHighlightedIndex);
        if (iA0C2 >= 0 && iA0C2 < 3) {
            Fv4.A1G(AbstractC1600L6t.A0O(list4, AbstractC1602L6v.A0C(this.$dragHighlightedIndex)), 1.0f);
        }
        if (zA1V && iA0C >= 0 && iA0C < 3) {
            Fv4.A1G(AbstractC1600L6t.A0O(list4, iA0C), 0.0f);
        }
        2np r2 = this.$isOverTrash;
        Boolean boolA0L = 001.A0L();
        r2.A03(boolA0L);
        Function1 function1 = this.this$0.A0J;
        if (function1 != null) {
            function1.invoke(boolA0L);
        }
        this.$isDragging.A03(boolA0L);
        2np r3 = this.$dragSourceIndex;
        Integer numA0u = AbstractC1600L6t.A0u();
        r3.A03(numA0u);
        this.$dragIsEmoji.A03(boolA0L);
        this.$dragHighlightedIndex.A03(numA0u);
        C3633LwF c3633LwF = this.this$0;
        fum fumVar = c3633LwF.A0M;
        if (fumVar != null) {
            C2518LdT c2518LdT = c3633LwF.A03;
            fumVar.invoke(boolA0L, QJb.A13(zA1a ? c2518LdT.A08 : c2518LdT.A07, iA0C));
        }
        this.$trashDropView.A00();
        this.$hideRemoveButtonsWhileDragging.A02(boolA0L);
        return Unit.INSTANCE;
    }
}
