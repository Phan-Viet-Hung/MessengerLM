package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3621Lw2 extends 1NX {
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final 20V A03;
    public final Vll A04;
    public final MigColorScheme A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final CharSequence A0C;
    public final CharSequence A0D;
    public final CharSequence A0E;
    public final CharSequence A0F;
    public final CharSequence A0G;
    public final String A0H;
    public final String A0I;
    public final Function0 A0J;
    public final Function0 A0K;
    public final Function0 A0L;
    public final Function0 A0M;
    public final Function0 A0N;
    public final Function0 A0O;
    public final Function0 A0P;
    public final Function0 A0Q;
    public final Function0 A0R;
    public final Function0 A0S;
    public final Function0 A0T;
    public final Function1 A0U;
    public final Function1 A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final 1Rt A0i;
    public final Function1 A0j;
    public final fum A0k;
    public final fum A0l;
    public final boolean A0m;
    public final boolean A0n;
    public final boolean A0o;
    public static final C4921Mdq A0q = new C4921Mdq();
    public static final DecelerateInterpolator A0p = new DecelerateInterpolator();

    public C3621Lw2(FbUserSession fbUserSession, 1Rt r4, 20V r5, Vll vll, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, CharSequence charSequence7, CharSequence charSequence8, CharSequence charSequence9, CharSequence charSequence10, CharSequence charSequence11, String str, String str2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, Function0 function10, Function1 function11, Function1 function12, Function1 function13, fum fumVar, fum fumVar2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        csz.A0n(fbUserSession);
        csz.A0o(migColorScheme);
        csz.A0q(function3, 29);
        csz.A0q(charSequence8, 39);
        csz.A0q(r4, 50);
        this.A02 = fbUserSession;
        this.A05 = migColorScheme;
        this.A0E = charSequence;
        this.A08 = charSequence2;
        this.A03 = r5;
        this.A0m = z;
        this.A09 = charSequence3;
        this.A0N = function0;
        this.A04 = vll;
        this.A0h = z2;
        this.A0Z = z3;
        this.A0X = z4;
        this.A0c = z5;
        this.A0Y = z6;
        this.A0a = z7;
        this.A0b = z8;
        this.A0W = z9;
        this.A0d = z10;
        this.A0g = z11;
        this.A0f = z12;
        this.A0e = z13;
        this.A0n = z14;
        this.A0o = z15;
        this.A00 = i;
        this.A0B = charSequence4;
        this.A0G = charSequence5;
        this.A0J = function1;
        this.A0O = function2;
        this.A01 = i2;
        this.A0T = function3;
        this.A0j = function11;
        this.A0l = fumVar;
        this.A0P = function4;
        this.A0k = fumVar2;
        this.A0L = function5;
        this.A0H = str;
        this.A0A = charSequence6;
        this.A0K = function6;
        this.A06 = charSequence7;
        this.A0C = charSequence8;
        this.A0U = function12;
        this.A0R = function7;
        this.A0S = function8;
        this.A0F = charSequence9;
        this.A0Q = function9;
        this.A0D = charSequence10;
        this.A0M = function10;
        this.A07 = charSequence11;
        this.A0I = str2;
        this.A0V = function13;
        this.A0i = r4;
    }

    public static final void A03(Handler handler, 19I r8, 2Gk r9, 1Pz r10, 2np r11, 2np r12, 2np r13, 2Vu r14, 2Vu r15, C3621Lw2 c3621Lw2, AtomicBoolean atomicBoolean, Function0 function0, boolean z) {
        if (c3621Lw2.A0b) {
            String strA10 = Fv8.A10(r14);
            if (strA10.length() != 0) {
                fum fumVar = c3621Lw2.A0l;
                Function1 function1 = c3621Lw2.A0j;
                if (fumVar == null) {
                    if (function1 != null) {
                        if (c3621Lw2.A0Y && !z) {
                            AbstractC1603L6w.A1M(r15, 59);
                        }
                        if (function0 != null) {
                            function0.invoke();
                        }
                        function1.invoke(strA10);
                        A04(r9, r10, r12, r14, c3621Lw2);
                        return;
                    }
                    return;
                }
                if (Fv7.A1a(r11)) {
                    return;
                }
                r11.A01();
                if (c3621Lw2.A0Y && !z) {
                    AbstractC1603L6w.A1M(r15, 58);
                }
                A04(r9, r10, r12, r14, c3621Lw2);
                if (function0 != null) {
                    function0.invoke();
                }
                fumVar.invoke(strA10, new Q2j(6, handler, atomicBoolean, r8, r13));
            }
        }
    }

    public static final void A04(2Gk r1, 1Pz r2, 2np r3, 2Vu r4, C3621Lw2 c3621Lw2) {
        View view;
        InputMethodManager inputMethodManager;
        Tmk.A06(r1.A0D, r2, "");
        AbstractC1603L6w.A1M(r4, 55);
        if (c3621Lw2.A0o || (view = (View) Fv3.A0u(r3)) == null) {
            return;
        }
        view.clearFocus();
        Object systemService = view.getContext().getSystemService("input_method");
        if (!(systemService instanceof InputMethodManager) || (inputMethodManager = (InputMethodManager) systemService) == null) {
            return;
        }
        Fv7.A19(view, inputMethodManager);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x037a  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:120:0x045f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0497  */
    /* JADX WARN: Code duplicated, block: B:130:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:133:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:136:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:139:0x04df  */
    /* JADX WARN: Code duplicated, block: B:142:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:144:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:147:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:150:0x0501  */
    /* JADX WARN: Code duplicated, block: B:152:0x050f  */
    /* JADX WARN: Code duplicated, block: B:156:0x051b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x051d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0523  */
    /* JADX WARN: Code duplicated, block: B:171:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:174:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:176:0x060f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0665  */
    /* JADX WARN: Code duplicated, block: B:196:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:210:0x072e  */
    /* JADX WARN: Code duplicated, block: B:214:0x07a5 A[LOOP:0: B:212:0x079f->B:214:0x07a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x081a  */
    /* JADX WARN: Code duplicated, block: B:217:0x081e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0825  */
    /* JADX WARN: Code duplicated, block: B:222:0x0843  */
    /* JADX WARN: Code duplicated, block: B:224:0x0846  */
    /* JADX WARN: Code duplicated, block: B:227:0x084e  */
    /* JADX WARN: Code duplicated, block: B:230:0x0877  */
    /* JADX WARN: Code duplicated, block: B:232:0x089b  */
    /* JADX WARN: Code duplicated, block: B:233:0x089e  */
    /* JADX WARN: Code duplicated, block: B:234:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:236:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:238:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:241:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:243:0x090e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0912  */
    /* JADX WARN: Code duplicated, block: B:247:0x0927  */
    /* JADX WARN: Code duplicated, block: B:250:0x092e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0985 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0987  */
    /* JADX WARN: Code duplicated, block: B:254:0x098b  */
    /* JADX WARN: Code duplicated, block: B:255:0x098f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0992  */
    /* JADX WARN: Code duplicated, block: B:258:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:260:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:263:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:269:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:270:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:271:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x04e7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x05fa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:217:0x081e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:222:0x0843, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:236:0x08a8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:245:0x0912, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:258:0x09bd, please report this as an issue */
    public 1Jx render(2Gk r148) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long jA07;
        long jA08;
        boolean z5;
        boolean z6;
        1Pz r23;
        2np r78;
        Handler handler;
        AtomicBoolean atomicBoolean;
        boolean z7;
        2np r36;
        eki ekiVar;
        2np r35;
        2np r34;
        Object objA00;
        Function1 function1A0r;
        Function1 function1A0r2;
        Function1 function1A0r3;
        MigColorScheme migColorScheme;
        1PS r0;
        boolean zBooleanValue;
        2Vu r95;
        20X r12;
        1Rt r24;
        ArrayList arrayListA0z;
        CharSequence charSequence;
        ArrayList arrayListA0z2;
        CharSequence charSequence2;
        2JS r105;
        2JR r128;
        ArrayList arrayListA0z3;
        Function0 function0;
        CharSequence charSequence3;
        1Rt r1;
        long jA0A;
        1Rt r2;
        String str;
        int i;
        2qs r3;
        1Rt r27;
        ArrayList arrayListA0z4;
        Float fValueOf;
        ArrayList arrayListA0z5;
        boolean z8;
        CharSequence charSequence4;
        20V r54;
        2QO r4;
        2QF r52;
        Function0 function1;
        Function0 function2;
        Function0 function3;
        String str2;
        1Rt r5;
        String str3;
        1Rt r6;
        2JR r46;
        long jA0B;
        long jA0B2;
        ArrayList arrayListA0z6;
        boolean z9;
        boolean z10;
        2HT r7;
        2IP r8;
        eN1 en1;
        boolean z11;
        Function0 function4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        2QF r56;
        CharSequence charSequence7;
        csz.A0q(r148, 0);
        FbUserSession fbUserSession = this.A02;
        19I r88 = 1DJ.A01(fbUserSession, 166149);
        r148.A09(-2119502556, 0);
        try {
            cud cudVar = new cud(this, 120);
            Object[] objArr = 1OA.A00;
            2Vu r38 = Fv5.A0I(r148, cudVar, objArr);
            r148.A09(-2119502555, 0);
            2Vu r142 = Fv5.A0I(r148, new ctN(62), objArr);
            r148.A09(-2119502554, 0);
            2Vu r9 = ANR.A0U(r148, new ctN(64), objArr);
            fum fumVar = this.A0k;
            ctk ctkVar = (fumVar == null || !this.A0b) ? null : new ctk(fumVar, r9, 16);
            boolean zA1X = 4HX.A1X(r9);
            boolean z12 = this.A0n;
            boolean zA1X2 = 4HX.A1X(r142);
            if (z12) {
                z = zA1X2 ? false : true;
            }
            if (z || !(!this.A0d || this.A0e || 4HX.A1X(r142))) {
                z2 = true;
                if (this.A0Q == null) {
                    z3 = true;
                    if (this.A0M != null) {
                    }
                }
                z4 = this.A0f;
                if (z4 || z3) {
                    jA07 = ANS.A07();
                } else {
                    jA07 = 2J6.A09();
                }
                jA08 = jA07;
                z5 = this.A0Z;
                if (!z5 && this.A0d) {
                    z6 = 4HX.A1X(r142) ? false : true;
                }
                r148.A09(-2119502553, 0);
                r23 = (1Pz) 2Gp.A00(r148, new ctN(60), new Object[0]);
                r148.A07();
                r148.A09(-2119502552, 0);
                r78 = Fv3.A0Q(r148, new ctN(59));
                r148.A09(-2119502551, 0);
                handler = (Handler) 2Gp.A00(r148, new ctN(69), new Object[0]);
                r148.A07();
                r148.A09(-2119502550, 0);
                atomicBoolean = (AtomicBoolean) 2Gp.A00(r148, new ctN(63), new Object[0]);
                r148.A07();
                r148.A09(-2119502549, 0);
                Unit unit = Unit.INSTANCE;
                2Vw.A00(r148, new cuO(atomicBoolean, handler, 36), new Object[]{unit});
                r148.A07();
                r148.A09(-2119502548, 0);
                2np r10 = Fv3.A0Q(r148, new ctN(66));
                r148.A09(-2119502547, 0);
                Integer numValueOf = Integer.valueOf(this.A01);
                z7 = this.A0b;
                2Vw.A00(r148, L7M.A00(r23, this, r148, r10, 15), new Object[]{numValueOf, Boolean.valueOf(z7)});
                r148.A07();
                r148.A09(-1280069717, 0);
                r36 = Fv3.A0Q(r148, new ctN(57));
                r148.A09(-1280069716, 0);
                ekiVar = (eki) 2Gp.A00(r148, new cud(r36, 119), new Object[0]);
                r148.A07();
                r148.A09(-1280069715, 0);
                r35 = Fv3.A0Q(r148, new ctN(61));
                r148.A09(-1280069714, 0);
                r34 = Fv3.A0Q(r148, new ctN(65));
                r148.A09(-1280069713, 0);
                objA00 = 2Gp.A00(r148, new ctN(71), new Object[0]);
                r148.A07();
                r148.A09(-1280069712, 0);
                2Vw.A00(r148, new fcY(10, objA00, r35, ekiVar), new Object[]{unit});
                r148.A07();
                r148.A09(-1280069711, 0);
                function1A0r = Fv4.A0r(r148, new cue(this, 64));
                r148.A09(-1280069710, 0);
                function1A0r2 = Fv4.A0r(r148, new cue(this, 66));
                r148.A09(-1280069709, 0);
                function1A0r3 = Fv4.A0r(r148, new cue(this, 65));
                r148.A09(-1280069708, 0);
                migColorScheme = this.A05;
                r0 = r148.A0D;
                Context context = r0.A0B;
                Drawable drawableA07 = Fv6.A07(r148, C6569NMr.A03(r148, this, 68), new Object[]{migColorScheme, Float.valueOf(18m.A00(context))});
                r148.A09(-1280069686, 0);
                2Vu r33 = ANR.A0U(r148, new ctN(70), objArr);
                e1k e1kVar = (e1k) r33.getValue();
                r148.A09(-1280069685, 0);
                Boolean bool = (Boolean) 2Gp.A00(r148, new YTS(r148, 25), new Object[0]);
                zBooleanValue = bool.booleanValue();
                r148.A07();
                r148.A09(-1280069684, 0);
                2Vu r123 = ANR.A0U(r148, new ctN(58), objArr);
                r148.A09(-1280069683, 0);
                2np r11 = Fv3.A0Q(r148, new ctN(67));
                r148.A09(-1280069682, 0);
                2np r121 = Fv3.A0Q(r148, new cud(e1kVar, 117));
                r148.A09(-1280069681, 0);
                r95 = 2Vk.A01(r148, new ctN(73), objArr);
                r148.A07();
                int iA04 = Fv7.A04(r95);
                r148.A09(-1280069680, 0);
                2np r134 = Fv3.A0Q(r148, new fcU(iA04, 0));
                r148.A09(-1280069679, 0);
                2Vu r136 = ANR.A0U(r148, new ctN(72), objArr);
                r148.A09(-1280069678, 0);
                2np r13 = Fv3.A0Q(r148, new ctN(68));
                float fA00 = 18m.A00(context);
                boolean zA1Z = AbstractC1603L6w.A1Z(context, 1);
                r148.A09(-1280069677, 0);
                2Vw.A00(r148, new fbp(r121, r11, r123, this, e1kVar, fA00, 1, zBooleanValue, zA1Z), new Object[]{e1kVar, Boolean.valueOf(this.A0X), bool, Float.valueOf(fA00), Boolean.valueOf(zA1Z), Boolean.valueOf(z5)});
                r148.A07();
                r148.A09(-1280069655, 0);
                2Vw.A00(r148, new fbj(r134, r13, r136, this, fA00, iA04, zBooleanValue, zA1Z), new Object[]{Integer.valueOf(iA04)});
                r148.A07();
                r148.A09(-1280069654, 0);
                2Vw.A00(r148, new cuO(r11, r13, 38), new Object[]{unit});
                r12 = Fv3.A0R(r148);
                r24 = 20Y.A0c(2QL.A01(r12), false).A00(this.A0i);
                if (this.A0V != null) {
                    r24 = 2QR.A06(2QR.A07(r24, function1A0r2, 0.0f, 0.0f), function1A0r3, 0.0f, 0.0f);
                }
                arrayListA0z = 001.A0z();
                if ((4HX.A1X(r142) || this.A0m) && (charSequence = this.A08) != null) {
                    2JS r106 = 2JS.A04;
                    1Rt r100 = 2H1.A0Z(r12, Fv6.A0u(4), Fv5.A0t());
                    arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r12, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, this.A03, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                    if (this.A0N != null && (charSequence2 = this.A09) != null) {
                        arrayListA0z2.add(new 37A(1iX.A0n, 4Ib.A03, new 2LP((1PS) null, (Function0) null, new cue(this, 61)), (5nA) null, 2QL.A0Q(r12, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0K, (5Dq) null, (5Dq) null, 2HT.A0J, 4eH.A04, (BGy) null, migColorScheme, charSequence2, true));
                    }
                    2JV r14 = new 2JV(r100, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r106, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    AjZ.A00(r14, "cf_footer_composing_label");
                    arrayListA0z.add(r14);
                }
                r105 = 2JS.A04;
                if (z4) {
                    r128 = 2JR.A06;
                } else {
                    r128 = 2JR.A05;
                }
                1Rt r122 = Fv8.A0X(20Y.A0c(Fv6.A0K(r12, this.A00), false), 8fz.A04, new C5912MxZ(r36), new Object[]{unit}, new ctN(56));
                arrayListA0z3 = 001.A0z();
                function0 = this.A0L;
                if (function0 != null || (charSequence3 = this.A0A) == null || charSequence3.length() <= 0) {
                    charSequence3 = null;
                }
                r1 = 2QL.A0Q(r12, (1S9) null, Float.valueOf(Dhh.A01(z4 ? 1 : 0)), (Float) null, (Float) null);
                if (!z4) {
                    r1 = 2H1.A0E(r1, ANS.A07());
                }
                jA0A = 2J6.A0A();
                1Rt r15 = 2H1.A09(r1, jA0A);
                if (!z6) {
                    jA07 = ANS.A07();
                }
                1S9 r16 = 1S9.A06(jA07);
                if (z6) {
                    jA08 = ANS.A07();
                }
                r2 = 20Y.A02(drawableA07, 2H1.A0U(Fv6.A0d(r15, r16, jA08), Fv5.A0m()));
                str = this.A0H;
                if (str != null) {
                    r2 = 20Y.A0S(r2, str);
                }
                if (this.A0g) {
                    i = z4 ? 0 : 4;
                }
                1Rt r17 = 20Y.A0C(2QR.A00(r2, i), AbstractC1602L6v.A01(zA1X ? 1 : 0));
                if (zA1X) {
                    r3 = 2qs.A05;
                } else {
                    r3 = 2qs.A03;
                }
                r27 = 2Jv.A05(r17, r3);
                if (function0 != null) {
                    1Rt r18 = 20Y.A0T(20Y.A0e(r27, z7), function1A0r);
                    if (charSequence3 == null) {
                        charSequence7 = this.A0E;
                    } else {
                        charSequence7 = charSequence3;
                    }
                    r27 = 2Jv.A07(r18, charSequence7);
                }
                arrayListA0z4 = 001.A0z();
                if (function0 != null) {
                    if (charSequence3 == null) {
                        charSequence6 = this.A0E;
                    } else {
                        charSequence6 = charSequence3;
                    }
                    20V r58 = 20V.A09;
                    if (charSequence3 != null) {
                        r56 = 2QF.A0B;
                    } else if (z7) {
                        r56 = 2QF.A0A;
                    } else {
                        r56 = 2QF.A07;
                    }
                    fValueOf = Float.valueOf(1.0f);
                    r4 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), (2Qs) null, 2QN.A04, r56, (5Dq) null, r58, migColorScheme, (4Yd) null, (4Yc) null, charSequence6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                } else {
                    fValueOf = Float.valueOf(1.0f);
                    1Rt r111 = 2QR.A07(2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), new C6606NOd(4, r78, r23, this, handler, r148), 0.0f, 0.0f);
                    arrayListA0z5 = 001.A0z();
                    CharSequence charSequence8 = this.A0C;
                    if (this.A0a) {
                        z8 = z7;
                    }
                    2LP r19 = new 2LP((1PS) null, (Function0) null, L89.A00(r34, this, r38, 32));
                    2LP r20 = new 2LP((1PS) null, (Function0) null, new fdh(r35, r142, this, ekiVar, objA00, zBooleanValue));
                    2LP r21 = new 2LP((1PS) null, (Function0) null, new Ff9(0, handler, r88, r148, r23, r34, r35, r36, r38, r95, this, atomicBoolean, zBooleanValue));
                    JDu jDu = JDu.A03;
                    1Rt r22 = 20Y.A0S(2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), "close_friends_feed_input");
                    charSequence4 = this.A0E;
                    1Rt r74 = 2Jv.A07(r22, charSequence4);
                    U6w u6w = U6w.A04;
                    r54 = 20V.A09;
                    arrayListA0z5.add(new Tji(fbUserSession, r19, r20, r21, (5nA) null, r23, r74, r54, jDu, u6w, migColorScheme, "", charSequence8, (List) null, 0, 1, 4, 0, z8, false));
                    if (((CharSequence) r38.getValue()).length() == 0) {
                        1Rt r25 = 2QL.A06(r12);
                        long jA09 = ANS.A07();
                        1Rt r101 = 2QL.A0M(r25, 1S9.A06(jA09), 1S9.A06(jA09), 1S9.A06(jA09));
                        ArrayList arrayListA0z7 = 001.A0z();
                        if (z7) {
                            r52 = 2QF.A0A;
                        } else {
                            r52 = 2QF.A07;
                        }
                        arrayListA0z7.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r52, (5Dq) null, r54, migColorScheme, (4Yd) null, (4Yc) null, charSequence4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        arrayListA0z5.add(new 2JV(r101, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                    }
                    r4 = new 2JV(r111, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
                }
                arrayListA0z4.add(r4);
                if (charSequence3 != null && (function4 = this.A0K) != null && (charSequence5 = this.A06) != null) {
                    arrayListA0z4.add(new 37A(1iX.A0n, 4Ib.A03, new 2LP((1PS) null, (Function0) null, new cue(function4, 62)), (5nA) null, 2QL.A0Q(r12, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0K, (5Dq) null, (5Dq) null, 2HT.A0J, 4eH.A04, (BGy) null, migColorScheme, charSequence5, true));
                }
                arrayListA0z3.add(new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                if (!z4) {
                    arrayListA0z3.add(new 2IP(2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                function1 = this.A0R;
                if (function1 != null) {
                    CharSequence charSequence9 = this.A0F;
                    Function0 function5 = this.A0S;
                    2JR r47 = 2JR.A03;
                    1Rt r41 = 20Y.A0T(2QR.A07(Fv7.A0a(2QR.A00(2H1.A09(2H1.A0E(r12, jA0A), 2J6.A0B()), zA1X ? 4 : 0), charSequence9), new cue(function5, 56), 0.0f, 0.0f), new cue(function1, 57));
                    ArrayList arrayListA0z8 = 001.A0z();
                    arrayListA0z8.add(Fv5.A0g(1i4.A5q, 1zw.A07, (1Rt) null, 3oJ.A00(migColorScheme), migColorScheme));
                    arrayListA0z3.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, r105, r47, (5tT) null, (String) null, arrayListA0z8, false));
                } else {
                    function2 = this.A0Q;
                    if (function2 != null) {
                        CharSequence charSequence10 = this.A0D;
                        str3 = this.A0I;
                        2JR r48 = 2JR.A03;
                        r6 = 2QR.A00(2H1.A09(2H1.A0E(r12, jA0A), 2J6.A0B()), zA1X ? 4 : 0);
                        if (str3 != null) {
                            r6 = 20Y.A0S(r6, str3);
                        }
                        1Rt r42 = 20Y.A0T(20Y.A0e(2Jv.A07(r6, charSequence10), z7), new fdb(function2, 2, z7));
                        ArrayList arrayListA0z9 = 001.A0z();
                        arrayListA0z9.add(Fv6.A0k(1i4.A0U, 1zw.A05, (1Rt) null, 3oJ.A00(migColorScheme), migColorScheme));
                        arrayListA0z3.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r105, r48, (5tT) null, (String) null, arrayListA0z9, false));
                    } else {
                        function3 = this.A0M;
                        if (function3 != null) {
                            CharSequence charSequence11 = this.A07;
                            str2 = this.A0I;
                            2JR r49 = 2JR.A03;
                            r5 = 2QR.A00(2H1.A09(2H1.A0E(r12, jA0A), 2J6.A0B()), zA1X ? 4 : 0);
                            if (str2 != null) {
                                r5 = 20Y.A0S(r5, str2);
                            }
                            1Rt r43 = 20Y.A0T(20Y.A0e(2Jv.A07(r5, charSequence11), z7), new fdb(function3, 0, z7));
                            ArrayList arrayListA0z10 = 001.A0z();
                            2KG r26 = 2KB.A04(r0);
                            r26.A25(2132476368);
                            r26.A23(migColorScheme.FZ9(2HT.A0K));
                            r26.A0f(24.0f);
                            r26.A0S(24.0f);
                            Fv7.A1H(r26, arrayListA0z10);
                            arrayListA0z3.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, r105, r49, (5tT) null, (String) null, arrayListA0z10, false));
                        }
                    }
                }
                r46 = 2JR.A03;
                if (z2) {
                    jA0B = ANS.A07();
                } else {
                    jA0B = 2J6.A0B();
                }
                1Rt r28 = 2H1.A0E(r12, jA0B);
                jA0B2 = 2J6.A0B();
                1Rt r51 = 20Y.A0c(2H1.A09(r28, jA0B2), false);
                arrayListA0z6 = 001.A0z();
                if (4HX.A1X(r142) && this.A0d) {
                    if (this.A0e) {
                        TcJ tcJ = this.A04;
                        boolean z13 = this.A0h;
                        int i2 = this.A0c ? -1 : 0;
                        CharSequence charSequence12 = this.A0B;
                        Function0 function6 = this.A0P;
                        fcY fcy = function6 != null ? new fcY(13, r33, function6, this) : null;
                        if (!zA1X) {
                            z11 = z2;
                        }
                        1Rt r29 = 20Y.A0e(20Y.A0S(2QR.A00(Fv4.A0S(r12, jA0B2), z11 ? 4 : 0), "close_friends_feed_reaction"), z7);
                        if (tcJ instanceof TcJ) {
                            charSequence12 = tcJ.A00;
                        }
                        1Rt r44 = 20Y.A0W(20Y.A0V(20Y.A0T(2Jv.A07(r29, charSequence12), new fdb(fcy, 1, z7)), new C6604NOb(1, ctkVar, z7)), new Vcr(z7, 4));
                        ArrayList arrayListA0z11 = 001.A0z();
                        if (!z7) {
                            tcJ = null;
                        }
                        arrayListA0z11.add(C4921Mdq.A00(r148, tcJ, migColorScheme, 28.0f, i2, z13, z7));
                        r8 = new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z11, false);
                    }
                    en1 = (eN1) r136.getValue();
                    if (en1 != null) {
                        String strA0W = 0SF.A0W("cf_send_launch_", en1.A05);
                        1Rt r45 = 5H5.A00(en1.A07, 5H5.A02(en1.A08, Fv4.A0N(en1.A09, 5H5.A06(en1.A0B, 5H5.A05(en1.A0A, Fv4.A0S(Fv8.A0V(2QL.A06(r12), ANS.A07()), jA0B2))))));
                        ArrayList arrayListA0z12 = 001.A0z();
                        arrayListA0z12.add(Fv6.A0k(1i4.A6B, 1zw.A07, (1Rt) null, 2HT.A08, migColorScheme));
                        2IP r30 = new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z12, false);
                        AjZ.A00(r30, strA0W);
                        arrayListA0z6.add(r30);
                    }
                    for (eaK eak : (Iterable) r123.getValue()) {
                        String strA0W2 = 0SF.A0W("cf_reaction_particle_", eak.A05);
                        1Rt r410 = 5H5.A00(eak.A07, 5H5.A02(eak.A08, Fv4.A0N(eak.A09, 5H5.A06(eak.A0B, 5H5.A05(eak.A0A, Fv4.A0S(Fv8.A0V(2QL.A06(r12), ANS.A07()), jA0B2))))));
                        ArrayList arrayListA0z13 = 001.A0z();
                        arrayListA0z13.add(C4921Mdq.A00(r148, eak.A0C, migColorScheme, 32.0f, 0, false, true));
                        2IP r31 = new 2IP(r410, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z13, false);
                        AjZ.A00(r31, strA0W2);
                        arrayListA0z6.add(r31);
                    }
                    arrayListA0z3.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z6, false));
                    2JV r32 = new 2JV(r122, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, r128, (5tT) null, (String) null, arrayListA0z3, z6);
                    AjZ.A00(r32, "cf_footer_composer_bar");
                    arrayListA0z.add(r32);
                    return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                CharSequence charSequence13 = this.A0G;
                if (z7) {
                    z9 = Fv7.A1b(r38) ? false : true;
                }
                C6547NLv c6547NLv = new C6547NLv(0, handler, r88, r148, r23, r34, r35, r36, r38, r95, this, atomicBoolean, zBooleanValue);
                if (!zA1X) {
                    z10 = z2;
                }
                1Rt r411 = 20Y.A0T(20Y.A0e(2Jv.A07(20Y.A0S(2QR.A00(Fv4.A0S(r12, jA0B2), z10 ? 4 : 0), "close_friends_feed_send"), charSequence13), z9), new fdb(c6547NLv, 3, z9));
                ArrayList arrayListA0z14 = 001.A0z();
                1i4 r37 = 1i4.A6B;
                1zw r39 = 1zw.A07;
                if (z9) {
                    r7 = 2HT.A08;
                } else {
                    r7 = 2HT.A0K;
                }
                arrayListA0z14.add(Fv6.A0k(r37, r39, (1Rt) null, r7, migColorScheme));
                r8 = new 2IP(r411, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z14, false);
                arrayListA0z6.add(r8);
                en1 = (eN1) r136.getValue();
                if (en1 != null) {
                    String strA0W3 = 0SF.A0W("cf_send_launch_", en1.A05);
                    1Rt r412 = 5H5.A00(en1.A07, 5H5.A02(en1.A08, Fv4.A0N(en1.A09, 5H5.A06(en1.A0B, 5H5.A05(en1.A0A, Fv4.A0S(Fv8.A0V(2QL.A06(r12), ANS.A07()), jA0B2))))));
                    ArrayList arrayListA0z15 = 001.A0z();
                    arrayListA0z15.add(Fv6.A0k(1i4.A6B, 1zw.A07, (1Rt) null, 2HT.A08, migColorScheme));
                    2IP r310 = new 2IP(r412, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z15, false);
                    AjZ.A00(r310, strA0W3);
                    arrayListA0z6.add(r310);
                }
                while (r8.hasNext()) {
                    String strA0W4 = 0SF.A0W("cf_reaction_particle_", eak.A05);
                    1Rt r413 = 5H5.A00(eak.A07, 5H5.A02(eak.A08, Fv4.A0N(eak.A09, 5H5.A06(eak.A0B, 5H5.A05(eak.A0A, Fv4.A0S(Fv8.A0V(2QL.A06(r12), ANS.A07()), jA0B2))))));
                    ArrayList arrayListA0z16 = 001.A0z();
                    arrayListA0z16.add(C4921Mdq.A00(r148, eak.A0C, migColorScheme, 32.0f, 0, false, true));
                    2IP r311 = new 2IP(r413, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z16, false);
                    AjZ.A00(r311, strA0W4);
                    arrayListA0z6.add(r311);
                }
                arrayListA0z3.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z6, false));
                2JV r312 = new 2JV(r122, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, r128, (5tT) null, (String) null, arrayListA0z3, z6);
                AjZ.A00(r312, "cf_footer_composer_bar");
                arrayListA0z.add(r312);
                return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            z2 = false;
            z3 = false;
            z4 = this.A0f;
            if (z4) {
                jA07 = ANS.A07();
            } else {
                jA07 = ANS.A07();
            }
            jA08 = jA07;
            z5 = this.A0Z;
            if (!z5) {
            }
            r148.A09(-2119502553, 0);
            r23 = (1Pz) 2Gp.A00(r148, new ctN(60), new Object[0]);
            r148.A07();
            r148.A09(-2119502552, 0);
            r78 = Fv3.A0Q(r148, new ctN(59));
            r148.A09(-2119502551, 0);
            handler = (Handler) 2Gp.A00(r148, new ctN(69), new Object[0]);
            r148.A07();
            r148.A09(-2119502550, 0);
            atomicBoolean = (AtomicBoolean) 2Gp.A00(r148, new ctN(63), new Object[0]);
            r148.A07();
            r148.A09(-2119502549, 0);
            Unit unit2 = Unit.INSTANCE;
            2Vw.A00(r148, new cuO(atomicBoolean, handler, 36), new Object[]{unit2});
            r148.A07();
            r148.A09(-2119502548, 0);
            2np r110 = Fv3.A0Q(r148, new ctN(66));
            r148.A09(-2119502547, 0);
            Integer numValueOf2 = Integer.valueOf(this.A01);
            z7 = this.A0b;
            2Vw.A00(r148, L7M.A00(r23, this, r148, r110, 15), new Object[]{numValueOf2, Boolean.valueOf(z7)});
            r148.A07();
            r148.A09(-1280069717, 0);
            r36 = Fv3.A0Q(r148, new ctN(57));
            r148.A09(-1280069716, 0);
            ekiVar = (eki) 2Gp.A00(r148, new cud(r36, 119), new Object[0]);
            r148.A07();
            r148.A09(-1280069715, 0);
            r35 = Fv3.A0Q(r148, new ctN(61));
            r148.A09(-1280069714, 0);
            r34 = Fv3.A0Q(r148, new ctN(65));
            r148.A09(-1280069713, 0);
            objA00 = 2Gp.A00(r148, new ctN(71), new Object[0]);
            r148.A07();
            r148.A09(-1280069712, 0);
            2Vw.A00(r148, new fcY(10, objA00, r35, ekiVar), new Object[]{unit2});
            r148.A07();
            r148.A09(-1280069711, 0);
            function1A0r = Fv4.A0r(r148, new cue(this, 64));
            r148.A09(-1280069710, 0);
            function1A0r2 = Fv4.A0r(r148, new cue(this, 66));
            r148.A09(-1280069709, 0);
            function1A0r3 = Fv4.A0r(r148, new cue(this, 65));
            r148.A09(-1280069708, 0);
            migColorScheme = this.A05;
            r0 = r148.A0D;
            Context context2 = r0.A0B;
            Drawable drawableA08 = Fv6.A07(r148, C6569NMr.A03(r148, this, 68), new Object[]{migColorScheme, Float.valueOf(18m.A00(context2))});
            r148.A09(-1280069686, 0);
            2Vu r313 = ANR.A0U(r148, new ctN(70), objArr);
            e1k e1kVar2 = (e1k) r313.getValue();
            r148.A09(-1280069685, 0);
            Boolean bool2 = (Boolean) 2Gp.A00(r148, new YTS(r148, 25), new Object[0]);
            zBooleanValue = bool2.booleanValue();
            r148.A07();
            r148.A09(-1280069684, 0);
            2Vu r124 = ANR.A0U(r148, new ctN(58), objArr);
            r148.A09(-1280069683, 0);
            2np r112 = Fv3.A0Q(r148, new ctN(67));
            r148.A09(-1280069682, 0);
            2np r125 = Fv3.A0Q(r148, new cud(e1kVar2, 117));
            r148.A09(-1280069681, 0);
            r95 = 2Vk.A01(r148, new ctN(73), objArr);
            r148.A07();
            int iA05 = Fv7.A04(r95);
            r148.A09(-1280069680, 0);
            2np r135 = Fv3.A0Q(r148, new fcU(iA05, 0));
            r148.A09(-1280069679, 0);
            2Vu r137 = ANR.A0U(r148, new ctN(72), objArr);
            r148.A09(-1280069678, 0);
            2np r113 = Fv3.A0Q(r148, new ctN(68));
            float fA01 = 18m.A00(context2);
            boolean zA1Z2 = AbstractC1603L6w.A1Z(context2, 1);
            r148.A09(-1280069677, 0);
            2Vw.A00(r148, new fbp(r125, r112, r124, this, e1kVar2, fA01, 1, zBooleanValue, zA1Z2), new Object[]{e1kVar2, Boolean.valueOf(this.A0X), bool2, Float.valueOf(fA01), Boolean.valueOf(zA1Z2), Boolean.valueOf(z5)});
            r148.A07();
            r148.A09(-1280069655, 0);
            2Vw.A00(r148, new fbj(r135, r113, r137, this, fA01, iA05, zBooleanValue, zA1Z2), new Object[]{Integer.valueOf(iA05)});
            r148.A07();
            r148.A09(-1280069654, 0);
            2Vw.A00(r148, new cuO(r112, r113, 38), new Object[]{unit2});
            r12 = Fv3.A0R(r148);
            r24 = 20Y.A0c(2QL.A01(r12), false).A00(this.A0i);
            if (this.A0V != null) {
                r24 = 2QR.A06(2QR.A07(r24, function1A0r2, 0.0f, 0.0f), function1A0r3, 0.0f, 0.0f);
            }
            arrayListA0z = 001.A0z();
            if (4HX.A1X(r142)) {
                2JS r107 = 2JS.A04;
                1Rt r102 = 2H1.A0Z(r12, Fv6.A0u(4), Fv5.A0t());
                arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r12, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, this.A03, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                if (this.A0N != null) {
                    arrayListA0z2.add(new 37A(1iX.A0n, 4Ib.A03, new 2LP((1PS) null, (Function0) null, new cue(this, 61)), (5nA) null, 2QL.A0Q(r12, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0K, (5Dq) null, (5Dq) null, 2HT.A0J, 4eH.A04, (BGy) null, migColorScheme, charSequence2, true));
                }
                2JV r114 = new 2JV(r102, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r107, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                AjZ.A00(r114, "cf_footer_composing_label");
                arrayListA0z.add(r114);
            } else {
                2JS r108 = 2JS.A04;
                1Rt r103 = 2H1.A0Z(r12, Fv6.A0u(4), Fv5.A0t());
                arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r12, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, this.A03, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                if (this.A0N != null) {
                    arrayListA0z2.add(new 37A(1iX.A0n, 4Ib.A03, new 2LP((1PS) null, (Function0) null, new cue(this, 61)), (5nA) null, 2QL.A0Q(r12, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0K, (5Dq) null, (5Dq) null, 2HT.A0J, 4eH.A04, (BGy) null, migColorScheme, charSequence2, true));
                }
                2JV r115 = new 2JV(r103, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r108, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                AjZ.A00(r115, "cf_footer_composing_label");
                arrayListA0z.add(r115);
            }
            r105 = 2JS.A04;
            if (z4) {
                r128 = 2JR.A06;
            } else {
                r128 = 2JR.A05;
            }
            1Rt r126 = Fv8.A0X(20Y.A0c(Fv6.A0K(r12, this.A00), false), 8fz.A04, new C5912MxZ(r36), new Object[]{unit2}, new ctN(56));
            arrayListA0z3 = 001.A0z();
            function0 = this.A0L;
            if (function0 != null) {
                charSequence3 = null;
            } else {
                charSequence3 = null;
            }
            r1 = 2QL.A0Q(r12, (1S9) null, Float.valueOf(Dhh.A01(z4 ? 1 : 0)), (Float) null, (Float) null);
            if (!z4) {
                r1 = 2H1.A0E(r1, ANS.A07());
            }
            jA0A = 2J6.A0A();
            1Rt r116 = 2H1.A09(r1, jA0A);
            if (!z6) {
                jA07 = ANS.A07();
            }
            1S9 r117 = 1S9.A06(jA07);
            if (z6) {
                jA08 = ANS.A07();
            }
            r2 = 20Y.A02(drawableA08, 2H1.A0U(Fv6.A0d(r116, r117, jA08), Fv5.A0m()));
            str = this.A0H;
            if (str != null) {
                r2 = 20Y.A0S(r2, str);
            }
            if (this.A0g) {
                if (z4) {
                }
            }
            1Rt r118 = 20Y.A0C(2QR.A00(r2, i), AbstractC1602L6v.A01(zA1X ? 1 : 0));
            if (zA1X) {
                r3 = 2qs.A05;
            } else {
                r3 = 2qs.A03;
            }
            r27 = 2Jv.A05(r118, r3);
            if (function0 != null) {
                1Rt r119 = 20Y.A0T(20Y.A0e(r27, z7), function1A0r);
                if (charSequence3 == null) {
                    charSequence7 = this.A0E;
                } else {
                    charSequence7 = charSequence3;
                }
                r27 = 2Jv.A07(r119, charSequence7);
            }
            arrayListA0z4 = 001.A0z();
            if (function0 != null) {
                if (charSequence3 == null) {
                    charSequence6 = this.A0E;
                } else {
                    charSequence6 = charSequence3;
                }
                20V r59 = 20V.A09;
                if (charSequence3 != null) {
                    r56 = 2QF.A0B;
                } else if (z7) {
                    r56 = 2QF.A0A;
                } else {
                    r56 = 2QF.A07;
                }
                fValueOf = Float.valueOf(1.0f);
                r4 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), (2Qs) null, 2QN.A04, r56, (5Dq) null, r59, migColorScheme, (4Yd) null, (4Yc) null, charSequence6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
            } else {
                fValueOf = Float.valueOf(1.0f);
                1Rt r1110 = 2QR.A07(2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), new C6606NOd(4, r78, r23, this, handler, r148), 0.0f, 0.0f);
                arrayListA0z5 = 001.A0z();
                CharSequence charSequence14 = this.A0C;
                if (this.A0a) {
                    if (z7) {
                    }
                }
                2LP r120 = new 2LP((1PS) null, (Function0) null, L89.A00(r34, this, r38, 32));
                2LP r210 = new 2LP((1PS) null, (Function0) null, new fdh(r35, r142, this, ekiVar, objA00, zBooleanValue));
                2LP r211 = new 2LP((1PS) null, (Function0) null, new Ff9(0, handler, r88, r148, r23, r34, r35, r36, r38, r95, this, atomicBoolean, zBooleanValue));
                JDu jDu2 = JDu.A03;
                1Rt r212 = 20Y.A0S(2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), "close_friends_feed_input");
                charSequence4 = this.A0E;
                1Rt r75 = 2Jv.A07(r212, charSequence4);
                U6w u6w2 = U6w.A04;
                r54 = 20V.A09;
                arrayListA0z5.add(new Tji(fbUserSession, r120, r210, r211, (5nA) null, r23, r75, r54, jDu2, u6w2, migColorScheme, "", charSequence14, (List) null, 0, 1, 4, 0, z8, false));
                if (((CharSequence) r38.getValue()).length() == 0) {
                    1Rt r213 = 2QL.A06(r12);
                    long jA010 = ANS.A07();
                    1Rt r104 = 2QL.A0M(r213, 1S9.A06(jA010), 1S9.A06(jA010), 1S9.A06(jA010));
                    ArrayList arrayListA0z17 = 001.A0z();
                    if (z7) {
                        r52 = 2QF.A0A;
                    } else {
                        r52 = 2QF.A07;
                    }
                    arrayListA0z17.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r52, (5Dq) null, r54, migColorScheme, (4Yd) null, (4Yc) null, charSequence4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                    arrayListA0z5.add(new 2JV(r104, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false));
                }
                r4 = new 2JV(r1110, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            }
            arrayListA0z4.add(r4);
            if (charSequence3 != null) {
                arrayListA0z4.add(new 37A(1iX.A0n, 4Ib.A03, new 2LP((1PS) null, (Function0) null, new cue(function4, 62)), (5nA) null, 2QL.A0Q(r12, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 2HT.A0K, (5Dq) null, (5Dq) null, 2HT.A0J, 4eH.A04, (BGy) null, migColorScheme, charSequence5, true));
            }
            arrayListA0z3.add(new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            if (!z4) {
                arrayListA0z3.add(new 2IP(2QL.A0Q(r12, (1S9) null, fValueOf, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            function1 = this.A0R;
            if (function1 != null) {
                CharSequence charSequence15 = this.A0F;
                Function0 function7 = this.A0S;
                2JR r414 = 2JR.A03;
                1Rt r415 = 20Y.A0T(2QR.A07(Fv7.A0a(2QR.A00(2H1.A09(2H1.A0E(r12, jA0A), 2J6.A0B()), zA1X ? 4 : 0), charSequence15), new cue(function7, 56), 0.0f, 0.0f), new cue(function1, 57));
                ArrayList arrayListA0z18 = 001.A0z();
                arrayListA0z18.add(Fv5.A0g(1i4.A5q, 1zw.A07, (1Rt) null, 3oJ.A00(migColorScheme), migColorScheme));
                arrayListA0z3.add(new 2IP(r415, (1S9) null, (1S9) null, (2JS) null, r105, r414, (5tT) null, (String) null, arrayListA0z18, false));
            } else {
                function2 = this.A0Q;
                if (function2 != null) {
                    CharSequence charSequence16 = this.A0D;
                    str3 = this.A0I;
                    2JR r416 = 2JR.A03;
                    r6 = 2QR.A00(2H1.A09(2H1.A0E(r12, jA0A), 2J6.A0B()), zA1X ? 4 : 0);
                    if (str3 != null) {
                        r6 = 20Y.A0S(r6, str3);
                    }
                    1Rt r417 = 20Y.A0T(20Y.A0e(2Jv.A07(r6, charSequence16), z7), new fdb(function2, 2, z7));
                    ArrayList arrayListA0z19 = 001.A0z();
                    arrayListA0z19.add(Fv6.A0k(1i4.A0U, 1zw.A05, (1Rt) null, 3oJ.A00(migColorScheme), migColorScheme));
                    arrayListA0z3.add(new 2IP(r417, (1S9) null, (1S9) null, (2JS) null, r105, r416, (5tT) null, (String) null, arrayListA0z19, false));
                } else {
                    function3 = this.A0M;
                    if (function3 != null) {
                        CharSequence charSequence17 = this.A07;
                        str2 = this.A0I;
                        2JR r418 = 2JR.A03;
                        r5 = 2QR.A00(2H1.A09(2H1.A0E(r12, jA0A), 2J6.A0B()), zA1X ? 4 : 0);
                        if (str2 != null) {
                            r5 = 20Y.A0S(r5, str2);
                        }
                        1Rt r419 = 20Y.A0T(20Y.A0e(2Jv.A07(r5, charSequence17), z7), new fdb(function3, 0, z7));
                        ArrayList arrayListA0z110 = 001.A0z();
                        2KG r214 = 2KB.A04(r0);
                        r214.A25(2132476368);
                        r214.A23(migColorScheme.FZ9(2HT.A0K));
                        r214.A0f(24.0f);
                        r214.A0S(24.0f);
                        Fv7.A1H(r214, arrayListA0z110);
                        arrayListA0z3.add(new 2IP(r419, (1S9) null, (1S9) null, (2JS) null, r105, r418, (5tT) null, (String) null, arrayListA0z110, false));
                    }
                }
            }
            r46 = 2JR.A03;
            if (z2) {
                jA0B = ANS.A07();
            } else {
                jA0B = 2J6.A0B();
            }
            1Rt r215 = 2H1.A0E(r12, jA0B);
            jA0B2 = 2J6.A0B();
            1Rt r53 = 20Y.A0c(2H1.A09(r215, jA0B2), false);
            arrayListA0z6 = 001.A0z();
            if (4HX.A1X(r142)) {
                CharSequence charSequence18 = this.A0G;
                if (z7) {
                    if (Fv7.A1b(r38)) {
                    }
                }
                C6547NLv c6547NLv2 = new C6547NLv(0, handler, r88, r148, r23, r34, r35, r36, r38, r95, this, atomicBoolean, zBooleanValue);
                if (!zA1X) {
                    if (z2) {
                    }
                }
                1Rt r4110 = 20Y.A0T(20Y.A0e(2Jv.A07(20Y.A0S(2QR.A00(Fv4.A0S(r12, jA0B2), z10 ? 4 : 0), "close_friends_feed_send"), charSequence18), z9), new fdb(c6547NLv2, 3, z9));
                ArrayList arrayListA0z111 = 001.A0z();
                1i4 r314 = 1i4.A6B;
                1zw r315 = 1zw.A07;
                if (z9) {
                    r7 = 2HT.A08;
                } else {
                    r7 = 2HT.A0K;
                }
                arrayListA0z111.add(Fv6.A0k(r314, r315, (1Rt) null, r7, migColorScheme));
                r8 = new 2IP(r4110, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z111, false);
                arrayListA0z6.add(r8);
            } else {
                CharSequence charSequence19 = this.A0G;
                if (z7) {
                    if (Fv7.A1b(r38)) {
                    }
                }
                C6547NLv c6547NLv3 = new C6547NLv(0, handler, r88, r148, r23, r34, r35, r36, r38, r95, this, atomicBoolean, zBooleanValue);
                if (!zA1X) {
                    if (z2) {
                    }
                }
                1Rt r4111 = 20Y.A0T(20Y.A0e(2Jv.A07(20Y.A0S(2QR.A00(Fv4.A0S(r12, jA0B2), z10 ? 4 : 0), "close_friends_feed_send"), charSequence19), z9), new fdb(c6547NLv3, 3, z9));
                ArrayList arrayListA0z112 = 001.A0z();
                1i4 r316 = 1i4.A6B;
                1zw r317 = 1zw.A07;
                if (z9) {
                    r7 = 2HT.A08;
                } else {
                    r7 = 2HT.A0K;
                }
                arrayListA0z112.add(Fv6.A0k(r316, r317, (1Rt) null, r7, migColorScheme));
                r8 = new 2IP(r4111, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z112, false);
                arrayListA0z6.add(r8);
            }
            en1 = (eN1) r137.getValue();
            if (en1 != null) {
                String strA0W5 = 0SF.A0W("cf_send_launch_", en1.A05);
                1Rt r4112 = 5H5.A00(en1.A07, 5H5.A02(en1.A08, Fv4.A0N(en1.A09, 5H5.A06(en1.A0B, 5H5.A05(en1.A0A, Fv4.A0S(Fv8.A0V(2QL.A06(r12), ANS.A07()), jA0B2))))));
                ArrayList arrayListA0z113 = 001.A0z();
                arrayListA0z113.add(Fv6.A0k(1i4.A6B, 1zw.A07, (1Rt) null, 2HT.A08, migColorScheme));
                2IP r318 = new 2IP(r4112, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z113, false);
                AjZ.A00(r318, strA0W5);
                arrayListA0z6.add(r318);
            }
            while (r8.hasNext()) {
                String strA0W6 = 0SF.A0W("cf_reaction_particle_", eak.A05);
                1Rt r4113 = 5H5.A00(eak.A07, 5H5.A02(eak.A08, Fv4.A0N(eak.A09, 5H5.A06(eak.A0B, 5H5.A05(eak.A0A, Fv4.A0S(Fv8.A0V(2QL.A06(r12), ANS.A07()), jA0B2))))));
                ArrayList arrayListA0z114 = 001.A0z();
                arrayListA0z114.add(C4921Mdq.A00(r148, eak.A0C, migColorScheme, 32.0f, 0, false, true));
                2IP r319 = new 2IP(r4113, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z114, false);
                AjZ.A00(r319, strA0W6);
                arrayListA0z6.add(r319);
            }
            arrayListA0z3.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, r105, r46, (5tT) null, (String) null, arrayListA0z6, false));
            2JV r3110 = new 2JV(r126, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r105, r128, (5tT) null, (String) null, arrayListA0z3, z6);
            AjZ.A00(r3110, "cf_footer_composer_bar");
            arrayListA0z.add(r3110);
            return new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r148.A07();
            throw th;
        }
    }
}
