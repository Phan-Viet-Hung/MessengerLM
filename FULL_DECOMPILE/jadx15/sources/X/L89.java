package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L89 extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L89(Context context, C6080N1d c6080N1d) {
        super(1);
        this.$t = 77;
        this.A00 = context;
        this.A02 = c6080N1d;
        this.A01 = null;
    }

    public static L89 A00(Object obj, Object obj2, Object obj3, int i) {
        return new L89(i, obj, obj2, obj3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:257:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:259:0x0cb5  */
    /* JADX WARN: Code duplicated, block: B:261:0x0cb9  */
    /* JADX WARN: Code duplicated, block: B:263:0x0ccf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ee A[PHI: r9
      0x00ee: PHI (r9v45 char) = (r9v44 char), (r9v46 char), (r9v47 char) binds: [B:24:0x00bd, B:27:0x00ec, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x01b0 A[PHI: r0
      0x01b0: PHI (r0v475 X.Uut) = (r0v474 X.Uut), (r0v477 X.Uut) binds: [B:44:0x01ae, B:41:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:504:0x1724  */
    /* JADX WARN: Code duplicated, block: B:672:0x1dc3  */
    /* JADX WARN: Code duplicated, block: B:98:0x044f  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
    
        if ((r6 - r8.A00) >= X.1Zw.A09(X.18k.A0J(X.AbstractC1602L6v.A0h(), 72620582659162125L), 1000)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ea, code lost:
    
        if ((r6 - r8.A00) >= X.1Zw.A09(X.18k.A0J(X.AbstractC1602L6v.A0h(), 72620582659162125L), 1000)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ec, code lost:
    
        r8.A00 = r6;
     */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r71) throws X.0S4, X.0Up {
        /*
            Method dump skipped, instruction units count: 8046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.L89.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L89(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L89(1Pz r2, 65P r3, C3617Lvy c3617Lvy, int i) {
        super(1);
        this.$t = i;
        if (56 - i != 0) {
            this.A01 = r3;
            this.A00 = r2;
            this.A02 = c3617Lvy;
        } else {
            this.A02 = c3617Lvy;
            this.A01 = r3;
            this.A00 = r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L89(FbUserSession fbUserSession, 0MK r3, C2990Llq c2990Llq, int i) {
        super(1);
        this.$t = i;
        switch (i) {
            case 22:
            case 24:
                this.A02 = c2990Llq;
                this.A00 = fbUserSession;
                break;
            case 23:
            default:
                this.A00 = fbUserSession;
                this.A02 = c2990Llq;
                break;
        }
        this.A01 = r3;
    }
}
