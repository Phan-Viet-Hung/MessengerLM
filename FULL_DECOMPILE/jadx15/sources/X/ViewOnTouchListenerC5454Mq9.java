package X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: X.Mq9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnTouchListenerC5454Mq9 implements View.OnTouchListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public ViewOnTouchListenerC5454Mq9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.$t != 0) {
            if (motionEvent.getAction() == 1) {
                LCA lca = (LCA) this.A01;
                if (lca.A0C.A09.A00 > lca.A01 - lca.A00) {
                    if (lca.A0J) {
                        LCA.A06(lca, false, true, false);
                    } else {
                        LCA.A06(lca, true, true, true);
                    }
                }
                ((View) this.A00).performClick();
            }
            return false;
        }
        boolean zA1Q = 18m.A1Q(view, motionEvent);
        if (motionEvent.getAction() != 0) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        View view2 = (View) this.A00;
        if (x >= view2.getLeft() && x <= view2.getRight() && y >= view2.getTop() && y <= view2.getBottom()) {
            return false;
        }
        ((C4839McW) this.A01).A00();
        return zA1Q;
    }
}
