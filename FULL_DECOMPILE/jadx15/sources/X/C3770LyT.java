package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.ui.search.SearchEditText;
import com.facebook.widget.text.BetterEditTextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: X.LyT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3770LyT extends 1Nm {
    public static final int A0W;
    public static final Typeface A0X;
    public static final Typeface A0Y;
    public static final Layout.Alignment A0Z;
    public static final Layout.Alignment[] A0a = Layout.Alignment.values();
    public static final TextUtils.TruncateAt[] A0b = TextUtils.TruncateAt.values();

    @Comparable(type = 0)
    @Prop(resType = iHq.A03)
    public float A00;

    @Comparable(type = 0)
    @Prop(resType = iHq.A03)
    public float A01;

    @Comparable(type = 0)
    @Prop(resType = iHq.A03)
    public float A02;

    @Comparable(type = 0)
    @Prop(resType = iHq.A07)
    public float A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A06;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A07;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A08;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A09;

    @Comparable(type = 3)
    @Prop(resType = iHq.A08)
    public int A0A;

    @Comparable(type = 3)
    @Prop(resType = iHq.A08)
    public int A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A0C;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A0D;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A0E;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A0F;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ColorStateList A0G;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Typeface A0H;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A0I;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Layout.Alignment A0J;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TextUtils.TruncateAt A0K;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A0L;
    public 5nA A0M;
    public 1QV A0N;
    public 1QV A0O;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MWW A0P;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A0Q;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A0R;

    @Comparable(type = 3)
    @Prop(resType = iHq.A01)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0V;

    static {
        Typeface typeface = Typeface.DEFAULT;
        A0X = typeface;
        A0W = typeface.getStyle();
        A0Y = typeface;
        A0Z = Layout.Alignment.ALIGN_NORMAL;
    }

    public C3770LyT() {
        super("SearchEditText");
        this.A04 = 8388627;
        this.A06 = -3355444;
        this.A07 = 6;
        this.A08 = 1;
        this.A09 = -16777216;
        this.A0A = Integer.MAX_VALUE;
        this.A0B = Integer.MIN_VALUE;
        this.A0V = true;
        this.A0C = -7829368;
        this.A03 = 1.0f;
        this.A0J = A0Z;
        this.A0D = -16777216;
        this.A0E = 13;
        this.A0F = A0W;
        this.A0H = A0Y;
    }

    public static C2595LfS A04(1PS r3) {
        C3770LyT c3770LyT = new C3770LyT();
        C2595LfS c2595LfS = new C2595LfS(c3770LyT, r3, 0);
        c2595LfS.A01 = c3770LyT;
        c2595LfS.A00 = r3;
        return c2595LfS;
    }

    public static void A05(TextView textView, Enum r4, int i, int i2) {
        textView.setHintTextColor(i);
        int i3 = AbstractC4571MUw.A00[r4.ordinal()];
        if (i3 == i2) {
            textView.setTextAlignment(2);
            return;
        }
        int i4 = 3;
        if (i3 != 2) {
            if (i3 != 3) {
                return;
            } else {
                i4 = 4;
            }
        }
        textView.setTextAlignment(i4);
    }

    public static void A06(1PS r3, CharSequence charSequence) {
        if (r3.A01 != null) {
            r3.A0R(Fv6.A0I(charSequence, 0), C3770LyT.class, "updateState:SearchEditText.updateStoredTextValue");
        }
    }

    public static void A07(5nA r3, SearchEditText searchEditText, int i, boolean z) {
        searchEditText.setImeOptions(i);
        searchEditText.setSingleLine();
        searchEditText.A03 = z;
        searchEditText.setOnEditorActionListener(new C5467MqM(r3, searchEditText, i));
        ArrayList arrayList = new ArrayList(Arrays.asList(searchEditText.getFilters()));
        arrayList.add(new InputFilter.LengthFilter(Integer.MAX_VALUE));
        searchEditText.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
    }

    public static boolean A08(ColorStateList colorStateList, TextView textView, 1PS r7, int i) {
        Resources resourcesA04 = r7.A04();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, resourcesA04.getDisplayMetrics());
        textView.setPadding(iApplyDimension, (int) TypedValue.applyDimension(1, 10.0f, resourcesA04.getDisplayMetrics()), iApplyDimension, iApplyDimension);
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
            return true;
        }
        textView.setTextColor(i);
        return true;
    }

    public void A0p(1PS r27) {
        TextUtils.TruncateAt truncateAt = null;
        Float fValueOf = null;
        Integer numA0c = null;
        Integer numA0c2 = null;
        Boolean boolValueOf = null;
        String string = null;
        ColorStateList colorStateListA00 = null;
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        Integer numValueOf3 = null;
        Layout.Alignment alignment = null;
        Integer numA0c3 = null;
        Float fValueOf2 = null;
        Float fValueOf3 = null;
        Float fValueOf4 = null;
        Integer numValueOf4 = null;
        Integer numA0c4 = null;
        Integer numA0c5 = null;
        TypedArray typedArrayA05 = r27.A05(0, BtR.A02);
        int indexCount = typedArrayA05.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayA05.getIndex(i);
            if (index == 9) {
                string = typedArrayA05.getString(index);
            } else if (index == 2) {
                colorStateListA00 = 7vK.A00(r27.A0B, typedArrayA05, index);
            } else if (index == 0) {
                numValueOf3 = Integer.valueOf(typedArrayA05.getDimensionPixelSize(index, 0));
            } else if (index == 5) {
                int integer = typedArrayA05.getInteger(index, 0);
                if (integer > 0) {
                    truncateAt = A0b[integer - 1];
                }
            } else if (index == 25) {
                alignment = A0a[typedArrayA05.getInteger(index, 0)];
            } else if (index == 11) {
                numA0c = AbstractC1604L6x.A0c(typedArrayA05, index, -1);
            } else if (index == 10) {
                numA0c2 = AbstractC1604L6x.A0c(typedArrayA05, index, -1);
            } else if (index == 14) {
                boolValueOf = Boolean.valueOf(typedArrayA05.getBoolean(index, false));
            } else if (index == 4) {
                numValueOf = Integer.valueOf(typedArrayA05.getColor(index, 0));
            } else if (index == 3) {
                numValueOf2 = Integer.valueOf(typedArrayA05.getColor(index, 0));
            } else if (index == 1) {
                numA0c3 = AbstractC1604L6x.A0c(typedArrayA05, index, 0);
            } else if (index == 21) {
                fValueOf = Float.valueOf(typedArrayA05.getFloat(index, 0.0f));
            } else if (index == 17) {
                fValueOf3 = Float.valueOf(typedArrayA05.getFloat(index, 0.0f));
            } else if (index == 18) {
                fValueOf4 = Float.valueOf(typedArrayA05.getFloat(index, 0.0f));
            } else if (index == 19) {
                fValueOf2 = Float.valueOf(typedArrayA05.getFloat(index, 0.0f));
            } else if (index == 16) {
                numValueOf4 = Integer.valueOf(typedArrayA05.getColor(index, 0));
            } else if (index == 6) {
                numA0c4 = AbstractC1604L6x.A0c(typedArrayA05, index, 0);
            } else if (index == 22) {
                numA0c5 = AbstractC1604L6x.A0c(typedArrayA05, index, 1);
            }
        }
        typedArrayA05.recycle();
        if (truncateAt != null) {
            this.A0K = truncateAt;
        }
        if (fValueOf != null) {
            this.A03 = fValueOf.floatValue();
        }
        if (numA0c != null) {
            this.A0B = numA0c.intValue();
        }
        if (numA0c2 != null) {
            this.A0A = numA0c2.intValue();
        }
        if (boolValueOf != null) {
            this.A0S = boolValueOf.booleanValue();
        }
        if (string != null) {
            this.A0R = string;
        }
        if (colorStateListA00 != null) {
            this.A0G = colorStateListA00;
        }
        if (numValueOf != null) {
            this.A09 = numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            this.A05 = numValueOf2.intValue();
        }
        if (numValueOf3 != null) {
            this.A0E = numValueOf3.intValue();
        }
        if (alignment != null) {
            this.A0J = alignment;
        }
        if (numA0c3 != null) {
            this.A0F = numA0c3.intValue();
        }
        if (fValueOf2 != null) {
            this.A02 = fValueOf2.floatValue();
        }
        if (fValueOf3 != null) {
            this.A00 = fValueOf3.floatValue();
        }
        if (fValueOf4 != null) {
            this.A01 = fValueOf4.floatValue();
        }
        if (numValueOf4 != null) {
            this.A0C = numValueOf4.intValue();
        }
        if (numA0c4 != null) {
            this.A04 = numA0c4.intValue();
        }
        if (numA0c5 != null) {
            this.A08 = numA0c5.intValue();
        }
    }

    public void A0q(1PS r36, 1OT r37, 1Oh r38, 1Nv r39, int i, int i2) {
        C3791Lyo c3791Lyo = (C3791Lyo) Fv5.A0J(r36);
        CharSequence charSequence = this.A0R;
        CharSequence charSequence2 = this.A0Q;
        TextUtils.TruncateAt truncateAt = this.A0K;
        int i3 = this.A0B;
        int i4 = this.A0A;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i5 = this.A0C;
        boolean z = this.A0S;
        int i6 = this.A0D;
        ColorStateList colorStateList = this.A0G;
        int i7 = this.A06;
        int i8 = this.A09;
        int i9 = this.A05;
        int i10 = this.A0E;
        float f4 = this.A03;
        int i11 = this.A0F;
        Typeface typeface = this.A0H;
        Layout.Alignment alignment = this.A0J;
        int i12 = this.A04;
        Drawable drawableMutate = this.A0I;
        int i13 = this.A08;
        boolean z2 = this.A0T;
        boolean z3 = this.A0U;
        int i14 = this.A07;
        5nA r5 = this.A0L;
        boolean z4 = this.A0V;
        CharSequence charSequence3 = c3791Lyo.A00;
        SearchEditText searchEditText = new SearchEditText(r36.A0B);
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = charSequence3;
        }
        searchEditText.setText(charSequence);
        searchEditText.setHint(charSequence2);
        searchEditText.setEllipsize(truncateAt);
        searchEditText.setMinLines(i3);
        searchEditText.setMaxLines(i4);
        searchEditText.setShadowLayer(f, f2, f3, i5);
        searchEditText.setSingleLine(z);
        searchEditText.setLinkTextColor(i8);
        searchEditText.setHighlightColor(i9);
        searchEditText.setTextSize(i10);
        searchEditText.setLineSpacing(0.0f, f4);
        searchEditText.setTypeface(typeface, i11);
        searchEditText.setInputType(i13);
        searchEditText.setGravity(i12);
        A07(r5, searchEditText, i14, z4);
        1tf.A01(r36.A03());
        searchEditText.setCompoundDrawables(null, null, null, null);
        searchEditText.setCompoundDrawablePadding(0);
        if (drawableMutate != null) {
            if (drawableMutate.getConstantState() != null) {
                drawableMutate = drawableMutate.getConstantState().newDrawable().mutate();
            }
            ((BetterEditTextView) searchEditText).A00 = drawableMutate;
        }
        if (z2) {
            searchEditText.requestFocus();
        }
        if (z3) {
            SearchEditText.A02(searchEditText, false);
        }
        A05(searchEditText, alignment, i7, A08(colorStateList, searchEditText, r36, i6) ? 1 : 0);
        searchEditText.setBackgroundColor(-1);
        AbstractC1603L6w.A17(searchEditText, r39, i, i2);
    }

    public void A0r(1PS r4, 1Oh r5, Object obj) {
        SearchEditText searchEditText = (SearchEditText) obj;
        MWW mww = this.A0P;
        int i = this.A0D;
        Drawable drawable = this.A0I;
        if (mww != null) {
            mww.A00 = searchEditText;
        }
        searchEditText.setTextColor(i);
        if (drawable != null) {
            ((BetterEditTextView) searchEditText).A00 = drawable;
        }
        if (!1tf.A01(r4.A03())) {
            searchEditText.A08((Boolean) null);
        }
        C5977Mye c5977Mye = new C5977Mye(r4);
        if (((BetterEditTextView) searchEditText).A04 == null) {
            Uzf uzf = new Uzf(searchEditText);
            ((BetterEditTextView) searchEditText).A04 = uzf;
            searchEditText.addTextChangedListener(uzf);
            ((BetterEditTextView) searchEditText).A09 = false;
        }
        ((BetterEditTextView) searchEditText).A05 = c5977Mye;
    }

    public void A0s(1PS r37, 1Oh r38, Object obj) {
        C3791Lyo c3791Lyo = (C3791Lyo) Fv5.A0J(r37);
        SearchEditText searchEditText = (SearchEditText) obj;
        CharSequence charSequence = this.A0R;
        CharSequence charSequence2 = this.A0Q;
        TextUtils.TruncateAt truncateAt = this.A0K;
        int i = this.A0B;
        int i2 = this.A0A;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i3 = this.A0C;
        boolean z = this.A0S;
        int i4 = this.A0D;
        ColorStateList colorStateList = this.A0G;
        int i5 = this.A06;
        int i6 = this.A09;
        int i7 = this.A05;
        int i8 = this.A0E;
        float f4 = this.A03;
        int i9 = this.A0F;
        Typeface typeface = this.A0H;
        Layout.Alignment alignment = this.A0J;
        int i10 = this.A04;
        Drawable drawableMutate = this.A0I;
        int i11 = this.A08;
        boolean z2 = this.A0T;
        boolean z3 = this.A0U;
        int i12 = this.A07;
        5nA r5 = this.A0L;
        boolean z4 = this.A0V;
        AtomicReference atomicReference = c3791Lyo.A01;
        CharSequence charSequence3 = c3791Lyo.A00;
        atomicReference.set(searchEditText);
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = charSequence3;
        }
        searchEditText.setText(charSequence);
        searchEditText.setHint(charSequence2);
        searchEditText.setEllipsize(truncateAt);
        searchEditText.setMinLines(i);
        searchEditText.setMaxLines(i2);
        searchEditText.setShadowLayer(f, f2, f3, i3);
        searchEditText.setSingleLine(z);
        searchEditText.setLinkTextColor(i6);
        searchEditText.setHighlightColor(i7);
        searchEditText.setTextSize(i8);
        searchEditText.setLineSpacing(0.0f, f4);
        searchEditText.setTypeface(typeface, i9);
        searchEditText.setInputType(i11);
        searchEditText.setGravity(i10);
        A07(r5, searchEditText, i12, z4);
        1tf.A01(r37.A03());
        searchEditText.setCompoundDrawables(null, null, null, null);
        searchEditText.setCompoundDrawablePadding(0);
        if (drawableMutate != null) {
            if (drawableMutate.getConstantState() != null) {
                drawableMutate = drawableMutate.getConstantState().newDrawable().mutate();
            }
            ((BetterEditTextView) searchEditText).A00 = drawableMutate;
        }
        if (z2) {
            searchEditText.requestFocus();
        }
        if (z3) {
            SearchEditText.A02(searchEditText, false);
        }
        A05(searchEditText, alignment, i5, A08(colorStateList, searchEditText, r37, i4) ? 1 : 0);
        searchEditText.setBackgroundColor(-1);
    }

    public void A0t(1PS r3, 1Oh r4, Object obj) {
        BetterEditTextView betterEditTextView = (BetterEditTextView) obj;
        MWW mww = this.A0P;
        if (mww != null) {
            mww.A00 = null;
        }
        Uzf uzf = betterEditTextView.A04;
        if (uzf != null) {
            betterEditTextView.removeTextChangedListener(uzf);
            betterEditTextView.A04 = null;
        }
        betterEditTextView.A05 = null;
    }

    public void A0u(1PS r3, 1Oh r4, Object obj) {
        ((C3791Lyo) Fv5.A0J(r3)).A01.set(null);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3791Lyo();
    }

    public Object A12(1QV r7, Object obj, Object[] objArr) {
        int i = r7.A02;
        if (i == -1508228149) {
            1PS r4 = r7.A00;
            AtomicReference atomicReference = ((C3791Lyo) Fv5.A0J(r4)).A01;
            1Pm.A00();
            C3770LyT c3770LyT = r4.A01;
            5nA r2 = c3770LyT == null ? null : c3770LyT.A0M;
            if (r2 != null) {
                MWX mwx = new MWX();
                mwx.A00 = "";
                r2.A00(mwx);
            }
            TextView textView = (TextView) atomicReference.get();
            if (textView != null) {
                textView.setText("");
                A06(r4, "");
                return null;
            }
        } else if (i == 270236861) {
            C4627MXb c4627MXb = (C4627MXb) obj;
            1PS r5 = r7.A00;
            String string = c4627MXb.A00;
            boolean z = c4627MXb.A01;
            SearchEditText searchEditText = (SearchEditText) ((C3791Lyo) Fv5.A0J(r5)).A01.get();
            if (searchEditText != null) {
                searchEditText.setText(string);
                if (string instanceof Spannable) {
                    string = string.toString();
                }
                A06(r5, string);
                if (!z) {
                    searchEditText.requestFocus();
                    searchEditText.A0A();
                    return null;
                }
                SearchEditText.A02(searchEditText, false);
            }
        }
        return null;
    }

    public void A13(1PS r2, 1Pd r3) {
        1QV r0 = this.A0O;
        if (r0 != null) {
            Fv4.A1F(r2, r0, this, r3);
        }
        1QV r1 = this.A0N;
        if (r1 != null) {
            Fv4.A1F(r2, r1, this, r3);
        }
    }

    public void A14(1PS r3, 2vS r4) {
        C3791Lyo c3791Lyo = (C3791Lyo) r4;
        AtomicReference atomicReference = new AtomicReference();
        c3791Lyo.A00 = "";
        c3791Lyo.A01 = atomicReference;
    }

    public boolean A15() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean implementsShouldUpdate() {
        return true;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3770LyT c3770LyT = (C3770LyT) r5;
                Drawable drawable = this.A0I;
                Drawable drawable2 = c3770LyT.A0I;
                if (drawable != null) {
                    if (drawable.equals(drawable2)) {
                    }
                } else if (drawable2 != null) {
                    return false;
                }
                5nA r1 = this.A0L;
                5nA r0 = c3770LyT.A0L;
                if (r1 != null) {
                    if (!r1.A01(r0)) {
                        return false;
                    }
                } else if (r0 != null) {
                    return false;
                }
                TextUtils.TruncateAt truncateAt = this.A0K;
                TextUtils.TruncateAt truncateAt2 = c3770LyT.A0K;
                if (truncateAt != null) {
                    if (!truncateAt.equals(truncateAt2)) {
                        return false;
                    }
                } else if (truncateAt2 != null) {
                    return false;
                }
                if (Float.compare(0.0f, 0.0f) == 0 && this.A04 == c3770LyT.A04 && this.A05 == c3770LyT.A05 && 1Ux.A02(this.A0Q, c3770LyT.A0Q) && this.A06 == c3770LyT.A06 && this.A07 == c3770LyT.A07 && this.A08 == c3770LyT.A08 && this.A0S == c3770LyT.A0S && this.A09 == c3770LyT.A09 && this.A0A == c3770LyT.A0A && this.A0B == c3770LyT.A0B && this.A0T == c3770LyT.A0T && this.A0U == c3770LyT.A0U && this.A0V == c3770LyT.A0V) {
                    MWW mww = this.A0P;
                    MWW mww2 = c3770LyT.A0P;
                    if (mww != null) {
                        if (!mww.equals(mww2)) {
                            return false;
                        }
                    } else if (mww2 != null) {
                        return false;
                    }
                    if (this.A0C == c3770LyT.A0C && Float.compare(this.A00, c3770LyT.A00) == 0 && Float.compare(this.A01, c3770LyT.A01) == 0 && Float.compare(this.A02, c3770LyT.A02) == 0 && Float.compare(this.A03, c3770LyT.A03) == 0 && 1Ux.A02(this.A0R, c3770LyT.A0R)) {
                        Layout.Alignment alignment = this.A0J;
                        Layout.Alignment alignment2 = c3770LyT.A0J;
                        if (alignment != null) {
                            if (!alignment.equals(alignment2)) {
                                return false;
                            }
                        } else if (alignment2 != null) {
                            return false;
                        }
                        if (this.A0D == c3770LyT.A0D) {
                            ColorStateList colorStateList = this.A0G;
                            ColorStateList colorStateList2 = c3770LyT.A0G;
                            if (colorStateList != null) {
                                if (!colorStateList.equals(colorStateList2)) {
                                    return false;
                                }
                            } else if (colorStateList2 != null) {
                                return false;
                            }
                            if (this.A0E == c3770LyT.A0E && this.A0F == c3770LyT.A0F) {
                                Typeface typeface = this.A0H;
                                Typeface typeface2 = c3770LyT.A0H;
                                if (typeface != null) {
                                    if (!typeface.equals(typeface2)) {
                                        return false;
                                    }
                                } else if (typeface2 != null) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }

    public Object onCreateMountContent(Context context) {
        return new SearchEditText(context);
    }

    public boolean shouldUpdate(1Jx r5, 2vS r6, 1Jx r7, 2vS r8) {
        C3770LyT c3770LyT = (C3770LyT) r5;
        C3770LyT c3770LyT2 = (C3770LyT) r7;
        Object obj = c3770LyT == null ? null : c3770LyT.A0Q;
        CharSequence charSequence = c3770LyT2 == null ? null : c3770LyT2.A0Q;
        CharSequence charSequence2 = c3770LyT == null ? null : c3770LyT.A0R;
        CharSequence charSequence3 = c3770LyT2 != null ? c3770LyT2.A0R : null;
        return ((charSequence == obj || (charSequence != null && charSequence.equals(obj))) && (charSequence3 == charSequence2 || (charSequence3 != null && charSequence3.equals(charSequence2)))) ? false : true;
    }
}
