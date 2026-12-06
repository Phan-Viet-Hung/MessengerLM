package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6605NOc extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6605NOc(Context context, InterfaceC6707NSb interfaceC6707NSb) {
        super(1);
        this.$t = 27;
        this.A00 = context;
        this.A02 = interfaceC6707NSb;
        this.A01 = null;
    }

    public static 1Rt A00(1Rt r1, Object obj, Object obj2, Object obj3, int i) {
        return 20Y.A0T(r1, new C6605NOc(i, obj, obj2, obj3));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:115:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:145:0x0487 A[PHI: r7
      0x0487: PHI (r7v19 java.lang.Double) = (r7v15 java.lang.Double), (r7v20 java.lang.Double) binds: [B:144:0x0485, B:140:0x0476] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:147:0x048b  */
    /* JADX WARN: Code duplicated, block: B:157:0x04b7 A[PHI: r7
      0x04b7: PHI (r7v17 java.lang.Double) = (r7v15 java.lang.Double), (r7v19 java.lang.Double) binds: [B:144:0x0485, B:146:0x0489] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:260:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0238  */
    /* JADX WARN: Code duplicated, block: B:71:0x0307 A[PHI: r1 r2 r3
      0x0307: PHI (r1v66 java.lang.Integer) = (r1v59 java.lang.Integer), (r1v70 java.lang.Integer) binds: [B:69:0x0304, B:62:0x02c5] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r2v83 X.N6G) = (r2v119 X.N6G), (r2v120 X.N6G) binds: [B:69:0x0304, B:62:0x02c5] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r3v43 X.MYZ) = (r3v42 X.MYZ), (r3v46 X.MYZ) binds: [B:69:0x0304, B:62:0x02c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x03ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.N6G] */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v117 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v84, types: [X.N6G] */
    /* JADX WARN: Type inference failed for: r7v10, types: [X.1Jx, X.Log] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [X.Lsy] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Exception {
        1QN r33;
        float f;
        boolean z;
        Drawable drawableNewDrawable;
        ?? c3166Log;
        String str;
        String str2;
        Double dValueOf;
        Float f2;
        String str3;
        Double d;
        java.util.Map mapA0N;
        NEU neu;
        boolean z2;
        Object obj2;
        Object next;
        MYZ myz;
        Integer num;
        Integer num2;
        N6G n6g;
        C4843Mca c4843Mca;
        Function1 function1;
        fum fumVar;
        Object value;
        ?? r2 = this.$t;
        try {
            switch (r2) {
                case 0:
                    65P r1 = (65P) obj;
                    2JS r28 = Fv3.A0r(r1, 0);
                    2JR r30 = 2JR.A03;
                    20X r6 = 1Rt.A02;
                    1Rt r24 = 2H1.A0m(r6, Fv5.A0l(), 1S9.A06(2J6.A0G()));
                    List list = (List) this.A01;
                    Object obj3 = this.A02;
                    Object obj4 = this.A00;
                    ArrayList arrayListA0z = 001.A0z();
                    int i = 0;
                    for (Object obj5 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        MNZ mnz = (MNZ) obj5;
                        if (mnz == null) {
                            c3166Log = new C3432Lsy(AbstractC5321MmQ.A01(Fv5.A0t()), 1S9.A06(AbstractC5346Mmq.A07(r1, MGT.A0i)), 1S9.A06(2J6.A0d(96)), 1S9.A06(AbstractC5346Mmq.A08(r1, MGW.A08)), null, null, null, 0Rv.A00, i);
                        } else {
                            boolean zEquals = mnz.equals(obj3);
                            boolean zA0q = 002.A0q(i, 18k.A0C(list));
                            String str4 = mnz.A00;
                            long jA07 = AbstractC5346Mmq.A07(r1, MGT.A0i);
                            MGY mgy = MGY.A3p;
                            if (!zEquals) {
                                mgy = null;
                            }
                            1Rt r17 = 20Y.A0R(2H1.A0U(r6, Fv5.A0t()), str4);
                            C6571NMt c6571NMtA02 = C6571NMt.A02(mnz, obj4, r1, 124);
                            MGW mgw = MGW.A26;
                            MGX mgx = i == 0 ? MGX.A2B : null;
                            MGX mgx2 = zA0q ? MGX.A2D : null;
                            MGX mgx3 = MGX.A2E;
                            MGX mgx4 = MGX.A2C;
                            MGX mgx5 = MGX.A2F;
                            MGX mgx6 = MGX.A2G;
                            csz.A0o(str4);
                            c3166Log = new C3166Log();
                            c3166Log.A0A = str4;
                            c3166Log.A00 = jA07;
                            c3166Log.A0D = zEquals;
                            c3166Log.A0B = c6571NMtA02;
                            c3166Log.A0C = null;
                            c3166Log.A02 = mgy;
                            c3166Log.A03 = mgw;
                            c3166Log.A04 = mgx;
                            c3166Log.A06 = mgx2;
                            c3166Log.A07 = mgx3;
                            c3166Log.A05 = mgx4;
                            c3166Log.A08 = mgx5;
                            c3166Log.A09 = mgx6;
                            c3166Log.A01 = r17;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        arrayListA0z.add(c3166Log);
                        i = i2;
                    }
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, r28, r28, r30, (5tT) null, (String) null, arrayListA0z, false);
                case TonePalette.NEUTRAL /* 1 */:
                    String strA0u = ANR.A0u(obj);
                    Context context = (Context) this.A00;
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                    MTZ.A00(context, interfaceC6707NSb, strA0u, new C6561NMj(context, interfaceC6707NSb, this.A02, strA0u, 12));
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    String strA0u2 = ANR.A0u(obj);
                    MTZ.A00((Context) this.A00, (InterfaceC6707NSb) this.A02, strA0u2, new C6516NKq(strA0u2, this.A01, 18));
                    return Unit.INSTANCE;
                case 3:
                    ((C2716LhQ) this.A02).A01.invoke(this.A01, this.A00);
                    return Unit.INSTANCE;
                case 4:
                    2JS r42 = Fv3.A0r(obj, 0);
                    1Rt r4 = 1Rt.A02;
                    1Rt r48 = 2H1.A0U(r4, 1S9.A06(C3369Lrx.A06));
                    C3369Lrx c3369Lrx = (C3369Lrx) this.A02;
                    float[] fArr = (float[]) this.A01;
                    Drawable drawable = (Drawable) this.A00;
                    ArrayList arrayListA0z2 = 001.A0z();
                    int i3 = 0;
                    if (c3369Lrx.A04 && c3369Lrx.A02.isEmpty()) {
                        List list2 = C3369Lrx.A0C;
                        for (Object obj6 : list2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            long j = ((1S9) obj6).A00;
                            1Rt r14 = i3 < 18k.A0C(list2) ? Fv6.A0Q(r4, C3369Lrx.A0A) : r4;
                            ArrayList arrayListA0z3 = 001.A0z();
                            RectF rectF = C3522LuR.A06;
                            AbstractC1601L6u.A1T(1S9.A06(j), 1S9.A06(C3369Lrx.A08), null, arrayListA0z3, fArr);
                            arrayListA0z2.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                            i3 = i4;
                        }
                        return new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    }
                    List list3 = c3369Lrx.A02;
                    for (Object obj7 : list3) {
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        String str5 = (String) obj7;
                        1Rt r3 = Fv6.A0O(2H1.A09(i3 < 18k.A0C(list3) ? Fv6.A0Q(r4, C3369Lrx.A0A) : r4, C3369Lrx.A08), C3369Lrx.A09);
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        1Rt r37 = 2QR.A04(20Y.A02((constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null) ? null : drawableNewDrawable.mutate(), r3), new NOK(c3369Lrx, i3, 14));
                        ArrayList arrayListA0z4 = 001.A0z();
                        arrayListA0z4.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A0A, GqK.A00, str5, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        arrayListA0z2.add(AbstractC1600L6t.A0c(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false), r4, C3369Lrx.A0B, new Hir(c3369Lrx, str5, i3, 1), null));
                        i3 = i5;
                    }
                    return new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                case 5:
                    65P r5 = (65P) obj;
                    csz.A0q(r5, 0);
                    List<MOL> list4 = (List) this.A01;
                    Object obj8 = this.A02;
                    Object obj9 = this.A00;
                    20X r7 = 1Rt.A02;
                    ArrayList arrayListA0z5 = 001.A0z();
                    for (MOL mol : list4) {
                        String str6 = mol.A01;
                        int length = str6.length();
                        String strA0o = mol.A00;
                        if (length > 0) {
                            strA0o = 0SF.A0o(strA0o, ", ", str6);
                        }
                        1Rt r34 = A00(2H1.A0U(r7, Fv5.A0m()), obj9, obj8, mol, 6);
                        ArrayList arrayListA0z6 = 001.A0z();
                        arrayListA0z6.add(new C3489Ltt(null, null, 2H1.A0V(r7, Fv5.A0l()), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A02, GqK.A00, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        arrayListA0z6.add(new 2JV(AbstractC5346Mmq.A0H(r5, 2QL.A0Q(Fv5.A0U(r7, 1), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), MGY.A1N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        arrayListA0z5.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    }
                    return Fv5.A0d(r7, arrayListA0z5, false);
                case 6:
                    ((L9P) this.A00).A06();
                    fum fumVar2 = ((C2810Liw) this.A02).A02;
                    MOL mol2 = (MOL) this.A01;
                    fumVar2.invoke(mol2.A02, mol2.A00);
                    return Unit.INSTANCE;
                case 7:
                    ((L9P) this.A00).A06();
                    ScheduleMessageViewModel scheduleMessageViewModel = ((C2893LkH) this.A02).A02;
                    boolean z3 = !((C5331Mmb) this.A01).A0E;
                    Yoq yoq = scheduleMessageViewModel.A08;
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5331Mmb.A00(null, null, (C5331Mmb) value, null, null, null, null, null, 0, 0, 0, 520191, false, false, false, z3, false, false, false)));
                    return Unit.INSTANCE;
                case 8:
                    String strA0u3 = ANR.A0u(obj);
                    AoM aoMA00 = AoL.A00(0Rv.A04);
                    N6L.A00(aoMA00, (N6L) this.A01);
                    C6407NEf c6407NEf = (C6407NEf) this.A02;
                    aoMA00.A05(c6407NEf.A01);
                    aoMA00.A03();
                    C6407NEf.A01(c6407NEf);
                    C5219Mjx.A00.A01((Context) this.A00, c6407NEf.A00, 0Rv.A0Y, strA0u3, c6407NEf.A07);
                    return Unit.INSTANCE;
                case 9:
                    AbstractC1601L6u.A1D((Context) this.A00, ((C6407NEf) this.A02).A00, C5219Mjx.A00, this.A01, ANR.A0u(obj));
                    return Unit.INSTANCE;
                case 10:
                    AbstractC1601L6u.A1D((Context) this.A00, ((C6407NEf) this.A02).A00, C5219Mjx.A00, this.A01, ANR.A0u(obj));
                    return Unit.INSTANCE;
                case 11:
                    C4838McU c4838McU = (C4838McU) this.A02;
                    if (c4838McU.A0C && (fumVar = c4838McU.A0B) != null) {
                        fumVar.invoke(this.A01, this.A00);
                    }
                    return Unit.INSTANCE;
                case 12:
                    1RE r8 = AbstractC1601L6u.A0j(obj);
                    C3646LwS c3646LwS = (C3646LwS) this.A02;
                    r8.A02(new L95(29, this.A00, this.A01, c3646LwS), new Object[]{c3646LwS.A01});
                    return Unit.INSTANCE;
                case 13:
                    1RE r9 = AbstractC1601L6u.A0j(obj);
                    C3684Lx4 c3684Lx4 = (C3684Lx4) this.A02;
                    Fuk fuk = C3684Lx4.A05;
                    NPS.A01(r9, c3684Lx4, ANR.A1b(c3684Lx4.A04), 4);
                    AbstractC4520MSx abstractC4520MSx = c3684Lx4.A02;
                    1PX r10 = (1PX) this.A00;
                    L81.A0L(r9, r10, c3684Lx4, new Object[]{abstractC4520MSx, r10, Float.valueOf(c3684Lx4.A00)}, 63);
                    2Ks.A02(r10, r9, ANR.A0i(), NKV.A00);
                    return Unit.INSTANCE;
                case 14:
                    AbstractC1601L6u.A1D((Context) this.A00, (InterfaceC6707NSb) this.A01, C5219Mjx.A00, this.A02, ANR.A0u(obj));
                    return Unit.INSTANCE;
                case 15:
                    int iA00 = 001.A00(obj);
                    if (iA00 > 0 || ((1xf) this.A00).element) {
                        z = 001.A1V(((List) this.A01).get(((2D0) this.A02).element + iA00));
                    }
                    return Boolean.valueOf(z);
                case 16:
                    if (Fv3.A0w(this.A01) == null) {
                        long j2 = C3391LsJ.A0I;
                        4HW.A1R(this.A00);
                    }
                    return Unit.INSTANCE;
                case 17:
                    String strA0u4 = ANR.A0u(obj);
                    InterfaceC7026Nbv interfaceC7026Nbv = (InterfaceC7026Nbv) this.A01;
                    if (interfaceC7026Nbv != null) {
                        Context contextA06 = Fv3.A06(this.A00);
                        C3586LvT c3586LvT = (C3586LvT) this.A02;
                        java.util.Map map = C3586LvT.A04;
                        String str7 = c3586LvT.A00.A07;
                        if (str7 == null) {
                            str7 = "video/mp4";
                        }
                        interfaceC7026Nbv.FLM(contextA06, strA0u4, str7);
                    }
                    return Unit.INSTANCE;
                case 18:
                    AoM aoMA01 = AoL.A00(C3446LtC.A0A);
                    AbstractC4953MeN.A01(aoMA01, "place_card");
                    c4843Mca = (C4843Mca) this.A00;
                    AbstractC4953MeN.A00(aoMA01, c4843Mca.A00);
                    AbstractC5256Mki.A02(aoMA01, this.A01);
                    aoMA01.A03();
                    C3446LtC c3446LtC = (C3446LtC) this.A02;
                    Function1 function2 = c3446LtC.A07;
                    if (function2 != null) {
                        function2.invoke(c4843Mca.A0B);
                    }
                    function1 = c3446LtC.A08;
                    if (function1 != null) {
                        function1.invoke(c4843Mca);
                    }
                    return Unit.INSTANCE;
                case 19:
                    throw 001.A0U("getTarget");
                case 20:
                    AoM aoMA02 = AoL.A00(C3606Lvn.A0M);
                    AbstractC4953MeN.A01(aoMA02, "place_card");
                    c4843Mca = (C4843Mca) this.A00;
                    AbstractC4953MeN.A00(aoMA02, c4843Mca.A00);
                    AbstractC5256Mki.A02(aoMA02, this.A01);
                    C3606Lvn c3606Lvn = (C3606Lvn) this.A02;
                    aoMA02.A05(c3606Lvn.A00);
                    aoMA02.A03();
                    function1 = c3606Lvn.A0D;
                    if (function1 != null) {
                        function1.invoke(c4843Mca);
                    }
                    return Unit.INSTANCE;
                case 21:
                    int iA01 = 001.A00(obj);
                    L88.A00((2Vu) this.A00, iA01, 24);
                    InterfaceC7028Nbx interfaceC7028Nbx = (InterfaceC7028Nbx) this.A02;
                    if (interfaceC7028Nbx != null) {
                        Integer num3 = ((69K) this.A01).A01;
                        Integer numValueOf = (num3 == null || num3.intValue() != iA01) ? Integer.valueOf(iA01) : null;
                        C6406NEe c6406NEe = (C6406NEe) interfaceC7028Nbx;
                        C5280Ml7 c5280Ml7A00 = C6406NEe.A00(c6406NEe);
                        AZ7 az7 = c6406NEe.A01.A01;
                        csz.A0n(az7);
                        C5280Ml7.A02(c5280Ml7A00, az7, C1612L7f.A03(numValueOf, 18));
                        if (numValueOf != null) {
                            Gq7 gq7 = c6406NEe.A02;
                            2QH r0 = Gq7.A0g;
                            gq7.A0H.Ecz(((4w8) az7).A08);
                        }
                    }
                    return Unit.INSTANCE;
                case 22:
                    if (18m.A1Z((AtomicBoolean) this.A00)) {
                        C5312MmF.A02(((C3030LmU) this.A02).A02, (MYZ) this.A01);
                    }
                    return Unit.INSTANCE;
                case 23:
                    Context contextA07 = Fv3.A06(this.A01);
                    C3030LmU c3030LmU = (C3030LmU) this.A02;
                    InterfaceC6707NSb interfaceC6707NSb2 = c3030LmU.A01;
                    N6G n6g2 = c3030LmU.A02;
                    myz = (MYZ) this.A00;
                    HqD.A1P(contextA07, interfaceC6707NSb2, n6g2, myz);
                    num = 0Rv.A01;
                    String str8 = n6g2.A05;
                    6wj r11 = FoaLinkLauncher.A00;
                    Integer num4 = 0Rv.A04;
                    num2 = 0Rv.A00;
                    n6g = n6g2;
                    if (r11.A00(contextA07, interfaceC6707NSb2, num4, num2, str8)) {
                        r2 = n6g2;
                    } else {
                        num2 = num;
                        r2 = n6g;
                    }
                    C5312MmF.A03(r2, myz, num2);
                    return Unit.INSTANCE;
                case 24:
                    if (18m.A1Z((AtomicBoolean) this.A00)) {
                        C5312MmF.A02(((C3031LmV) this.A02).A02, (MYZ) this.A01);
                    }
                    return Unit.INSTANCE;
                case 25:
                    Context contextA08 = Fv3.A06(this.A01);
                    C3031LmV c3031LmV = (C3031LmV) this.A02;
                    InterfaceC6707NSb interfaceC6707NSb3 = c3031LmV.A01;
                    N6G n6g3 = c3031LmV.A02;
                    myz = (MYZ) this.A00;
                    HqD.A1P(contextA08, interfaceC6707NSb3, n6g3, myz);
                    num = 0Rv.A01;
                    String str9 = n6g3.A05;
                    6wj r12 = FoaLinkLauncher.A00;
                    Integer num5 = 0Rv.A04;
                    num2 = 0Rv.A00;
                    n6g = n6g3;
                    if (r12.A00(contextA08, interfaceC6707NSb3, num5, num2, str9)) {
                        r2 = n6g3;
                    } else {
                        num2 = num;
                        r2 = n6g;
                    }
                    C5312MmF.A03(r2, myz, num2);
                    return Unit.INSTANCE;
                case 26:
                    AbstractC1601L6u.A1D((Context) this.A00, (InterfaceC6707NSb) this.A01, C5219Mjx.A00, this.A02, ANR.A0u(obj));
                    return Unit.INSTANCE;
                case 27:
                    C5219Mjx.A00((Context) this.A00, (InterfaceC6707NSb) this.A02, 0Rv.A02, ANR.A0u(obj));
                    return Unit.INSTANCE;
                case 28:
                    csz.A0q(obj, 0);
                    AoM aoMA03 = AoL.A00(C3568LvB.A0B);
                    aoMA03.A08("search_summary");
                    2Gk r13 = (2Gk) this.A01;
                    AbstractC5256Mki.A01(r13, aoMA03);
                    aoMA03.A03();
                    C3568LvB c3568LvB = (C3568LvB) this.A02;
                    Function0 function0 = c3568LvB.A07;
                    if (function0 != null) {
                        function0.invoke();
                    } else {
                        C6403NEb c6403NEb = c3568LvB.A02;
                        if (c6403NEb == null || !c6403NEb.A0u || (neu = c3568LvB.A08) == null) {
                            Context context2 = r13.A0D.A0B;
                            InterfaceC6707NSb interfaceC6707NSb4 = c3568LvB.A00;
                            if (interfaceC6707NSb4 == null) {
                                throw 001.A0P();
                            }
                            QJa qJa = c3568LvB.A05;
                            if (qJa == null) {
                                qJa = QJa.A00;
                            }
                            QJa qJa2 = c3568LvB.A06;
                            if (qJa2 == null) {
                                qJa2 = QJa.A00;
                            }
                            C5309Mm7 c5309Mm7 = c3568LvB.A09;
                            0YG r15 = (0YG) this.A00;
                            Iterator itA0i = Fv9.A0i(InterfaceC7010Nbf.class, c5309Mm7);
                            while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7010Nbf.class, itA0i)) {
                            }
                            List listA01 = AbstractC5260Mkm.A01(qJa);
                            C4713MaP c4713MaP = new C4713MaP();
                            c4713MaP.A01("search_list");
                            C6403NEb c6403NEb2 = c3568LvB.A02;
                            if (c6403NEb2 == null || (mapA0N = c6403NEb2.A0V) == null) {
                                mapA0N = 4NS.A0N();
                            }
                            AbstractC5260Mkm.A03(context2, r15, interfaceC6707NSb4, c4713MaP, null, null, listA01, qJa2, mapA0N, new C6605NOc(context2, interfaceC6707NSb4));
                        } else {
                            InterfaceC6707NSb interfaceC6707NSb5 = c3568LvB.A00;
                            if (interfaceC6707NSb5 != null) {
                                0YG r16 = (0YG) this.A00;
                                boolean z4 = AbstractC5276Ml3.A03;
                                Context context3 = r13.A0D.A0B;
                                boolean z5 = c6403NEb.A1P;
                                C5309Mm7 c5309Mm8 = c3568LvB.A09;
                                NTK ntk = c3568LvB.A0A;
                                csz.A0q(context3, 0);
                                csz.A0h(c5309Mm8);
                                List list5 = neu.A01;
                                ArrayList arrayListA02 = 39B.A02(list5);
                                Iterator it = list5.iterator();
                                while (it.hasNext()) {
                                    arrayListA02.add(((MPG) it.next()).A00);
                                }
                                Integer num6 = 0Rv.A01;
                                boolean z6 = c6403NEb.A1P;
                                boolean z7 = c6403NEb.A1Q;
                                if (z5 && z6) {
                                    z2 = z7 ? false : true;
                                }
                                Iterator it2 = arrayListA02.iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        String str10 = (String) next;
                                        if (str10 == null || !str10.equalsIgnoreCase("steps")) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                String str11 = (String) next;
                                if (str11 == null) {
                                    for (Object obj10 : arrayListA02) {
                                        String str12 = (String) obj10;
                                        if (str12 != null && str12.equalsIgnoreCase("sources")) {
                                            obj2 = obj10;
                                            str11 = (String) obj2;
                                            if (str11 == null) {
                                                str11 = (String) QJb.A0y(arrayListA02);
                                            }
                                        }
                                    }
                                    str11 = (String) obj2;
                                    if (str11 == null) {
                                        str11 = (String) QJb.A0y(arrayListA02);
                                    }
                                }
                                AbstractC5276Ml3.A01(context3, r16, interfaceC6707NSb5, c6403NEb, num6, null, str11, neu, c5309Mm8, ntk, false, z2);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                case 29:
                    CharSequence charSequence = (CharSequence) obj;
                    csz.A0n(charSequence);
                    return MetaAIRichTextComponentV2.A03((2Vu) this.A00, null, (MetaAIRichTextComponentV2) this.A02, charSequence, true);
                case 30:
                    return new C3290Lqg(Fv8.A0R(1Rt.A02, 001.A00(this.A01)), (C2820Lj6) this.A02, ((C4762MbE) this.A00).A00);
                case 31:
                    C4843Mca c4843Mca2 = (C4843Mca) obj;
                    csz.A0n(c4843Mca2);
                    C3623Lw4 c3623Lw4 = (C3623Lw4) this.A02;
                    Context context4 = (Context) this.A00;
                    C4849Mcg c4849Mcg = ((C4400MOb) this.A01).A01;
                    Double dValueOf2 = null;
                    if (c4849Mcg == null || (dValueOf = c4849Mcg.A07) == null) {
                        Float f3 = c4843Mca2.A03;
                        dValueOf = f3 != null ? Double.valueOf(f3.floatValue()) : null;
                        if (c4849Mcg != null) {
                            d = c4849Mcg.A08;
                            if (d != null) {
                                dValueOf2 = d;
                            } else {
                                f2 = c4843Mca2.A04;
                                if (f2 != null) {
                                    dValueOf2 = Double.valueOf(f2.floatValue());
                                }
                            }
                        } else {
                            f2 = c4843Mca2.A04;
                            if (f2 != null) {
                                dValueOf2 = Double.valueOf(f2.floatValue());
                            }
                        }
                    } else {
                        d = c4849Mcg.A08;
                        if (d != null) {
                            dValueOf2 = d;
                        } else {
                            f2 = c4843Mca2.A04;
                            if (f2 != null) {
                                dValueOf2 = Double.valueOf(f2.floatValue());
                            }
                        }
                    }
                    if (dValueOf != null && dValueOf2 != null) {
                        if ((c4849Mcg == null || (str3 = c4849Mcg.A0S) == null) && (str3 = c4843Mca2.A0E) == null) {
                            str3 = "";
                        }
                        String strEncode = Uri.encode(str3);
                        StringBuilder sbA0t = 001.A0t(dValueOf, "geo:0,0?q=");
                        sbA0t.append(",");
                        sbA0t.append(dValueOf2);
                        Uri uriA04 = null;
                        try {
                            uriA04 = 09E.A04(4HX.A0l("(", strEncode, sbA0t));
                            break;
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 != null) {
                            try {
                                context4.startActivity(4HW.A0F(uriA04));
                            } catch (ActivityNotFoundException e) {
                                0sS.A0I("MetaAIMapPlaceDetailsSheetContent", "No maps app available; falling back to web maps", e);
                                C3623Lw4.A06(context4, c3623Lw4, 002.A0J(dValueOf2, ",", 001.A0t(dValueOf, "https://www.google.com/maps/search/?api=1&query=")));
                            }
                        } else {
                            C3623Lw4.A06(context4, c3623Lw4, 002.A0J(dValueOf2, ",", 001.A0t(dValueOf, "https://www.google.com/maps/search/?api=1&query=")));
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                case 32:
                    Context context5 = (Context) this.A00;
                    C4849Mcg c4849Mcg2 = ((C4400MOb) this.A01).A01;
                    if (c4849Mcg2 != null && (((str2 = c4849Mcg2.A0L) != null || (str2 = c4849Mcg2.A0K) != null) && !QJX.A19(str2))) {
                        Uri uriA05 = null;
                        try {
                            uriA05 = 09E.A04(0SF.A0b("tel:", str2));
                            break;
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        if (uriA05 != null) {
                            try {
                                context5.startActivity(new Intent(Fv2.A00(4), uriA05));
                            } catch (ActivityNotFoundException e2) {
                                0sS.A0I("MetaAIMapPlaceDetailsSheetContent", "No dialer app available", e2);
                            }
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                case 33:
                    C3623Lw4 c3623Lw5 = (C3623Lw4) this.A02;
                    Context context6 = (Context) this.A00;
                    C4849Mcg c4849Mcg3 = ((C4400MOb) this.A01).A01;
                    if (c4849Mcg3 != null && (str = c4849Mcg3.A0T) != null && !QJX.A19(str)) {
                        C3623Lw4.A06(context6, c3623Lw5, str);
                    }
                    return Unit.INSTANCE;
                case 34:
                    65P r18 = (65P) obj;
                    20X r19 = Fv3.A0S(r18, 0);
                    1Rt r20 = 2H1.A08(r19, 100.0f);
                    long jA0c = 2J6.A0c(24.0f);
                    1Rt r62 = 2H1.A0j(r20, 1S9.A06(jA0c), 1S9.A06(jA0c));
                    C4400MOb c4400MOb = (C4400MOb) this.A01;
                    C3623Lw4 c3623Lw6 = (C3623Lw4) this.A02;
                    Context context7 = (Context) this.A00;
                    ArrayList arrayListA0z7 = 001.A0z();
                    if (c4400MOb.A02) {
                        C4843Mca c4843Mca3 = c4400MOb.A00;
                        1Rt r52 = Fv6.A0O(2H1.A08(r19, 100.0f), 2J6.A0W());
                        1Rz r21 = Fv3.A0a();
                        boolean zA0P = AbstractC5346Mmq.A0P(r18, MGU.A0y);
                        long jA0c2 = 2J6.A0c(14.0f);
                        1Rt r22 = ANS.A0P(r19, jA0c2);
                        String str13 = c4843Mca3.A0E;
                        if (str13 == null) {
                            str13 = "";
                        }
                        MGV mgv = MGV.A0t;
                        MGY mgy2 = MGY.A2d;
                        if (zA0P) {
                            r33 = 1QN.A01;
                            r22 = 2H1.A08(r22, 100.0f);
                        } else {
                            r33 = 1QN.A07;
                        }
                        r21.A00(new C3489Ltt(null, null, r22, r33, null, 1RT.A03, mgy2, mgv, GqK.A00, str13, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                        r21.A00(C3623Lw4.A03(55.0f, 4.0f));
                        long jA0N = 2J6.A0N();
                        int iFzs = r18.Fzs(jA0N) / 2;
                        Float fValueOf = Float.valueOf(100.0f);
                        1Rt r31 = ANS.A0P(2H1.A08(r19, 100.0f), jA0c2);
                        ArrayList arrayListA0z8 = 001.A0z();
                        Float fA0d = 7Bs.A0d();
                        int i6 = 0;
                        long jA08 = ANS.A07();
                        1Rt r32 = 20Y.A0d(Fv4.A0M(new G2i(iFzs), 2H1.A09(AbstractC1602L6v.A0e(r19, fA0d, jA08), jA0N)), true);
                        ArrayList arrayListA0z9 = 001.A0z();
                        float[] fArr2 = new float[8];
                        int i7 = 0;
                        do {
                            f = iFzs;
                            fArr2[i7] = f;
                            i7++;
                        } while (i7 < 8);
                        RectF rectF2 = C3522LuR.A06;
                        AbstractC1601L6u.A1T(null, 1S9.A06(jA0N), fValueOf, arrayListA0z9, fArr2);
                        arrayListA0z8.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                        1Rt r35 = Fv7.A0R(new G2i(iFzs), 2H1.A09(2QL.A0Q(r19, AbstractC1601L6u.A0i(new 2IP(2H1.A0E(r19, 2J6.A0U()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), arrayListA0z8, jA08), fA0d, fA0d, (Float) null), jA0N));
                        ArrayList arrayListA0z10 = 001.A0z();
                        float[] fArr3 = new float[8];
                        do {
                            fArr3[i6] = f;
                            i6++;
                        } while (i6 < 8);
                        AbstractC1601L6u.A1T(null, 1S9.A06(jA0N), fValueOf, arrayListA0z10, fArr3);
                        arrayListA0z8.add(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
                        r21.A00(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                        r21.A00(C3623Lw4.A03(100.0f, 24.0f));
                        r21.A00(C3623Lw4.A03(100.0f, 8.0f));
                        r21.A00(C3623Lw4.A03(80.0f, 8.0f));
                        int iFzs2 = r18.Fzs(2J6.A0c(8.0f));
                        long jA0c3 = 2J6.A0c(4.0f);
                        1Rt r23 = ANS.A0P(2H1.A08(r19, 100.0f), jA0c2);
                        ArrayList arrayListA0z11 = 001.A0z();
                        arrayListA0z11.add(C3623Lw4.A05(iFzs2, jA0c3));
                        arrayListA0z11.add(new 2IP(2H1.A0E(r19, jA0c3), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        arrayListA0z11.add(C3623Lw4.A05(iFzs2, jA0c3));
                        r21.A00(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
                        int i8 = 0;
                        do {
                            r21.A00(C3623Lw4.A03(35.0f, 24.0f));
                            r21.A00(C3623Lw4.A03(90.0f, 14.0f));
                            r21.A00(C3623Lw4.A03(70.0f, 8.0f));
                            i8++;
                        } while (i8 < 3);
                        arrayListA0z7.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r21.A00, false));
                    } else {
                        C4843Mca c4843Mca4 = c4400MOb.A00;
                        C4849Mcg c4849Mcg4 = c4400MOb.A01;
                        C6605NOc c6605NOc = new C6605NOc(context7, c3623Lw6, c4400MOb, 31);
                        C6605NOc c6605NOc2 = new C6605NOc(context7, c3623Lw6, c4400MOb, 32);
                        C6605NOc c6605NOc3 = new C6605NOc(context7, c3623Lw6, c4400MOb, 33);
                        C6615NOm c6615NOmA04 = C6615NOm.A04(context7, c3623Lw6, 151);
                        C4713MaP c4713MaP2 = c3623Lw6.A01;
                        csz.A0q(c4843Mca4, 0);
                        C3637LwJ c3637LwJ = new C3637LwJ();
                        c3637LwJ.A01 = c4843Mca4;
                        c3637LwJ.A02 = c4849Mcg4;
                        c3637LwJ.A04 = c6605NOc;
                        c3637LwJ.A03 = c6605NOc2;
                        c3637LwJ.A06 = c6605NOc3;
                        c3637LwJ.A05 = c6615NOmA04;
                        c3637LwJ.A00 = c4713MaP2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z7.add(c3637LwJ);
                        if (c4400MOb.A01 == null) {
                            1Rt r25 = Fv6.A0e(2H1.A08(r19, 100.0f), Fv6.A0p(), 2J6.A0P());
                            2JS r26 = 2JS.A04;
                            2JR r27 = 2JR.A03;
                            ArrayList arrayListA0z12 = 001.A0z();
                            arrayListA0z12.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A02, GqK.A00, 2ZT.A0I(r18, 2132029591), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                            arrayListA0z7.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r26, r27, (5tT) null, (String) null, arrayListA0z12, false));
                        }
                    }
                    return new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
                default:
                    C4436MPl c4436MPl = (C4436MPl) obj;
                    csz.A0n(c4436MPl);
                    1PX r29 = (1PX) this.A00;
                    int i9 = c4436MPl.A00;
                    r29.A00(Integer.valueOf(i9));
                    LDN ldn = ((C3224Lpc) this.A02).A00;
                    List list6 = ((C4766MbJ) this.A01).A01;
                    ldn.A04 = list6 != null ? (C4449MPz) list6.get(i9) : null;
                    return Unit.INSTANCE;
            }
        } catch (Exception e3) {
            C5312MmF.A03(r2, myz, 0Rv.A0C);
            throw e3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6605NOc(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6605NOc(Context context, C3623Lw4 c3623Lw4, C4400MOb c4400MOb, int i) {
        super(1);
        this.$t = i;
        switch (i) {
            case 31:
            case 32:
            case 33:
                this.A02 = c3623Lw4;
                this.A00 = context;
                this.A01 = c4400MOb;
                break;
            default:
                this.A01 = c4400MOb;
                this.A02 = c3623Lw4;
                this.A00 = context;
                break;
        }
    }
}
