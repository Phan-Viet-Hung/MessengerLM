package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M3x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC3907M3x extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "MetaAiBaseLauncherFragment";
    public Drawable A00;
    public final 0V3 A03 = MU0.A00(C6564NMm.A05(101));
    public final 0V3 A02 = C6563NMl.A02(this, 132);
    public final 0V3 A01 = C6563NMl.A02(this, 130);

    @Override // X.AbstractC1735LCe
    public boolean A0I() {
        AbstractC1734LCd abstractC1734LCd;
        if (!isAdded()) {
            return false;
        }
        Fragment fragmentA0X = getChildFragmentManager().A0X(2131430311);
        if (!(fragmentA0X instanceof AbstractC1734LCd) || (abstractC1734LCd = (AbstractC1734LCd) fragmentA0X) == null) {
            return false;
        }
        return abstractC1734LCd.A0B();
    }

    public final C6024MzY A0J() {
        NR8 nr8A0E = A0E();
        if (nr8A0E instanceof C6024MzY) {
            return (C6024MzY) nr8A0E;
        }
        return null;
    }

    public MEJ A0K() {
        0V3 r0;
        if (this instanceof M8X) {
            MEJ mej = ((M8X) this).A00;
            if (mej != null) {
                return mej;
            }
            csz.A0x("darkModeConfig");
            throw 0S4.createAndThrow();
        }
        if (this instanceof C4005M8c) {
            r0 = ((C4005M8c) this).A04;
        } else if (this instanceof C4007M8e) {
            r0 = ((C4007M8e) this).A09;
        } else if (this instanceof C3965M6j) {
            r0 = ((C3965M6j) this).A01;
        } else if (this instanceof C3969M6n) {
            r0 = ((C3969M6n) this).A09;
        } else if (this instanceof C3964M6i) {
            r0 = ((C3964M6i) this).A02;
        } else if (this instanceof C3968M6m) {
            r0 = ((C3968M6m) this).A0B;
        } else if (this instanceof C4006M8d) {
            r0 = ((C4006M8d) this).A07;
        } else if (this instanceof C4004M8b) {
            r0 = ((C4004M8b) this).A01;
        } else {
            r0 = this instanceof M8V ? ((M8V) this).A01 : this.A03;
        }
        return (MEJ) r0.getValue();
    }

    public final C5341Mml A0L() {
        return AbstractC1600L6t.A0p(this.A02);
    }

    public Integer A0M() {
        return ((this instanceof M8P) || (this instanceof C4014M8l) || (this instanceof M8R) || (this instanceof M8Q) || (this instanceof M8U) || (this instanceof M8Z) || (this instanceof M8T) || (this instanceof C4015M8m) || (this instanceof M8Y) || (this instanceof C4013M8k) || (this instanceof AbstractC4010M8h) || (this instanceof M8W) || (this instanceof M8V) || (this instanceof C4012M8j) || (this instanceof C4011M8i) || (this instanceof M8S)) ? 0Rv.A0C : 0Rv.A01;
    }

    public final void A0N(C5341Mml c5341Mml) {
        Integer numValueOf;
        C6024MzY c6024MzY;
        csz.A0n(c5341Mml);
        while (!AbstractC1601L6u.A1b(c5341Mml, (Yoq) this.A01.getValue())) {
        }
        MGY mgy = c5341Mml.A09;
        if (mgy != null) {
            requireContext();
            numValueOf = Integer.valueOf(AbstractC5296Mlq.A00(A0K(), mgy));
        } else {
            numValueOf = null;
        }
        Drawable drawableA08 = c5341Mml.A01;
        if (drawableA08 == null) {
            drawableA08 = numValueOf != null ? Fv3.A08(numValueOf.intValue()) : null;
        }
        if (csz.areEqual(this.A00, drawableA08)) {
            return;
        }
        this.A00 = drawableA08;
        NR8 nr8A0E = A0E();
        if ((nr8A0E instanceof C6024MzY) && (c6024MzY = (C6024MzY) nr8A0E) != null) {
            c6024MzY.Fga(drawableA08);
            return;
        }
        View view = ((Fragment) this).mView;
        if (view != null) {
            view.setBackground(drawableA08);
        }
    }

    public void A0O(Function0 function0) {
        C6024MzY c6024MzY;
        NR8 nr8A0E = A0E();
        if (!(nr8A0E instanceof C6024MzY) || (c6024MzY = (C6024MzY) nr8A0E) == null) {
            return;
        }
        c6024MzY.AXj(C6563NMl.A03(function0, 131));
    }

    public void A0P(Function1 function1) {
        C6024MzY c6024MzY;
        NR8 nr8A0E = A0E();
        if (!(nr8A0E instanceof C6024MzY) || (c6024MzY = (C6024MzY) nr8A0E) == null) {
            return;
        }
        c6024MzY.A01(function1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0Up {
        int i;
        int iA02 = 05s.A02(217303657);
        csz.A0q(layoutInflater, 0);
        int iIntValue = A0M().intValue();
        if (iIntValue == 0) {
            i = 2132804421;
        } else if (iIntValue == 1) {
            i = 2132804419;
        } else {
            if (iIntValue != 2) {
                0Up r1 = 18k.A1A();
                05s.A08(-1664159261, iA02);
                throw r1;
            }
            i = 2132804420;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        csz.A0a(viewInflate);
        05s.A08(636327958, iA02);
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        if (((C5341Mml) ((Yoq) this.A01.getValue()).getValue()).A0L) {
            ViewGroup viewGroup = (ViewGroup) view.requireViewById(2131430313);
            MEJ mejA0K = A0K();
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 133);
            csz.A0q(mejA0K, 1);
            Context contextRequireContext = requireContext();
            Context contextRequireContext2 = requireContext();
            InterfaceC6707NSb interfaceC6707NSbA0n = AbstractC1601L6u.A0n(this);
            NR8 nr8A0E = A0E();
            LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A02(contextRequireContext2, nr8A0E instanceof C6024MzY ? nr8A0E : null, interfaceC6707NSbA0n, c6563NMlA03), mejA0K);
            viewGroup.removeAllViews();
            viewGroup.addView((View) lithoViewA01, (ViewGroup.LayoutParams) AbstractC1602L6v.A0Q());
        }
    }
}
