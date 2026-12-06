package X;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.NNw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6599NNw extends Vuw implements Function1 {
    public final /* synthetic */ Function3 $beginDrag;
    public final /* synthetic */ boolean $hasDraggableElements;
    public final /* synthetic */ boolean $hasDraggableEmojis;
    public final /* synthetic */ 2np $isDragging;
    public final /* synthetic */ 2np $pendingDragIndex;
    public final /* synthetic */ 2np $pendingDragIsEmoji;
    public final /* synthetic */ float $profileImageSize;
    public final /* synthetic */ Function1 $resetDragState;
    public final /* synthetic */ 2np $touchDownRawX;
    public final /* synthetic */ 2np $touchDownRawY;
    public final /* synthetic */ C3633LwF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6599NNw(2np r2, 2np r3, 2np r4, 2np r5, 2np r6, C3633LwF c3633LwF, Function1 function1, Function3 function3, float f, boolean z, boolean z2) {
        super(1);
        this.$isDragging = r2;
        this.$pendingDragIndex = r3;
        this.$touchDownRawX = r4;
        this.$touchDownRawY = r5;
        this.$beginDrag = function3;
        this.$pendingDragIsEmoji = r6;
        this.$hasDraggableElements = z;
        this.this$0 = c3633LwF;
        this.$hasDraggableEmojis = z2;
        this.$profileImageSize = f;
        this.$resetDragState = function1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA03;
        int iA04;
        1R2 r14 = (1R2) obj;
        csz.A0q(r14, 0);
        MotionEvent motionEventA00 = r14.A00();
        int action = motionEventA00.getAction();
        boolean z = false;
        if (action == 0) {
            this.$touchDownRawX.A03(Float.valueOf(motionEventA00.getRawX()));
            this.$touchDownRawY.A03(Float.valueOf(motionEventA00.getRawY()));
            float fA02 = AbstractC1600L6t.A02(r14.A01());
            float fA03 = AbstractC1600L6t.A03(r14.A01());
            float x = motionEventA00.getX();
            float y = motionEventA00.getY();
            float fA00 = 18m.A00(r14.A01().getContext());
            if (!this.$hasDraggableElements || (iA04 = C3633LwF.A04(x, y, fA02, fA03, this.this$0.A03.A07.size())) < 0) {
                iA03 = this.$hasDraggableEmojis ? C3633LwF.A03(x, y, fA02, fA03, fA00, this.$profileImageSize, this.this$0.A03.A08.size()) : -1;
                if (iA03 >= 0) {
                    z = true;
                }
            } else {
                iA03 = iA04;
            }
            AbstractC1600L6t.A1T(this.$pendingDragIndex, iA03);
            AbstractC1601L6u.A1Q(this.$pendingDragIsEmoji, z);
            return false;
        }
        if (action == 1) {
            AbstractC1600L6t.A1T(this.$pendingDragIndex, -1);
            if (Fv7.A1a(this.$isDragging)) {
                this.$resetDragState.invoke(false);
                return true;
            }
        } else {
            if (action == 2) {
                if (!Fv7.A1a(this.$isDragging)) {
                    int iA0C = AbstractC1602L6v.A0C(this.$pendingDragIndex);
                    if (iA0C >= 0) {
                        if (AbstractC1604L6x.A00(motionEventA00.getRawX() - AbstractC1602L6v.A06(this.$touchDownRawX), motionEventA00.getRawY() - AbstractC1602L6v.A06(this.$touchDownRawY)) > AbstractC1601L6u.A01(r14.A01().getContext())) {
                            this.$beginDrag.invoke(Integer.valueOf(iA0C), Fv3.A0u(this.$pendingDragIsEmoji), r14.A01());
                        }
                    }
                }
                return true;
            }
            if (action == 3) {
                AbstractC1600L6t.A1T(this.$pendingDragIndex, -1);
                if (Fv7.A1a(this.$isDragging)) {
                    this.$resetDragState.invoke(false);
                    return true;
                }
            }
        }
        return false;
    }
}
