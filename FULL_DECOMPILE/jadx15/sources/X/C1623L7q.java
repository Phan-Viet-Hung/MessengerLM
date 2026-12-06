package X;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L7q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1623L7q implements HnO {
    public boolean A00;
    public final 0MK A01;
    public final WeakReference A02;
    public final Function1 A03;
    public final fum A04;
    public final ViewTreeObserver.OnGlobalLayoutListener A05;

    public C1623L7q(View view, Function1 function1, fum fumVar) {
        csz.A0n(view);
        this.A03 = function1;
        this.A04 = fumVar;
        this.A02 = 18k.A10(view);
        this.A01 = new 1EC(view.getContext(), 98369);
        L7T l7t = new L7T(this);
        this.A05 = l7t;
        view.getViewTreeObserver().addOnGlobalLayoutListener(l7t);
    }

    public boolean E0E() {
        return this.A00;
    }

    public void destroy() {
        View view = (View) this.A02.get();
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.A05);
        }
    }
}
