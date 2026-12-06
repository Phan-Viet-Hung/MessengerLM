package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNC extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNC(int i, int i2, Object obj, Object obj2) {
        super(1);
        this.$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        fum fumVar;
        Object obj2;
        Object value;
        C5333Mmd c5333MmdA01;
        switch (this.$t) {
            case 0:
                2Vu r2 = (2Vu) this.A01;
                Integer numValueOf = Integer.valueOf(this.A00);
                r2.A02(numValueOf);
                2Ae r3 = ((C2749Lhx) this.A02).A01.A00;
                if (r3.A0V() != null) {
                    r3.A0T(Fv6.A0I(numValueOf, 0), "updateState:DogfoodingAssistantBottomSheetSection.updateSelectedIndexState");
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                MXN mxn = (MXN) obj;
                csz.A0n(mxn);
                C2842LjS c2842LjS = (C2842LjS) this.A02;
                int i = this.A00;
                View view = mxn.A00;
                if (view == null) {
                    csz.A0x("view");
                    throw 0S4.createAndThrow();
                }
                5nA r4 = c2842LjS.A02;
                if (r4 != null) {
                    MXZ mxz = new MXZ();
                    mxz.A00 = view;
                    mxz.A01 = Integer.valueOf(i);
                    r4.A00(mxz);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                65P r9 = (65P) this.A02;
                1PS r0 = r9.BMg();
                1Pz r8 = (1Pz) this.A01;
                Tmm.A06(r0, r8);
                CharSequence charSequenceA05 = Tmm.A05(r9.BMg(), r8);
                csz.A0a(charSequenceA05);
                int i2 = this.A00;
                StringBuilder sbA0q = 001.A0q();
                int length = charSequenceA05.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = charSequenceA05.charAt(i3);
                    if (AbstractC4922Mdr.A01(cCharAt)) {
                        sbA0q.append(cCharAt);
                    }
                }
                String string = sbA0q.toString();
                if (string.length() >= i2) {
                    string = string.substring(0, i2);
                }
                if (string.length() == 0) {
                    Tmm.A07(r9.BMg(), r8, 0, 0);
                }
                return Unit.INSTANCE;
            case 3:
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                WDG wdg = (WDG) this.A02;
                int i4 = this.A00;
                csz.A0n(fbUserSession);
                csz.A0o(wdg);
                LDA lda = new LDA();
                lda.A03 = fbUserSession;
                lda.A04 = wdg;
                lda.A00 = i4;
                MutableLiveData mutableLiveData = new MutableLiveData();
                lda.A02 = mutableLiveData;
                lda.A01 = mutableLiveData;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lda;
            case 4:
                csz.A0q(obj, 0);
                int i5 = this.A00;
                C3008Lm8 c3008Lm8 = (C3008Lm8) this.A02;
                Drawable drawable = (Drawable) this.A01;
                20X r5 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                2JS r17 = 2JS.A04;
                long jA09 = 2J6.A09();
                1S9 r13 = 1S9.A06(jA09);
                1Rt r10 = 2H1.A0C(r5, 2J6.A0B());
                long jA0E = 2J6.A0E();
                1Rt r11 = 20Y.A0G(2H1.A0m(r10, 1S9.A06(jA0E), 1S9.A06(jA09)), i5);
                AU4 au4 = AU3.A00;
                1Rt r12 = Fv6.A0U(r11, jA0E);
                ArrayList arrayListA0z2 = 001.A0z();
                Float fA0d = 7Bs.A0d();
                1Rt r19 = 2QL.A0Q(r5, (1S9) null, fA0d, fA0d, (Float) null);
                ArrayList arrayListA0z3 = 001.A0z();
                1Jx r14 = c3008Lm8.A01;
                if (r14 != null) {
                    arrayListA0z3.add(r14);
                }
                arrayListA0z2.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                1Jx r15 = c3008Lm8.A02;
                if (r15 != null) {
                    arrayListA0z2.add(r15);
                }
                arrayListA0z.add(new 2JV(r12, r13, (1S9) null, (1S9) null, (2JS) null, r17, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                1S9 r16 = AbstractC1601L6u.A0i(new 2IP(2H1.A09(r5, jA0E), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), arrayListA0z, jA0E);
                1Rt r6 = Fv6.A0X(Fv5.A0V(2QL.A0Q(r5, (1S9) null, fA0d, ANR.A0i(), (Float) null), 156), jA0E);
                if (c3008Lm8.A05) {
                    r6 = 20Y.A02(drawable, r6);
                }
                ArrayList arrayListA0z4 = 001.A0z();
                1Jx r1 = c3008Lm8.A00;
                if (r1 != null) {
                    arrayListA0z4.add(r1);
                }
                1Jx r7 = c3008Lm8.A03;
                if (r7 != null) {
                    arrayListA0z4.add(r7);
                }
                arrayListA0z.add(new 2IP(r6, r16, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 5:
                C4410MOl c4410MOl = (C4410MOl) obj;
                C1747LDa c1747LDa = (C1747LDa) this.A02;
                Yoq yoq = c1747LDa.A0O;
                int i6 = this.A00;
                Object obj3 = this.A01;
                do {
                    value = yoq.getValue();
                    c5333MmdA01 = (C5333Mmd) value;
                    C4845Mcc c4845MccA07 = c5333MmdA01.A07();
                    if (c4845MccA07 != null && i6 == c1747LDa.A0H.get()) {
                        C4845Mcc c4845MccA00 = C4845Mcc.A00(c4410MOl, c4845MccA07, null, obj3 == MDP.ALL ? c4410MOl != null ? Long.valueOf(c4410MOl.A01 - c4410MOl.A02) : null : c4845MccA07.A07, 786431, false);
                        C6006MzG c6006MzG = new C6006MzG();
                        c6006MzG.A00 = c4845MccA00;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5333MmdA01 = C5333Mmd.A01(c5333MmdA01, c6006MzG, null, null, null, null, null, null, null, null, null, 0, 0, 8190);
                    }
                } while (!yoq.AYl(value, c5333MmdA01));
                return Unit.INSTANCE;
            case 6:
                fumVar = ((C3021LmL) this.A02).A04;
                obj2 = this.A01;
                break;
            case 7:
                Gb1 gb1 = (Gb1) this.A02;
                long j = Gb1.A0F;
                Function1 function1 = gb1.A06;
                C4429MPe c4429MPe = (C4429MPe) this.A01;
                String str = c4429MPe.A03;
                String str2 = c4429MPe.A04;
                String strValueOf = String.valueOf(this.A00);
                csz.A0n(str);
                csz.A0o(str2);
                N3E n3e = new N3E();
                n3e.A00 = str;
                n3e.A02 = str2;
                n3e.A01 = strValueOf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(n3e);
                return Unit.INSTANCE;
            default:
                fumVar = (fum) this.A01;
                obj2 = this.A02;
                break;
        }
        Dhg.A1N(obj2, fumVar, this.A00);
        return Unit.INSTANCE;
    }
}
