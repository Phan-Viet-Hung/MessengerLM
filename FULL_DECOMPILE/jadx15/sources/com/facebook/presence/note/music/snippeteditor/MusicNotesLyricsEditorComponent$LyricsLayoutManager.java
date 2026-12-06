package com.facebook.presence.note.music.snippeteditor;

import X.002;
import X.18l;
import X.18m;
import X.1ki;
import X.1kx;
import X.2np;
import X.4FI;
import X.6C7;
import X.ANR;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC5180MiP;
import X.C4690MZx;
import X.csz;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MusicNotesLyricsEditorComponent$LyricsLayoutManager extends LinearLayoutManager implements 4FI {
    public int A00;
    public C4690MZx A01;
    public 2np A02;
    public MigColorScheme A03;
    public List A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;

    private final void A00() {
        float f = ((6C7) this).A00 / 2.0f;
        int iA0e = A0e();
        float f2 = Float.MAX_VALUE;
        View view = null;
        for (int i = 0; i < iA0e; i++) {
            View viewA0o = A0o(i);
            if (viewA0o != null) {
                float fA00 = ANR.A00((viewA0o.getTop() + viewA0o.getBottom()) / 2.0f, f);
                if (fA00 < f2) {
                    view = viewA0o;
                    f2 = fA00;
                }
            }
        }
        if (view != null) {
            int iA04 = 6C7.A04(view);
            2np r1 = this.A02;
            if (iA04 != AbstractC1602L6v.A0C(r1)) {
                int iA0C = AbstractC1602L6v.A0C(r1);
                Integer numValueOf = Integer.valueOf(iA04);
                r1.A03(numValueOf);
                if (iA0C != -1) {
                    AbstractC1600L6t.A0O(this.A04, iA0C).A00(Integer.valueOf(this.A03.Cyd()));
                    View viewA1j = A1j(iA0C);
                    if (viewA1j != null) {
                        ViewPropertyAnimator viewPropertyAnimatorScaleY = viewA1j.animate().scaleX(1.0f).scaleY(1.0f);
                        viewPropertyAnimatorScaleY.setDuration(150L);
                        viewPropertyAnimatorScaleY.setInterpolator(new DecelerateInterpolator());
                        viewPropertyAnimatorScaleY.start();
                    }
                }
                AbstractC1600L6t.A0O(this.A04, iA04).A00(Integer.valueOf(this.A03.C4J()));
                ViewPropertyAnimator viewPropertyAnimatorScaleY2 = view.animate().scaleX(1.1f).scaleY(1.1f);
                viewPropertyAnimatorScaleY2.setDuration(150L);
                viewPropertyAnimatorScaleY2.setInterpolator(new DecelerateInterpolator());
                viewPropertyAnimatorScaleY2.start();
                AbstractC5180MiP.A01(view, 3);
                this.A05.invoke(numValueOf);
            }
        }
    }

    public void A1H(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.A1I(this);
        }
    }

    public void A1Q(int i) {
        18l.A1V(002.A0n(i), this.A06);
        C4690MZx c4690MZx = this.A01;
        if (i != 0) {
            c4690MZx.A00.removeCallbacks(c4690MZx.A01);
        } else {
            c4690MZx.A00(Unit.INSTANCE);
        }
    }

    public void A1V(1ki r2, RecyclerView recyclerView) {
        A0q();
        List list = recyclerView.A0Q;
        if (list != null) {
            list.remove(this);
        }
    }

    public int A1b(1ki r2, 1kx r3, int i) {
        csz.A0o(r2);
        csz.A0f(r3);
        int iA1b = super.A1b(r2, r3, i);
        A00();
        return iA1b;
    }

    public void A1s(1ki r5, 1kx r6) {
        boolean zA1Q = 18m.A1Q(r5, r6);
        super.A1s(r5, r6);
        if (this.A07 || r6.A00() <= 0) {
            return;
        }
        this.A07 = zA1Q;
        View viewA0o = A0o(0);
        if (viewA0o != null) {
            Fbx(this.A00, (((6C7) this).A00 / 2) - (viewA0o.getHeight() / 2));
            super.A1s(r5, r6);
        }
    }

    public void A1t(1kx r1) {
        super.A1t(r1);
        A00();
    }

    public void ET4(View view) {
        csz.A0n(view);
        view.clearAnimation();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        int iA04 = 6C7.A04(view);
        List list = this.A04;
        if (iA04 < list.size()) {
            AbstractC1600L6t.A0O(list, iA04).A00(Integer.valueOf(this.A03.Cyd()));
        }
    }

    public void ET5(View view) {
    }
}
