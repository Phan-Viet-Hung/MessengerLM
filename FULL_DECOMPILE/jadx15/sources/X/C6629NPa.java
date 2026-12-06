package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6629NPa extends Vuw implements Function3 {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6629NPa(Object obj, int i, int i2) {
        super(3);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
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
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                XYY xyy = (XYY) obj;
                float fA02 = 18k.A02(obj2);
                float fA03 = 18k.A02(obj3);
                csz.A0n(xyy);
                Function1 function1 = (Function1) this.A01;
                int i = this.A00;
                Dv9 dv9 = new Dv9();
                dv9.A02 = i;
                dv9.A03 = xyy;
                dv9.A00 = fA02;
                dv9.A01 = fA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(dv9);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                XYY xyy2 = (XYY) obj;
                float fA04 = 18k.A02(obj2);
                float fA05 = 18k.A02(obj3);
                csz.A0n(xyy2);
                Function1 function2 = (Function1) this.A01;
                int i2 = this.A00;
                Dv9 dv10 = new Dv9();
                dv10.A02 = i2;
                dv10.A03 = xyy2;
                dv10.A00 = fA04;
                dv10.A01 = fA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(dv10);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                0T5 r6 = (0T5) obj2;
                int iA00 = 001.A00(obj3);
                if (Dhg.A1Q(r6, iA00, ANS.A1Q(iA00 & 17, 16))) {
                    EyF.A01(r6, EzR.A0E(YhE.A00, 16.0f, this.A00 == 0 ? 12.0f : 0.0f, 16.0f, 4.0f), ((E5w) this.A01).A03, 0, 0);
                } else {
                    r6.Fug();
                }
                return Unit.INSTANCE;
            default:
                8em r5 = (8em) obj;
                int iA01 = 001.A00(obj2);
                C5307Mm5 c5307Mm5 = (C5307Mm5) obj3;
                boolean zA1T = 18m.A1T(r5, c5307Mm5);
                GQM gqm = (GQM) this.A01;
                return gqm.A05.Fzc(r5.A00.A0B, gqm.A02, c5307Mm5.A00, gqm.A04, zA1T ? 1 : 0, iA01, this.A00, zA1T, zA1T, true, true, zA1T);
        }
    }
}
