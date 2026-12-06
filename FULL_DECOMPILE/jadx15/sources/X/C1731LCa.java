package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import com.facebook.fbui.drawable.custom.AppKfNetworkDrawable;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.resources.ui.FbProgressBar;
import com.facebook.resources.ui.FbTextView;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LCa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1731LCa extends NestedScrollView {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public LithoView A04;
    public C4654MYc A05;
    public NSH A06;
    public d8Z A07;
    public 5Jf A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public 4he A0F;
    public List A0G;
    public boolean A0H;
    public final View A0I;
    public final FrameLayout A0J;
    public final ImageView A0K;
    public final RecyclerView A0L;
    public final FbUserSession A0M;
    public final 19I A0N;
    public final C4707MaJ A0O;
    public final FbProgressBar A0P;
    public final FbTextView A0Q;
    public final 0V3 A0R;
    public final FrameLayout A0S;
    public final 19I A0T;
    public final C5994Mz1 A0U;
    public final C5523MrG A0V;
    public final FbTextView A0W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1731LCa(FbUserSession fbUserSession, Context context) {
        super(context, (AttributeSet) null, 0);
        boolean zA1Q = 18m.A1Q(context, fbUserSession);
        FrameLayout frameLayout = new FrameLayout(context);
        this.A0S = frameLayout;
        this.A0T = 19h.A00(98445);
        this.A01 = 3;
        this.A0D = zA1Q;
        this.A00 = 0.5f;
        this.A0G = QJa.A00;
        this.A03 = 10L;
        this.A0R = C1629L7w.A02(0Rv.A0C, this, 151);
        this.A0O = new C4707MaJ();
        this.A0V = new C5523MrG(this, zA1Q ? 1 : 0);
        this.A0M = fbUserSession;
        this.A0U = new C5994Mz1(this);
        this.A0N = Fv4.A0G();
        addView(frameLayout, AbstractC1602L6v.A0Q());
        View viewInflate = LayoutInflater.from(context).inflate(2132804664, (ViewGroup) this, false);
        csz.A0a(viewInflate);
        this.A0I = viewInflate;
        viewInflate.setAlpha(0.0f);
        frameLayout.addView(viewInflate);
        Resources resources = getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        this.A02 = ((float) displayMetrics.heightPixels) / displayMetrics.density > 780.0f ? 2 : 1;
        C5026Mfd c5026Mfd = new C5026Mfd(resources);
        View viewFindViewById = viewInflate.findViewById(2131428902);
        csz.A0a(viewFindViewById);
        ImageView imageView = (ImageView) viewFindViewById;
        this.A0K = imageView;
        imageView.setContentDescription(context.getString(2132029260));
        19I.A0H(this.A0N);
        if (18k.A1Y(1B2.A09(), 36316856199556404L)) {
            imageView.setImageDrawable(context.getDrawable(C5176MiH.A01.A00(fbUserSession, MCR.RingRegular)));
        } else {
            imageView.setImageResource(18k.A1Y(1B2.A06(), 72339996728234654L) ? 2132478493 : 2132478496);
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        csz.A0t(layoutParams, 4HV.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = c5026Mfd.A01;
        marginLayoutParams.topMargin = i;
        marginLayoutParams.bottomMargin = i;
        this.A0W = viewInflate.findViewById(2131427526);
        FbTextView fbTextViewFindViewById = viewInflate.findViewById(2131432313);
        csz.A0a(fbTextViewFindViewById);
        this.A0Q = fbTextViewFindViewById;
        this.A0P = viewInflate.findViewById(2131432058);
        View viewFindViewById2 = viewInflate.findViewById(2131432539);
        csz.A0a(viewFindViewById2);
        this.A0J = (FrameLayout) viewFindViewById2;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131432030);
        csz.A0a(recyclerViewFindViewById);
        this.A0L = recyclerViewFindViewById;
        ViewOnClickListenerC5443Mpy.A00(viewInflate, this, 15);
        viewInflate.setImportantForAccessibility(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(4he r6, C4654MYc c4654MYc, NSH nsh, C1731LCa c1731LCa, Integer num, float f, boolean z, boolean z2) {
        Context context;
        c1731LCa.A06 = nsh;
        c1731LCa.A0F = r6;
        c1731LCa.A05 = c4654MYc;
        c1731LCa.A0H = z;
        c1731LCa.A03 = 200L;
        c1731LCa.A00 = f;
        c1731LCa.A01 = 3;
        c1731LCa.A0E = 001.A1W(num, 0Rv.A0j);
        boolean zA01 = c1731LCa.A0O.A01();
        FbTextView fbTextView = c1731LCa.A0W;
        if (zA01) {
            if (fbTextView != null) {
                fbTextView.setVisibility(4);
            }
        } else if (fbTextView != null) {
            AbstractC4934Me4.A01(fbTextView, c1731LCa.A0M, 0Rv.A1G, 0Rv.A0f, false);
        }
        FbTextView fbTextView2 = c1731LCa.A0Q;
        FbUserSession fbUserSession = c1731LCa.A0M;
        AbstractC4934Me4.A01(fbTextView2, fbUserSession, 0Rv.A0C, 0Rv.A0d, true);
        if (c1731LCa.A0E) {
            context = c1731LCa.getContext();
            csz.A0a(context);
            1PS r3 = new 1PS(context, (1uG) null, (1Pk) null);
            09k r0 = 04s.A00(r3.A03.A01);
            r0.A03(false);
            04s r1 = r0.A00;
            20b r2 = new 20b(r3);
            r2.A01(r1);
            ComponentTree componentTreeA00 = r2.A00();
            LithoView lithoView = new LithoView(r3, (AttributeSet) null);
            lithoView.A13(componentTreeA00);
            lithoView.setVisibility(8);
            c1731LCa.A04 = lithoView;
            AbstractC1601L6u.A1K(c1731LCa.A0J, lithoView, -1);
        } else {
            RecyclerView recyclerView = c1731LCa.A0L;
            recyclerView.A1H((6C7) c1731LCa.A0R.getValue());
            C6616NOn c6616NOnA02 = C6616NOn.A02(nsh, c1731LCa, 83);
            c1731LCa.A0T.get();
            context = c1731LCa.getContext();
            csz.A0a(context);
            boolean zDwQ = 5W3.A00().DwQ();
            d8Z d8z = new d8Z();
            d8z.A00 = fbUserSession;
            d8z.A02 = c6616NOnA02;
            d8z.A03 = zDwQ;
            d8z.A05 = z2;
            d8z.A01 = 001.A0z();
            d8z.A04 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1731LCa.A07 = d8z;
            recyclerView.A1A(d8z);
        }
        19I.A0H(c1731LCa.A0N);
        if (18k.A1Y(1B2.A09(), 36316856199556404L)) {
            return;
        }
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72339996728234654L);
        csz.A0a(context);
        int i = zA1Y ? 2132478493 : 2132478496;
        C4608MWh c4608MWh = new C4608MWh(c1731LCa);
        c4654MYc.A01 = c4608MWh;
        Drawable drawable = c4654MYc.A00;
        if (drawable != null) {
            c4608MWh.A00.A0K.setImageDrawable(drawable);
            return;
        }
        AHY ahyAcV = 8fL.A01().AcV();
        Uri uriA04 = 09E.A04(((2kK) (MobileConfigUnsafeContext.A09(72339996728234654L) ? AbstractC4591MVq.A01 : AbstractC4591MVq.A00)).A00.A02);
        2Qr r4 = new 2Qr(2Qp.A0i);
        r4.A03(i);
        8fR r10 = 8fL.A03().A04(18l.A0A(context), Fv3.A0I(r4), 8f3.A03(uriA04, (java.util.Map) null), (Object) null);
        Vkt vktA01 = 8fL.A01();
        csz.A0t(ahyAcV, ANQ.A00(1));
        vktA01.Aoh((Rect) null, (ContextChain) null, (ViZ) null, ahyAcV, r10, c4654MYc.A02, CallerContext.A0A(Fv2.A00(161)));
    }

    public static final void A01(C1731LCa c1731LCa) {
        if (c1731LCa.A0B) {
            return;
        }
        A03(c1731LCa);
        View view = c1731LCa.A0I;
        view.clearAnimation();
        view.animate().alpha(1.0f).setDuration(250L).start();
        c1731LCa.A0B = true;
        c1731LCa.A0Q(c1731LCa.A0G);
        if (c1731LCa.A0B) {
            A05(c1731LCa, 300L);
            A04(c1731LCa, 300L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(C1731LCa c1731LCa) {
        LithoView lithoView = c1731LCa.A04;
        if (lithoView != null) {
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            FbUserSession fbUserSession = c1731LCa.A0M;
            List list = c1731LCa.A0G;
            c1731LCa.A0T.get();
            csz.A0a(c1731LCa.getContext());
            lithoView.A11(new FzR(fbUserSession, (1i4) null, (1zw) null, (AtO) null, (ThreadKey) null, FzY.A03, new FzQ((Float) null, (Integer) null, (Integer) null, AbstractC1600L6t.A0u(), (Integer) null, (Integer) null, (Integer) null, (Integer) null, 40.0f, 8.0f, 8.0f, 30.0f, 3.0f, 18.0f, 0.0f, MaterialYouTheme.DARK_080809, 0, 15, 8, 1, false, false, false, false, false), migColorSchemeA0H, 5W3.A00(), (HnA) null, (5zX) null, (6P6) null, (CharSequence) null, (Integer) null, (Integer) null, list, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, (Function0) null, C6614NOl.A03(c1731LCa, 162), (Function1) null, (Function1) null, false, false, false, false, false, false, false, false, false, false, false, false, false));
        }
    }

    public static final void A03(C1731LCa c1731LCa) {
        LithoView lithoView;
        int i = c1731LCa.A09 ? c1731LCa.A02 : c1731LCa.A01;
        if (c1731LCa.A0E) {
            c1731LCa.A0L.setVisibility(8);
            lithoView = c1731LCa.A04;
            if (lithoView == null) {
                return;
            }
        } else {
            if (i > 0) {
                HorizontalStaggeredLayoutManager horizontalStaggeredLayoutManager = (HorizontalStaggeredLayoutManager) c1731LCa.A0R.getValue();
                horizontalStaggeredLayoutManager.A02 = i;
                horizontalStaggeredLayoutManager.A0r();
                ((6C7) horizontalStaggeredLayoutManager).A0F = true;
            }
            lithoView = c1731LCa.A0L;
        }
        ((View) lithoView).setVisibility(i > 0 ? 0 : 8);
    }

    public static final void A04(C1731LCa c1731LCa, long j) {
        5zU r0;
        if (c1731LCa.A0E || c1731LCa.A0G.isEmpty() || c1731LCa.A0A) {
            return;
        }
        c1731LCa.A0A = true;
        5Jf r1 = c1731LCa.A08;
        1Gc r3 = null;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        NSH nsh = c1731LCa.A06;
        if (nsh != null && (r0 = AbstractC1600L6t.A16(((AlP) ((C5774MvK) nsh).A00).A09)) != null) {
            r3 = 1G9.A05(new NHU(c1731LCa, null, 1, j), r0);
        }
        c1731LCa.A08 = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A05(C1731LCa c1731LCa, long j) {
        5zU r0;
        NHU nhu;
        NSH nsh = c1731LCa.A06;
        if (nsh == null || ((AlP) ((C5774MvK) nsh).A00).A09.getValue() == null) {
            return;
        }
        ImageView imageView = c1731LCa.A0K;
        AbstractC1600L6t.A1O(imageView);
        imageView.setRotation(0.0f);
        Drawable drawable = c1731LCa.getContext().getDrawable(C5269Mkv.A01(0Rv.A0n));
        19I.A0H(c1731LCa.A0N);
        if (18k.A1Y(18k.A0Z(c1731LCa.A0M), 36316856199556404L)) {
            if (drawable instanceof AppKfNetworkDrawable) {
                drawable = ((2VB) drawable).A00;
            }
            if (!(drawable instanceof 4MY)) {
                return;
            }
            imageView.setImageDrawable(drawable);
            NSH nsh2 = c1731LCa.A06;
            if (nsh2 == null || (r0 = AbstractC1600L6t.A16(((AlP) ((C5774MvK) nsh2).A00).A09)) == null) {
                return;
            } else {
                nhu = new NHU(drawable, null, 2, j);
            }
        } else {
            C4654MYc c4654MYc = c1731LCa.A05;
            imageView.setImageDrawable(c4654MYc != null ? c4654MYc.A00 : null);
            C4654MYc c4654MYc2 = c1731LCa.A05;
            if (c4654MYc2 == null) {
                return;
            }
            NSH nsh3 = c1731LCa.A06;
            if (nsh3 == null || (r0 = AbstractC1600L6t.A16(((AlP) ((C5774MvK) nsh3).A00).A09)) == null) {
                throw 001.A0P();
            }
            nhu = new NHU(c4654MYc2, null, 0, j);
        }
        1G9.A07(nhu, r0);
    }

    public static final void A06(C1731LCa c1731LCa, boolean z) {
        5zU r1;
        boolean zA1Q = ANS.A1Q(c1731LCa.A09 ? 1 : 0, z ? 1 : 0);
        c1731LCa.A09 = z;
        if (c1731LCa.A0B) {
            if (zA1Q) {
                A03(c1731LCa);
            }
        } else {
            if (c1731LCa.A0H == z) {
                A01(c1731LCa);
                return;
            }
            NSH nsh = c1731LCa.A06;
            if (nsh == null || (r1 = AbstractC1600L6t.A16(((AlP) ((C5774MvK) nsh).A00).A09)) == null) {
                return;
            }
            L8I.A0T(c1731LCa, r1, 51);
        }
    }

    public final void A0P() {
        5TU r0;
        this.A0L.A0u();
        this.A0A = false;
        this.A08 = AbstractC1602L6v.A18(this.A08);
        C4654MYc c4654MYc = this.A05;
        if (c4654MYc != null && (r0 = c4654MYc.A00) != null) {
            r0.stop();
        }
        ImageView imageView = this.A0K;
        AbstractC1600L6t.A1O(imageView);
        imageView.setRotation(0.0f);
    }

    public final void A0Q(List list) {
        csz.A0n(list);
        this.A0G = list;
        if (this.A0E) {
            A02(this);
            return;
        }
        d8Z d8z = this.A07;
        if (d8z == null) {
            throw 001.A0Q("Adapter is not yet initialized! Call initialize() first.");
        }
        List list2 = d8z.A01;
        csz.A0n(list2);
        LDv lDv = new LDv();
        lDv.A01 = list2;
        lDv.A00 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2l6 r1 = 2l3.A00(lDv, true);
        list2.clear();
        list2.addAll(list);
        d8z.A04 = d8z.A04;
        r1.A02(d8z);
        A04(this, 0L);
    }

    public final void A0R(boolean z) {
        FbTextView fbTextView;
        FbProgressBar fbProgressBar = this.A0P;
        if (fbProgressBar == null || (fbTextView = this.A0W) == null) {
            return;
        }
        fbProgressBar.setVisibility(z ? 8 : 0);
        if (this.A0O.A01()) {
            fbTextView.setVisibility(4);
        } else {
            fbTextView.setVisibility(0);
            fbTextView.setText(z ? 2132038901 : 2132038902);
        }
    }

    public void onAttachedToWindow() {
        int iA06 = 05s.A06(1865936049);
        super.onAttachedToWindow();
        8C3.A02(this.A0U);
        RecyclerView recyclerView = this.A0L;
        recyclerView.A15.add(this.A0V);
        05s.A0C(1421685310, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-863581553);
        super/*android.view.ViewGroup*/.onDetachedFromWindow();
        this.A0L.A1J(this.A0V);
        8C3.A03(this.A0U);
        A0P();
        05s.A0C(-322440285, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = 05s.A06(1842229993);
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 <= 0) {
            i5 = -1648804547;
        } else {
            post(new NAM(this, i2));
            if (!this.A0B || Build.VERSION.SDK_INT < 30) {
                A06(this, false);
                i5 = 418714647;
            } else {
                i5 = 1436557873;
            }
        }
        05s.A0C(i5, iA06);
    }
}
