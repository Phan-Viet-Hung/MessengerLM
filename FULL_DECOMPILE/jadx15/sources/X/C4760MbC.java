package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MbC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4760MbC {
    public Integer A00;
    public String A01;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "KEYWORD";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "STRING";
            case 3:
                return "COMMENT";
            case 4:
                return "FUNCTION";
            case 5:
                return "NUMBER";
            case 6:
                return "OPERATOR";
            default:
                return "CODE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4760MbC) {
                C4760MbC c4760MbC = (C4760MbC) obj;
                if (!csz.areEqual(this.A01, c4760MbC.A01) || this.A00 != c4760MbC.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A01);
        Integer num = this.A00;
        return iA0A + 4HX.A06(num, A00(num));
    }

    public String toString() {
        String str = this.A01;
        Integer num = this.A00;
        return AbstractC1600L6t.A12("SyntaxHighlightedCodeSnippet(snippetText=", str, ", syntaxType=", num != null ? A00(num) : "null");
    }
}
