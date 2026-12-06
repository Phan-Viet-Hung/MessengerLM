package com.facebook.widget.text.textwithentitiesview;

import X.001;
import X.05s;
import X.064;
import X.09E;
import X.0Jy;
import X.0sS;
import X.18v;
import X.1S7;
import X.1iF;
import X.37K;
import X.3EZ;
import X.4nZ;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1605L6y;
import X.AbstractC1698LAo;
import X.C3888M2b;
import X.C3890M2e;
import X.C3891M2f;
import X.C5071MgT;
import X.C5397Mnh;
import X.DPY;
import X.LG4;
import X.MN6;
import X.NCK;
import X.NSP;
import X.T5Q;
import X.T7y;
import X.U31;
import X.UBN;
import X.UOJ;
import X.YjD;
import X.ad8;
import X.csz;
import X.g9t;
import X.gA0;
import X.gA1;
import X.iM8;
import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.MovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class TextWithEntitiesView extends BetterTextView implements CallerContextable {
    public AbstractC1698LAo A00;
    public 0Jy A01;
    public 0Jy A02;
    public boolean A03;
    public int A04;
    public C3888M2b A05;
    public final int A06;
    public static final Comparator A08 = new NCK(14);
    public static final CallerContext A07 = CallerContext.A05(TextWithEntitiesView.class);

    public TextWithEntitiesView(Context context) {
        this(context, null, 0);
    }

    private void A00(Spannable spannable, int i, int i2) {
        spannable.setSpan(new ForegroundColorSpan(this.A04), i, i2, 18);
        int i3 = this.A06;
        if (i3 >= 0) {
            spannable.setSpan(AbstractC1600L6t.A0J(i3), i, i2, 18);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01() {
        C3888M2b c3888M2b = new C3888M2b(this);
        ((T7y) c3888M2b).A02 = true;
        ((T7y) c3888M2b).A00 = this;
        ((T7y) c3888M2b).A01 = 001.A0z();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((U31) c3888M2b).A00 = this;
        c3888M2b.A00 = this;
        T7y.A04 = -1;
        ((T7y) c3888M2b).A02 = false;
        this.A05 = c3888M2b;
        064.A0F(this, c3888M2b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A02(YjD yjD, NSP nsp) {
        MovementMethod t5q;
        3EZ r10 = (3EZ) yjD;
        ImmutableList cachedTreeList = r10.getCachedTreeList(-938283306, 37K.class, -378253412);
        if (cachedTreeList.isEmpty()) {
            setText(r10.A0T());
            t5q = null;
        } else {
            String strA0T = r10.A0T();
            SpannableString spannableStringValueOf = SpannableString.valueOf(strA0T);
            ArrayList<3EZ> arrayListA11 = 001.A11(cachedTreeList);
            Collections.sort(arrayListA11, A08);
            for (3EZ r2 : arrayListA11) {
                37K cachedNullableTree = r2.getCachedNullableTree(-1298275357, 37K.class, 2012351341);
                if (cachedNullableTree != null && cachedNullableTree.getTypeName() != null) {
                    try {
                        MN6 mn6A00 = UOJ.A00(strA0T, r2.getIntValue(-1019779949), r2.getIntValue(-1106363674));
                        int i = mn6A00.A01;
                        int i2 = i + mn6A00.A00;
                        C3890M2e c3890M2e = new C3890M2e();
                        c3890M2e.A01 = nsp;
                        c3890M2e.A00 = cachedNullableTree;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        spannableStringValueOf.setSpan(c3890M2e, i, i2, 18);
                        A00(spannableStringValueOf, i, i2);
                    } catch (UBN e) {
                        0sS.A0J("TextWithEntitiesView", e.getMessage(), e);
                    }
                }
            }
            setText(spannableStringValueOf);
            t5q = T5Q.A00;
            if (t5q == null) {
                t5q = new T5Q();
                T5Q.A00 = t5q;
            }
        }
        setMovementMethod(t5q);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ea A[PHI: r2
      0x00ea: PHI (r2v13 int) = (r2v12 int), (r2v14 int) binds: [B:32:0x00e2, B:34:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void A03(GraphQLTextWithEntities graphQLTextWithEntities, float f) {
        g9t g9tVarA0A;
        String strA0F;
        int i;
        String strA0F2 = graphQLTextWithEntities.A0F(3556653);
        if (1S7.A08(strA0F2)) {
            AbstractC1698LAo abstractC1698LAo = this.A00;
            if (abstractC1698LAo != null) {
                if (this == abstractC1698LAo.A01) {
                    abstractC1698LAo.A01 = null;
                }
                abstractC1698LAo.A01();
            }
            this.A00 = null;
            setText(strA0F2);
            return;
        }
        LG4 lg4 = new LG4(strA0F2);
        lg4.A03 = 001.A13();
        lg4.A02 = new C5397Mnh(lg4);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        DPY it = graphQLTextWithEntities.A0B(-938283306, gA1.class, 1048000913).iterator();
        while (it.hasNext()) {
            gA1 ga1 = (gA1) it.next();
            try {
                MN6 mn6A02 = AbstractC1605L6y.A02(graphQLTextWithEntities, ga1);
                GraphQLEntity graphQLEntityA0J = ga1.A0J();
                if (graphQLEntityA0J != null) {
                    String strA0F3 = graphQLEntityA0J.A0F(116079);
                    if (!Platform.stringIsNullOrEmpty(strA0F3)) {
                        int i2 = mn6A02.A01;
                        int i3 = i2 + mn6A02.A00;
                        lg4.setSpan(new C3891M2f(this, strA0F3), i2, i3, 18);
                        A00(lg4, i2, i3);
                        AbstractC1601L6u.A1G(lg4, getLinkTextColors().getDefaultColor(), i2, i3, 18);
                    }
                }
                int i4 = mn6A02.A01;
                A00(lg4, i4, mn6A02.A00 + i4);
            } catch (UBN e) {
                0sS.A0J("TextWithEntitiesView", e.getMessage(), e);
            }
        }
        T5Q t5q = T5Q.A00;
        if (t5q == null) {
            t5q = new T5Q();
            T5Q.A00 = t5q;
        }
        setMovementMethod(t5q);
        DPY it2 = graphQLTextWithEntities.A0B(-288113398, gA0.class, -1165848237).iterator();
        while (it2.hasNext()) {
            BaseModelWithTree baseModelWithTree = (BaseModelWithTree) it2.next();
            try {
                MN6 mn6A03 = AbstractC1605L6y.A02(graphQLTextWithEntities, baseModelWithTree);
                int i5 = mn6A03.A01;
                int i6 = i5 + mn6A03.A00;
                int iOrdinal = baseModelWithTree.A0D(728566923, ad8.A03).ordinal();
                int i7 = 1;
                if (iOrdinal != 2) {
                    i7 = 2;
                    i = iOrdinal == 15 ? i7 : 0;
                }
                lg4.setSpan(AbstractC1600L6t.A0J(i), i5, i6, 18);
            } catch (UBN e2) {
                0sS.A0J("TextWithEntitiesView", e2.getMessage(), e2);
            }
        }
        TreeSet<iM8> treeSet = new TreeSet(C5071MgT.A01);
        int i8 = (int) f;
        DPY it3 = graphQLTextWithEntities.A0B(703796794, gA0.class, -26176325).iterator();
        while (it3.hasNext()) {
            BaseModelWithTree baseModelWithTree2 = (BaseModelWithTree) it3.next();
            gA1 ga1A0A = baseModelWithTree2.A0A(gA1.class, -1473853826, 1413379967);
            if (ga1A0A != null && (g9tVarA0A = ga1A0A.A0A(g9t.class, 100313435, -1101815724)) != null && (strA0F = g9tVarA0A.A0F(116076)) != null) {
                try {
                    MN6 mn6A04 = AbstractC1605L6y.A02(graphQLTextWithEntities, baseModelWithTree2);
                    Uri uriA04 = 09E.A04(strA0F);
                    int iA06 = g9tVarA0A.A06(113126854);
                    int iA07 = g9tVarA0A.A06(-1221029593);
                    if (iA06 <= 0 || iA07 <= 0) {
                        iA06 = -1;
                    } else if (i8 != iA07) {
                        iA06 = (iA06 * i8) / iA07;
                    }
                    iM8 im8 = new iM8();
                    im8.A02 = uriA04;
                    im8.A03 = mn6A04;
                    im8.A01 = iA06;
                    im8.A00 = i8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    treeSet.add(im8);
                } catch (UBN e3) {
                    0sS.A0J("TextWithEntitiesView", e3.getMessage(), e3);
                }
            }
        }
        for (iM8 im9 : treeSet) {
            C5071MgT c5071MgT = (C5071MgT) this.A01.get();
            CallerContext callerContext = A07;
            csz.A0f(im9);
            c5071MgT.A00(im9.A02, callerContext, im9.A03, null, lg4, im9.A01, im9.A00);
        }
        setText(lg4);
        this.A00 = lg4;
        if (this.A03) {
            lg4.A02(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(1822698873);
        super.onAttachedToWindow();
        this.A03 = true;
        AbstractC1698LAo abstractC1698LAo = this.A00;
        if (abstractC1698LAo != null) {
            abstractC1698LAo.A02(this);
        }
        05s.A0C(-1453411180, iA06);
    }

    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-1016064172);
        this.A03 = false;
        AbstractC1698LAo abstractC1698LAo = this.A00;
        if (abstractC1698LAo != null) {
            if (this == abstractC1698LAo.A01) {
                abstractC1698LAo.A01 = null;
            }
            abstractC1698LAo.A01();
        }
        super.onDetachedFromWindow();
        05s.A0C(1063532413, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.A03 = true;
        AbstractC1698LAo abstractC1698LAo = this.A00;
        if (abstractC1698LAo != null) {
            abstractC1698LAo.A02(this);
        }
    }

    public void onStartTemporaryDetach() {
        this.A03 = false;
        AbstractC1698LAo abstractC1698LAo = this.A00;
        if (abstractC1698LAo != null) {
            if (this == abstractC1698LAo.A01) {
                abstractC1698LAo.A01 = null;
            }
            abstractC1698LAo.A01();
        }
        super.onStartTemporaryDetach();
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        csz.A0n(charSequence);
        super.onTextChanged(charSequence, i, i2, i3);
        AbstractC1698LAo abstractC1698LAo = this.A00;
        if (abstractC1698LAo != null) {
            if (this == abstractC1698LAo.A01) {
                abstractC1698LAo.A01 = null;
            }
            abstractC1698LAo.A01();
        }
        this.A00 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = 05s.A05(1628336431);
        if (this.A05 != null) {
            if (getLayout() == null) {
                05s.A0B(92433979, iA05);
                return false;
            }
            if (4nZ.A00(getContext()) && motionEvent.getAction() != 1) {
                this.A05.A03();
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        05s.A0B(-599668142, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        C3888M2b c3888M2b = this.A05;
        if (c3888M2b == null || i != 16) {
            return super/*android.view.View*/.performAccessibilityAction(i, bundle);
        }
        c3888M2b.A03();
        return true;
    }

    public TextWithEntitiesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextWithEntitiesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        csz.A0q(context, 0);
        this.A02 = 18v.A00(4);
        this.A01 = 18v.A00(131402);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, 1iF.A26);
        typedArrayObtainStyledAttributes.getColor(2, getCurrentTextColor());
        this.A04 = typedArrayObtainStyledAttributes.getColor(0, MaterialYouTheme.getColor(getContext(), 2132345082));
        this.A06 = typedArrayObtainStyledAttributes.getInt(1, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
