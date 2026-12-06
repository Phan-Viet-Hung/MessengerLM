package X;

import android.content.Context;
import com.meta.metaai.shared.soccerrefresh.SoccerRefreshSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6545NLt extends Vuw implements Function0 {
    public final /* synthetic */ Context $androidContext;
    public final /* synthetic */ InterfaceC6732NTa $content;
    public final /* synthetic */ boolean $isBottomSection;
    public final /* synthetic */ boolean $isInFooter;
    public final /* synthetic */ boolean $isInHScroll;
    public final /* synthetic */ int $itemCount;
    public final /* synthetic */ int $itemPosition;
    public final /* synthetic */ Function0 $onOpenItemCTAClick;
    public final /* synthetic */ int $sectionIndex;
    public final /* synthetic */ boolean $showDateInContainer;
    public final /* synthetic */ C5309Mm7 $unifiedResponseActionHandlers;
    public final /* synthetic */ boolean $useTextStreamingCallback;
    public final /* synthetic */ C6407NEf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6545NLt(Context context, C6407NEf c6407NEf, Function0 function0, InterfaceC6732NTa interfaceC6732NTa, C5309Mm7 c5309Mm7, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(0);
        this.$unifiedResponseActionHandlers = c5309Mm7;
        this.$isBottomSection = z;
        this.this$0 = c6407NEf;
        this.$content = interfaceC6732NTa;
        this.$useTextStreamingCallback = z2;
        this.$sectionIndex = i;
        this.$androidContext = context;
        this.$onOpenItemCTAClick = function0;
        this.$itemPosition = i2;
        this.$itemCount = i3;
        this.$showDateInContainer = z3;
        this.$isInFooter = z4;
        this.$isInHScroll = z5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:176:0x0445  */
    /* JADX WARN: Code duplicated, block: B:375:0x0968  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:581:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0140  */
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
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        Object value;
        Hf7 hf7;
        Object value2;
        boolean z;
        GQM c2835LjL;
        Hq7 hq7;
        Object value3;
        boolean z2;
        SoccerRefreshSource soccerRefreshSource;
        java.util.Map mapA0N;
        fum fumVar;
        C6404NEc c6404NEc;
        boolean z3;
        Object obj;
        Float fValueOf;
        ArrayList arrayListA02;
        NEV nev;
        C5309Mm7 c5309Mm7 = this.$unifiedResponseActionHandlers;
        String strA00 = C5309Mm7.A00(InterfaceC7013Nbi.class, c5309Mm7);
        Iterator itA17 = 001.A17(c5309Mm7.A00);
        do {
            fValueOf = null;
            fValueOf = null;
            fValueOf = null;
            c6404NEc = null;
            soccerRefreshSource = null;
            if (!itA17.hasNext()) {
                break;
            }
        } while (!Fv9.A1X(InterfaceC7013Nbi.class, itA17));
        Iterator itA02 = C5309Mm7.A02(InterfaceC7014Nbj.class, strA00, this.$unifiedResponseActionHandlers);
        while (itA02.hasNext() && !Fv9.A1X(InterfaceC7014Nbj.class, itA02)) {
        }
        Iterator itA03 = C5309Mm7.A02(Hq5.class, strA00, this.$unifiedResponseActionHandlers);
        while (true) {
            if (itA03.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA03);
                5wd r0 = Fv3.A15(entryA1A);
                value = entryA1A.getValue();
                if (Fv4.A1b(Hq5.class, r0)) {
                    if (!(value instanceof Hq5)) {
                        break;
                    }
                    break;
                }
            }
            value = null;
            break;
        }
        Iterator itA04 = C5309Mm7.A02(Hf7.class, strA00, this.$unifiedResponseActionHandlers);
        while (true) {
            if (!itA04.hasNext()) {
                hf7 = null;
                break;
            }
            java.util.Map.Entry entryA1A2 = 001.A1A(itA04);
            5wd r1 = Fv3.A15(entryA1A2);
            Object value4 = entryA1A2.getValue();
            if (Fv4.A1b(Hf7.class, r1)) {
                if (!(value4 instanceof Hf7)) {
                    value4 = null;
                }
                hf7 = (Hf7) value4;
                break;
            }
        }
        Iterator itA05 = C5309Mm7.A02(InterfaceC7025Nbu.class, strA00, this.$unifiedResponseActionHandlers);
        while (true) {
            if (!itA05.hasNext()) {
                value2 = null;
                break;
            }
            java.util.Map.Entry entryA1A3 = 001.A1A(itA05);
            5wd r2 = Fv3.A15(entryA1A3);
            value2 = entryA1A3.getValue();
            if (Fv4.A1b(InterfaceC7025Nbu.class, r2)) {
                if (!(value2 instanceof InterfaceC7025Nbu)) {
                    value2 = null;
                    break;
                }
                break;
            }
        }
        boolean z4 = this.$isBottomSection;
        boolean z5 = true;
        if (z4) {
            z = this.this$0.A03.A0n;
        }
        InterfaceC6732NTa interfaceC6732NTa = this.$content;
        if (interfaceC6732NTa instanceof N6B) {
            return C6407NEf.A00(this.this$0, (N6B) interfaceC6732NTa, null, this.$sectionIndex, this.$useTextStreamingCallback);
        }
        if (interfaceC6732NTa instanceof C6175N5f) {
            C6175N5f c6175N5f = (C6175N5f) interfaceC6732NTa;
            return C6407NEf.A00(this.this$0, c6175N5f.A01, Integer.valueOf(c6175N5f.A00), this.$sectionIndex, this.$useTextStreamingCallback);
        }
        if (interfaceC6732NTa instanceof C6185N5p) {
            Object objA12 = QJb.A12(((C6185N5p) interfaceC6732NTa).A00);
            if ((objA12 instanceof NEV) && (nev = (NEV) objA12) != null) {
                C6403NEb c6403NEb = this.this$0.A03;
                if (c6403NEb.A13) {
                    java.util.Map map = c6403NEb.A0V;
                    C5309Mm7 c5309Mm8 = this.$unifiedResponseActionHandlers;
                    1Rt r3 = C3334LrO.A04;
                    20X r4 = 1Rt.A02;
                    18m.A1A(nev, map, c5309Mm8);
                    c2835LjL = new C3334LrO();
                    c2835LjL.A02 = nev;
                    c2835LjL.A01 = map;
                    c2835LjL.A03 = c5309Mm8;
                    c2835LjL.A00 = r4;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2835LjL;
            }
            List list = ((C6185N5p) this.$content).A00;
            if ((list instanceof Collection) && list.isEmpty()) {
                z5 = false;
                List list2 = ((C6185N5p) this.$content).A00;
                arrayListA02 = 001.A0z();
                for (Object obj2 : list2) {
                    if (obj2 instanceof N6F) {
                        arrayListA02.add(obj2);
                    }
                }
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z5 = false;
                        List list3 = ((C6185N5p) this.$content).A00;
                        arrayListA02 = 001.A0z();
                        while (r4.hasNext()) {
                            if (obj2 instanceof N6F) {
                                arrayListA02.add(obj2);
                            }
                        }
                    } else if (it.next() instanceof C6173N5d) {
                        Context context = this.$androidContext;
                        InterfaceC6707NSb interfaceC6707NSb = this.this$0.A00;
                        List list4 = ((C6185N5p) this.$content).A00;
                        csz.A0n(context);
                        csz.A0f(list4);
                        List listA00 = C5206Mji.A00(context, interfaceC6707NSb, list4);
                        arrayListA02 = 39B.A02(listA00);
                        Iterator it2 = listA00.iterator();
                        while (it2.hasNext()) {
                            arrayListA02.add(((C4379MNg) it2.next()).A01);
                        }
                    }
                }
            }
            if (!arrayListA02.isEmpty() || !z5) {
                C6407NEf c6407NEf = this.this$0;
                C6403NEb c6403NEb2 = c6407NEf.A03;
                if (c6403NEb2.A1G) {
                    InterfaceC6707NSb interfaceC6707NSb2 = c6407NEf.A00;
                    Hq8 hq8A01 = C6407NEf.A01(c6407NEf);
                    boolean z6 = this.this$0.A03.A0t;
                    int i = this.$sectionIndex;
                    c2835LjL = new C3594Lvb();
                    c2835LjL.A05 = arrayListA02;
                    c2835LjL.A02 = interfaceC6707NSb2;
                    c2835LjL.A04 = c6403NEb2;
                    c2835LjL.A03 = hq8A01;
                    c2835LjL.A01 = hf7;
                    c2835LjL.A06 = z6;
                    c2835LjL.A00 = i;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2835LjL;
                }
                InterfaceC7030Nbz interfaceC7030Nbz = c6407NEf.A02;
                if (interfaceC7030Nbz != null) {
                    return interfaceC7030Nbz.BpR(arrayListA02);
                }
            }
            return null;
        }
        if (!(interfaceC6732NTa instanceof N63)) {
            if (interfaceC6732NTa instanceof N60) {
                InterfaceC6707NSb interfaceC6707NSb3 = this.this$0.A00;
                N5G n5gA01 = AbstractC4955MeP.A01((N60) interfaceC6732NTa);
                C6407NEf c6407NEf2 = this.this$0;
                return new C3543Lum(interfaceC6707NSb3, C6407NEf.A01(c6407NEf2), n5gA01, c6407NEf2.A03, this.$unifiedResponseActionHandlers, this.this$0.A03.A1N, z);
            }
            if (interfaceC6732NTa instanceof N5P) {
                C6407NEf c6407NEf3 = this.this$0;
                return new C3521LuQ(C6407NEf.A01(c6407NEf3), ((N5P) interfaceC6732NTa).A00, c6407NEf3.A03, this.this$0.A03.A1N);
            }
            if (!(interfaceC6732NTa instanceof N5W)) {
                if (interfaceC6732NTa instanceof C6193N5x) {
                    C6407NEf c6407NEf4 = this.this$0;
                    C6612NOj c6612NOjA03 = C6612NOj.A03(c6407NEf4, 80);
                    int i2 = this.$sectionIndex;
                    List list5 = ((C6193N5x) interfaceC6732NTa).A01;
                    if (!list5.isEmpty()) {
                        ArrayList arrayListA03 = 39B.A02(list5);
                        Iterator it3 = list5.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                QJb.A13(c6407NEf4.A04, i2 - 1);
                                break;
                            }
                            InterfaceC6732NTa interfaceC6732NTaA00 = C5307Mm5.A00(it3);
                            if (!(interfaceC6732NTaA00 instanceof N68)) {
                                break;
                            }
                            arrayListA03.add(interfaceC6732NTaA00);
                        }
                    }
                    List list6 = ((C6193N5x) this.$content).A01;
                    C6407NEf c6407NEf5 = this.this$0;
                    C5309Mm7 c5309Mm9 = this.$unifiedResponseActionHandlers;
                    Function0 function0 = this.$onOpenItemCTAClick;
                    if (c6407NEf5.A03.A0j == MGN.A02 && !list6.isEmpty()) {
                        List list7 = ((C6193N5x) this.$content).A01;
                        if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                            Iterator it4 = list7.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    fValueOf = Float.valueOf(4.0f);
                                    break;
                                }
                            } while (C5307Mm5.A00(it4) instanceof N6G);
                        } else {
                            fValueOf = Float.valueOf(4.0f);
                            break;
                        }
                    }
                    csz.A0q(list6, 0);
                    csz.A0f(c5309Mm9);
                    c2835LjL = new GQM();
                    c2835LjL.A01 = list6;
                    c2835LjL.A05 = c6407NEf5;
                    c2835LjL.A04 = c5309Mm9;
                    c2835LjL.A02 = function0;
                    c2835LjL.A03 = c6612NOjA03;
                    c2835LjL.A00 = fValueOf;
                } else {
                    if (!(interfaceC6732NTa instanceof C6188N5s)) {
                        if (interfaceC6732NTa instanceof C6191N5v) {
                            List list8 = ((C6191N5v) interfaceC6732NTa).A00;
                            C6407NEf c6407NEf6 = this.this$0;
                            C5309Mm7 c5309Mm10 = this.$unifiedResponseActionHandlers;
                            Function0 function1 = this.$onOpenItemCTAClick;
                            C4735Man c4735Man = c6407NEf6.A03.A05;
                            Fv6.A1Z(c6407NEf6, c5309Mm10, c4735Man);
                            C2980Llg c2980Llg = new C2980Llg();
                            c2980Llg.A01 = list8;
                            c2980Llg.A04 = c6407NEf6;
                            c2980Llg.A03 = c5309Mm10;
                            c2980Llg.A02 = function1;
                            c2980Llg.A00 = c4735Man;
                            obj = c2980Llg;
                        } else if (interfaceC6732NTa instanceof NEW) {
                            C6407NEf c6407NEf7 = this.this$0;
                            NEW r5 = (NEW) interfaceC6732NTa;
                            InterfaceC6707NSb interfaceC6707NSb4 = c6407NEf7.A00;
                            C6403NEb c6403NEb3 = c6407NEf7.A03;
                            20X r6 = 1Rt.A02;
                            csz.A0n(r5);
                            c2835LjL = new C2898LkM();
                            c2835LjL.A03 = r5;
                            c2835LjL.A01 = interfaceC6707NSb4;
                            c2835LjL.A02 = c6403NEb3;
                            c2835LjL.A00 = r6;
                        } else {
                            if (interfaceC6732NTa instanceof N6J) {
                                N6J n6j = (N6J) interfaceC6732NTa;
                                C6407NEf c6407NEf8 = this.this$0;
                                InterfaceC6707NSb interfaceC6707NSb5 = c6407NEf8.A00;
                                C6403NEb c6403NEb4 = c6407NEf8.A03;
                                csz.A0q(n6j, 0);
                                long j = C3608Lvp.A05;
                                4NT r7 = c6403NEb4.A0V;
                                if (r7 == null) {
                                    r7 = 4NS.A0N();
                                }
                                20X r8 = 1Rt.A02;
                                csz.A0n(n6j);
                                csz.A0f(r7);
                                C3608Lvp c3608Lvp = new C3608Lvp();
                                c3608Lvp.A02 = n6j;
                                c3608Lvp.A01 = interfaceC6707NSb5;
                                c3608Lvp.A03 = r7;
                                c3608Lvp.A00 = r8;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c3608Lvp;
                            }
                            if (interfaceC6732NTa instanceof N6H) {
                                C6407NEf c6407NEf9 = this.this$0;
                                C6403NEb c6403NEb5 = c6407NEf9.A03;
                                if (c6403NEb5.A0w) {
                                    Objects.requireNonNull("DEFAULT");
                                    throw AbstractC1603L6w.A0j("DEFAULT");
                                }
                                Integer num = C3409Lsb.A09;
                                N6H n6h = (N6H) interfaceC6732NTa;
                                L8U l8uA00 = L8U.A00(this.$androidContext, interfaceC6732NTa, c6407NEf9, value2, 49);
                                C6570NMs c6570NMsA00 = C6570NMs.A00(interfaceC6732NTa, c6407NEf9, 162);
                                int i3 = this.$itemPosition;
                                int i4 = this.$itemCount;
                                csz.A0q(n6h, 0);
                                c2835LjL = new C3409Lsb();
                                c2835LjL.A03 = n6h;
                                c2835LjL.A02 = c6403NEb5;
                                c2835LjL.A04 = "RichResponseContainerCore";
                                c2835LjL.A06 = l8uA00;
                                c2835LjL.A05 = c6570NMsA00;
                                c2835LjL.A00 = i3;
                                c2835LjL.A01 = i4;
                            } else if (interfaceC6732NTa instanceof N6L) {
                                C6407NEf c6407NEf10 = this.this$0;
                                N6L n6l = (N6L) interfaceC6732NTa;
                                Context context2 = this.$androidContext;
                                csz.A0q(n6l, 0);
                                if (AbstractC4960MeU.A01(n6l) != null) {
                                    z3 = 18k.A1Y(1B2.A06(), 72344158551162269L);
                                }
                                N6L n6lA00 = AbstractC4960MeU.A00(n6l, z3);
                                C6605NOc c6605NOc = new C6605NOc(8, context2, c6407NEf10, n6lA00);
                                C6570NMs c6570NMsA01 = C6570NMs.A00(n6lA00, c6407NEf10, 160);
                                EnumC4084MBe enumC4084MBe = n6lA00.A06;
                                C6403NEb c6403NEb6 = c6407NEf10.A03;
                                if (enumC4084MBe != null) {
                                    c2835LjL = new C3609Lvq();
                                    c2835LjL.A01 = n6lA00;
                                    c2835LjL.A00 = c6403NEb6;
                                    c2835LjL.A02 = "RichResponseContainerCore";
                                    c2835LjL.A04 = c6605NOc;
                                    c2835LjL.A03 = c6570NMsA01;
                                } else {
                                    if (c6403NEb6.A0v) {
                                        Objects.requireNonNull("DEFAULT");
                                        throw AbstractC1603L6w.A0j("DEFAULT");
                                    }
                                    c2835LjL = new C3390LsI();
                                    c2835LjL.A01 = n6lA00;
                                    c2835LjL.A00 = c6403NEb6;
                                    c2835LjL.A02 = "RichResponseContainerCore";
                                    c2835LjL.A05 = false;
                                    c2835LjL.A04 = c6605NOc;
                                    c2835LjL.A03 = c6570NMsA01;
                                }
                            } else {
                                if (interfaceC6732NTa instanceof C6171N5b) {
                                    C6407NEf.A01(this.this$0);
                                    return null;
                                }
                                if (interfaceC6732NTa instanceof N68) {
                                    return null;
                                }
                                if (interfaceC6732NTa instanceof N6A) {
                                    if (!this.this$0.A03.A0p) {
                                        return null;
                                    }
                                    Objects.requireNonNull("NOOP");
                                    throw AbstractC1603L6w.A0j("NOOP");
                                }
                                if (interfaceC6732NTa instanceof N6F) {
                                    C6407NEf c6407NEf11 = this.this$0;
                                    return new C3564Lv7(8f6.A00(0.0f), null, c6407NEf11.A00, (N6F) interfaceC6732NTa, null, null, null, c6407NEf11.A03.A0V, C6612NOj.A03(c6407NEf11, 79), false);
                                }
                                if (interfaceC6732NTa instanceof C6195N5z) {
                                    C6407NEf c6407NEf12 = this.this$0;
                                    C6403NEb c6403NEb7 = c6407NEf12.A03;
                                    if (c6403NEb7.A1D) {
                                        Context context3 = this.$androidContext;
                                        C5309Mm7 c5309Mm11 = this.$unifiedResponseActionHandlers;
                                        return 1Y8.A0D(c6403NEb7, (C6195N5z) interfaceC6732NTa, new FxY(context3, value, 21), new Hk0(c6407NEf12, 21), new Fxm(21, context3, c6407NEf12, c5309Mm11), c5309Mm11, c6407NEf12);
                                    }
                                } else if (interfaceC6732NTa instanceof N69) {
                                    N69 n69 = (N69) interfaceC6732NTa;
                                    List list9 = n69.A02;
                                    if (this.this$0.A03.A0j == MGN.A02) {
                                        AbstractC5260Mkm.A01(list9);
                                        return null;
                                    }
                                    if (this.$showDateInContainer) {
                                        List list10 = n69.A03;
                                        if (list10 != null) {
                                            list10.isEmpty();
                                        }
                                        if ((list9 == null || list9.isEmpty()) && (list10 == null || list10.isEmpty())) {
                                            C4740Mas c4740Mas = ((N69) this.$content).A04;
                                            if (!((c4740Mas != null ? c4740Mas.A00 : null) instanceof NEU)) {
                                                if (this.this$0.A02 != null) {
                                                    return null;
                                                }
                                            }
                                        }
                                        N69 n610 = (N69) this.$content;
                                        C6407NEf c6407NEf13 = this.this$0;
                                        InterfaceC6707NSb interfaceC6707NSb6 = c6407NEf13.A00;
                                        C6403NEb c6403NEb8 = c6407NEf13.A03;
                                        C5309Mm7 c5309Mm12 = this.$unifiedResponseActionHandlers;
                                        boolean z7 = this.$isInFooter;
                                        csz.A0q(n610, 0);
                                        csz.A0g(c5309Mm12);
                                        c2835LjL = new C3032LmW();
                                        c2835LjL.A02 = n610;
                                        c2835LjL.A00 = interfaceC6707NSb6;
                                        c2835LjL.A01 = c6403NEb8;
                                        c2835LjL.A03 = c5309Mm12;
                                        c2835LjL.A04 = c6407NEf13;
                                        c2835LjL.A05 = z7;
                                    }
                                } else {
                                    if (interfaceC6732NTa instanceof C6178N5i) {
                                        List listA01 = AbstractC5260Mkm.A01(((C6178N5i) interfaceC6732NTa).A04);
                                        Context context4 = this.$androidContext;
                                        C6407NEf c6407NEf14 = this.this$0;
                                        C6605NOc c6605NOc2 = new C6605NOc(9, context4, c6407NEf14, this.$unifiedResponseActionHandlers);
                                        C5167Mi6 c5167Mi6A0C = 1Y8.A0C();
                                        if (c6407NEf14.A03.A15) {
                                            c5167Mi6A0C = new C5167Mi6(false, false, true, true, true, true, true, false, true, false, true, false, false, false, false, true, false, false);
                                        }
                                        return new C3613Lvu(1Rt.A02, c6407NEf14.A01, C6407NEf.A01(c6407NEf14), c5167Mi6A0C, listA01, this.this$0.A03.A0V, c6605NOc2, null);
                                    }
                                    if (interfaceC6732NTa instanceof N65) {
                                        3Bf r9 = Dhh.A0z(true);
                                        N52 n52 = new N52(r9, 10);
                                        InterfaceC6732NTa interfaceC6732NTa2 = this.$content;
                                        N65 n65 = (N65) interfaceC6732NTa2;
                                        C6407NEf c6407NEf15 = this.this$0;
                                        C6403NEb c6403NEb9 = c6407NEf15.A03;
                                        NMU nmu = new NMU(14, this.$androidContext, this.$unifiedResponseActionHandlers, n52, r9, interfaceC6732NTa2, c6407NEf15);
                                        Hq8 hq8A02 = C6407NEf.A01(c6407NEf15);
                                        csz.A0n(n65);
                                        c2835LjL = new C2973LlZ();
                                        c2835LjL.A02 = n65;
                                        c2835LjL.A01 = c6403NEb9;
                                        c2835LjL.A03 = nmu;
                                        c2835LjL.A04 = r9;
                                        c2835LjL.A00 = hq8A02;
                                    } else if (!(interfaceC6732NTa instanceof C6192N5w) && !(interfaceC6732NTa instanceof N64)) {
                                        if (interfaceC6732NTa instanceof N5V) {
                                            if (!this.$showDateInContainer || this.this$0.A02 != null) {
                                                return null;
                                            }
                                        } else if (interfaceC6732NTa instanceof C6170N5a) {
                                            InterfaceC6707NSb interfaceC6707NSb7 = this.this$0.A00;
                                            C6170N5a c6170N5a = (C6170N5a) interfaceC6732NTa;
                                            FwJ fwJA00 = FwJ.A00(this.$unifiedResponseActionHandlers, 42);
                                            csz.A0q(c6170N5a, 1);
                                            c2835LjL = new C2815Lj1();
                                            c2835LjL.A00 = interfaceC6707NSb7;
                                            c2835LjL.A01 = c6170N5a;
                                            c2835LjL.A02 = fwJA00;
                                        } else if (interfaceC6732NTa instanceof N5T) {
                                            N5T n5t = (N5T) interfaceC6732NTa;
                                            C6407NEf c6407NEf16 = this.this$0;
                                            InterfaceC6707NSb interfaceC6707NSb8 = c6407NEf16.A00;
                                            C6403NEb c6403NEb10 = c6407NEf16.A03;
                                            csz.A0q(n5t, 0);
                                            c2835LjL = new C2814Lj0();
                                            c2835LjL.A02 = n5t;
                                            c2835LjL.A00 = interfaceC6707NSb8;
                                            c2835LjL.A01 = c6403NEb10;
                                        } else if (interfaceC6732NTa instanceof C6180N5k) {
                                            if (18k.A1Y(1B2.A09(), 36319677975772184L)) {
                                                C6180N5k c6180N5k = (C6180N5k) this.$content;
                                                C6407NEf c6407NEf17 = this.this$0;
                                                InterfaceC6707NSb interfaceC6707NSb9 = c6407NEf17.A00;
                                                C6403NEb c6403NEb11 = c6407NEf17.A03;
                                                C5309Mm7 c5309Mm13 = this.$unifiedResponseActionHandlers;
                                                18m.A1B(c6180N5k, c6403NEb11, c5309Mm13);
                                                c2835LjL = new C2974Lla();
                                                c2835LjL.A03 = c6180N5k;
                                                c2835LjL.A02 = c6403NEb11;
                                                c2835LjL.A01 = interfaceC6707NSb9;
                                                c2835LjL.A04 = c5309Mm13;
                                                c2835LjL.A00 = hf7;
                                            }
                                        } else if (interfaceC6732NTa instanceof C6186N5q) {
                                            List list11 = ((C6186N5q) interfaceC6732NTa).A00;
                                            C6407NEf c6407NEf18 = this.this$0;
                                            C6403NEb c6403NEb12 = c6407NEf18.A03;
                                            C5309Mm7 c5309Mm14 = this.$unifiedResponseActionHandlers;
                                            long j2 = C3363Lrr.A05;
                                            4HX.A1O(list11, c6407NEf18, c5309Mm14);
                                            C3363Lrr c3363Lrr = new C3363Lrr();
                                            c3363Lrr.A01 = list11;
                                            c3363Lrr.A00 = c6403NEb12;
                                            c3363Lrr.A04 = c6407NEf18;
                                            c3363Lrr.A03 = c5309Mm14;
                                            c3363Lrr.A02 = null;
                                            obj = c3363Lrr;
                                        } else if (interfaceC6732NTa instanceof N5Y) {
                                            InterfaceC7030Nbz interfaceC7030Nbz2 = this.this$0.A02;
                                            if (interfaceC7030Nbz2 != null) {
                                                return interfaceC7030Nbz2.Aut((N5Y) interfaceC6732NTa);
                                            }
                                        } else {
                                            if (interfaceC6732NTa instanceof N62) {
                                                C6407NEf c6407NEf19 = this.this$0;
                                                return new GX8(c6407NEf19.A03, (N62) interfaceC6732NTa, this.$onOpenItemCTAClick, this.$unifiedResponseActionHandlers, c6407NEf19);
                                            }
                                            if (interfaceC6732NTa instanceof C6187N5r) {
                                                String str = ((C6187N5r) interfaceC6732NTa).A00;
                                                C6407NEf c6407NEf20 = this.this$0;
                                                C6403NEb c6403NEb13 = c6407NEf20.A03;
                                                InterfaceC6707NSb interfaceC6707NSb10 = c6407NEf20.A00;
                                                MGV mgv = c6403NEb13.A0A;
                                                boolean z8 = c6403NEb13.A1N;
                                                Iterator itA06 = C5309Mm7.A02(C6404NEc.class, strA00, this.$unifiedResponseActionHandlers);
                                                while (itA06.hasNext()) {
                                                    java.util.Map.Entry entryA1A4 = 001.A1A(itA06);
                                                    5wd r10 = Fv3.A15(entryA1A4);
                                                    Object value5 = entryA1A4.getValue();
                                                    if (Fv4.A1b(C6404NEc.class, r10)) {
                                                        c6404NEc = (C6404NEc) (value5 instanceof C6404NEc ? value5 : null);
                                                        break;
                                                    }
                                                }
                                                csz.A0g(mgv);
                                                c2835LjL = new C3036Lma();
                                                c2835LjL.A04 = str;
                                                c2835LjL.A02 = c6403NEb13;
                                                c2835LjL.A01 = interfaceC6707NSb10;
                                                c2835LjL.A03 = mgv;
                                                c2835LjL.A05 = z8;
                                                c2835LjL.A00 = c6404NEc;
                                            } else if (interfaceC6732NTa instanceof C6189N5t) {
                                                String str2 = ((C6189N5t) interfaceC6732NTa).A00;
                                                c2835LjL = new C2646LgI();
                                                c2835LjL.A00 = str2;
                                            } else {
                                                if (interfaceC6732NTa instanceof C6184N5o) {
                                                    return new GU5();
                                                }
                                                if (interfaceC6732NTa instanceof N6C) {
                                                    C6407NEf c6407NEf21 = this.this$0;
                                                    C6403NEb c6403NEb14 = c6407NEf21.A03;
                                                    N6C n6c = (N6C) interfaceC6732NTa;
                                                    C4740Mas c4740Mas2 = n6c.A02;
                                                    InterfaceC6704NRy interfaceC6704NRy = c4740Mas2 != null ? c4740Mas2.A00 : null;
                                                    NEU neu = interfaceC6704NRy instanceof NEU ? (NEU) interfaceC6704NRy : null;
                                                    MGV mgv2 = c6403NEb14.A09;
                                                    if (mgv2 == null) {
                                                        mgv2 = C3437Lt3.A0A;
                                                    }
                                                    String str3 = n6c.A01;
                                                    Hq8 hq8A03 = C6407NEf.A01(c6407NEf21);
                                                    C5309Mm7 c5309Mm15 = this.$unifiedResponseActionHandlers;
                                                    C6407NEf c6407NEf22 = this.this$0;
                                                    InterfaceC6707NSb interfaceC6707NSb11 = c6407NEf22.A00;
                                                    C6403NEb c6403NEb15 = c6407NEf22.A03;
                                                    boolean z9 = ((N6C) this.$content).A03;
                                                    csz.A0q(mgv2, 2);
                                                    csz.A0g(c5309Mm15);
                                                    Iterator itA14 = AbstractC1601L6u.A14(412);
                                                    if (itA14.hasNext()) {
                                                        itA14.next();
                                                        c2835LjL = new C3436Lt2();
                                                        c2835LjL.A04 = str3;
                                                        c2835LjL.A01 = hq8A03;
                                                        c2835LjL.A03 = mgv2;
                                                        c2835LjL.A06 = c5309Mm15;
                                                        c2835LjL.A05 = neu;
                                                        c2835LjL.A00 = interfaceC6707NSb11;
                                                        c2835LjL.A02 = c6403NEb15;
                                                        c2835LjL.A07 = c6407NEf22;
                                                        c2835LjL.A08 = z9;
                                                    } else {
                                                        C5135MhZ c5135MhZ = C3437Lt3.A0C;
                                                        String str4 = ((N6C) this.$content).A01;
                                                        Hq8 hq8A04 = C6407NEf.A01(this.this$0);
                                                        C5309Mm7 c5309Mm16 = this.$unifiedResponseActionHandlers;
                                                        C6407NEf c6407NEf23 = this.this$0;
                                                        InterfaceC6707NSb interfaceC6707NSb12 = c6407NEf23.A00;
                                                        C6403NEb c6403NEb16 = c6407NEf23.A03;
                                                        boolean z10 = ((N6C) this.$content).A03;
                                                        csz.A0g(c5309Mm16);
                                                        c2835LjL = new C3437Lt3();
                                                        c2835LjL.A04 = str4;
                                                        c2835LjL.A01 = hq8A04;
                                                        c2835LjL.A03 = mgv2;
                                                        c2835LjL.A06 = c5309Mm16;
                                                        c2835LjL.A05 = neu;
                                                        c2835LjL.A00 = interfaceC6707NSb12;
                                                        c2835LjL.A02 = c6403NEb16;
                                                        c2835LjL.A07 = c6407NEf23;
                                                        c2835LjL.A08 = z10;
                                                    }
                                                } else {
                                                    if (interfaceC6732NTa instanceof N5S) {
                                                        String str5 = ((N5S) interfaceC6732NTa).A01;
                                                        InterfaceC6707NSb interfaceC6707NSb13 = this.this$0.A00;
                                                        fumVar = null;
                                                        C6567NMp c6567NMpA08 = C6567NMp.A08(127);
                                                        4NT r11 = 4NS.A0N();
                                                        c2835LjL = new Tk5();
                                                        ((Tk5) c2835LjL).A01 = str5;
                                                        ((Tk5) c2835LjL).A00 = interfaceC6707NSb13;
                                                        ((Tk5) c2835LjL).A06 = c6567NMpA08;
                                                        ((Tk5) c2835LjL).A05 = r11;
                                                        ((Tk5) c2835LjL).A04 = r11;
                                                        ((Tk5) c2835LjL).A03 = null;
                                                        ((Tk5) c2835LjL).A02 = "RESPONSE_CARD";
                                                        ((Tk5) c2835LjL).A07 = null;
                                                    } else if (interfaceC6732NTa instanceof C6177N5h) {
                                                        C6177N5h c6177N5h = (C6177N5h) interfaceC6732NTa;
                                                        String str6 = c6177N5h.A02;
                                                        if (str6 != null) {
                                                            if (18j.A00(76).equals(c6177N5h.A05)) {
                                                                try {
                                                                    UTI.A00(this.$androidContext, this.this$0.A00, c6177N5h.A03, c6177N5h.A01, c6177N5h.A04, str6);
                                                                } catch (Exception e) {
                                                                    AoM aoMA04 = AoL.A04(C6407NEf.A08, 0Rv.A0N, e);
                                                                    AbstractC4953MeN.A01(aoMA04, "bloks_cache_write");
                                                                    AbstractC4953MeN.A00(aoMA04, this.$sectionIndex);
                                                                    aoMA04.A09("bloks_type", ((C6177N5h) this.$content).A03);
                                                                    aoMA04.A09("bloks_uuid", ((C6177N5h) this.$content).A04);
                                                                    aoMA04.A05(this.this$0.A01);
                                                                    aoMA04.A03();
                                                                }
                                                            }
                                                        }
                                                        InterfaceC6707NSb interfaceC6707NSb14 = this.this$0.A00;
                                                        Iterator itA07 = C5309Mm7.A02(YMP.class, strA00, this.$unifiedResponseActionHandlers);
                                                        while (true) {
                                                            if (itA07.hasNext()) {
                                                                java.util.Map.Entry entryA1A5 = 001.A1A(itA07);
                                                                5wd r12 = Fv3.A15(entryA1A5);
                                                                Object value6 = entryA1A5.getValue();
                                                                if (Fv4.A1b(YMP.class, r12)) {
                                                                    if (!(value6 instanceof YMP)) {
                                                                        value6 = null;
                                                                    }
                                                                    YMP ymp = (YMP) value6;
                                                                    if (ymp != null && (mapA0N = ymp.A00(((C6177N5h) this.$content).A03)) != null) {
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                            mapA0N = 4NS.A0N();
                                                            break;
                                                        }
                                                        C6177N5h c6177N5h2 = (C6177N5h) this.$content;
                                                        java.util.Map mapA0q = ANT.A0q("data", c6177N5h2.A01, 02y.A00("type", c6177N5h2.A03), 02y.A00("uuid", c6177N5h2.A04));
                                                        C5309Mm7 c5309Mm17 = this.this$0.A07;
                                                        c5309Mm17.A05(strA00, 18k.A1D(InterfaceC7009Nbe.class));
                                                        java.util.Map map2 = c5309Mm17.A00;
                                                        Iterator itA18 = 001.A17(map2);
                                                        while (itA18.hasNext() && !Fv9.A1X(InterfaceC7009Nbe.class, itA18)) {
                                                        }
                                                        Iterator itA01 = C5309Mm7.A01(InterfaceC7015Nbk.class, strA00, map2, c5309Mm17);
                                                        while (itA01.hasNext() && !Fv9.A1X(InterfaceC7015Nbk.class, itA01)) {
                                                        }
                                                        String str7 = ((C6177N5h) this.$content).A04;
                                                        C6403NEb c6403NEb17 = this.this$0.A03;
                                                        Function1 function2 = c6403NEb17.A0b;
                                                        fumVar = c6403NEb17.A0d;
                                                        C6567NMp c6567NMpA09 = C6567NMp.A08(127);
                                                        c2835LjL = new Tk5();
                                                        ((Tk5) c2835LjL).A01 = "{\"layout\":{\"bloks_payload\":{\"data\":[],\"error_attribution\":{\"logging_id\":\"{\\\"callsite\\\":\\\"{\\\\\\\"product\\\\\\\":\\\\\\\"unified_response\\\\\\\",\\\\\\\"feature\\\\\\\":\\\\\\\"unified_response_loader\\\\\\\",\\\\\\\"oncall\\\\\\\":\\\\\\\"product_elements\\\\\\\"}\\\",\\\"push_phase\\\":\\\"sandcastle\\\",\\\"version\\\":1,\\\"request_id\\\":\\\"A3mdow255sQ42PEqcfke0C1\\\",\\\"www_revision\\\":1035118642}\",\"source_map_id\":\"4V_SZL6N26UrioRCcBeiiw\"},\"tree\":{\"㐈\":{\" \":[{\"㐈\":{\" \":[{\"㐈\":{\",\":\"center\",\"$\":\"center\",\" \":[{\"㕢\":{}}],\"\u0084\":{\"㐸\":{\"D\":\"100%\"}}}}],\"!\":\"40jl90:1\"}}],\"\u0085\":[{\"㾶\":{\"#\":\"\\t(e1w (e24 (e2f (e2a (e56 \\\"failed\\\" (e25 1)) (e1w (e24 1) (e25 0)) null) (e2a (e2a (e56 \\\"resolved_sync\\\" (e25 1)) true (e56 \\\"resolved_async\\\" (e25 1))) (e1w (e24 1) (e25 0)) null))) (e25 0) (e25 2))\",\"\u0087\":[\")\",\"\\t(e2a (e56 (dnt \\\"query_info_8lt3lfs00\\\") null) null (f4g (igq (dnt \\\"query_info_8lt3lfs00\\\")) \\\"resolution_type\\\"))\"]}},{\"㙚\":{\")\":\"\\t(dn1 \\\"com.bloks.www.async.components.BloksURComponentAsyncComponentQuery\\\" (f4i (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\") (dkc (dng \\\"type\\\") (dng \\\"data\\\") (dng \\\"uuid\\\"))) (eud 604800) (fom 16376 36 \\\"fetch\\\" 38 \\\"8lt3lfs00\\\" 40 true 41 false 43 (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\")))\"}}]}},\"component_queries\":[{\"id\":\"8lt3lfs00\",\"targets\":{\"component\":\"40jl90:1\"},\"app_id_expr\":\"\\t(e2f, \\\"com.bloks.www.async.components.BloksURComponentAsyncComponentQuery\\\")\",\"params\":\"\\t(f4i (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\") (dkc (dng \\\"type\\\") (dng \\\"data\\\") (dng \\\"uuid\\\")))\",\"client_params\":\"\\t(f4i (dkc \\\"__ref_store\\\" \\\"__infra_component_did_render\\\") (dkc (f6m 6) null))\",\"cache_ttl_expr\":\"\\t(eud 604800)\",\"is_scoped\":true}]}}}\n";
                                                        ((Tk5) c2835LjL).A00 = interfaceC6707NSb14;
                                                        ((Tk5) c2835LjL).A06 = c6567NMpA09;
                                                        ((Tk5) c2835LjL).A05 = mapA0q;
                                                        ((Tk5) c2835LjL).A04 = mapA0N;
                                                        ((Tk5) c2835LjL).A03 = str7;
                                                        ((Tk5) c2835LjL).A02 = "RESPONSE_CARD";
                                                        ((Tk5) c2835LjL).A07 = function2;
                                                    } else if (interfaceC6732NTa instanceof N6E) {
                                                        N6E n6e = (N6E) interfaceC6732NTa;
                                                        if (n6e.A04 == 0Rv.A01) {
                                                            C5309Mm7 c5309Mm18 = this.$unifiedResponseActionHandlers;
                                                            C6403NEb c6403NEb18 = this.this$0.A03;
                                                            boolean z11 = c6403NEb18.A11;
                                                            String str8 = c6403NEb18.A0J;
                                                            java.util.Map map3 = C3586LvT.A04;
                                                            csz.A0q(c5309Mm18, 1);
                                                            c2835LjL = new C3586LvT();
                                                            c2835LjL.A00 = n6e;
                                                            c2835LjL.A02 = c5309Mm18;
                                                            c2835LjL.A03 = z11;
                                                            c2835LjL.A01 = str8;
                                                        } else {
                                                            C6407NEf c6407NEf24 = this.this$0;
                                                            InterfaceC6707NSb interfaceC6707NSb15 = c6407NEf24.A00;
                                                            C6403NEb c6403NEb19 = c6407NEf24.A03;
                                                            boolean z12 = c6403NEb19.A0t;
                                                            int i5 = this.$sectionIndex;
                                                            Function1 function3 = c6403NEb19.A0a;
                                                            boolean z13 = !z4;
                                                            Float f = c6403NEb19.A0B;
                                                            Float f2 = c6403NEb19.A0C;
                                                            C4713MaP c4713MaP = c6407NEf24.A01;
                                                            java.util.Map map4 = c6403NEb19.A0V;
                                                            Set set = C3459LtP.A0D;
                                                            csz.A0d(map4);
                                                            c2835LjL = new C3459LtP();
                                                            c2835LjL.A04 = n6e;
                                                            c2835LjL.A02 = interfaceC6707NSb15;
                                                            c2835LjL.A01 = hf7;
                                                            c2835LjL.A09 = z12;
                                                            c2835LjL.A00 = i5;
                                                            c2835LjL.A08 = function3;
                                                            c2835LjL.A0A = z13;
                                                            c2835LjL.A05 = f;
                                                            c2835LjL.A06 = f2;
                                                            c2835LjL.A03 = c4713MaP;
                                                            c2835LjL.A07 = map4;
                                                        }
                                                    } else if (interfaceC6732NTa instanceof N6G) {
                                                        boolean z14 = this.$isInHScroll;
                                                        N6G n6g = (N6G) interfaceC6732NTa;
                                                        C6407NEf c6407NEf25 = this.this$0;
                                                        InterfaceC6707NSb interfaceC6707NSb16 = c6407NEf25.A00;
                                                        C6403NEb c6403NEb20 = c6407NEf25.A03;
                                                        if (z14) {
                                                            java.util.Map map5 = c6403NEb20.A0V;
                                                            20X r13 = 1Rt.A02;
                                                            csz.A0q(n6g, 0);
                                                            csz.A0q(map5, 2);
                                                            c2835LjL = new C3030LmU();
                                                            c2835LjL.A02 = n6g;
                                                            c2835LjL.A01 = interfaceC6707NSb16;
                                                            c2835LjL.A05 = map5;
                                                            c2835LjL.A00 = r13;
                                                            c2835LjL.A04 = null;
                                                            c2835LjL.A03 = null;
                                                        } else {
                                                            java.util.Map map6 = c6403NEb20.A0V;
                                                            20X r14 = 1Rt.A02;
                                                            csz.A0q(n6g, 0);
                                                            csz.A0q(map6, 2);
                                                            c2835LjL = new C3031LmV();
                                                            c2835LjL.A02 = n6g;
                                                            c2835LjL.A01 = interfaceC6707NSb16;
                                                            c2835LjL.A05 = map6;
                                                            c2835LjL.A00 = r14;
                                                            c2835LjL.A04 = null;
                                                            c2835LjL.A03 = null;
                                                        }
                                                    } else if (interfaceC6732NTa instanceof C6182N5m) {
                                                        C6182N5m c6182N5m = (C6182N5m) interfaceC6732NTa;
                                                        C6403NEb c6403NEb21 = this.this$0.A03;
                                                        java.util.Map map7 = c6403NEb21.A0V;
                                                        boolean z15 = c6403NEb21.A10;
                                                        String strA01 = MUI.A00(c6182N5m, map7);
                                                        if (strA01 != null) {
                                                            C6407NEf c6407NEf26 = this.this$0;
                                                            C5008MfH c5008MfH = C5008MfH.A00;
                                                            InterfaceC6707NSb interfaceC6707NSb17 = c6407NEf26.A00;
                                                            synchronized (c5008MfH) {
                                                                WeakHashMap weakHashMap = C5008MfH.A01;
                                                                Object obj3 = weakHashMap.get(interfaceC6707NSb17);
                                                                Object obj4 = obj3;
                                                                if (obj3 == null) {
                                                                    WeakHashMap weakHashMap2 = new WeakHashMap();
                                                                    weakHashMap.put(interfaceC6707NSb17, weakHashMap2);
                                                                    obj4 = weakHashMap2;
                                                                }
                                                                WeakHashMap weakHashMap3 = (WeakHashMap) obj4;
                                                                WeakReference weakReference = (WeakReference) weakHashMap3.get(strA01);
                                                                if (weakReference == null || (soccerRefreshSource = (SoccerRefreshSource) weakReference.get()) == null) {
                                                                    NHr nHr = new NHr(18k.A10(interfaceC6707NSb17), null);
                                                                    soccerRefreshSource = new SoccerRefreshSource();
                                                                    soccerRefreshSource.A01 = strA01;
                                                                    soccerRefreshSource.A02 = nHr;
                                                                    3Bf r15 = 3Bd.A00((Object) null);
                                                                    soccerRefreshSource.A03 = r15;
                                                                    soccerRefreshSource.A00 = 001.A0V();
                                                                    soccerRefreshSource.A04 = Dhg.A10((5Jf) null, r15);
                                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    weakHashMap3.remove(strA01);
                                                                    weakHashMap3.put(strA01, 18k.A10(soccerRefreshSource));
                                                                }
                                                            }
                                                        }
                                                        20X r16 = 1Rt.A02;
                                                        c2835LjL = new C3631LwD();
                                                        c2835LjL.A01 = c6182N5m;
                                                        c2835LjL.A04 = map7;
                                                        c2835LjL.A06 = z15;
                                                        c2835LjL.A05 = z;
                                                        c2835LjL.A02 = null;
                                                        c2835LjL.A00 = r16;
                                                        c2835LjL.A03 = soccerRefreshSource;
                                                    } else if (!(interfaceC6732NTa instanceof C6176N5g)) {
                                                        if ((interfaceC6732NTa instanceof NEZ) || (interfaceC6732NTa instanceof C6190N5u)) {
                                                            return null;
                                                        }
                                                        if (interfaceC6732NTa instanceof N6D) {
                                                            C6407NEf c6407NEf27 = this.this$0;
                                                            Context context5 = this.$androidContext;
                                                            N6D n6d = (N6D) interfaceC6732NTa;
                                                            csz.A0q(n6d, 0);
                                                            Hf9 hf9 = new Hf9();
                                                            hf9.A00 = n6d;
                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            1NX r17 = c6407NEf27.Fzd(context5, this.$onOpenItemCTAClick, this.$unifiedResponseActionHandlers, hf9, this.$sectionIndex, this.$itemPosition, this.$itemCount, this.$isBottomSection, this.$useTextStreamingCallback, this.$showDateInContainer, this.$isInHScroll, this.$isInFooter);
                                                            if (r17 != null) {
                                                                return r17;
                                                            }
                                                            if (this.this$0.A02 != null) {
                                                                return null;
                                                            }
                                                        } else if (interfaceC6732NTa instanceof C6183N5n) {
                                                            if (this.this$0.A02 != null) {
                                                                return null;
                                                            }
                                                        } else if (interfaceC6732NTa instanceof C6402NEa) {
                                                            if (this.this$0.A02 != null) {
                                                                return null;
                                                            }
                                                        } else if (interfaceC6732NTa instanceof N6K) {
                                                            N6K n6k = (N6K) interfaceC6732NTa;
                                                            C6403NEb c6403NEb22 = this.this$0.A03;
                                                            Hiq hiq = new Hiq(14, interfaceC6732NTa, this.$unifiedResponseActionHandlers, this.$androidContext);
                                                            csz.A0q(n6k, 0);
                                                            c2835LjL = new C3510LuE();
                                                            c2835LjL.A01 = n6k;
                                                            c2835LjL.A00 = c6403NEb22;
                                                            c2835LjL.A02 = hiq;
                                                        } else if (interfaceC6732NTa instanceof N66) {
                                                            C6407NEf c6407NEf28 = this.this$0;
                                                            1D6 r18 = new 1D6();
                                                            r18.put("feature_type", "rich_response_card");
                                                            r18.put("source", "chat");
                                                            N66 n66 = (N66) interfaceC6732NTa;
                                                            String str9 = n66.A03;
                                                            if (str9 != null && !QJX.A19(str9)) {
                                                                r18.put("upsell_title", str9);
                                                            }
                                                            String str10 = n66.A01;
                                                            if (str10 != null && !QJX.A19(str10)) {
                                                                r18.put("upsell_body", str10);
                                                            }
                                                            String str11 = n66.A00;
                                                            if (str11 != null) {
                                                                r18.put("quota_type", str11);
                                                            }
                                                            String str12 = n66.A02;
                                                            if (str12 != null) {
                                                                r18.put("meter_usage_type", str12);
                                                            }
                                                            MOU mou = (MOU) QJb.A0y(n66.A04);
                                                            if (mou != null) {
                                                                r18.put("cta_label", mou.A02);
                                                                String str13 = mou.A00;
                                                                if (!QJX.A19(str13)) {
                                                                    r18.put("cta_action", str13);
                                                                }
                                                                String str14 = mou.A01;
                                                                if (str14 != null && !QJX.A19(str14)) {
                                                                    r18.put("cta_url", str14);
                                                                }
                                                            }
                                                            java.util.Map mapA06 = r18.A06();
                                                            java.util.Map map8 = mapA06.isEmpty() ? null : mapA06;
                                                            if (c6407NEf28.A03.A1R && c6407NEf28.A06.compareAndSet(false, true)) {
                                                                001.A07().post(new RunnableC6274N9b(map8));
                                                            }
                                                            InterfaceC6707NSb interfaceC6707NSb18 = c6407NEf28.A00;
                                                            C6570NMs c6570NMsA02 = C6570NMs.A00(map8, c6407NEf28, 161);
                                                            C6563NMl c6563NMlA03 = C6563NMl.A03(map8, 112);
                                                            c2835LjL = new C2901LkP();
                                                            c2835LjL.A01 = n66;
                                                            c2835LjL.A00 = interfaceC6707NSb18;
                                                            c2835LjL.A03 = c6570NMsA02;
                                                            c2835LjL.A02 = c6563NMlA03;
                                                        } else if (interfaceC6732NTa instanceof N6I) {
                                                            if (this.this$0.A02 != null) {
                                                                csz.A0q(interfaceC6732NTa, 1);
                                                            }
                                                            C6407NEf c6407NEf29 = this.this$0;
                                                            C6403NEb c6403NEb23 = c6407NEf29.A03;
                                                            if (c6403NEb23.A0j == MGN.A06) {
                                                                Context context6 = this.$androidContext;
                                                                N6I n6i = (N6I) this.$content;
                                                                csz.A0q(n6i, 0);
                                                                C6412NEk c6412NEk = new C6412NEk();
                                                                c6412NEk.A00 = n6i;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                return c6407NEf29.Fzd(context6, this.$onOpenItemCTAClick, this.$unifiedResponseActionHandlers, c6412NEk, this.$sectionIndex, this.$itemPosition, this.$itemCount, this.$isBottomSection, this.$useTextStreamingCallback, this.$showDateInContainer, this.$isInHScroll, this.$isInFooter);
                                                            }
                                                            boolean z16 = c6403NEb23.A0x;
                                                            N6I n6i2 = (N6I) this.$content;
                                                            InterfaceC6707NSb interfaceC6707NSb19 = c6407NEf29.A00;
                                                            java.util.Map map9 = c6403NEb23.A0V;
                                                            C5309Mm7 c5309Mm19 = this.$unifiedResponseActionHandlers;
                                                            long j3 = C3391LsJ.A0I;
                                                            20X r19 = 1Rt.A02;
                                                            4HX.A0z(0, 2, n6i2, c5309Mm19, map9);
                                                            c2835LjL = new C3391LsJ();
                                                            c2835LjL.A02 = n6i2;
                                                            c2835LjL.A01 = interfaceC6707NSb19;
                                                            c2835LjL.A04 = c5309Mm19;
                                                            c2835LjL.A03 = map9;
                                                            c2835LjL.A00 = r19;
                                                            c2835LjL.A05 = z16;
                                                        } else {
                                                            if (interfaceC6732NTa instanceof C6174N5e) {
                                                                C5309Mm7 c5309Mm20 = this.$unifiedResponseActionHandlers;
                                                                Context context7 = this.$androidContext;
                                                                C6615NOm c6615NOmA04 = C6615NOm.A04(context7, c5309Mm20, 104);
                                                                C6407NEf c6407NEf30 = this.this$0;
                                                                C6605NOc c6605NOc3 = new C6605NOc(10, context7, c6407NEf30, c5309Mm20);
                                                                FxY fxY = new FxY(context7, c5309Mm20, 22);
                                                                InterfaceC6707NSb interfaceC6707NSb20 = c6407NEf30.A00;
                                                                C6174N5e c6174N5e = (C6174N5e) interfaceC6732NTa;
                                                                C6403NEb c6403NEb24 = c6407NEf30.A03;
                                                                Hq8 hq8A05 = C6407NEf.A01(c6407NEf30);
                                                                csz.A0q(context7, 0);
                                                                csz.A0q(c6174N5e, 2);
                                                                Iterator itA15 = AbstractC1601L6u.A14(409);
                                                                while (itA15.hasNext()) {
                                                                    itA15.next();
                                                                    if (c6403NEb24.A0j == MGN.A06) {
                                                                        C6605NOc c6605NOc4 = new C6605NOc(2, context7, interfaceC6707NSb20, c6605NOc3);
                                                                        c2835LjL = new C3542Lul();
                                                                        c2835LjL.A00 = interfaceC6707NSb20;
                                                                        c2835LjL.A03 = c6174N5e;
                                                                        c2835LjL.A02 = c6403NEb24;
                                                                        c2835LjL.A01 = hq8A05;
                                                                        c2835LjL.A05 = c6615NOmA04;
                                                                        c2835LjL.A06 = c6605NOc4;
                                                                        c2835LjL.A04 = fxY;
                                                                    }
                                                                }
                                                                C6407NEf c6407NEf31 = this.this$0;
                                                                InterfaceC6707NSb interfaceC6707NSb21 = c6407NEf31.A00;
                                                                C6174N5e c6174N5e2 = (C6174N5e) this.$content;
                                                                C6403NEb c6403NEb25 = c6407NEf31.A03;
                                                                Hq8 hq8A06 = C6407NEf.A01(c6407NEf31);
                                                                csz.A0q(c6174N5e2, 1);
                                                                C3408Lsa c3408Lsa = new C3408Lsa();
                                                                c3408Lsa.A00 = interfaceC6707NSb21;
                                                                c3408Lsa.A03 = c6174N5e2;
                                                                c3408Lsa.A02 = c6403NEb25;
                                                                c3408Lsa.A01 = hq8A06;
                                                                c3408Lsa.A05 = c6615NOmA04;
                                                                c3408Lsa.A06 = c6605NOc3;
                                                                c3408Lsa.A04 = fxY;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                return c3408Lsa;
                                                            }
                                                            if (interfaceC6732NTa instanceof NEX) {
                                                                if (this.this$0.A03.A0E == 0Rv.A01) {
                                                                    Iterator itA08 = C5309Mm7.A02(InterfaceC7024Nbt.class, strA00, this.$unifiedResponseActionHandlers);
                                                                    while (true) {
                                                                        if (!itA08.hasNext()) {
                                                                            value3 = null;
                                                                            break;
                                                                        }
                                                                        java.util.Map.Entry entryA1A6 = 001.A1A(itA08);
                                                                        5wd r20 = Fv3.A15(entryA1A6);
                                                                        value3 = entryA1A6.getValue();
                                                                        if (Fv4.A1b(InterfaceC7024Nbt.class, r20)) {
                                                                            if (!(value3 instanceof InterfaceC7024Nbt)) {
                                                                                value3 = null;
                                                                                break;
                                                                            }
                                                                            break;
                                                                        }
                                                                    }
                                                                    NEX nex = (NEX) this.$content;
                                                                    C6403NEb c6403NEb26 = this.this$0.A03;
                                                                    C6615NOm c6615NOmA05 = value3 != null ? C6615NOm.A04(this.$androidContext, value3, 103) : null;
                                                                    csz.A0n(nex);
                                                                    c2835LjL = new C3509LuD();
                                                                    c2835LjL.A01 = nex;
                                                                    c2835LjL.A00 = c6403NEb26;
                                                                    c2835LjL.A02 = c6615NOmA05;
                                                                }
                                                            } else if (interfaceC6732NTa instanceof C6179N5j) {
                                                                C6407NEf c6407NEf32 = this.this$0;
                                                                InterfaceC6707NSb interfaceC6707NSb22 = c6407NEf32.A00;
                                                                C6179N5j c6179N5j = (C6179N5j) interfaceC6732NTa;
                                                                C6403NEb c6403NEb27 = c6407NEf32.A03;
                                                                C6407NEf.A01(c6407NEf32);
                                                                csz.A0q(c6179N5j, 1);
                                                                Function1 g0z = !c6403NEb27.A1B ? null : new G0Z(54, interfaceC6707NSb22, 7Br.A1D(), c6179N5j);
                                                                c2835LjL = new C3305Lqv();
                                                                c2835LjL.A01 = c6179N5j;
                                                                c2835LjL.A00 = c6403NEb27;
                                                                c2835LjL.A02 = g0z;
                                                            } else if (!(interfaceC6732NTa instanceof N5U) && !(interfaceC6732NTa instanceof N61)) {
                                                                if (interfaceC6732NTa instanceof N5Z) {
                                                                    N5Z n5z = (N5Z) interfaceC6732NTa;
                                                                    C6407NEf c6407NEf33 = this.this$0;
                                                                    InterfaceC6707NSb interfaceC6707NSb23 = c6407NEf33.A00;
                                                                    C6403NEb c6403NEb28 = c6407NEf33.A03;
                                                                    csz.A0q(n5z, 0);
                                                                    Iterator itA16 = AbstractC1601L6u.A14(412);
                                                                    if (!itA16.hasNext()) {
                                                                        return null;
                                                                    }
                                                                    itA16.next();
                                                                    C2821Lj7 c2821Lj7 = new C2821Lj7();
                                                                    c2821Lj7.A02 = n5z;
                                                                    c2821Lj7.A00 = interfaceC6707NSb23;
                                                                    c2821Lj7.A01 = c6403NEb28;
                                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    return c2821Lj7;
                                                                }
                                                                if (!(interfaceC6732NTa instanceof N5Q)) {
                                                                    if (interfaceC6732NTa instanceof N67) {
                                                                        if (!this.this$0.A03.A1J) {
                                                                            Iterator itA09 = C5309Mm7.A02(Hq7.class, strA00, this.$unifiedResponseActionHandlers);
                                                                            while (true) {
                                                                                if (!itA09.hasNext()) {
                                                                                    hq7 = null;
                                                                                    break;
                                                                                }
                                                                                java.util.Map.Entry entryA1A7 = 001.A1A(itA09);
                                                                                5wd r21 = Fv3.A15(entryA1A7);
                                                                                Object value7 = entryA1A7.getValue();
                                                                                if (Fv4.A1b(Hq7.class, r21)) {
                                                                                    if (!(value7 instanceof Hq7)) {
                                                                                        value7 = null;
                                                                                    }
                                                                                    hq7 = (Hq7) value7;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            C6407NEf c6407NEf34 = this.this$0;
                                                                            C6403NEb c6403NEb29 = c6407NEf34.A03;
                                                                            InterfaceC6732NTa interfaceC6732NTa3 = this.$content;
                                                                            N67 n67 = (N67) interfaceC6732NTa3;
                                                                            Context context8 = this.$androidContext;
                                                                            Hiq hiq2 = new Hiq(15, hq7, interfaceC6732NTa3, context8);
                                                                            Fvu fvu = new Fvu(129, interfaceC6732NTa3, c6407NEf34, this.$unifiedResponseActionHandlers);
                                                                            MGY mgy = c6403NEb29.A08;
                                                                            String strBGq = hq7 != null ? hq7.BGq(context8, n67.A00) : null;
                                                                            Function0 function4 = this.this$0.A03.A0W;
                                                                            csz.A0q(n67, 1);
                                                                            long j4 = C3426Lss.A09;
                                                                            20X r22 = 1Rt.A02;
                                                                            C3426Lss c3426Lss = new C3426Lss();
                                                                            c3426Lss.A01 = n67;
                                                                            c3426Lss.A06 = hiq2;
                                                                            c3426Lss.A05 = fvu;
                                                                            c3426Lss.A00 = r22;
                                                                            c3426Lss.A02 = mgy;
                                                                            c3426Lss.A03 = strBGq;
                                                                            c3426Lss.A04 = function4;
                                                                            c3426Lss.A07 = false;
                                                                            obj = c3426Lss;
                                                                        }
                                                                    } else if (interfaceC6732NTa instanceof C6194N5y) {
                                                                        String str15 = ((C6194N5y) interfaceC6732NTa).A00;
                                                                        QJa qJa = QJa.A00;
                                                                        c2835LjL = new C2835LjL();
                                                                        c2835LjL.A00 = str15;
                                                                        c2835LjL.A01 = null;
                                                                        c2835LjL.A02 = qJa;
                                                                    } else if (interfaceC6732NTa instanceof N5X) {
                                                                        return null;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (this.this$0.A03.A1E && !((C6176N5g) interfaceC6732NTa).A03.isEmpty()) {
                                                        C6182N5m c6182N5m2 = (C6182N5m) QJb.A0x(((C6176N5g) this.$content).A03);
                                                        C6176N5g c6176N5g = (C6176N5g) this.$content;
                                                        if (this.$isBottomSection) {
                                                            z2 = this.this$0.A03.A0n;
                                                        }
                                                        C6403NEb c6403NEb30 = this.this$0.A03;
                                                        java.util.Map map10 = c6403NEb30.A0V;
                                                        boolean z17 = c6403NEb30.A10;
                                                        20X r23 = 1Rt.A02;
                                                        csz.A0q(c6182N5m2, 0);
                                                        csz.A0q(map10, 1);
                                                        c2835LjL = new C3631LwD();
                                                        c2835LjL.A01 = c6182N5m2;
                                                        c2835LjL.A04 = map10;
                                                        c2835LjL.A06 = z17;
                                                        c2835LjL.A05 = z2;
                                                        c2835LjL.A02 = c6176N5g;
                                                        c2835LjL.A00 = r23;
                                                        c2835LjL.A03 = null;
                                                    }
                                                    ((Tk5) c2835LjL).A08 = fumVar;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return obj;
                    }
                    Function0 function5 = this.this$0.A03.A0Y;
                    if (function5 != null ? 18m.A1b(function5) : AbstractC1603L6w.A1Y()) {
                        Context context9 = this.$androidContext;
                        C6407NEf c6407NEf35 = this.this$0;
                        InterfaceC6707NSb interfaceC6707NSb24 = c6407NEf35.A00;
                        N5H n5h = ((C6188N5s) this.$content).A00;
                        C6403NEb c6403NEb31 = c6407NEf35.A03;
                        Function0 function6 = this.$onOpenItemCTAClick;
                        Hq8 hq8A07 = C6407NEf.A01(c6407NEf35);
                        C6407NEf c6407NEf36 = this.this$0;
                        return MU5.A00(context9, interfaceC6707NSb24, c6407NEf36.A01, hq8A07, n5h, c6403NEb31, function6, C6612NOj.A03(c6407NEf36, 78), this.$unifiedResponseActionHandlers, z);
                    }
                    C6407NEf c6407NEf37 = this.this$0;
                    InterfaceC6707NSb interfaceC6707NSb25 = c6407NEf37.A00;
                    N5H n5h2 = ((C6188N5s) this.$content).A00;
                    C6403NEb c6403NEb32 = c6407NEf37.A03;
                    Function0 function7 = this.$onOpenItemCTAClick;
                    Hq8 hq8A08 = C6407NEf.A01(c6407NEf37);
                    C5309Mm7 c5309Mm21 = this.$unifiedResponseActionHandlers;
                    C6564NMm c6564NMmA05 = C6564NMm.A05(149);
                    C6564NMm c6564NMmA06 = C6564NMm.A05(150);
                    csz.A0i(c5309Mm21);
                    c2835LjL = new C3555Luy();
                    c2835LjL.A00 = interfaceC6707NSb25;
                    c2835LjL.A02 = n5h2;
                    c2835LjL.A03 = c6403NEb32;
                    c2835LjL.A05 = function7;
                    c2835LjL.A01 = hq8A08;
                    c2835LjL.A07 = c5309Mm21;
                    c2835LjL.A06 = c6564NMmA05;
                    c2835LjL.A04 = c6564NMmA06;
                    c2835LjL.A08 = z;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2835LjL;
            }
            if (C5267Mkt.A01(this.this$0.A00)) {
                Iterator itA010 = C5309Mm7.A02(InterfaceC7027Nbw.class, strA00, this.$unifiedResponseActionHandlers);
                while (itA010.hasNext()) {
                    java.util.Map.Entry entryA1A8 = 001.A1A(itA010);
                    5wd r24 = Fv3.A15(entryA1A8);
                    Object value8 = entryA1A8.getValue();
                    if (Fv4.A1b(InterfaceC7027Nbw.class, r24)) {
                        if (!(value8 instanceof InterfaceC7027Nbw) || value8 == null) {
                            break;
                        }
                        C6403NEb c6403NEb33 = this.this$0.A03;
                        if (c6403NEb33.A0j == MGN.A06) {
                            N5W n5w = (N5W) this.$content;
                            L7X l7xA00 = L7X.A00(value8, this.$sectionIndex, 42);
                            20X r25 = 1Rt.A02;
                            csz.A0n(n5w);
                            c2835LjL = new C2900LkO();
                            c2835LjL.A02 = n5w;
                            c2835LjL.A01 = c6403NEb33;
                            c2835LjL.A03 = l7xA00;
                            c2835LjL.A00 = r25;
                        }
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c2835LjL;
                    }
                }
                5lx r26 = C3634LwG.A05;
                N5W n5w2 = (N5W) this.$content;
                C6407NEf c6407NEf38 = this.this$0;
                C6403NEb c6403NEb34 = c6407NEf38.A03;
                InterfaceC6707NSb interfaceC6707NSb26 = c6407NEf38.A00;
                Hq8 hq8A09 = C6407NEf.A01(c6407NEf38);
                C5309Mm7 c5309Mm22 = this.$unifiedResponseActionHandlers;
                7Bs.A1O(n5w2, c6403NEb34, c5309Mm22);
                c2835LjL = new C3634LwG();
                c2835LjL.A03 = n5w2;
                c2835LjL.A02 = c6403NEb34;
                c2835LjL.A00 = interfaceC6707NSb26;
                c2835LjL.A01 = hq8A09;
                c2835LjL.A04 = c5309Mm22;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2835LjL;
            }
        } else if (!((N63) interfaceC6732NTa).A01.isEmpty()) {
            C6407NEf c6407NEf39 = this.this$0;
            Integer num2 = C3612Lvt.A09;
            InterfaceC6707NSb interfaceC6707NSb27 = c6407NEf39.A00;
            N5F n5fA00 = AbstractC4955MeP.A00((N63) this.$content);
            C6407NEf c6407NEf40 = this.this$0;
            C6403NEb c6403NEb35 = c6407NEf40.A03;
            Hq8 hq8A010 = C6407NEf.A01(c6407NEf40);
            C6403NEb c6403NEb36 = this.this$0.A03;
            return new C3612Lvt(1Rt.A02, interfaceC6707NSb27, hq8A010, n5fA00, c6403NEb35, this.$unifiedResponseActionHandlers, c6403NEb36.A0t, c6403NEb36.A1N);
        }
        return null;
    }
}
