package X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MlC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5285MlC {
    public static final C5285MlC A04 = new C5285MlC();
    public static final 19A A01 = Dhg.A0x("(?<![*_])([*_]+)(\\{\\{(\\w+)\\}\\}.*?\\{\\{/\\3\\}\\})\\1(?![*_])");
    public static final 19A A02 = Dhg.A0x("(\\{\\{/?)\\w+(\\}\\})");
    public static final 19A A03 = Dhg.A0x("[{}/]");
    public static final 19A A00 = Dhg.A0x("(https?://\\S+)");

    public static final SpannableStringBuilder A00(CharSequence charSequence) {
        csz.A0n(charSequence);
        return Fv3.A0A(A02.A03(charSequence, ""));
    }

    private final void A01(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence, B1W b1w, int i) {
        int spanStart;
        int i2 = b1w != null ? ((5lX) b1w.A02()).A01 + 1 : 0;
        if (i2 < i) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence.subSequence(i2, i));
            if (charSequence instanceof Spannable) {
                Spanned spanned = (Spanned) charSequence;
                int length2 = charSequence.length();
                if (i > length2) {
                    i = length2;
                }
                Object[] spans = spanned.getSpans(i2, i, Object.class);
                csz.A0p(spans);
                for (Object obj : spans) {
                    if (spanned.getSpanStart(obj) < i2 && (spanStart = spannableStringBuilder.getSpanStart(obj)) >= 0) {
                        int spanEnd = (spanned.getSpanEnd(obj) - i2) + length;
                        int length3 = spannableStringBuilder.length();
                        if (spanEnd > length3) {
                            spanEnd = length3;
                        }
                        spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanned.getSpanFlags(obj));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final CharSequence A02(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A("");
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        B1W b1w = null;
        Iterator it = 19A.A00(charSequence, A02).iterator();
        while (true) {
            B1W b1w2 = b1w;
            if (!it.hasNext()) {
                break;
            }
            b1w = (B1W) it.next();
            A04.A01(spannableStringBuilderA0A, charSequence, b1w2, ((5lX) b1w.A02()).A00);
            String strA03 = A03.A03(b1w.A00(), "");
            if (QJX.A1F(b1w.A00(), "/")) {
                Number number = (Number) linkedHashMapA13.remove(strA03);
                if (number != null) {
                    int iIntValue = number.intValue();
                    MN3 mn3 = new MN3();
                    mn3.A00 = strA03;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    spannableStringBuilderA0A.setSpan(mn3, iIntValue, spannableStringBuilderA0A.length(), 17);
                }
            } else {
                001.A1H(strA03, linkedHashMapA13, spannableStringBuilderA0A.length());
            }
        }
        if (b1w == null) {
            return charSequence;
        }
        A01(spannableStringBuilderA0A, charSequence, b1w, charSequence.length());
        return spannableStringBuilderA0A;
    }
}
