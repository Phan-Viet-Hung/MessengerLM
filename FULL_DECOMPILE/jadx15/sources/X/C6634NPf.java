package X;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import com.facebook.user.model.User;
import com.meta.hatch.ui.library.HatchLibraryDeleteSpaceKey;
import com.meta.hatch.ui.library.data.HatchLibraryRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6634NPf extends Vuw implements Function3 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final String A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6634NPf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, String str, int i) {
        super(3);
        this.$t = i;
        this.A00 = obj7;
        this.A06 = obj4;
        this.A07 = obj6;
        this.A01 = obj11;
        this.A09 = obj8;
        this.A0A = obj10;
        this.A02 = obj5;
        this.A04 = obj;
        this.A0B = str;
        this.A08 = obj9;
        this.A03 = obj3;
        this.A05 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0047  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        if (this.$t != 0) {
            0TC r11 = (0T5) obj2;
            int iA00 = 001.A00(obj3);
            csz.A0q(obj, 0);
            if (r11.FrG(iA00 & 1, ANS.A1Q(iA00 & 17, 16))) {
                String strA00 = EyM.A00(r11, 2132019340);
                Dl6 dl6 = Ezc.A02;
                E0P e0p = (E0P) this.A00;
                if (e0p != null) {
                    z2 = 001.A1V(((MutableState) this.A05).getValue()) ? false : true;
                }
                MutableState mutableState = (MutableState) this.A05;
                boolean zA1V = 001.A1V(mutableState.getValue());
                EzY ezY = (EzY) this.A06;
                boolean zAVw = r11.AVw(ezY);
                HatchLibraryDeleteSpaceKey hatchLibraryDeleteSpaceKey = (HatchLibraryDeleteSpaceKey) this.A07;
                boolean zA1T = Dhg.A1T(r11, hatchLibraryDeleteSpaceKey, zAVw) | r11.AVu(e0p);
                5zU r7 = (5zU) this.A01;
                boolean zA1T2 = Dhg.A1T(r11, r7, zA1T);
                HatchLibraryRepository hatchLibraryRepository = (HatchLibraryRepository) this.A09;
                boolean zA1T3 = Dhg.A1T(r11, hatchLibraryRepository, zA1T2);
                Emn emn = (Emn) this.A0A;
                boolean zA1T4 = Dhg.A1T(r11, emn, zA1T3);
                FtM ftM = (FtM) this.A02;
                boolean zA1T5 = Dhg.A1T(r11, ftM, zA1T4);
                Context context = (Context) this.A04;
                boolean zA1T6 = Dhg.A1T(r11, context, zA1T5);
                String str = this.A0B;
                boolean zAVu = zA1T6 | r11.AVu(str);
                FtZ ftZ = (FtZ) this.A08;
                boolean zA1T7 = Dhg.A1T(r11, ftZ, zAVu);
                0TC r1 = r11;
                Object objA0K = 0TC.A0K(r1);
                if (zA1T7 || objA0K == 0T4.A00) {
                    objA0K = new Fdm(context, mutableState, ezY, ftM, hatchLibraryDeleteSpaceKey, e0p, hatchLibraryRepository, ftZ, emn, str, r7);
                    0TC.A0y(r1, objA0K);
                }
                EzZ.A0K(r11, dl6, strA00, (Function0) objA0K, z2, zA1V);
                String strA01 = EyM.A00(r11, 2132025324);
                boolean zA1T8 = Dhg.A1T(r11, hatchLibraryDeleteSpaceKey, r11.AVw(ezY)) | r11.AVu(e0p);
                EIc eIc = (EIc) this.A03;
                boolean zA1T9 = Dhg.A1T(r11, ftZ, zA1T8 | r11.AVs(eIc.ordinal()));
                Object objA0K2 = 0TC.A0K(r1);
                if (zA1T9 || objA0K2 == 0T4.A00) {
                    objA0K2 = new FdL(16, eIc, ftZ, e0p, hatchLibraryDeleteSpaceKey, ezY);
                    0TC.A0y(r1, objA0K2);
                }
                EzZ.A0I(r11, dl6, strA01, (Function0) objA0K2, !001.A1V(mutableState.getValue()));
            } else {
                r11.Fug();
            }
            return Unit.INSTANCE;
        }
        int iA01 = 001.A00(obj2);
        C2451LcI c2451LcI = (C2451LcI) obj3;
        int iA02 = HqC.A02(obj, c2451LcI, 0);
        C3170Lok c3170Lok = (C3170Lok) this.A02;
        FbUserSession fbUserSession = c3170Lok.A01;
        MigColorScheme migColorScheme = (MigColorScheme) this.A00;
        User user = (User) this.A01;
        String str2 = this.A0B;
        int iA08 = 7Br.A08(this.A06);
        Number number = (Number) this.A03;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.A09;
        String str3 = c2451LcI.A02;
        1PX r13 = (1PX) concurrentHashMap.get(str3);
        if (r13 == null) {
            r13 = Fv6.A0H(c3170Lok.A0E ? 1.0f : 0.85f);
            1PX r0 = (1PX) concurrentHashMap.putIfAbsent(str3, r13);
            if (r0 != null) {
                r13 = r0;
            }
        }
        boolean zAreEqual = csz.areEqual(str3, c3170Lok.A05);
        boolean z3 = c3170Lok.A0D;
        float f = c3170Lok.A00;
        Function1 function1 = (Function1) this.A08;
        Function1 function2 = (Function1) this.A04;
        fum fumVar = c3170Lok.A0A;
        fum fumVar2 = c3170Lok.A0B;
        Function1 function3 = c3170Lok.A08;
        Function1 function4 = c3170Lok.A09;
        C5326MmW c5326MmW = c3170Lok.A03;
        Object obj4 = this.A05;
        long jA06 = 0;
        C6616NOn c6616NOnA02 = C6616NOn.A02(obj4, this.A07, 165);
        if (number != null) {
            jA06 = Fv5.A06(number.intValue());
            z = true;
        } else {
            z = false;
        }
        20X r8 = 1Rt.A02;
        1Rt r65 = 20Y.A0T(Fv3.A0U(Fv4.A0N(r13, 20Y.A0c(2H1.A0E(r8, z ? jA06 : MW9.A01), false))), new NOK(function1, iA01, 5));
        1Rt r75 = 20Y.A0c(2H1.A09(2H1.A0E(r8, z ? jA06 : MW9.A05), MW9.A02), false);
        2JS r69 = 2JS.A04;
        2JR r80 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        if (iA08 >= iA02) {
            C3262LqE c3262LqE = new C3262LqE();
            c3262LqE.A01 = iA01;
            c3262LqE.A00 = iA08;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3262LqE);
        }
        ArrayList arrayListA0z2 = 001.A0z();
        if (!z) {
            jA06 = MW9.A00;
        }
        1Rt r55 = 20Y.A0c(2H1.A0E(r8, jA06), false);
        ArrayList arrayListA0z3 = 001.A0z();
        C2518LdT c2518LdT = c2451LcI.A00;
        Float fValueOf = Float.valueOf(300.0f);
        boolean z4 = z ? false : true;
        List list = c2518LdT.A07;
        List list2 = c2518LdT.A08;
        List list3 = c2518LdT.A06;
        StatusElementType statusElementType = c2518LdT.A03;
        StatusElementModel statusElementModel = c2518LdT.A02;
        boolean z5 = c2518LdT.A0A;
        boolean z6 = c2518LdT.A0B;
        boolean z7 = c2518LdT.A0E;
        boolean z8 = c2518LdT.A0G;
        boolean z9 = c2518LdT.A0F;
        boolean z10 = c2518LdT.A0D;
        boolean z11 = c2518LdT.A0H;
        boolean z12 = c2518LdT.A0C;
        int i = c2518LdT.A00;
        aaE aae = c2518LdT.A01;
        Long l = c2518LdT.A05;
        boolean zA1Q = 18m.A1Q(list, list2);
        csz.A0q(list3, iA02);
        C2518LdT c2518LdT2 = new C2518LdT(aae, statusElementModel, statusElementType, fValueOf, l, list, list2, list3, i, z5, z6, z7, z8, z9, z10, z11, z12, z4);
        NOW now = fumVar2 != null ? new NOW(c2451LcI, c6616NOnA02, function2, function1, fumVar2, iA01, zA1Q ? 1 : 0) : null;
        NMS nms = function3 != null ? new NMS(function1, c2451LcI, c6616NOnA02, function3, function2, iA01, zA1Q ? 1 : 0) : null;
        NOW now2 = new NOW(c2451LcI, c6616NOnA02, function2, function1, fumVar, iA01, iA02);
        NMI nmi = new NMI(iA01, 15, function2, obj4);
        C1664L9f c1664L9fA03 = C1664L9f.A03(c2451LcI, function4, 70);
        4NT r26 = 4NS.A0N();
        arrayListA0z3.add(new C3620Lw1(fbUserSession, migColorScheme, c2518LdT2, c5326MmW, user, null, str2, r26, r26, L7B.A06(37), L7B.A06(38), null, nmi, null, null, c1664L9fA03, nms, null, L82.A01(14), L82.A01(15), now2, now, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, f, zAreEqual, z3, zA1Q, false, zA1Q));
        arrayListA0z2.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, r69, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(20Y.A0c(r8, false), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2IP(r75, (1S9) null, (1S9) null, (2JS) null, r69, r80, (5tT) null, (String) null, arrayListA0z, false)), false);
    }
}
