package X;

import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO9 extends Vuw implements Function1 {
    public final /* synthetic */ List $dragAlphaBindings;
    public final /* synthetic */ 2np $dragHighlightedIndex;
    public final /* synthetic */ 2np $dragIsEmoji;
    public final /* synthetic */ List $dragScaleBindings;
    public final /* synthetic */ 2np $dragSourceIndex;
    public final /* synthetic */ List $dragTranslationXBindings;
    public final /* synthetic */ List $dragTranslationYBindings;
    public final /* synthetic */ List $emojiDragAlphaBindings;
    public final /* synthetic */ List $emojiDragScaleBindings;
    public final /* synthetic */ List $emojiDragTranslationXBindings;
    public final /* synthetic */ List $emojiDragTranslationYBindings;
    public final /* synthetic */ 2np $isDragging;
    public final /* synthetic */ 2np $isOverTrash;
    public final /* synthetic */ float $profileImageSize;
    public final /* synthetic */ Function1 $resetDragState;
    public final /* synthetic */ 2np $touchDownRawX;
    public final /* synthetic */ 2np $touchDownRawY;
    public final /* synthetic */ 2np $trashDropView;
    public final /* synthetic */ C3633LwF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO9(2np r2, 2np r3, 2np r4, 2np r5, 2np r6, 2np r7, 2np r8, 2np r9, C3633LwF c3633LwF, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, Function1 function1, float f) {
        super(1);
        this.$isDragging = r2;
        this.$dragIsEmoji = r3;
        this.$emojiDragTranslationXBindings = list;
        this.$dragTranslationXBindings = list2;
        this.$emojiDragTranslationYBindings = list3;
        this.$dragTranslationYBindings = list4;
        this.$emojiDragScaleBindings = list5;
        this.$dragScaleBindings = list6;
        this.$emojiDragAlphaBindings = list7;
        this.$dragAlphaBindings = list8;
        this.$touchDownRawX = r4;
        this.$touchDownRawY = r5;
        this.$dragSourceIndex = r6;
        this.this$0 = c3633LwF;
        this.$profileImageSize = f;
        this.$trashDropView = r7;
        this.$isOverTrash = r8;
        this.$dragHighlightedIndex = r9;
        this.$resetDragState = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list;
        List list2;
        List list3;
        List list4;
        Vibrator vibrator;
        2np r0;
        1PO r1 = (1PO) obj;
        csz.A0q(r1, 0);
        MotionEvent motionEventA00 = r1.A00();
        boolean z = false;
        if (!Fv7.A1a(this.$isDragging)) {
            return false;
        }
        boolean zA1a = Fv7.A1a(this.$dragIsEmoji);
        if (zA1a) {
            list = this.$emojiDragTranslationXBindings;
            list2 = this.$emojiDragTranslationYBindings;
            list3 = this.$emojiDragScaleBindings;
            list4 = this.$emojiDragAlphaBindings;
        } else {
            list = this.$dragTranslationXBindings;
            list2 = this.$dragTranslationYBindings;
            list3 = this.$dragScaleBindings;
            list4 = this.$dragAlphaBindings;
        }
        int action = motionEventA00.getAction();
        boolean z2 = true;
        if (action == 1) {
            int iA0C = AbstractC1602L6v.A0C(this.$dragSourceIndex);
            float fA02 = AbstractC1600L6t.A02(r1.A01());
            float fA03 = AbstractC1600L6t.A03(r1.A01());
            float x = motionEventA00.getX();
            float y = motionEventA00.getY();
            float fA00 = 18m.A00(r1.A01().getContext());
            if (!C3633LwF.A09((View) Fv3.A0u(this.$trashDropView), motionEventA00.getRawX(), motionEventA00.getRawY(), Fv7.A1a(this.$isOverTrash)) || iA0C < 0) {
                C2518LdT c2518LdT = this.this$0.A03;
                int iA03 = zA1a ? C3633LwF.A03(x, y, fA02, fA03, fA00, this.$profileImageSize, c2518LdT.A08.size()) : C3633LwF.A04(x, y, fA02, fA03, c2518LdT.A07.size());
                if (iA03 >= 0 && iA03 != iA0C) {
                    C3633LwF.A08(18l.A08(r1.A01()));
                    C3633LwF c3633LwF = this.this$0;
                    fum fumVar = zA1a ? c3633LwF.A0O : c3633LwF.A0N;
                    if (fumVar != null) {
                        Dhg.A1N(Integer.valueOf(iA0C), fumVar, iA03);
                    }
                }
            } else {
                Object systemService = 18l.A08(r1.A01()).getSystemService("vibrator");
                if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                    vibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
                }
                C2518LdT c2518LdT2 = this.this$0.A03;
                Object objA13 = QJb.A13(zA1a ? c2518LdT2.A08 : c2518LdT2.A07, iA0C);
                if (objA13 != null) {
                    C3633LwF c3633LwF2 = this.this$0;
                    Function1 function1 = c3633LwF2.A0G;
                    if (function1 == null) {
                        function1 = c3633LwF2.A0I;
                    }
                    function1.invoke(objA13);
                }
                18l.A1V(z2, this.$resetDragState);
            }
            z2 = false;
            18l.A1V(z2, this.$resetDragState);
        } else {
            if (action != 2) {
                if (action == 3) {
                    this.$resetDragState.invoke(false);
                }
                return Boolean.valueOf(z);
            }
            float rawX = motionEventA00.getRawX() - AbstractC1602L6v.A06(this.$touchDownRawX);
            float rawY = motionEventA00.getRawY() - AbstractC1602L6v.A06(this.$touchDownRawY);
            int iA0C2 = AbstractC1602L6v.A0C(this.$dragSourceIndex);
            if (iA0C2 >= 0 && iA0C2 < 3) {
                Fv4.A1G(AbstractC1600L6t.A0O(list, iA0C2), rawX);
                Fv4.A1G(AbstractC1600L6t.A0O(list2, iA0C2), rawY);
            }
            float fA04 = AbstractC1600L6t.A02(r1.A01());
            float fA05 = AbstractC1600L6t.A03(r1.A01());
            float x2 = motionEventA00.getX();
            float y2 = motionEventA00.getY();
            float fA01 = 18m.A00(r1.A01().getContext());
            C2518LdT c2518LdT3 = this.this$0.A03;
            int iA04 = zA1a ? C3633LwF.A03(x2, y2, fA04, fA05, fA01, this.$profileImageSize, c2518LdT3.A08.size()) : C3633LwF.A04(x2, y2, fA04, fA05, c2518LdT3.A07.size());
            boolean zA09 = C3633LwF.A09((View) Fv3.A0u(this.$trashDropView), motionEventA00.getRawX(), motionEventA00.getRawY(), Fv7.A1a(this.$isOverTrash));
            boolean zBooleanValue = ((Boolean) Fv3.A0u(this.$isOverTrash)).booleanValue();
            if (zA09) {
                if (!zBooleanValue) {
                    this.$isOverTrash.A03(true);
                    if (iA0C2 >= 0 && iA0C2 < 3) {
                        Fv4.A1G(AbstractC1600L6t.A0O(list3, iA0C2), 0.85f);
                        Fv4.A1G(AbstractC1600L6t.A0O(list4, iA0C2), 0.5f);
                    }
                    Function1 function2 = this.this$0.A0J;
                    if (function2 != null) {
                        function2.invoke(true);
                    }
                    C3633LwF.A08(18l.A08(r1.A01()));
                }
            } else if (zBooleanValue) {
                this.$isOverTrash.A03(false);
                if (iA0C2 >= 0 && iA0C2 < 3) {
                    Fv4.A1G(AbstractC1600L6t.A0O(list3, iA0C2), 1.05f);
                    Fv4.A1G(AbstractC1600L6t.A0O(list4, iA0C2), 0.9f);
                }
                Function1 function3 = this.this$0.A0J;
                if (function3 != null) {
                    function3.invoke(false);
                }
            }
            int iA0C3 = AbstractC1602L6v.A0C(this.$dragHighlightedIndex);
            if (iA04 < 0 || iA04 == iA0C2) {
                if (iA0C3 >= 0 && iA0C3 < 3) {
                    Fv4.A1G(AbstractC1600L6t.A0O(list4, iA0C3), 1.0f);
                }
                r0 = this.$dragHighlightedIndex;
                iA04 = -1;
            } else {
                if (iA0C3 >= 0 && iA0C3 != iA04 && iA0C3 < 3) {
                    Fv4.A1G(AbstractC1600L6t.A0O(list4, iA0C3), 1.0f);
                }
                if (iA04 < 3) {
                    Fv4.A1G(AbstractC1600L6t.A0O(list4, iA04), 0.6f);
                }
                r0 = this.$dragHighlightedIndex;
            }
            AbstractC1600L6t.A1T(r0, iA04);
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
