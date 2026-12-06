package X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6631NPc extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C6631NPc(int i, Object obj, Object obj2, Object obj3) {
        super(3);
        this.$t = i;
        this.A00 = obj2;
        this.A02 = obj;
        this.A01 = obj3;
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.Lz6, android.graphics.drawable.GradientDrawable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.Lz6, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        2Vu r6;
        1X3 r4;
        Object obj4;
        Integer numValueOf;
        int i;
        switch (this.$t) {
            case 0:
                QKI qki = (QKI) obj;
                T63 t63 = (T63) obj2;
                float fA02 = 18k.A02(obj3);
                boolean zA1Q = 18m.A1Q(qki, t63);
                float fA03 = 1Zw.A02(fA02);
                1PS r8 = (1PS) this.A00;
                C3655Lwb c3655Lwb = (C3655Lwb) this.A02;
                2Gk r7 = (2Gk) this.A01;
                ?? r1 = t63.A00;
                r1.A00 = 1Zw.A02(fA03);
                r1.A01 = zA1Q;
                r1.invalidateSelf();
                ME0 me0 = c3655Lwb.A02;
                int iA01 = Fv5.A01(me0.trackColor, r8);
                int iA02 = Fv5.A01(me0.barColor, r8);
                ?? r0 = t63.A00;
                r0.setColor(iA01);
                r0.A02.setColor(iA02);
                t63.A00.setCornerRadius(Fv5.A02(r7, c3655Lwb.A01));
                t63.setContentDescription(2Jt.A03(new CharSequence[]{c3655Lwb.A04, r7.A0D.A0E.A0C(2132023779, 001.A1Y((int) (fA03 * 100.0f)))}));
                t63.invalidate();
                return qki.A00(C6557NMf.A02(t63, 97));
            case TonePalette.NEUTRAL /* 1 */:
                QKI qki2 = (QKI) obj;
                ImageView imageView = (ImageView) obj2;
                ((Number) obj3).longValue();
                boolean zA1U = 18m.A1U(qki2, imageView);
                int[] iArr = new int[5];
                2D0 r11 = (2D0) this.A00;
                int i2 = r11.element;
                QrB qrB = (QrB) this.A02;
                int iA04 = i2 + QrB.A04(qrB);
                int i3 = 4;
                while (i2 < iA04) {
                    int[] iArrA07 = QrB.A07(qrB);
                    iArr[i3] = iArrA07[i2 % iArrA07.length];
                    i3--;
                    i2++;
                }
                r11.element = i2 + 1;
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
                gradientDrawable.setShape(zA1U ? 1 : 0);
                Fv4.A0w(gradientDrawable, (2Gk) this.A01, Fv3.A03(QrB.A02(qrB)));
                imageView.setImageDrawable(gradientDrawable);
                return qki2.A00(C6557NMf.A02(imageView, 142));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iA00 = 001.A00(obj2);
                List list = (List) obj3;
                boolean zA1T = 18m.A1T(obj, list);
                20X r9 = 1Rt.A02;
                1Rt r12 = 2H1.A0a(r9, Fv7.A0x(iA00 == 0 ? 24 : 0), Fv5.A0r());
                C3481Ltl c3481Ltl = (C3481Ltl) this.A02;
                2Vu r5 = (2Vu) this.A00;
                Function1 function1 = (Function1) this.A01;
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iA03 = 18m.A03(it);
                    List list2 = C3481Ltl.A0H;
                    MigColorScheme migColorScheme = c3481Ltl.A03;
                    Object value = r5.getValue();
                    C2540LeO c2540LeO = new C2540LeO();
                    c2540LeO.A00 = iA03;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean zAreEqual = csz.areEqual(value, c2540LeO);
                    1Rt r2 = 2QL.A0Q(r9, (1S9) null, 7Bs.A0d(), (Float) null, Float.valueOf(25.0f));
                    csz.A0o(migColorScheme);
                    csz.A0g(function1);
                    C2924Lkm c2924Lkm = new C2924Lkm();
                    c2924Lkm.A00 = iA03;
                    c2924Lkm.A02 = migColorScheme;
                    c2924Lkm.A04 = zAreEqual;
                    c2924Lkm.A03 = function1;
                    c2924Lkm.A01 = r2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2924Lkm);
                }
                return new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, zA1T);
            case 3:
                Dhg.A1I(obj3);
                csz.A0n(obj);
                csz.A0o(obj2);
                return Unit.INSTANCE;
            case 4:
                Dhg.A1I(obj3);
                csz.A0n(obj);
                csz.A0o(obj2);
                return Unit.INSTANCE;
            case 5:
                int iA0C = Dhh.A0C(obj3, obj);
                csz.A0o(obj2);
                C3581LvO c3581LvO = (C3581LvO) this.A02;
                if (c3581LvO.A0K != null) {
                    r6 = (2Vu) this.A01;
                    C6613NOk.A05(r6, obj, 16);
                    r4 = c3581LvO.A0K;
                    obj4 = this.A00;
                    numValueOf = Integer.valueOf(iA0C);
                    i = 82;
                    r4.invoke(obj4, obj2, numValueOf, C6556NMe.A02(r6, i));
                }
                return Unit.INSTANCE;
            case 6:
                int iA0C2 = Dhh.A0C(obj3, obj);
                csz.A0o(obj2);
                C3581LvO c3581LvO2 = (C3581LvO) this.A02;
                if (c3581LvO2.A0K != null) {
                    r6 = (2Vu) this.A01;
                    C6613NOk.A05(r6, obj, 17);
                    r4 = c3581LvO2.A0K;
                    obj4 = this.A00;
                    numValueOf = Integer.valueOf(iA0C2);
                    i = 84;
                    r4.invoke(obj4, obj2, numValueOf, C6556NMe.A02(r6, i));
                }
                return Unit.INSTANCE;
            default:
                CharSequence charSequence = (CharSequence) obj2;
                1Rt r3 = (1Rt) obj3;
                Fv6.A1X(obj, charSequence, r3);
                MetaAIRichTextComponentV2 metaAIRichTextComponentV2 = (MetaAIRichTextComponentV2) this.A02;
                2Vu r10 = (2Vu) this.A00;
                20X r13 = (1Rt) this.A01;
                if (r13 == null) {
                    r13 = 1Rt.A02;
                }
                return MetaAIRichTextComponentV2.A03(r10, r13.A00(r3), metaAIRichTextComponentV2, charSequence, false);
        }
    }
}
