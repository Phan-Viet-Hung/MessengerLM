package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import app.hushmessenger.extension.Settings;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class C3764LyN extends 1Nm {
    public static final int A0a;
    public static final ColorStateList A0b;
    public static final ColorStateList A0c;
    public static final Typeface A0d;
    public static final Typeface A0e;
    public static final Layout.Alignment A0f;
    public static final Integer A0g;
    public static final int[] A0h;
    public static final int[] A0i;
    public static final Layout.Alignment[] A0j = (Layout.Alignment[]) AbstractC4588MVn.A00.toArray(new Layout.Alignment[0]);
    public static final TextUtils.TruncateAt[] A0k = (TextUtils.TruncateAt[]) AbstractC4588MVn.A01.toArray(new TextUtils.TruncateAt[0]);
    public static final int[][] A0l;
    public static final int[][] A0m;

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
    @Prop(resType = iHq.A08)
    public int A0C;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A0D;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A0E;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A0F;

    @Comparable(type = 3)
    @Prop(resType = iHq.A05)
    public int A0G;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A0H;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ColorStateList A0I;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ColorStateList A0J;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Typeface A0K;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Layout.Alignment A0L;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TextUtils.TruncateAt A0M;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public TextView.OnEditorActionListener A0N;
    public 5nA A0O;
    public 5nA A0P;
    public 1QV A0Q;
    public 1QV A0R;
    public 1QV A0S;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A0T;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A0U;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Integer A0V;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09, varArg = "inputFilter")
    public List A0W;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09, varArg = "textWatcher")
    public List A0X;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(resType = iHq.A01)
    public boolean A0Z;

    static {
        Typeface typeface = Typeface.DEFAULT;
        csz.A0b(typeface);
        A0d = typeface;
        int[][] iArr = {new int[]{0}};
        A0m = iArr;
        int[] iArr2 = {-16777216};
        A0i = iArr2;
        int[][] iArr3 = {new int[]{0}};
        A0l = iArr3;
        int[] iArr4 = {-3355444};
        A0h = iArr4;
        A0c = new ColorStateList(iArr, iArr2);
        A0b = new ColorStateList(iArr3, iArr4);
        A0a = typeface.getStyle();
        A0e = typeface;
        A0f = Layout.Alignment.ALIGN_NORMAL;
        A0g = 0Rv.A00;
    }

    public C3764LyN() {
        super("EditText");
        this.A0Y = true;
        this.A04 = 8388627;
        this.A06 = 0;
        this.A0I = A0b;
        this.A07 = 0;
        List list = Collections.EMPTY_LIST;
        this.A0W = list;
        this.A08 = 131073;
        this.A09 = 0;
        this.A0A = Integer.MAX_VALUE;
        this.A0B = Integer.MAX_VALUE;
        this.A0C = Integer.MIN_VALUE;
        this.A0D = -1;
        this.A0E = -7829368;
        this.A03 = 1.0f;
        this.A0V = A0g;
        this.A0L = A0f;
        this.A0F = 0;
        this.A0J = A0c;
        this.A0G = -1;
        this.A0H = A0a;
        this.A0X = list;
        this.A0K = A0e;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A04(ColorStateList colorStateList, ColorStateList colorStateList2, Typeface typeface, Layout.Alignment alignment, TextUtils.TruncateAt truncateAt, EditText editText, TextView.OnEditorActionListener onEditorActionListener, CharSequence charSequence, CharSequence charSequence2, List list, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2) throws PackageManager.NameNotFoundException, 0Up {
        InputFilter[] inputFilterArr;
        int i15 = 2;
        float f5 = 14.0f;
        if (i9 != -1) {
            f5 = i9;
            i15 = 0;
        }
        editText.setTextSize(i15, f5);
        int i16 = z ? i13 & (-131073) : i13 | 131072;
        if (i16 != editText.getInputType()) {
            editText.setSingleLine(z);
            editText.setInputType(i16);
        }
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(i3);
        if (list == null) {
            inputFilterArr = new InputFilter[]{lengthFilter};
        } else {
            ArrayList arrayListA11 = 001.A11(list);
            arrayListA11.add(lengthFilter);
            inputFilterArr = (InputFilter[]) arrayListA11.toArray(new InputFilter[0]);
        }
        editText.setFilters(inputFilterArr);
        if (!(charSequence instanceof String) || !csz.areEqual(charSequence, editText.getText().toString())) {
            editText.setText(charSequence);
        }
        CharSequence hint = editText.getHint();
        if (hint != charSequence2 && (hint == null || !hint.equals(charSequence2))) {
            editText.setHint(charSequence2);
        }
        editText.setEllipsize(truncateAt);
        editText.setMinLines(i);
        editText.setMaxLines(i2);
        editText.setShadowLayer(f, f2, f3, i4);
        editText.setLinkTextColor(i7);
        editText.setHighlightColor(i8);
        editText.setLineSpacing(0.0f, f4);
        Settings.customFontInput(editText, typeface, i10);
        editText.setGravity(i11);
        editText.setImeOptions(i14);
        editText.setOnEditorActionListener(onEditorActionListener);
        editText.setFocusable(z2);
        editText.setFocusableInTouchMode(z2);
        editText.setClickable(z2);
        editText.setLongClickable(z2);
        editText.setCursorVisible(z2);
        Editable text = editText.getText();
        int length = text != null ? text.length() : -1;
        if (i12 > -1 && i12 <= length) {
            editText.setSelection(i12);
        }
        if (i5 != 0 || colorStateList == null) {
            editText.setTextColor(i5);
        } else {
            editText.setTextColor(colorStateList);
        }
        if (i6 != 0 || colorStateList2 == null) {
            editText.setHintTextColor(i6);
        } else {
            editText.setHintTextColor(colorStateList2);
        }
        int i17 = AbstractC4572MUx.A00[alignment.ordinal()];
        int i18 = 2;
        if (i17 != 1) {
            i18 = 3;
            if (i17 != 2) {
                if (i17 != 3) {
                    throw 18k.A1A();
                }
                editText.setTextAlignment(4);
                return;
            }
        }
        editText.setTextAlignment(i18);
    }

    public void A0p(1PS r41) {
        TextUtils.TruncateAt truncateAt = null;
        Float fValueOf = null;
        Integer numA0c = null;
        Integer numA0c2 = null;
        Boolean boolValueOf = null;
        String string = null;
        ColorStateList colorStateList = null;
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
        Integer numA0c6 = null;
        csz.A0q(r41, 0);
        TypedArray typedArrayA05 = r41.A05(0, BtR.A02);
        int indexCount = typedArrayA05.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayA05.getIndex(i);
            if (index == 9) {
                string = typedArrayA05.getString(index);
            } else if (index == 2) {
                colorStateList = typedArrayA05.getColorStateList(index);
            } else if (index == 0) {
                numValueOf3 = Integer.valueOf(typedArrayA05.getDimensionPixelSize(index, 0));
            } else if (index == 5) {
                int integer = typedArrayA05.getInteger(index, 0);
                if (integer > 0) {
                    truncateAt = A0k[integer - 1];
                }
            } else if (index == 25) {
                switch (typedArrayA05.getInt(index, -1)) {
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 5:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        break;
                    case 3:
                    case 6:
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        break;
                    case 4:
                        alignment = Layout.Alignment.ALIGN_CENTER;
                        break;
                    default:
                        alignment = A0f;
                        break;
                }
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
                numA0c5 = AbstractC1604L6x.A0c(typedArrayA05, index, 0);
            } else if (index == 23) {
                numA0c6 = AbstractC1604L6x.A0c(typedArrayA05, index, 0);
            }
        }
        typedArrayA05.recycle();
        if (truncateAt != null) {
            this.A0M = truncateAt;
        }
        if (fValueOf != null) {
            this.A03 = fValueOf.floatValue();
        }
        if (numA0c != null) {
            this.A0C = numA0c.intValue();
        }
        if (numA0c2 != null) {
            this.A0B = numA0c2.intValue();
        }
        if (boolValueOf != null) {
            this.A0Z = boolValueOf.booleanValue();
        }
        if (string != null) {
            this.A0U = string;
        }
        if (colorStateList != null) {
            this.A0J = colorStateList;
        }
        if (numValueOf != null) {
            this.A09 = numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            this.A05 = numValueOf2.intValue();
        }
        if (numValueOf3 != null) {
            this.A0G = numValueOf3.intValue();
        }
        if (alignment != null) {
            this.A0L = alignment;
        }
        if (numA0c3 != null) {
            this.A0H = numA0c3.intValue();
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
            this.A0E = numValueOf4.intValue();
        }
        if (numA0c4 != null) {
            this.A04 = numA0c4.intValue();
        }
        if (numA0c5 != null) {
            this.A08 = numA0c5.intValue();
        }
        if (numA0c6 != null) {
            this.A07 = numA0c6.intValue();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A0q(1PS r51, 1OT r52, 1Oh r53, 1Nv r54, int i, int i2) throws PackageManager.NameNotFoundException, 0Up {
        C3800Lyx c3800Lyx = (C3800Lyx) Fv5.A0J(r51);
        CharSequence charSequence = this.A0U;
        CharSequence charSequence2 = this.A0T;
        TextUtils.TruncateAt truncateAt = this.A0M;
        int i3 = this.A0C;
        int i4 = this.A0B;
        int i5 = this.A0A;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i6 = this.A0E;
        boolean z = this.A0Z;
        int i7 = this.A0F;
        ColorStateList colorStateList = this.A0J;
        int i8 = this.A06;
        ColorStateList colorStateList2 = this.A0I;
        int i9 = this.A09;
        int i10 = this.A05;
        int i11 = this.A0G;
        float f4 = this.A03;
        int i12 = this.A0H;
        Typeface typeface = this.A0K;
        Layout.Alignment alignment = this.A0L;
        int i13 = this.A04;
        boolean z2 = this.A0Y;
        int i14 = this.A0D;
        int i15 = this.A08;
        int i16 = this.A07;
        TextView.OnEditorActionListener onEditorActionListener = this.A0N;
        List list = this.A0W;
        CharSequence charSequence3 = c3800Lyx.A00;
        csz.A0o(r52);
        csz.A0h(r54);
        csz.A0q(typeface, 27);
        csz.A0q(alignment, 28);
        C1722LBp c1722LBp = new C1722LBp(r51.A0B);
        if (charSequence3 == null) {
            charSequence3 = charSequence;
        }
        A04(colorStateList, colorStateList2, typeface, alignment, truncateAt, c1722LBp, onEditorActionListener, charSequence3, charSequence2, list, f, f2, f3, f4, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, z, z2);
        Drawable drawable = ((2aI) r52).A00;
        if (drawable != null) {
            Rect rect = new Rect();
            drawable.getPadding(rect);
            if (rect.left != 0 || rect.top != 0 || rect.right != 0 || rect.bottom != 0) {
                c1722LBp.setPadding(0, 0, 0, 0);
                c1722LBp.setBackground(null);
            }
        }
        AbstractC1603L6w.A17(c1722LBp, r54, i, i2);
    }

    public void A0r(1PS r5, 1Oh r6, Object obj) {
        C1723LBq c1723LBq = (C1723LBq) obj;
        Integer num = this.A0V;
        List list = this.A0X;
        csz.A0o(c1723LBq);
        c1723LBq.A00 = r5;
        C3764LyN c3764LyN = r5.A01;
        c1723LBq.A02 = c3764LyN == null ? null : c3764LyN.A0P;
        c1723LBq.A01 = c3764LyN == null ? null : c3764LyN.A0O;
        c1723LBq.A04 = num;
        C5419Mpa c5419Mpa = c1723LBq.A03;
        c5419Mpa.A00 = list;
        c1723LBq.addTextChangedListener(c5419Mpa);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A0s(1PS r50, 1Oh r51, Object obj) throws PackageManager.NameNotFoundException, 0Up {
        C3800Lyx c3800Lyx = (C3800Lyx) Fv5.A0J(r50);
        EditText editText = (EditText) obj;
        CharSequence charSequence = this.A0U;
        CharSequence charSequence2 = this.A0T;
        TextUtils.TruncateAt truncateAt = this.A0M;
        int i = this.A0C;
        int i2 = this.A0B;
        int i3 = this.A0A;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i4 = this.A0E;
        boolean z = this.A0Z;
        int i5 = this.A0F;
        ColorStateList colorStateList = this.A0J;
        int i6 = this.A06;
        ColorStateList colorStateList2 = this.A0I;
        int i7 = this.A09;
        int i8 = this.A05;
        int i9 = this.A0G;
        float f4 = this.A03;
        int i10 = this.A0H;
        Typeface typeface = this.A0K;
        Layout.Alignment alignment = this.A0L;
        int i11 = this.A04;
        boolean z2 = this.A0Y;
        int i12 = this.A0D;
        int i13 = this.A08;
        int i14 = this.A07;
        TextView.OnEditorActionListener onEditorActionListener = this.A0N;
        List list = this.A0W;
        AtomicReference atomicReference = c3800Lyx.A02;
        AtomicBoolean atomicBoolean = c3800Lyx.A01;
        CharSequence charSequence3 = c3800Lyx.A00;
        csz.A0q(editText, 1);
        csz.A0q(typeface, 24);
        csz.A0q(alignment, 25);
        csz.A0q(atomicReference, 37);
        csz.A0q(atomicBoolean, 38);
        atomicReference.set(editText);
        if (charSequence3 == null) {
            charSequence3 = charSequence;
        }
        atomicBoolean.getAndSet(true);
        A04(colorStateList, colorStateList2, typeface, alignment, truncateAt, editText, onEditorActionListener, charSequence3, charSequence2, list, f, f2, f3, f4, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, z, z2);
    }

    public void A0t(1PS r3, 1Oh r4, Object obj) {
        C1723LBq c1723LBq = (C1723LBq) obj;
        csz.A0o(c1723LBq);
        C5419Mpa c5419Mpa = c1723LBq.A03;
        c5419Mpa.A00 = null;
        c1723LBq.removeTextChangedListener(c5419Mpa);
        c1723LBq.A04 = A0g;
        c1723LBq.A00 = null;
        c1723LBq.A02 = null;
        c1723LBq.A01 = null;
    }

    public void A0u(1PS r3, 1Oh r4, Object obj) {
        AtomicReference atomicReference = ((C3800Lyx) Fv5.A0J(r3)).A02;
        csz.A0f(atomicReference);
        atomicReference.set(null);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3800Lyx();
    }

    public Object A12(1QV r7, Object obj, Object[] objArr) {
        int i = r7.A02;
        if (i == -1050780906) {
            1PS r1 = r7.A00;
            AtomicReference atomicReference = ((C3800Lyx) Fv5.A0J(r1)).A02;
            csz.A0o(atomicReference);
            View view = (View) atomicReference.get();
            if (view != null) {
                view.clearFocus();
                AbstractC1603L6w.A0B(r1.A0B).hideSoftInputFromWindow(view.getWindowToken(), 0);
                return null;
            }
        } else if (i == 638451776) {
            1PS r4 = r7.A00;
            CharSequence charSequence = ((B53) obj).A00;
            AtomicReference atomicReference2 = ((C3800Lyx) Fv5.A0J(r4)).A02;
            csz.A0o(atomicReference2);
            1Pm.A00();
            if (r4.A01 != null) {
                r4.A0Q(AbstractC1602L6v.A0Y(charSequence), C3764LyN.class);
            }
            TextView textView = (TextView) atomicReference2.get();
            if (textView != null) {
                textView.setText(charSequence);
                return null;
            }
        } else if (i == 1670729240) {
            1PS r3 = r7.A00;
            AtomicReference atomicReference3 = ((C3800Lyx) Fv5.A0J(r3)).A02;
            csz.A0o(atomicReference3);
            View view2 = (View) atomicReference3.get();
            if (view2 != null && view2.requestFocus()) {
                AbstractC1603L6w.A0B(r3.A0B).showSoftInput(view2, 0);
            }
        }
        return null;
    }

    public void A13(1PS r2, 1Pd r3) {
        1QV r0 = this.A0R;
        if (r0 != null) {
            Fv4.A1F(r2, r0, this, r3);
        }
        1QV r1 = this.A0Q;
        if (r1 != null) {
            Fv4.A1F(r2, r1, this, r3);
        }
        1QV r4 = this.A0S;
        if (r4 != null) {
            Fv4.A1F(r2, r4, this, r3);
        }
    }

    public void A14(1PS r3, 2vS r4) {
        C3800Lyx c3800Lyx = (C3800Lyx) r4;
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        c3800Lyx.A02 = atomicReference;
        c3800Lyx.A01 = atomicBoolean;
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

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3764LyN c3764LyN = (C3764LyN) r5;
                if (this.A0Y == c3764LyN.A0Y) {
                    TextView.OnEditorActionListener onEditorActionListener = this.A0N;
                    TextView.OnEditorActionListener onEditorActionListener2 = c3764LyN.A0N;
                    if (onEditorActionListener != null) {
                        if (onEditorActionListener.equals(onEditorActionListener2)) {
                        }
                    } else if (onEditorActionListener2 != null) {
                        return false;
                    }
                    TextUtils.TruncateAt truncateAt = this.A0M;
                    TextUtils.TruncateAt truncateAt2 = c3764LyN.A0M;
                    if (truncateAt != null) {
                        if (!truncateAt.equals(truncateAt2)) {
                            return false;
                        }
                    } else if (truncateAt2 != null) {
                        return false;
                    }
                    if (Float.compare(0.0f, 0.0f) == 0 && this.A04 == c3764LyN.A04 && this.A05 == c3764LyN.A05 && 1Ux.A02(this.A0T, c3764LyN.A0T) && this.A06 == c3764LyN.A06) {
                        ColorStateList colorStateList = this.A0I;
                        ColorStateList colorStateList2 = c3764LyN.A0I;
                        if (colorStateList != null) {
                            if (!colorStateList.equals(colorStateList2)) {
                                return false;
                            }
                        } else if (colorStateList2 != null) {
                            return false;
                        }
                        if (this.A07 == c3764LyN.A07) {
                            List list = this.A0W;
                            List list2 = c3764LyN.A0W;
                            if (list != null) {
                                if (!list.equals(list2)) {
                                    return false;
                                }
                            } else if (list2 != null) {
                                return false;
                            }
                            if (this.A08 == c3764LyN.A08 && this.A0Z == c3764LyN.A0Z && this.A09 == c3764LyN.A09 && this.A0A == c3764LyN.A0A && this.A0B == c3764LyN.A0B && this.A0C == c3764LyN.A0C && this.A0D == c3764LyN.A0D && this.A0E == c3764LyN.A0E && Float.compare(this.A00, c3764LyN.A00) == 0 && Float.compare(this.A01, c3764LyN.A01) == 0 && Float.compare(this.A02, c3764LyN.A02) == 0 && Float.compare(this.A03, c3764LyN.A03) == 0) {
                                Integer num = this.A0V;
                                Integer num2 = c3764LyN.A0V;
                                if (num != null) {
                                    if (!num.equals(num2)) {
                                        return false;
                                    }
                                } else if (num2 != null) {
                                    return false;
                                }
                                if (1Ux.A02(this.A0U, c3764LyN.A0U)) {
                                    Layout.Alignment alignment = this.A0L;
                                    Layout.Alignment alignment2 = c3764LyN.A0L;
                                    if (alignment != null) {
                                        if (!alignment.equals(alignment2)) {
                                            return false;
                                        }
                                    } else if (alignment2 != null) {
                                        return false;
                                    }
                                    if (this.A0F == c3764LyN.A0F) {
                                        ColorStateList colorStateList3 = this.A0J;
                                        ColorStateList colorStateList4 = c3764LyN.A0J;
                                        if (colorStateList3 != null) {
                                            if (!colorStateList3.equals(colorStateList4)) {
                                                return false;
                                            }
                                        } else if (colorStateList4 != null) {
                                            return false;
                                        }
                                        if (this.A0G == c3764LyN.A0G && this.A0H == c3764LyN.A0H) {
                                            List list3 = this.A0X;
                                            List list4 = c3764LyN.A0X;
                                            if (list3 != null) {
                                                if (!list3.equals(list4)) {
                                                    return false;
                                                }
                                            } else if (list4 != null) {
                                                return false;
                                            }
                                            Typeface typeface = this.A0K;
                                            Typeface typeface2 = c3764LyN.A0K;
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
        C1723LBq c1723LBq = new C1723LBq(context);
        c1723LBq.A03 = new C5419Mpa(c1723LBq);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1723LBq;
    }
}
