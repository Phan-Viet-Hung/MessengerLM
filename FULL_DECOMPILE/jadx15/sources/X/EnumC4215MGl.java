package X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 X.MGl[], still in use, count: 1, list:
  (r0v0 X.MGl[]) from 0x0035: INVOKE (r0v0 X.MGl[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MGl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4215MGl {
    VISA("Visa", 0, 48, 16, 44, 14),
    MASTERCARD("Mastercard", 1, 26, 18, 26, 16);

    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public final int consentTitleLogoHeightDp;
    public final int consentTitleLogoWidthDp;
    public final String humanReadableName;
    public final int logoHeightDp;
    public final int logoWidthDp;
    public final String value;

    static {
        EnumC4215MGl enumC4215MGl = VISA;
        EnumC4215MGl enumC4215MGl2 = MASTERCARD;
        A01 = 39G.A00(enumC4215MGlArr);
        A00 = Arrays.asList(enumC4215MGl, enumC4215MGl2);
    }

    public EnumC4215MGl(String str, int i, int i2, int i3, int i4, int i5) {
        super(str, i);
        this.value = str;
        this.humanReadableName = str;
        this.logoWidthDp = i2;
        this.logoHeightDp = i3;
        this.consentTitleLogoWidthDp = i4;
        this.consentTitleLogoHeightDp = i5;
    }

    public static final EnumC4215MGl A00(String str) {
        Object next;
        Iterator it = A01.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((EnumC4215MGl) next).name().equalsIgnoreCase(str)) {
                return (EnumC4215MGl) next;
            }
        }
        next = null;
        return (EnumC4215MGl) next;
    }

    public static EnumC4215MGl valueOf(String str) {
        return (EnumC4215MGl) Enum.valueOf(EnumC4215MGl.class, str);
    }

    public static EnumC4215MGl[] values() {
        return (EnumC4215MGl[]) A02.clone();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final int A01() throws 0Up {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return 2132541964;
        }
        if (iOrdinal == 0) {
            return 2132541965;
        }
        throw 18k.A1A();
    }
}
