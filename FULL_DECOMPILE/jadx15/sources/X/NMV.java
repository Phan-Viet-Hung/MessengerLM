package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMV extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMV(2Oa r2, 1k7 r3, ANi aNi, 2Ks r5, 2np r6, boolean z) {
        super(0);
        this.$t = 1;
        this.A02 = r5;
        this.A04 = aNi;
        this.A01 = r3;
        this.A05 = z;
        this.A06 = false;
        this.A00 = r6;
        this.A03 = r2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    public /* bridge */ /* synthetic */ Object invoke() throws JSONException, 0Up, IOException {
        2np r8;
        dw7 dw7Var;
        Function1 function1;
        Object obj;
        int i;
        switch (this.$t) {
            case 0:
                001.A07().post(new NC5((C3187Lp1) this.A04, (2Gk) this.A03, (1Pz) this.A00, (1Pz) this.A02, (1Pz) this.A01, this.A06, this.A05));
                return C6566NMo.A00(7);
            case TonePalette.NEUTRAL /* 1 */:
                1RY r2 = new 1RY(0, 0);
                2Ks r6 = (2Ks) this.A02;
                1Rd r1 = new 1Rd(1SN.A00, ANk.A00, 3, false);
                ANi aNi = (ANi) this.A04;
                1k7 r9 = (1k7) this.A01;
                boolean z = this.A05;
                boolean z2 = this.A06;
                2np r10 = (2np) this.A00;
                1RG r5 = AbstractC1602L6v.A0o(r6, r1, new ANl(r9, aNi, r10, z, z2));
                20X r3 = 1Rt.A02;
                Object obj2 = this.A03;
                1Rt r4 = 2QR.A06(2QR.A07(r3, new Bwv(r10, obj2, 3), 0.0f, 0.0f), new Bwv(r10, obj2, 4), 0.0f, 0.0f);
                if (ANi.A02()) {
                    r4 = 20Y.A0R(r4, ANQ.A00(519));
                }
                L78 l78 = aNi.A01;
                return AbstractC1600L6t.A0Q(r4.A00(l78 != null ? l78.A01 : null), r2, r5);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!this.A06 || !AbstractC1602L6v.A1Z(this.A02)) {
                    ((dOq) this.A04).A06.A0H = null;
                    return null;
                }
                2Vu r11 = (2Vu) this.A03;
                if (4HX.A1X(r11) || ((r8 = (2np) this.A01) != null && Fv7.A1a(r8))) {
                    return null;
                }
                2np r7 = (2np) this.A00;
                boolean zA1a = Fv7.A1a(r7);
                if (zA1a) {
                    dOq doq = (dOq) this.A04;
                    dw7Var = doq.A06.A0B;
                    int iOrdinal = dw7Var.ordinal();
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        if (iOrdinal != 0 && iOrdinal != 3) {
                            throw 18k.A1A();
                        }
                        dw7Var = doq.A05;
                    }
                } else {
                    dw7Var = dw7.A03;
                }
                dOq doq2 = (dOq) this.A04;
                eyl eylVar = doq2.A06;
                C6569NMr c6569NMr = new C6569NMr(r8, r11, 149);
                csz.A0n(dw7Var);
                e25 e25Var = new e25();
                e25Var.A00 = dw7Var;
                e25Var.A01 = c6569NMr;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                eylVar.A0H = e25Var;
                if (zA1a) {
                    eyl.A07(eiu.A03, dw7Var, eylVar, 0L);
                } else {
                    dOq.A0C(eiu.A07, dw7.A03, doq2, this.A05);
                    r7.A01();
                }
                return C1617L7k.A00(doq2, 32);
            case 3:
                C3605Lvm c3605Lvm = (C3605Lvm) this.A04;
                C2519LdU c2519LdU = c3605Lvm.A07;
                boolean z3 = c2519LdU.A0K || !(c2519LdU.A0H || c2519LdU.A0E);
                if (c2519LdU.A0Z && c2519LdU.A0M && this.A06 && !this.A05 && z3) {
                    2np r12 = (2np) this.A02;
                    if (!Fv7.A1a(r12)) {
                        r12.A01();
                        2Gk r13 = (2Gk) this.A03;
                        1PS r14 = r13.A0D;
                        UiY uiY = new UiY(r14, 0Rv.A01, 0Rv.A00, 2ZT.A0I(r13, 2132038376), (Function0) null, true);
                        AbstractC1600L6t.A1X(this.A01, uiY);
                        uiY.A00((1Pz) this.A00, -((int) (8.0f * 18m.A00(r14.A0B))));
                        c3605Lvm.A0E.invoke(C3867M0z.A00);
                    }
                }
                return L7B.A00(63);
            case 4:
                RoY roY = (RoY) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                Doc doc = (Doc) this.A00;
                boolean z4 = this.A05;
                boolean z5 = this.A06;
                5k1 r15 = (5k1) this.A01;
                Function1 function2 = (Function1) this.A02;
                Uri uri = doc.A02;
                csz.A0a(uri);
                if ("msys".equals(uri.getScheme())) {
                    ((5ME) 18k.A0n(roY.A01)).A00(uri).A05(new RyZ(fbUserSession, doc, roY, r15, function2, z5));
                } else if (z4) {
                    Intent intentA00 = RoY.A00(uri, (String) null);
                    Context context = roY.A00;
                    if (intentA00.resolveActivity(context.getPackageManager()) == null) {
                        intentA00.setDataAndType(uri, 7Bq.A00(277));
                    }
                    intentA00.putExtra(000.A00(138), true);
                    if (!0e7.A0A(context, intentA00)) {
                        throw new ActivityNotFoundException(QJC.A00(266));
                    }
                } else {
                    InputStream inputStreamOpenInputStream = roY.A00.getContentResolver().openInputStream(uri);
                    try {
                        RoY.A02(doc, roY, inputStreamOpenInputStream, z5);
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ct0.A00(inputStreamOpenInputStream, th);
                            throw th2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 5:
                Object obj3 = this.A01;
                if (obj3 instanceof N3X) {
                    Fv3.A1X(this.A03);
                    C3590LvX.A05((InterfaceC6994NbN) this.A02);
                    return null;
                }
                boolean z6 = obj3 instanceof N3W;
                if (z6 && !this.A06 && csz.areEqual(this.A00, N47.A00)) {
                    Fv3.A1W(this.A03);
                    bsr bsrVar = (InterfaceC6994NbN) this.A02;
                    JSONObject jSONObjectA1B = 001.A1B();
                    jSONObjectA1B.put("type", "memu_start_detector");
                    if (bsrVar == null) {
                        return null;
                    }
                    ((bDz) bsrVar.A00.A02.getValue()).A01(jSONObjectA1B);
                    return null;
                }
                if (z6 && this.A05) {
                    function1 = ((C3590LvX) this.A04).A04;
                    obj = M6P.A00;
                } else {
                    N3V n3v = new N3V();
                    n3v.A00 = true;
                    n3v.A01 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (csz.areEqual(obj3, n3v)) {
                        function1 = ((C3590LvX) this.A04).A04;
                        obj = M6P.A00;
                    } else {
                        if (!(obj3 instanceof N3Y)) {
                            return null;
                        }
                        C3590LvX.A05((InterfaceC6994NbN) this.A02);
                        function1 = ((C3590LvX) this.A04).A04;
                        M6C m6c = new M6C();
                        m6c.A00 = 750L;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj = m6c;
                    }
                }
                function1.invoke(obj);
                return null;
            default:
                2Gk r16 = (2Gk) this.A03;
                C3614Lvv c3614Lvv = (C3614Lvv) this.A04;
                String str = c3614Lvv.A06;
                MGV mgv = c3614Lvv.A04;
                InterfaceC6707NSb interfaceC6707NSb = c3614Lvv.A00;
                csz.A0n(interfaceC6707NSb);
                csz.A0n(interfaceC6707NSb);
                19H.A02(98868);
                boolean zA1Y = 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36319677977213990L);
                csz.A0n(interfaceC6707NSb);
                csz.A0n(interfaceC6707NSb);
                csz.A0n(interfaceC6707NSb);
                csz.A0n(interfaceC6707NSb);
                csz.A0n(interfaceC6707NSb);
                boolean zA0P = AbstractC5346Mmq.A0P(r16, MGU.A0n);
                C6403NEb c6403NEb = c3614Lvv.A02;
                CharSequence charSequenceA02 = C5285MlC.A04.A02(AbstractC5258Mkk.A01(r16, interfaceC6707NSb, (InterfaceC6708NSc) this.A02, mgv, str, c6403NEb.A0j, 1.0f, zA1Y, zA0P, c6403NEb.A1X, c6403NEb.A1H));
                List list = c3614Lvv.A07;
                CharSequence charSequenceACC = charSequenceA02;
                if (list != null) {
                    charSequenceACC = charSequenceA02;
                    if (!list.isEmpty()) {
                        charSequenceACC = ((NT4) this.A00).ACC(r16.A0D.A0B, charSequenceA02, list);
                    }
                }
                if (list == null || ((list instanceof Collection) && list.isEmpty())) {
                    i = 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36319677977213990L) ? 14 : 15;
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (18k.A1Y(18k.A0Z(interfaceC6707NSb), 36319677977213990L)) {
                            }
                        } else if (it.next() instanceof C3978M7b) {
                        }
                    }
                }
                boolean z7 = this.A06;
                Integer num = AbstractC5273Mkz.A00;
                if (!z7) {
                    i &= -5;
                }
                CharSequence charSequence = charSequenceACC;
                if (this.A05) {
                    InterfaceC6690NRk interfaceC6690NRk = (InterfaceC6690NRk) this.A01;
                    SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequenceACC);
                    C6204N6i c6204N6i = (C6204N6i) interfaceC6690NRk;
                    6bR.A00(spannableStringBuilderA0A, (5BW) 18k.A0n(c6204N6i.A00), c6204N6i.A01, i);
                    charSequence = spannableStringBuilderA0A;
                }
                return new SpannedString(charSequence);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMV(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        this.A04 = obj3;
        this.A03 = obj;
        this.A00 = obj2;
        this.A05 = z;
        this.A06 = z2;
        this.A01 = obj4;
        this.A02 = obj5;
    }
}
