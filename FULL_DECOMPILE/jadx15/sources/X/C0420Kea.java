package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memory.graphql.ManageAiMemoryService;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0420Kea extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0420Kea(Hvw hvw, String str, 5Bx r4, int i, boolean z, boolean z2, boolean z3) {
        super(2, r4);
        this.$t = i;
        this.A01 = hvw;
        this.A02 = str;
        this.A05 = z;
        this.A03 = z2;
        this.A04 = z3;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        int i = this.$t;
        return new C0420Kea((Hvw) this.A01, this.A02, r10, i != 0 ? 1 : 0, this.A05, this.A03, this.A04);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0031 A[SYNTHETIC] */
    public final Object invokeSuspend(Object obj) {
        Object value;
        Iqk iqk;
        Object value2;
        Iqk iqk2;
        Object objA0A;
        Yoq yoq;
        Object value3;
        Iqk iqk3;
        List list;
        Hvw hvw;
        Yoq yoq2;
        ArrayList arrayListA0z;
        Set setA1Y;
        Object value4;
        Iqk iqk4;
        Object objA0C = obj;
        if (this.$t != 0) {
            1HI r7 = 1HI.A02;
            int i = this.A00;
            if (i == 0) {
                04M.A01(objA0C);
                Hvw hvw2 = (Hvw) this.A01;
                Integer num = 0Rv.A0N;
                Yoq yoq3 = hvw2.A02;
                do {
                    value2 = yoq3.getValue();
                    iqk2 = (Iqk) value2;
                } while (!yoq3.AYl(value2, Iqk.A00(iqk2, num, iqk2.A01, iqk2.A05, iqk2.A06)));
                int size = ((Iqk) hvw2.A02.getValue()).A05.size();
                int size2 = ((Iqk) hvw2.A02.getValue()).A04.size();
                iLh ilh = hvw2.A00;
                if (size == size2) {
                    String str = this.A02;
                    boolean z = this.A05;
                    boolean z2 = this.A03;
                    boolean z3 = this.A04;
                    this.A00 = 1;
                    ManageAiMemoryService manageAiMemoryService = (ManageAiMemoryService) 19I.A0F(ilh.A01);
                    FbUserSession fbUserSession = ilh.A00;
                    if (z) {
                        objA0A = ManageAiMemoryService.A06(fbUserSession, manageAiMemoryService, str, this);
                    } else if (z2) {
                        objA0A = ManageAiMemoryService.A09(fbUserSession, manageAiMemoryService, this);
                    } else {
                        objA0A = z3 ? ManageAiMemoryService.A0A(fbUserSession, manageAiMemoryService, this) : ManageAiMemoryService.A05(fbUserSession, manageAiMemoryService, str, this);
                    }
                    if (objA0A == r7) {
                        return r7;
                    }
                    yoq = ((Hvw) this.A01).A02;
                    do {
                        value3 = yoq.getValue();
                        iqk3 = (Iqk) value3;
                    } while (!yoq.AYl(value3, Iqk.A01(0Rv.A0C, iqk3.A01, QJa.A00, iqk3.A02, iqk3.A03, QJZ.A00, false)));
                } else {
                    String str2 = this.A02;
                    boolean z4 = this.A05;
                    boolean z5 = this.A03;
                    boolean z6 = this.A04;
                    ImmutableList immutableListA0c = HqA.A0c(((Iqk) hvw2.A02.getValue()).A05);
                    this.A00 = 2;
                    ManageAiMemoryService manageAiMemoryService2 = (ManageAiMemoryService) 19I.A0F(ilh.A01);
                    FbUserSession fbUserSession2 = ilh.A00;
                    if (z4) {
                        objA0C = ManageAiMemoryService.A04(fbUserSession2, manageAiMemoryService2, immutableListA0c, this);
                    } else if (z5) {
                        objA0C = ManageAiMemoryService.A02(fbUserSession2, manageAiMemoryService2, immutableListA0c, this);
                    } else {
                        objA0C = z6 ? ManageAiMemoryService.A03(fbUserSession2, manageAiMemoryService2, immutableListA0c, this) : ManageAiMemoryService.A01(fbUserSession2, manageAiMemoryService2, immutableListA0c, str2, this);
                    }
                    if (objA0C == r7) {
                        return r7;
                    }
                    list = (List) objA0C;
                    hvw = (Hvw) this.A01;
                    yoq2 = hvw.A02;
                    Set setA1Y2 = QJb.A1Y(((Iqk) yoq2.getValue()).A04);
                    arrayListA0z = 001.A0z();
                    for (Object obj2 : setA1Y2) {
                        if (!list.contains(((MemoryData) obj2).A00)) {
                            arrayListA0z.add(obj2);
                        }
                    }
                    setA1Y = QJb.A1Y(arrayListA0z);
                    do {
                        value4 = yoq2.getValue();
                        iqk4 = (Iqk) value4;
                    } while (!yoq2.AYl(value4, Iqk.A01(0Rv.A0C, iqk4.A01, QJb.A1O(setA1Y), iqk4.A02, iqk4.A03, QJZ.A00, false)));
                    if (list.size() == 1) {
                        Yoq yoq4 = hvw.A03;
                        String strA0y = 18k.A0y(list, 0);
                        csz.A0q(strA0y, 0);
                        IrO irO = new IrO();
                        irO.A00 = strA0y;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        yoq4.G16(irO);
                    }
                }
            } else if (i != 1) {
                04M.A01(objA0C);
                list = (List) objA0C;
                hvw = (Hvw) this.A01;
                yoq2 = hvw.A02;
                Set setA1Y3 = QJb.A1Y(((Iqk) yoq2.getValue()).A04);
                arrayListA0z = 001.A0z();
                while (r2.hasNext()) {
                    if (!list.contains(((MemoryData) obj2).A00)) {
                        arrayListA0z.add(obj2);
                    }
                }
                setA1Y = QJb.A1Y(arrayListA0z);
                do {
                    value4 = yoq2.getValue();
                    iqk4 = (Iqk) value4;
                } while (!yoq2.AYl(value4, Iqk.A01(0Rv.A0C, iqk4.A01, QJb.A1O(setA1Y), iqk4.A02, iqk4.A03, QJZ.A00, false)));
                if (list.size() == 1) {
                    Yoq yoq5 = hvw.A03;
                    String strA0y2 = 18k.A0y(list, 0);
                    csz.A0q(strA0y2, 0);
                    IrO irO2 = new IrO();
                    irO2.A00 = strA0y2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    yoq5.G16(irO2);
                }
            } else {
                04M.A01(objA0C);
                yoq = ((Hvw) this.A01).A02;
                do {
                    value3 = yoq.getValue();
                    iqk3 = (Iqk) value3;
                } while (!yoq.AYl(value3, Iqk.A01(0Rv.A0C, iqk3.A01, QJa.A00, iqk3.A02, iqk3.A03, QJZ.A00, false)));
            }
        } else {
            1HI r8 = 1HI.A02;
            int i2 = this.A00;
            if (i2 == 0) {
                04M.A01(objA0C);
                iLh ilh2 = ((Hvw) this.A01).A00;
                String str3 = this.A02;
                boolean z7 = this.A05;
                boolean z8 = this.A03;
                boolean z9 = this.A04;
                this.A00 = 1;
                ManageAiMemoryService manageAiMemoryService3 = (ManageAiMemoryService) 19I.A0F(ilh2.A01);
                FbUserSession fbUserSession3 = ilh2.A00;
                if (z7) {
                    objA0C = ManageAiMemoryService.A08(fbUserSession3, manageAiMemoryService3, str3, this);
                } else if (z8) {
                    objA0C = ManageAiMemoryService.A0B(fbUserSession3, manageAiMemoryService3, this);
                } else {
                    objA0C = z9 ? ManageAiMemoryService.A0C(fbUserSession3, manageAiMemoryService3, this) : ManageAiMemoryService.A07(fbUserSession3, manageAiMemoryService3, str3, this);
                }
                if (objA0C == r8) {
                    return r8;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA0C);
            }
            List list2 = (List) objA0C;
            Yoq yoq6 = ((Hvw) this.A01).A02;
            do {
                value = yoq6.getValue();
                iqk = (Iqk) value;
            } while (!yoq6.AYl(value, Iqk.A01(0Rv.A0C, iqk.A01, list2, iqk.A02, iqk.A03, iqk.A05, iqk.A06)));
        }
        return Unit.INSTANCE;
    }
}
