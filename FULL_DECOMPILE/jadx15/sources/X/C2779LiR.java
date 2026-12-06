package X;

import android.graphics.drawable.Drawable;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LiR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2779LiR extends 1NX {
    public String A00;
    public Function0 A01;
    public boolean A02;

    public 1Jx render(2Gk r26) {
        int i;
        Drawable drawableA0F;
        1Rt r0;
        csz.A0q(r26, 0);
        boolean z = this.A02;
        int i2 = z ? 4 : 8;
        String str = this.A00;
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= str.length()) {
                i = -4;
                break;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isIdeographic(iCodePointAt)) {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                if (!csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HANGUL_SYLLABLES) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HANGUL_JAMO) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HANGUL_JAMO_EXTENDED_A) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HANGUL_JAMO_EXTENDED_B) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HIRAGANA) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.KATAKANA) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.BOPOMOFO) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.BOPOMOFO_EXTENDED) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) && !csz.areEqual(unicodeBlockOf, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS)) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            i = -10;
            break;
        }
        2JS r19 = 2JS.A04;
        2JR r20 = 2JR.A03;
        20X r8 = 1Rt.A02;
        long jA0G = 2J6.A0G();
        1S9 r10 = 1S9.A06(jA0G);
        long jA0E = 2J6.A0E();
        1Rt r14 = C6611NOi.A01(20Y.A0b(2H1.A0l(r8, r10, 1S9.A06(jA0E)), true), this, 69);
        ArrayList arrayListA0z = 001.A0z();
        if (z) {
            drawableA0F = 2ZT.A0F(r26, 2132476035);
            r0 = 2H1.A0X(Fv4.A0S(r8, jA0G), Fv5.A0t(), Fv6.A0u(-2));
        } else {
            drawableA0F = 2ZT.A0F(r26, 2132479409);
            r0 = 2H1.A09(Fv4.A0Q(r8, 23), jA0E);
        }
        Fv4.A0v(drawableA0F, r0, arrayListA0z);
        5Hc r11 = 5Hc.A0R;
        1js r9 = 1js.A2C;
        L79 l79 = L78.A00;
        arrayListA0z.add(new FDSText(r9, (L78) AbstractC1610L7d.A0C(l79, Fv7.A0x(i2), Fv7.A0x(i), null, null), r11, null, null, str));
        arrayListA0z.add(new C1834LHb(ady.A5t, EnumC4248MHx.SIZE_12, EnumC4250MHz.FILLED, 1js.A29, (L78) AbstractC1610L7d.A0A(l79, Fv5.A0r()), false));
        return new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z, false);
    }
}
