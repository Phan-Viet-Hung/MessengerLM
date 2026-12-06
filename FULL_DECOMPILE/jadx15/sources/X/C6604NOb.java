package X;

import android.view.MotionEvent;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.xapp.messaging.composer.expandable.event.ToggleInlineSearchBarEvent;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6604NOb extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6604NOb(Function1 function1) {
        super(1);
        this.$t = 13;
        this.A01 = true;
        this.A00 = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:109:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0202  */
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
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4, 0Up {
        boolean zA00;
        boolean z;
        int i;
        boolean z2;
        String str;
        FeedbackMedia feedbackMedia;
        77w r0;
        Function0 function0;
        Function1 function1;
        Object objValueOf;
        switch (this.$t) {
            case 0:
                1R7 r2 = Fv3.A0L(obj);
                if (this.A01) {
                    AbstractC5180MiP.A02(r2.A00(), MDZ.TOGGLE_ON);
                }
                ((LHY) this.A00).A04.invoke(r2);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                MZN mzn = (MZN) obj;
                csz.A0n(mzn);
                Function1 function2 = (Function1) this.A00;
                if (function2 != null && this.A01) {
                    function2.invoke(mzn.A00());
                }
                zA00 = this.A01 && function2 != null;
                return Boolean.valueOf(zA00);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(obj);
                if (!this.A01 && (function1 = ((C3583LvQ) this.A00).A0T) != null) {
                    function1.invoke(obj);
                }
                return Unit.INSTANCE;
            case 3:
                1R2 r10 = (1R2) obj;
                zA00 = false;
                csz.A0q(r10, 0);
                MotionEvent motionEventA00 = r10.A00();
                View viewA01 = r10.A01();
                boolean z3 = this.A01;
                C4681MZi c4681MZi = (C4681MZi) this.A00;
                csz.A0g(c4681MZi);
                if (motionEventA00.getActionMasked() == 0 && viewA01.getWidth() > 0 && viewA01.getHeight() > 0) {
                    float fA02 = 64.0f * AbstractC1602L6v.A02(viewA01);
                    if (motionEventA00.getY() >= AbstractC1600L6t.A03(viewA01) - fA02) {
                        z = motionEventA00.getY() < AbstractC1600L6t.A03(viewA01);
                    }
                    float x = motionEventA00.getX();
                    if (z3) {
                        if (x >= AbstractC1600L6t.A02(viewA01) - fA02) {
                            i = (motionEventA00.getX() > AbstractC1600L6t.A02(viewA01) ? 1 : (motionEventA00.getX() == AbstractC1600L6t.A02(viewA01) ? 0 : -1));
                            z2 = true;
                            if (i >= 0) {
                            }
                        }
                        if (z && z2) {
                            c4681MZi.A01 = Long.valueOf(motionEventA00.getDownTime());
                        }
                    } else {
                        if (x >= 0.0f) {
                            i = (motionEventA00.getX() > fA02 ? 1 : (motionEventA00.getX() == fA02 ? 0 : -1));
                            z2 = true;
                            if (i >= 0) {
                            }
                        }
                        if (z) {
                            c4681MZi.A01 = Long.valueOf(motionEventA00.getDownTime());
                        }
                    }
                    z2 = false;
                    if (z) {
                        c4681MZi.A01 = Long.valueOf(motionEventA00.getDownTime());
                    }
                }
                return Boolean.valueOf(zA00);
            case 4:
                function1 = ((CommunityCreationRequestToJoinToggleImplementation) this.A00).A07;
                objValueOf = Boolean.valueOf(this.A01);
                function1.invoke(objValueOf);
                return Unit.INSTANCE;
            case 5:
            case 14:
            default:
                if (this.A01) {
                    function0 = (Function0) this.A00;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 6:
                if (!this.A01) {
                    function0 = ((C3167Loh) this.A00).A06;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 7:
                Uqe uqe = (Uqe) obj;
                csz.A0n(uqe);
                if (this.A01 && uqe.A00 == 2131429624) {
                    ((GRT) this.A00).A06.invoke();
                } else {
                    zA00 = Uqe.A00(uqe);
                }
                return Boolean.valueOf(zA00);
            case 8:
                NotesAudienceControlType notesAudienceControlType = (NotesAudienceControlType) obj;
                csz.A0n(notesAudienceControlType);
                if (!this.A01) {
                    function1 = ((C3605Lvm) this.A00).A0E;
                    M0b m0b = new M0b();
                    m0b.A00 = notesAudienceControlType;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objValueOf = m0b;
                    function1.invoke(objValueOf);
                }
                return Unit.INSTANCE;
            case 9:
                1PO r11 = (1PO) obj;
                csz.A0n(r11);
                int width = r11.A01().getWidth();
                int actionMasked = r11.A00().getActionMasked();
                if (width > 0 && actionMasked != 3) {
                    float x2 = r11.A00().getX() / width;
                    Function1 function3 = (Function1) this.A00;
                    if (this.A01) {
                        x2 = 1.0f - x2;
                    }
                    function3.invoke(Float.valueOf(x2));
                }
                return 001.A0M();
            case 10:
                if (this.A01) {
                    function0 = ((C3046Lmk) this.A00).A04;
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 11:
                float f = -Math.min(18k.A02(obj), ((C4326MKx) this.A00).A01);
                if (this.A01) {
                    f = -f;
                }
                return Float.valueOf(f);
            case 12:
                6QX r3 = (6QX) this.A00;
                5Hh r4 = r3.A0A;
                ToggleInlineSearchBarEvent toggleInlineSearchBarEvent = new ToggleInlineSearchBarEvent();
                toggleInlineSearchBarEvent.A00 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4.Amc(toggleInlineSearchBarEvent);
                if (!this.A01 && (r0 = r3.A0B) != null) {
                    r0.Ao3();
                }
                return Unit.INSTANCE;
            case 13:
                csz.A0n(obj);
                if (this.A01) {
                    Function1 function4 = (Function1) this.A00;
                    function4.invoke(obj);
                }
                return Unit.INSTANCE;
            case 15:
                boolean z4 = this.A01;
                C4022M8t c4022M8t = (C4022M8t) this.A00;
                if (z4) {
                    c4022M8t.A06.A04.A0V();
                    c4022M8t.A06.A02();
                    c4022M8t.A0L();
                } else {
                    C1745LCx c1745LCx = c4022M8t.A0B;
                    if (c1745LCx == null) {
                        csz.A0x("editViewModel");
                        throw 0S4.createAndThrow();
                    }
                    NRF nrf = c1745LCx.A01;
                    if (nrf != null) {
                        C6086N1k.A00((C6086N1k) nrf, "back_button_tap");
                    }
                    c4022M8t.A0M();
                }
                return Unit.INSTANCE;
            case 16:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj;
                C1746LCy c1746LCy = ((C4022M8t) this.A00).A0A;
                String str2 = null;
                if (c1746LCy == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                if (feedbackSuggestionPreviewState == null || (feedbackMedia = feedbackSuggestionPreviewState.A00) == null) {
                    str = null;
                    if (feedbackSuggestionPreviewState != null) {
                    }
                    N2Q n2q = new N2Q();
                    n2q.A00 = str;
                    n2q.A01 = str2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1746LCy.A0F(n2q, this.A01);
                    return Unit.INSTANCE;
                }
                str = feedbackMedia.A03;
                FeedbackMedia feedbackMedia2 = feedbackSuggestionPreviewState.A00;
                if (feedbackMedia2 != null) {
                    str2 = feedbackMedia2.A04;
                }
                N2Q n2q2 = new N2Q();
                n2q2.A00 = str;
                n2q2.A01 = str2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1746LCy.A0F(n2q2, this.A01);
                return Unit.INSTANCE;
            case 17:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState2 = (FeedbackSuggestionPreviewState) obj;
                C1746LCy c1746LCy2 = ((C4022M8t) this.A00).A0A;
                if (c1746LCy2 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                c1746LCy2.A05.A04(this.A01 ? EnumC4237MHm.EDIT : EnumC4237MHm.CREATE);
                C3950M5p c3950M5p = new C3950M5p();
                c3950M5p.A00 = feedbackSuggestionPreviewState2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C1746LCy.A06(c1746LCy2, c3950M5p);
                return Unit.INSTANCE;
            case 18:
                65P r12 = (65P) obj;
                csz.A0q(r12, 0);
                1Rt r5 = Fv3.A0T();
                C3402LsU c3402LsU = (C3402LsU) this.A00;
                boolean z5 = this.A01;
                1Rz r6 = Fv3.A0a();
                r6.A00(C3402LsU.A03(r12, 7HS.A2Q, 2ZT.A0I(r12, 2132038900), z5));
                r6.A00(C3402LsU.A03(r12, 7HS.A2N, 2ZT.A0I(r12, 2132038896), z5));
                csz.A0q(c3402LsU.A01, 0);
                if (!1Y8.A0e()) {
                    C3916M4g c3916M4g = C3916M4g.A00;
                    r6.A00(C3402LsU.A03(r12, 7HS.A1Y, 2ZT.A0I(r12, 2132038899), z5));
                }
                return Fv5.A0d(r5, r6.A00, false);
            case 19:
                int iA00 = 001.A00(obj);
                0K2 r7 = ((N50) this.A00).A00.A5Z(Fv2.A00(340));
                if (r7.isSampled()) {
                    4HW.A1L(r7, "action_type", 0);
                    4HW.A1L(r7, "view_name", this.A01 ? 82 : 98);
                    Fv3.A1J(7HZ.A0D, r7);
                    r7.A9w("selected_item", "summarize_message");
                    r7.A8Y(4HV.A00(104), Long.valueOf(iA00));
                    r7.EAs();
                }
                return Unit.INSTANCE;
            case 20:
                C4305MKc c4305MKc = (C4305MKc) obj;
                csz.A0n(c4305MKc);
                C5338Mmi c5338Mmi = (C5338Mmi) this.A00;
                C5159Mhy c5159MhyA00 = AbstractC5010MfJ.A00(c4305MKc.A00, c5338Mmi, this.A01);
                csz.A0n(c5338Mmi);
                csz.A0o(c5159MhyA00);
                C4305MKc c4305MKc2 = new C4305MKc();
                c4305MKc2.A01 = c5338Mmi;
                c4305MKc2.A00 = c5159MhyA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4305MKc2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6604NOb(C4022M8t c4022M8t, int i, boolean z) {
        super(1);
        this.$t = i;
        if (15 - i != 0) {
            this.A00 = c4022M8t;
            this.A01 = z;
        } else {
            this.A01 = z;
            this.A00 = c4022M8t;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6604NOb(int i, Object obj, boolean z) {
        super(1);
        this.$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6604NOb(LHY lhy) {
        super(1);
        this.$t = 0;
        this.A01 = false;
        this.A00 = lhy;
    }
}
