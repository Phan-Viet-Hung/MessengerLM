package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;

/* JADX INFO: renamed from: X.MqF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC5460MqF implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public ViewTreeObserverOnGlobalLayoutListenerC5460MqF(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws 0S4 {
        LithoView lithoView;
        LithoView lithoView2;
        float fA03;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        View view;
        0OP r0;
        0DO r1;
        switch (this.$t) {
            case 0:
                C5083Mgh c5083Mgh = (C5083Mgh) this.A01;
                View view2 = (View) this.A00;
                c5083Mgh.A00 = view2.getMeasuredHeight();
                view2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                View view3 = (View) this.A00;
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A01;
                Rect rect = notesCreationFragment.A0w;
                view3.getWindowVisibleDisplayFrame(rect);
                int height = view3.getHeight();
                boolean zA0p = 002.A0p(((height - rect.bottom) > (((double) height) * 0.15d) ? 1 : ((height - rect.bottom) == (((double) height) * 0.15d) ? 0 : -1)));
                if (zA0p != notesCreationFragment.A0k) {
                    notesCreationFragment.A0k = zA0p;
                    NotesCreationFragment.A0b(notesCreationFragment);
                    return;
                }
                return;
            default:
                Rect rect2 = new Rect();
                View view4 = (View) this.A00;
                view4.getWindowVisibleDisplayFrame(rect2);
                int height2 = view4.getRootView().getHeight();
                int i = height2 - rect2.bottom;
                FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A01;
                boolean z = friendStatusViewerDelegate.A0h;
                boolean zA0p2 = 002.A0p((i > (((double) height2) * 0.15d) ? 1 : (i == (((double) height2) * 0.15d) ? 0 : -1)));
                friendStatusViewerDelegate.A0h = zA0p2;
                if (z && !zA0p2 && (statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L) != null) {
                    View view5 = ((Fragment) statusViewerBottomSheetFragment).mView;
                    Object parent = view5 != null ? view5.getParent() : null;
                    if ((parent instanceof View) && (view = (View) parent) != null && (r0 = 0OO.A00(view)) != null && (r1 = r0.A00.A0E(519)) != null) {
                        int i2 = r1.A03;
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        if (Math.max(i2 - iArr[1], 0) != view.getPaddingTop()) {
                            view.requestApplyInsets();
                        }
                    }
                }
                LithoView lithoView3 = friendStatusViewerDelegate.A09;
                if (lithoView3 != null) {
                    lithoView3.setVisibility((friendStatusViewerDelegate.A0h && friendStatusViewerDelegate.A0d) ? 0 : 8);
                }
                if (friendStatusViewerDelegate.A0h && friendStatusViewerDelegate.A00 <= 0.0f) {
                    LithoView lithoView4 = friendStatusViewerDelegate.A07;
                    friendStatusViewerDelegate.A00 = lithoView4 != null ? AbstractC1600L6t.A03(lithoView4) : 0.0f;
                }
                if (!friendStatusViewerDelegate.A0h) {
                    friendStatusViewerDelegate.A00 = 0.0f;
                }
                2OW r2 = AbstractC1602L6v.A0m();
                FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
                if (fbUserSession == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                if (!r2.A08(fbUserSession) || !18k.A1Y(1B2.A06(), 72342522170649952L) || (lithoView = friendStatusViewerDelegate.A07) == null || (lithoView2 = friendStatusViewerDelegate.A09) == null) {
                    return;
                }
                if (lithoView2.getVisibility() != 0 || friendStatusViewerDelegate.A00 <= 0.0f) {
                    fA03 = 1.0f;
                } else {
                    float fA04 = AbstractC1600L6t.A03(lithoView);
                    if (fA04 <= 0.0f || friendStatusViewerDelegate.A00 <= fA04) {
                        fA03 = 1.0f;
                    } else {
                        fA03 = 1Zw.A03((fA04 - (AbstractC1602L6v.A02(lithoView) * 8.0f)) / friendStatusViewerDelegate.A00, 0.6f, 1.0f);
                    }
                }
                if (csz.A17(friendStatusViewerDelegate.A0R, fA03)) {
                    return;
                }
                lithoView.A11(FriendStatusViewerDelegate.A02(friendStatusViewerDelegate, fA03));
                return;
        }
    }
}
