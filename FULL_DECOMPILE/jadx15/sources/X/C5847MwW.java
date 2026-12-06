package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MwW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5847MwW implements Ho9 {
    public String A00;
    public final /* synthetic */ Note A01;
    public final /* synthetic */ FriendStatusViewerDelegate A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C5847MwW(Note note, FriendStatusViewerDelegate friendStatusViewerDelegate, boolean z, boolean z2) {
        this.A02 = friendStatusViewerDelegate;
        this.A03 = z;
        this.A01 = note;
        this.A04 = z2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void AXx() throws 0S4 {
        FriendStatusViewerDelegate.A0E(this.A02);
    }

    public LifecycleOwner Boi() {
        MutableLiveData mutableLiveData;
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = this.A02.A0L;
        if (statusViewerBottomSheetFragment == null || (mutableLiveData = ((Fragment) statusViewerBottomSheetFragment).mViewLifecycleOwnerLiveData) == null) {
            return null;
        }
        return (LifecycleOwner) mutableLiveData.getValue();
    }

    public boolean EFM(int i) {
        return i == 13;
    }

    public void EWm(String str) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EhN(int i) throws 0S4 {
        View view;
        FriendStatusViewerDelegate friendStatusViewerDelegate = this.A02;
        FriendStatusViewerDelegate.A05(2lG.A0X, 2bM.A0A, 2bQ.A07, this.A01, friendStatusViewerDelegate);
        if (friendStatusViewerDelegate.A0g) {
            FriendStatusViewerDelegate.A0E(friendStatusViewerDelegate);
            return;
        }
        friendStatusViewerDelegate.A0g = true;
        LithoView lithoView = friendStatusViewerDelegate.A08;
        if (lithoView != null) {
            lithoView.clearFocus();
        }
        FriendStatusViewerDelegate.A0D(friendStatusViewerDelegate);
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment != null) {
            AbstractC1604L6x.A0r(statusViewerBottomSheetFragment);
        }
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = friendStatusViewerDelegate.A0L;
        View view2 = statusViewerBottomSheetFragment2 != null ? ((Fragment) statusViewerBottomSheetFragment2).mView : null;
        AbstractC1604L6x.A0o(view2 instanceof ViewGroup ? view2 : null, -1);
        AbstractC1604L6x.A0o(friendStatusViewerDelegate.A04, -1);
        LinearLayout linearLayout = friendStatusViewerDelegate.A04;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, i);
        }
        AbstractC1604L6x.A0o(friendStatusViewerDelegate.A03, -1);
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment3 = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment3 != null && (view = ((Fragment) statusViewerBottomSheetFragment3).mView) != null) {
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5448Mq3(friendStatusViewerDelegate, 4));
            } else {
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment4 = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment4 != null && statusViewerBottomSheetFragment4.A1s().A0G != 3) {
                    statusViewerBottomSheetFragment4.A1s().A0B(3);
                }
            }
        }
        FrameLayout frameLayout = friendStatusViewerDelegate.A03;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[PHI: r1
      0x0077: PHI (r1v1 android.view.ViewGroup) = (r1v0 android.view.ViewGroup), (r1v4 android.view.ViewGroup) binds: [B:14:0x003e, B:23:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    public void EzE(View view, C2486Lcu c2486Lcu, String str) throws 0S4 {
        View view2;
        FriendStatusViewerDelegate friendStatusViewerDelegate = this.A02;
        C5075MgX c5075MgX = friendStatusViewerDelegate.A0H;
        Note note = this.A01;
        String strA10 = AbstractC1600L6t.A10(note);
        if (!c5075MgX.A00(strA10)) {
            190.A03(98874);
            if (friendStatusViewerDelegate.A05 == null) {
                AbstractC1600L6t.A1D();
                throw 0S4.createAndThrow();
            }
            if (18k.A1Y(1B2.A06(), 72342522188606990L)) {
                return;
            }
        }
        if (!FriendStatusViewerDelegate.A0K(friendStatusViewerDelegate)) {
            ViewGroup viewGroup = friendStatusViewerDelegate.A0C;
            if (viewGroup == null) {
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
                ViewParent parent = null;
                if (statusViewerBottomSheetFragment != null && (view2 = ((Fragment) statusViewerBottomSheetFragment).mView) != null) {
                    parent = view2.getParent();
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    AbstractC4494MRu.A00(view, viewGroup, str);
                }
            } else {
                AbstractC4494MRu.A00(view, viewGroup, str);
            }
        }
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = friendStatusViewerDelegate.A0L;
        if (statusViewerBottomSheetFragment2 != null) {
            Context contextRequireContext = statusViewerBottomSheetFragment2.requireContext();
            boolean zA00 = note.A0D.A00(0);
            boolean zA0K = FriendStatusViewerDelegate.A0K(friendStatusViewerDelegate);
            if (zA00 || !zA0K) {
                FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
                if (fbUserSession == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                AbstractC4497MRx.A00(contextRequireContext, fbUserSession, note, FriendStatusViewerDelegate.A01(friendStatusViewerDelegate), str, strA10, zA00, true);
                if (zA0K) {
                    FriendStatusViewerDelegate.A08(note, null, friendStatusViewerDelegate, new C5847MwW(note, friendStatusViewerDelegate, false, false), str, "unknown");
                }
            } else {
                FriendStatusViewerDelegate.A08(note, null, friendStatusViewerDelegate, new C5847MwW(note, friendStatusViewerDelegate, false, false), str, "unknown");
            }
        }
        Function1 function1 = friendStatusViewerDelegate.A0b;
        if (function1 != null) {
            function1.invoke(str);
        }
        FriendStatusViewerDelegate.A06(2lG.A1b, 2bM.A0A, 2bQ.A07, note, friendStatusViewerDelegate, null, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void F0t() throws 0S4 {
        FriendStatusViewerDelegate friendStatusViewerDelegate = this.A02;
        4ax r0 = friendStatusViewerDelegate.A0E;
        if (r0 == null) {
            AbstractC1600L6t.A1C();
        } else {
            this.A00 = r0.A01;
            if (!this.A04) {
                return;
            }
            2OW r1 = AbstractC1602L6v.A0m();
            FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
            if (fbUserSession != null) {
                if (r1.A08(fbUserSession) && 18k.A1Y(1B2.A06(), 72342522182381003L)) {
                    friendStatusViewerDelegate.A0e = true;
                    FriendStatusViewerDelegate.A0H(friendStatusViewerDelegate, 0Rv.A00);
                    return;
                }
                return;
            }
            AbstractC1600L6t.A1D();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void F0u(int i) throws 0S4 {
        if (i == 13) {
            FriendStatusViewerDelegate friendStatusViewerDelegate = this.A02;
            2bQ r3 = 2bQ.A0S;
            2lG r1 = 2lG.A1o;
            Boolean boolValueOf = Boolean.valueOf(this.A03);
            FriendStatusViewerDelegate.A06(r1, 2bM.A0A, r3, this.A01, friendStatusViewerDelegate, boolValueOf, this.A00);
        }
    }

    public void FBD() {
    }

    public void FBE() {
        LithoView lithoView = this.A02.A08;
        if (lithoView != null) {
            lithoView.A18(true);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void FBF() throws 0S4 {
        FriendStatusViewerDelegate friendStatusViewerDelegate = this.A02;
        if (friendStatusViewerDelegate.A0g) {
            FriendStatusViewerDelegate.A0E(friendStatusViewerDelegate);
        }
        H8a h8a = friendStatusViewerDelegate.A0O;
        if (h8a != null) {
            h8a.A02();
        }
    }

    public boolean FsP() {
        return this.A02.A0e;
    }
}
