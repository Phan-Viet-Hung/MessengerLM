package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.AIBotOnSwipeDownFromNullState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.resources.ui.FbProgressBar;
import com.facebook.xapp.messaging.aibot.logging.events.OnNullStateVisible;
import com.facebook.xapp.messaging.aibot.logging.events.OnSwipeDownFromAiNullState;
import com.facebook.xapp.messaging.aibot.logging.events.OnSwipeUpToAiNullState;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCA extends FrameLayout implements DZi {
    public int A00;
    public int A01;
    public int A02;
    public ViewGroup A03;
    public ViewPropertyAnimator A04;
    public ViewPropertyAnimator A05;
    public 08e A06;
    public 08P A07;
    public NestedScrollView A08;
    public RecyclerView A09;
    public FbUserSession A0A;
    public MYU A0B;
    public BPS A0C;
    public 0V3 A0D;
    public 02y A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public double A0L;
    public int A0M;
    public boolean A0N;
    public boolean A0O;

    public static final float A00(LCA lca) {
        float f = ((float) (lca.A0C.A09.A00 / ((double) (lca.A01 - lca.A00)))) * 100.0f;
        if (f > 100.0f) {
            return 100.0f;
        }
        return f;
    }

    public static final void A01(LCA lca) {
        LCZ lcz;
        MYU myu = lca.A0B;
        if (myu != null) {
            boolean z = lca.A0I;
            boolean z2 = !lca.A0H;
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator = myu.A03;
            AiBotThreadNullStateCreator.A06(aiBotThreadNullStateCreator, z);
            if (z2 && myu.A00 != z) {
                myu.A00 = z;
                ((1dT) 18k.A0n(aiBotThreadNullStateCreator.A0F)).A08((Activity) null, aiBotThreadNullStateCreator.A04, (String) null, !z ? 4HV.A00(223) : Fv2.A00(348), (String) null, (java.util.Map) null);
                C1731LCa c1731LCa = aiBotThreadNullStateCreator.A0O;
                if (z) {
                    if (c1731LCa != null) {
                        float f = NestedScrollView.A0T;
                        if (c1731LCa.A0B) {
                            C1731LCa.A05(c1731LCa, 0L);
                            C1731LCa.A04(c1731LCa, 0L);
                        }
                    }
                    C1731LCa c1731LCa2 = aiBotThreadNullStateCreator.A0O;
                    if (c1731LCa2 != null) {
                        c1731LCa2.A0C = true;
                    }
                    LCZ lcz2 = aiBotThreadNullStateCreator.A0N;
                    if (lcz2 != null) {
                        lcz2.A0I = true;
                    }
                } else if (c1731LCa != null) {
                    c1731LCa.A0P();
                }
            }
            boolean zA0A = AiBotThreadNullStateCreator.A0A(aiBotThreadNullStateCreator);
            if (z) {
                if (zA0A && aiBotThreadNullStateCreator.A0e) {
                    aiBotThreadNullStateCreator.A0e = false;
                    AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator).A06 = 0Rv.A0C;
                    Xfe xfeA01 = AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator);
                    xfeA01.A05 = 0Rv.A00;
                    AoM aoMA02 = AoL.A02(xfeA01.A01);
                    Xfe.A04(xfeA01, aoMA02, 18j.A00(480));
                    aoMA02.A03();
                    AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator).A07();
                    AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator).A0A();
                }
                if (!aiBotThreadNullStateCreator.A0a.isEmpty()) {
                    aiBotThreadNullStateCreator.A0R.AmZ(new QuickReplyImpressionLoggingEvent((String) null, aiBotThreadNullStateCreator.A0a, false, true));
                }
            } else {
                if (zA0A && !aiBotThreadNullStateCreator.A0e) {
                    aiBotThreadNullStateCreator.A0e = true;
                    AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator).A06 = 0Rv.A0C;
                    AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator).A06();
                    AiBotThreadNullStateCreator.A01(aiBotThreadNullStateCreator).A08();
                }
                aiBotThreadNullStateCreator.A0T.FOQ(OnSwipeDownFromAiNullState.A00);
                ThreadKey threadKey = aiBotThreadNullStateCreator.A0L;
                csz.A0n(threadKey);
                AIBotOnSwipeDownFromNullState aIBotOnSwipeDownFromNullState = new AIBotOnSwipeDownFromNullState(18l.A03(threadKey));
                aIBotOnSwipeDownFromNullState.A00 = threadKey;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2LR.A02((51U) null, aIBotOnSwipeDownFromNullState);
            }
            if (z2 && (lcz = aiBotThreadNullStateCreator.A0N) != null && !z && lcz.A0F) {
                lcz.A06.A02(0, 0);
                lcz.A0F = false;
            }
            LCA lca2 = ((AlP) aiBotThreadNullStateCreator).A01;
            View childAt = lca2 != null ? lca2.getChildAt(0) : null;
            LCA lca3 = ((AlP) aiBotThreadNullStateCreator).A01;
            if (lca3 != null) {
                lca3.removeView(childAt);
            }
            LCA lca4 = ((AlP) aiBotThreadNullStateCreator).A01;
            if (lca4 != null) {
                lca4.addView(childAt);
            }
        }
    }

    public static final void A02(LCA lca) {
        ViewGroup viewGroup = lca.A03;
        if (viewGroup != null) {
            if (lca.A0H) {
                lca.A0H = false;
                A01(lca);
            }
            lca.A0O = lca.A0I;
            BgH.A00(viewGroup);
        }
    }

    public static final void A03(LCA lca, int i) {
        FbProgressBar fbProgressBar;
        FbProgressBar fbProgressBar2;
        if (lca.A0M != i) {
            lca.A0M = i;
            if (i >= 100) {
                lca.performHapticFeedback(3);
            }
            MYU myu = lca.A0B;
            if (myu == null || lca.A0O) {
                return;
            }
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator = myu.A03;
            C1731LCa c1731LCa = aiBotThreadNullStateCreator.A0O;
            if (c1731LCa != null && (fbProgressBar2 = c1731LCa.A0P) != null && !c1731LCa.A0C) {
                fbProgressBar2.setVisibility(i <= 0 ? 8 : 0);
                fbProgressBar2.setProgress(i);
            }
            LCZ lcz = aiBotThreadNullStateCreator.A0N;
            if (lcz == null || (fbProgressBar = lcz.A0B) == null || lcz.A0I) {
                return;
            }
            fbProgressBar.setVisibility(i <= 0 ? 8 : 0);
            fbProgressBar.setProgress(i);
        }
    }

    public static final void A04(LCA lca, 02y r2) {
        if (csz.areEqual(lca.A0E, r2)) {
            return;
        }
        lca.A0E = r2;
        MYU myu = lca.A0B;
        if (myu != null) {
            ((Number) r2.first).floatValue();
            float fA02 = 18k.A02(r2.second);
            C1731LCa c1731LCa = myu.A03.A0O;
            if (c1731LCa != null) {
                ImageView imageView = c1731LCa.A0K;
                imageView.clearAnimation();
                float fMax = Math.max((fA02 * 1.0f) / 100.0f, 0.2f);
                imageView.setScaleX(fMax);
                imageView.setScaleY(fMax);
            }
        }
    }

    public static final void A05(LCA lca, boolean z, boolean z2) {
        if (z2) {
            double d = z ? lca.A01 - lca.A00 : 0;
            BPS bps = lca.A0C;
            double d2 = bps.A09.A00;
            bps.A02(d);
            if (d2 == d || lca.A09 == null || z) {
                return;
            }
            lca.stopNestedScroll();
        }
    }

    public static final void A06(LCA lca, boolean z, boolean z2, boolean z3) {
        MYU myu;
        5mG r1;
        if (z3 || z != lca.A0I) {
            A05(lca, false, true);
            lca.A0I = z;
            A01(lca);
            lca.A0G = z;
            float f = 0.0f;
            float f2 = 100.0f;
            if (z) {
                f2 = 0.0f;
                f = 100.0f;
            }
            A04(lca, 02y.A00(Float.valueOf(f2), Float.valueOf(f)));
            A03(lca, (int) A00(lca));
            lca.A02 = !z ? 1 : 0;
            if (z && (myu = lca.A0B) != null && (r1 = myu.A02) != null) {
                r1.FOQ(OnNullStateVisible.A00);
            }
            lca.A07(z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    private final void A07(boolean z) {
        NestedScrollView nestedScrollView;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator viewPropertyAnimator;
        ViewPropertyAnimator viewPropertyAnimator2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY3;
        LinearLayoutManager linearLayoutManager;
        3DA r0;
        int itemCount;
        if (this.A0H != z) {
            this.A0H = z;
            A01(this);
        }
        ViewGroup viewGroup = this.A03;
        if (viewGroup == null || (nestedScrollView = this.A08) == null) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.A05;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator4 = this.A04;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.cancel();
        }
        if (!z) {
            if (this.A0I) {
                nestedScrollView.setAlpha(1.0f);
                nestedScrollView.setTranslationY(0.0f);
                viewGroup.setTranslationY(AbstractC1600L6t.A03(this) * (-1.0f));
            } else {
                viewGroup.setTranslationY(0.0f);
                nestedScrollView.setTranslationY(AbstractC1600L6t.A03(this));
            }
            A02(this);
            return;
        }
        this.A05 = viewGroup.animate().setDuration(500L);
        this.A04 = nestedScrollView.animate().setDuration(500L);
        if (!this.A0I) {
            ViewPropertyAnimator viewPropertyAnimator5 = this.A05;
            if (viewPropertyAnimator5 != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimator5.translationY(0.0f)) != null) {
                viewPropertyAnimatorTranslationY2.start();
            }
            ViewPropertyAnimator viewPropertyAnimator6 = this.A04;
            if (viewPropertyAnimator6 != null) {
                viewPropertyAnimatorTranslationY = viewPropertyAnimator6.translationY(AbstractC1600L6t.A03(this));
                if (viewPropertyAnimatorTranslationY != null) {
                    viewPropertyAnimatorTranslationY.start();
                }
            }
        } else if (this.A0K) {
            nestedScrollView.setAlpha(1.0f);
            viewPropertyAnimator = this.A05;
            if (viewPropertyAnimator != null && (viewPropertyAnimatorTranslationY3 = viewPropertyAnimator.translationY(AbstractC1600L6t.A03(this) * (-1.0f))) != null) {
                viewPropertyAnimatorTranslationY3.start();
            }
            viewPropertyAnimator2 = this.A04;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimatorTranslationY = viewPropertyAnimator2.translationY(0.0f);
                if (viewPropertyAnimatorTranslationY != null) {
                    viewPropertyAnimatorTranslationY.start();
                }
            }
        } else {
            RecyclerView recyclerView = this.A09;
            if (recyclerView != null) {
                LinearLayoutManager linearLayoutManager2 = recyclerView.A0J;
                if ((linearLayoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = linearLayoutManager2) != null && (r0 = recyclerView.A0G) != null && (itemCount = r0.getItemCount()) != 0 && linearLayoutManager.A25() < itemCount - 1) {
                    nestedScrollView.setAlpha(1.0f);
                    viewPropertyAnimator = this.A05;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimatorTranslationY3.start();
                    }
                    viewPropertyAnimator2 = this.A04;
                    if (viewPropertyAnimator2 != null) {
                        viewPropertyAnimatorTranslationY = viewPropertyAnimator2.translationY(0.0f);
                        if (viewPropertyAnimatorTranslationY != null) {
                            viewPropertyAnimatorTranslationY.start();
                        }
                    }
                }
            }
            nestedScrollView.setAlpha(0.0f);
            ViewPropertyAnimator viewPropertyAnimator7 = this.A04;
            if (viewPropertyAnimator7 != null) {
                viewPropertyAnimatorTranslationY = viewPropertyAnimator7.alpha(1.0f);
                if (viewPropertyAnimatorTranslationY != null) {
                    viewPropertyAnimatorTranslationY.start();
                }
            }
        }
        nestedScrollView.postDelayed(new N8Z(this), 500L);
    }

    public void F6s(BPS bps) {
    }

    public void F6u(BPS bps) {
    }

    public void F6x(BPS bps) {
        ViewGroup viewGroup;
        csz.A0q(bps, 0);
        if (this.A0H || (viewGroup = this.A03) == null) {
            return;
        }
        float f = (float) bps.A09.A00;
        float f2 = -f;
        if (this.A02 == 0) {
            f2 = f;
        }
        if (this.A0I) {
            viewGroup.setTranslationY(f2 - AbstractC1600L6t.A03(this));
            NestedScrollView nestedScrollView = this.A08;
            if (nestedScrollView != null) {
                nestedScrollView.setTranslationY(f2);
            }
        } else {
            viewGroup.setTranslationY(f2);
            NestedScrollView nestedScrollView2 = this.A08;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setTranslationY(AbstractC1600L6t.A03(this) + f2);
            }
        }
        invalidate(0, 0, getWidth(), (int) f);
        BgH.A00(viewGroup);
        NestedScrollView nestedScrollView3 = this.A08;
        if (nestedScrollView3 != null) {
            BgH.A00(nestedScrollView3);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        csz.A0n(view);
        super.addView(view, i, layoutParams);
        if (getChildCount() > 2) {
            throw 001.A0Q("Only two child view is allowed");
        }
        if (this.A08 == null && (view instanceof NestedScrollView)) {
            this.A08 = (NestedScrollView) view;
            view.setOnTouchListener(new ViewOnTouchListenerC5454Mq9(view, this, 1));
        } else if ((view instanceof ViewGroup) && this.A03 == null) {
            this.A03 = (ViewGroup) view;
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.A06.A05(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.A06.A04(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.A06.A07(iArr, iArr2, i, i2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return 08e.A01(this.A06, iArr, (int[]) null, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        08P r0 = this.A07;
        return r0.A01 | r0.A00;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.A06.A01 != null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.A06.A02;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        MYU myu;
        5mG r1;
        int iA06 = 05s.A06(1478476179);
        super.onAttachedToWindow();
        this.A0C.A0D.add(this);
        if (this.A0I && (myu = this.A0B) != null && (r1 = myu.A02) != null) {
            r1.FOQ(OnNullStateVisible.A00);
        }
        05s.A0C(1955808663, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-1220076046);
        super.onDetachedFromWindow();
        this.A0C.A0D.remove(this);
        05s.A0C(-1573562648, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        csz.A0n(motionEvent);
        MYU myu = this.A0B;
        if (myu != null && (threadViewAiBotParamsMetadata = myu.A01) != null && threadViewAiBotParamsMetadata.A0t) {
            AbstractC1602L6v.A1D(this, true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return this.A06.A04(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        csz.A0g(iArr);
        if (this.A0G && !this.A0I) {
            iArr[0] = 0;
            iArr[1] = 0;
            return;
        }
        BPS bps = this.A0C;
        float f = (float) bps.A09.A00;
        int i3 = -i2;
        if (this.A02 == 0) {
            i3 = i2;
        }
        if (f > 0.0f && i3 > 0) {
            float fMax = Math.max(0.0f, f - i3);
            bps.A01(fMax);
            int i4 = (int) (f - fMax);
            if (this.A02 != 0) {
                i4 = -i4;
            }
            iArr[1] = i4;
        }
        dispatchNestedPreScroll(i, i2, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (!this.A0G || this.A0I) {
            BPS bps = this.A0C;
            float f = (float) bps.A09.A00;
            int i5 = -i4;
            if (this.A02 == 0) {
                i5 = i4;
            }
            if (!this.A0I ? !this.A0K : !this.A0J) {
                if (i5 < 0) {
                    return;
                }
            }
            float f2 = i5;
            float fSqrt = f - f2;
            float f3 = (this.A01 - this.A00) * 0.8f;
            if (fSqrt > f3) {
                fSqrt = f + (f - ((float) Math.sqrt(Math.max(0.0f, (f2 * f3) + (f * f)))));
            }
            float f4 = 0.0f < fSqrt ? fSqrt : 0.0f;
            bps.A01(f4);
            int i6 = (int) (f4 - f);
            if (this.A02 != 0) {
                i6 = -i6;
            }
            dispatchNestedScroll(i, i6, i3, i4 - i6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        csz.A0n(view);
        csz.A0o(view2);
        this.A0L = this.A0C.A09.A00;
        this.A07.A01 = i;
        startNestedScroll(2);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ViewGroup viewGroup = this.A03;
        if (viewGroup != null) {
            BgH.A00(viewGroup);
        }
        NestedScrollView nestedScrollView = this.A08;
        if (nestedScrollView != null) {
            BgH.A00(nestedScrollView);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(160006204);
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 > 0) {
            A07(false);
        }
        05s.A0C(-489720731, iA06);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        csz.A0q(view2, 1);
        if (this.A09 == null && (view2 instanceof 2qq)) {
            this.A09 = (RecyclerView) view2;
        }
        return (i & 2) != 0 && isEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:5:0x000b, B:7:0x0017, B:9:0x001d, B:11:0x0021, B:12:0x0023, B:21:0x003d, B:23:0x0042, B:25:0x0046, B:26:0x0049, B:28:0x0050, B:29:0x0052, B:31:0x0058, B:33:0x005c, B:35:0x0060, B:15:0x002e, B:36:0x0069), top: B:43:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0046 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:5:0x000b, B:7:0x0017, B:9:0x001d, B:11:0x0021, B:12:0x0023, B:21:0x003d, B:23:0x0042, B:25:0x0046, B:26:0x0049, B:28:0x0050, B:29:0x0052, B:31:0x0058, B:33:0x005c, B:35:0x0060, B:15:0x002e, B:36:0x0069), top: B:43:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0050 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:5:0x000b, B:7:0x0017, B:9:0x001d, B:11:0x0021, B:12:0x0023, B:21:0x003d, B:23:0x0042, B:25:0x0046, B:26:0x0049, B:28:0x0050, B:29:0x0052, B:31:0x0058, B:33:0x005c, B:35:0x0060, B:15:0x002e, B:36:0x0069), top: B:43:0x000b }] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        boolean z;
        RecyclerView recyclerView;
        boolean z2;
        MYU myu;
        csz.A0q(view, 0);
        if (this.A0N) {
            return;
        }
        boolean z3 = true;
        this.A0N = true;
        try {
            double d = this.A0L;
            BPS bps = this.A0C;
            double d2 = bps.A09.A00;
            if (d != d2 && bps.A05()) {
                boolean z4 = this.A0I ? this.A0J : this.A0K;
                if (d2 <= this.A01 - this.A00 || !z4) {
                    z3 = false;
                } else {
                    z = false;
                    if (d2 != 0.0d) {
                    }
                    A05(this, z3, z);
                    if (z3) {
                        recyclerView = this.A09;
                        if (recyclerView != null) {
                            recyclerView.stopNestedScroll();
                        }
                        z2 = this.A0I;
                        A06(this, this.A0F ? !z2 : true, true, false);
                        if (!z2 && this.A0I && (myu = this.A0B) != null) {
                            myu.A03.A0T.FOQ(OnSwipeUpToAiNullState.A00);
                        }
                    }
                }
                z = true;
                A05(this, z3, z);
                if (z3) {
                    recyclerView = this.A09;
                    if (recyclerView != null) {
                        recyclerView.stopNestedScroll();
                    }
                    z2 = this.A0I;
                    A06(this, this.A0F ? !z2 : true, true, false);
                    if (!z2) {
                        myu.A03.A0T.FOQ(OnSwipeUpToAiNullState.A00);
                    }
                }
            }
            this.A07.A01 = 0;
            stopNestedScroll();
        } finally {
            this.A0N = false;
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.A06.A03(z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        int iWidth;
        int iHeight;
        0DO r1;
        int i2;
        Context contextA08 = 18l.A08(this);
        int i3 = Build.VERSION.SDK_INT;
        Object systemService = contextA08.getSystemService("window");
        if (i3 >= 30) {
            if (systemService == null) {
                throw 001.A0P();
            }
            WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
            csz.A0a(currentWindowMetrics);
            iWidth = currentWindowMetrics.getBounds().width();
            iHeight = currentWindowMetrics.getBounds().height();
        } else {
            if (systemService == null) {
                throw 001.A0P();
            }
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            defaultDisplay.getRealSize(new Point());
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i4 = point.x;
            int i5 = point.y;
            if (i4 > i5) {
                point.set(i5, i4);
            }
            iWidth = point.x;
            iHeight = point.y;
        }
        int i6 = new Point(iWidth, iHeight).y;
        0OP r2 = 0OO.A00(this);
        int i7 = 0;
        if (r2 != null && (r1 = r2.A00.A0E(8)) != null && (i2 = r1.A00) > 0 && i6 > 0 && i2 < i6) {
            i7 = (this.A01 * i2) / i6;
        }
        this.A00 = i7;
        return this.A06.A06(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.A06.A02(0);
    }
}
