package X;

import android.text.SpannableStringBuilder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOK extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOK(C1747LDa c1747LDa, int i, int i2) {
        super(1);
        this.$t = i2;
        switch (i2) {
            case 8:
            case 10:
                this.A01 = c1747LDa;
                this.A00 = i;
                break;
            case 9:
            default:
                this.A00 = i;
                this.A01 = c1747LDa;
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        Function1 function1;
        Object value;
        Object value2;
        C5333Mmd c5333MmdA01;
        LinearLayoutManager linearLayoutManager;
        1Rz r2;
        boolean z;
        1S9 r13;
        1Rt r12;
        ArrayList arrayListA0z;
        switch (this.$t) {
            case 0:
                r2 = (1Rz) obj;
                z = false;
                r13 = null;
                r12 = 2H1.A0S(Fv3.A0S(r2, 0), Fv5.A0t());
                C2911LkZ c2911LkZ = (C2911LkZ) this.A01;
                int i = this.A00;
                arrayListA0z = 001.A0z();
                int iA0B = 0;
                for (Object obj2 : c2911LkZ.A03) {
                    int i2 = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    dI9 di9 = (dI9) obj2;
                    emx emxVar = c2911LkZ.A02;
                    boolean zA0q = 002.A0q(iA0B, i);
                    L7X l7xA00 = L7X.A00(c2911LkZ, iA0B, 0);
                    csz.A0q(emxVar, 0);
                    csz.A0o(di9);
                    C2836LjM c2836LjM = new C2836LjM();
                    c2836LjM.A00 = emxVar;
                    c2836LjM.A01 = di9;
                    c2836LjM.A03 = zA0q;
                    c2836LjM.A02 = l7xA00;
                    iA0B = AbstractC1600L6t.A0B(c2836LjM, arrayListA0z, i2);
                }
                r2.A00(new 2IP(r12, r13, r13, r13, r13, r13, r13, r13, arrayListA0z, z));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r2 = (1Rz) obj;
                z = false;
                20X r8 = Fv3.A0S(r2, 0);
                r13 = null;
                r12 = 2H1.A0S(r8, Fv5.A0t());
                C2912Lka c2912Lka = (C2912Lka) this.A01;
                int i3 = this.A00;
                arrayListA0z = 001.A0z();
                long j = C3526LuV.A06;
                arrayListA0z.add(new C3526LuV(c2912Lka.A02, Fv6.A0N(r8, 2J6.A08()), L7X.A00(c2912Lka, i3, 2), false, false, false));
                r2.A00(new 2IP(r12, r13, r13, r13, r13, r13, r13, r13, arrayListA0z, z));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(obj, 0);
                1S9 r16 = 1S9.A06(C3339LrT.A04);
                20X r14 = 1Rt.A02;
                1Rt r15 = 2H1.A0m(r14, 1S9.A06(C3339LrT.A06), 1S9.A06(C3339LrT.A05));
                C3339LrT c3339LrT = (C3339LrT) this.A01;
                int i4 = this.A00;
                ArrayList arrayListA0z2 = 001.A0z();
                int iA0B2 = 0;
                for (Object obj3 : c3339LrT.A02) {
                    int i5 = iA0B2 + 1;
                    if (iA0B2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    ContactEntryModel contactEntryModel = (ContactEntryModel) obj3;
                    long j2 = C3403LsV.A07;
                    emx emxVar2 = c3339LrT.A00;
                    Integer num = c3339LrT.A01;
                    L7X l7xA01 = L7X.A00(c3339LrT, iA0B2, 3);
                    String strA0V = 0SF.A0V("autofill-contact-card-fill-button-", iA0B2);
                    String strA0V2 = 0SF.A0V("autofill-contact-card-", iA0B2);
                    1Rt r1 = Fv8.A0R(r14, i4);
                    Fv6.A1X(emxVar2, contactEntryModel, num);
                    C3403LsV c3403LsV = new C3403LsV();
                    c3403LsV.A01 = emxVar2;
                    c3403LsV.A00 = contactEntryModel;
                    c3403LsV.A03 = num;
                    c3403LsV.A06 = l7xA01;
                    c3403LsV.A05 = strA0V;
                    c3403LsV.A04 = strA0V2;
                    c3403LsV.A02 = r1;
                    iA0B2 = AbstractC1600L6t.A0B(c3403LsV, arrayListA0z2, i5);
                }
                return new 2JV(r15, r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            case 3:
            case 5:
            default:
                function1 = (Function1) this.A01;
                Fv3.A1Z(function1, this.A00);
                return Unit.INSTANCE;
            case 4:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView != null) {
                    LinearLayoutManager linearLayoutManager2 = recyclerView.A0J;
                    if ((linearLayoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = linearLayoutManager2) != null) {
                        int iA23 = linearLayoutManager.A23();
                        int iA25 = linearLayoutManager.A25();
                        int i6 = this.A00;
                        if (iA23 > i6 || i6 > iA25) {
                            ((62i) this.A01).A02(i6, 0);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 6:
                int iA00 = 001.A00(obj);
                int i7 = ((C4326MKx) this.A01).A00;
                int i8 = i7 - this.A00;
                if (i8 < 1) {
                    i8 = 1;
                }
                return Float.valueOf(1.0f - (Dhg.A00(1Zw.A02((i7 - iA00) / i8) - 0.15f, 0.85f) * 1.0f));
            case 7:
                float fA02 = 18k.A02(obj);
                C4326MKx c4326MKx = (C4326MKx) this.A01;
                int i9 = c4326MKx.A01;
                int i10 = c4326MKx.A00;
                float f = fA02 - i9;
                int i11 = i10 - this.A00;
                if (i11 < 0) {
                    i11 = 0;
                }
                return Integer.valueOf(20T.A01(i10 - 1Zw.A03(f, 0.0f, i11)));
            case 8:
                Throwable th = (Throwable) obj;
                csz.A0q(th, 0);
                0sS.A0H("ArenaMarketSheetViewModel", "Failed to fetch price history", th);
                C1747LDa c1747LDa = (C1747LDa) this.A01;
                Yoq yoq = c1747LDa.A0O;
                int i12 = this.A00;
                do {
                    value2 = yoq.getValue();
                    c5333MmdA01 = (C5333Mmd) value2;
                    C4845Mcc c4845MccA07 = c5333MmdA01.A07();
                    if (c4845MccA07 != null && i12 == c1747LDa.A0H.get()) {
                        C4845Mcc c4845MccA00 = C4845Mcc.A00(null, c4845MccA07, null, null, 2097151, false);
                        C6006MzG c6006MzG = new C6006MzG();
                        c6006MzG.A00 = c4845MccA00;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5333MmdA01 = C5333Mmd.A01(c5333MmdA01, c6006MzG, null, null, null, null, null, null, null, null, null, 0, 0, 8190);
                    }
                } while (!yoq.AYl(value2, c5333MmdA01));
                return Unit.INSTANCE;
            case 9:
                Throwable th2 = (Throwable) obj;
                csz.A0q(th2, 0);
                int i13 = this.A00;
                C1747LDa c1747LDa2 = (C1747LDa) this.A01;
                if (i13 == c1747LDa2.A0G.get()) {
                    Yoq yoq2 = c1747LDa2.A0O;
                    do {
                        value = yoq2.getValue();
                    } while (!yoq2.AYl(value, C5333Mmd.A01((C5333Mmd) value, C6007MzH.A00, null, null, null, null, null, null, null, null, null, 0, 0, 8190)));
                }
                C1747LDa.A0I(c1747LDa2, th2, i13);
                return Unit.INSTANCE;
            case 10:
                Throwable th3 = (Throwable) obj;
                csz.A0n(th3);
                C1747LDa.A0I((C1747LDa) this.A01, th3, this.A00);
                return Unit.INSTANCE;
            case 11:
                java.util.Map map = (java.util.Map) obj;
                csz.A0n(map);
                return 4NS.A0K(map, 4HX.A0v(((MPK) this.A01).A01, this.A00));
            case 12:
                csz.A0n(obj);
                CanvasCreationViewModel canvasCreationViewModel = ((C3283LqZ) this.A01).A01;
                int i14 = this.A00;
                C6085N1j c6085N1j = (C6085N1j) canvasCreationViewModel.A02;
                java.util.Map mapA00 = C6085N1j.A00(c6085N1j);
                AbstractC1601L6u.A1W("suggestion_type", "pill", obj, mapA00);
                AbstractC1603L6w.A1R(null, mapA00, i14);
                C6085N1j.A04(c6085N1j, "suggestion_tile_impression", false);
                return Unit.INSTANCE;
            case 13:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                csz.A0n(spannableStringBuilder);
                AbstractC1600L6t.A1N(spannableStringBuilder, (5aO) this.A01, this.A00);
                return Unit.INSTANCE;
            case 14:
                C3369Lrx c3369Lrx = (C3369Lrx) this.A01;
                List list = C3369Lrx.A0C;
                C5305Mm2 c5305Mm2 = c3369Lrx.A01;
                if (c5305Mm2 != null) {
                    int i15 = this.A00;
                    if (c5305Mm2.A09.add(0SF.A0V("msg_", i15))) {
                        java.util.Map mapA03 = 39C.A03(Fv2.A00(335), String.valueOf(i15));
                        AoM aoMA0u = AbstractC1601L6u.A0u(C5305Mm2.A0A);
                        C5305Mm2.A00(c5305Mm2, aoMA0u, Fv2.A00(336), 4NS.A0N());
                        C5305Mm2.A02(aoMA0u, mapA03);
                        aoMA0u.A03();
                    }
                }
                return Unit.INSTANCE;
            case 15:
                csz.A0n(obj);
                return ((C2978Lle) this.A01).A04.invoke(obj, Integer.valueOf(this.A00));
            case 16:
                function1 = ((C3380Ls8) this.A01).A04;
                Fv3.A1Z(function1, this.A00);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOK(Object obj, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }
}
