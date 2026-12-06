package X;

import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mqe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnAttachStateChangeListenerC5485Mqe implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {
    public Lifecycle A00;
    public boolean A01;
    public final int A02;
    public final View A03;
    public final Function0 A04;
    public final Function0 A05;
    public final /* synthetic */ C4669MYr A06;

    public ViewOnAttachStateChangeListenerC5485Mqe(View view, C4669MYr c4669MYr, Function0 function0, Function0 function1, int i) {
        this.A06 = c4669MYr;
        this.A02 = i;
        this.A03 = view;
        this.A04 = function0;
        this.A05 = function1;
    }

    public static final void A00(ViewOnAttachStateChangeListenerC5485Mqe viewOnAttachStateChangeListenerC5485Mqe) {
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(viewOnAttachStateChangeListenerC5485Mqe.A03);
        Lifecycle lifecycle = null;
        Lifecycle lifecycle2 = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
        Lifecycle lifecycle3 = viewOnAttachStateChangeListenerC5485Mqe.A00;
        if (lifecycle2 != lifecycle3) {
            if (lifecycle3 != null) {
                lifecycle3.removeObserver(viewOnAttachStateChangeListenerC5485Mqe);
            }
            viewOnAttachStateChangeListenerC5485Mqe.A00 = null;
            if (lifecycle2 != null) {
                lifecycle2.addObserver(viewOnAttachStateChangeListenerC5485Mqe);
                lifecycle = lifecycle2;
            }
            viewOnAttachStateChangeListenerC5485Mqe.A00 = lifecycle;
        }
    }

    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    public void onPause(LifecycleOwner lifecycleOwner) {
        C4669MYr c4669MYr = this.A06;
        c4669MYr.A03 = null;
        C4669MYr.A00(c4669MYr);
    }

    public void onResume(LifecycleOwner lifecycleOwner) {
        C4669MYr c4669MYr = this.A06;
        if (c4669MYr.A03 == null) {
            C4669MYr.A00(c4669MYr);
        }
    }

    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        A00(this);
        C4669MYr c4669MYr = this.A06;
        if (c4669MYr.A03 == null) {
            C4669MYr.A00(c4669MYr);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Lifecycle lifecycle = this.A00;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        this.A00 = null;
        this.A01 = false;
        C4669MYr c4669MYr = this.A06;
        if (c4669MYr.A03 == null) {
            C4669MYr.A00(c4669MYr);
        }
    }
}
