package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.hatchkit.MuseInboxAccountPreviewKt$museInboxAccountLifetime$1$1$1;
import com.meta.hatch.api.HatchGatingConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIM extends Vuz implements Function3 {
    public final int $t = 0;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIM(LDG ldg, 5Bx r3) {
        super(3, r3);
        this.A05 = ldg;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        NIM nim;
        5Bx r7 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                nim = new NIM(r7, (7M1) this.A01, (1G5) this.A02);
                nim.A03 = obj;
                nim.A04 = obj2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                nim = new NIM((Context) this.A02, (HatchGatingConfig) this.A03, (Fr8) this.A01, r7);
                nim.A04 = obj;
                nim.A05 = obj2;
                break;
            default:
                nim = new NIM((LDG) this.A05, r7);
                nim.A01 = obj;
                nim.A02 = obj2;
                break;
        }
        return nim.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x022f  */
    /* JADX WARN: Code duplicated, block: B:103:0x023f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0244  */
    /* JADX WARN: Code duplicated, block: B:110:0x027f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0216  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x023f, please report this as an issue */
    public final Object invokeSuspend(Object obj) throws 0Up {
        39e r1;
        C4832McO c4832McO;
        Object value;
        boolean z;
        int i;
        Integer numValueOf;
        C4366MMs c4366MMs;
        boolean z2;
        C4832McO c4832McO2;
        int iIntValue;
        Object objA00 = obj;
        switch (this.$t) {
            case 0:
                Sen sen = (Sen) this.A03;
                Object obj2 = this.A04;
                1HI r2 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA00);
                } else {
                    04M.A01(objA00);
                    Fuf fuf = (Fuf) obj2;
                    if (fuf != null) {
                        1G5 r7 = (1G5) this.A02;
                        if (fuf != r7.element) {
                            ((7M1) this.A01).element++;
                            r7.element = fuf;
                        }
                    }
                    long j = ((7M1) this.A01).element;
                    if (fuf == null) {
                        Long lA0w = 7Br.A0w(j);
                        Fuf fuf2 = (Fuf) ((1G5) this.A02).element;
                        boolean z3 = false;
                        if (fuf2 != null && fuf2.isClosed()) {
                            z3 = true;
                        }
                        r1 = new 39e(Dhh.A0s(lA0w, z3));
                    } else {
                        r1 = 1wn.A03(new MuseInboxAccountPreviewKt$museInboxAccountLifetime$1$1$1(fuf, null, j), fuf.Cg0(), fuf.BZx());
                    }
                    this.A03 = null;
                    this.A04 = null;
                    this.A00 = 1;
                    if (1wa.A02(this, r1, sen) == r2) {
                        return r2;
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                String str = (String) this.A04;
                String str2 = (String) this.A05;
                1HI r3 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA00);
                    return obj;
                }
                04M.A01(objA00);
                Context contextA08 = Dhg.A08((Context) this.A02);
                Object obj3 = this.A01;
                boolean z4 = !((HatchGatingConfig) this.A03).A07;
                this.A04 = null;
                this.A05 = null;
                this.A00 = 1;
                3CK r0 = 1GE.A00;
                Object objA01 = 1G9.A00(this, 1vc.A00.A01, new Hfy(contextA08, obj3, str2, str, (5Bx) null, 2, z4));
                return objA01 == r3 ? r3 : objA01;
            default:
                C5245MkV c5245MkV = (C5245MkV) this.A01;
                C5289Mld c5289Mld = (C5289Mld) this.A02;
                1HI r4 = 1HI.A02;
                if (this.A00 != 0) {
                    c4832McO = (C4832McO) this.A04;
                    04M.A01(objA00);
                } else {
                    04M.A01(objA00);
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    if (c5289Mld != null && c5245MkV.A03.length() == 0) {
                        Yod yod = c5289Mld.A06;
                        ArrayList arrayListA02 = 39B.A02(yod);
                        Iterator it = yod.iterator();
                        while (it.hasNext()) {
                            ANR.A1T(arrayListA02, it);
                        }
                        LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(arrayListA02));
                        for (Object obj4 : arrayListA02) {
                            linkedHashMapA0m.put(((MQG) obj4).A07, obj4);
                        }
                        linkedHashMapA13.putAll(linkedHashMapA0m);
                    }
                    Yod yod2 = c5245MkV.A05;
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it2 = yod2.iterator();
                    while (it2.hasNext()) {
                        MQG mqgA00 = AbstractC4517MSu.A00((InterfaceC6983NbC) it2.next(), null, null, false);
                        if (mqgA00 != null) {
                            arrayListA0z.add(mqgA00);
                        }
                    }
                    int iA0Q = Ske.A0Q(Dhq.A0N(arrayListA0z));
                    if (iA0Q < 16) {
                        iA0Q = 16;
                    }
                    LinkedHashMap linkedHashMapA0m2 = Dhg.A0m(iA0Q);
                    for (Object obj5 : arrayListA0z) {
                        linkedHashMapA0m2.put(((MQG) obj5).A07, obj5);
                    }
                    linkedHashMapA13.putAll(linkedHashMapA0m2);
                    c4832McO = (C4832McO) ((LDG) this.A05).A04.getValue();
                    3CK r5 = 1GE.A00;
                    Die die = new Die(c4832McO, linkedHashMapA13, (5Bx) null, 45);
                    this.A01 = c5245MkV;
                    this.A02 = c5289Mld;
                    this.A03 = null;
                    this.A04 = c4832McO;
                    this.A00 = 1;
                    objA00 = 1G9.A00(this, r5, die);
                    if (objA00 == r4) {
                        return r4;
                    }
                }
                List<MYK> list = (List) objA00;
                Yoq yoq = ((LDG) this.A05).A03;
                do {
                    value = yoq.getValue();
                    C4832McO c4832McO3 = (C4832McO) value;
                    Yod yod3 = c4832McO.A07;
                    csz.A0q(yod3, 0);
                    csz.A0q(list, 1);
                    ArrayList arrayListA11 = 001.A11(yod3);
                    for (MYK myk : list) {
                        int iIntValue2 = myk.A01.intValue();
                        if (iIntValue2 == 0) {
                            arrayListA11.add(myk.A00, myk.A02);
                        } else if (iIntValue2 != 1) {
                            arrayListA11.set(myk.A00, myk.A02);
                        } else {
                            arrayListA11.remove(myk.A00);
                        }
                    }
                    Yod yodA02 = EyS.A02(arrayListA11);
                    MEK mek = c5245MkV.A00;
                    boolean z5 = false;
                    boolean z6 = true;
                    if (mek != MEK.Failed) {
                        z5 = true;
                        z6 = false;
                    }
                    boolean z7 = mek == MEK.Loading;
                    C4365MMr c4365MMr = new C4365MMr();
                    c4365MMr.A00 = z7;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Integer num = c5245MkV.A01;
                    if ("RECENTS_SECTION_ID".equals(c5289Mld != null ? c5289Mld.A04 : null)) {
                        z = c5289Mld.A06.isEmpty() ? false : true;
                    }
                    if (num == null || (iIntValue = num.intValue()) == -1 || iIntValue == 0 || iIntValue == 1) {
                        i = 2132018708;
                        if (z) {
                            i = 2132018707;
                        }
                    } else {
                        if (iIntValue == 2) {
                            i = 2132018706;
                        } else {
                            if (iIntValue != 3) {
                                throw 18k.A1A();
                            }
                            numValueOf = null;
                        }
                        if (num == 0Rv.A0C) {
                            String str3 = c5245MkV.A03;
                            c4366MMs = new C4366MMs();
                            c4366MMs.A00 = str3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            c4366MMs = null;
                        }
                        if (mek == MEK.Success) {
                            z2 = c5245MkV.A06;
                        }
                        String str4 = c4832McO3.A04;
                        String str5 = c4832McO3.A05;
                        String str6 = c4832McO3.A06;
                        gcE gce = c4832McO3.A00;
                        csz.A0g(str4);
                        csz.A0j(yodA02);
                        c4832McO2 = new C4832McO();
                        c4832McO2.A09 = z5;
                        c4832McO2.A08 = z6;
                        c4832McO2.A01 = c4365MMr;
                        c4832McO2.A04 = str4;
                        c4832McO2.A03 = numValueOf;
                        c4832McO2.A02 = c4366MMs;
                        c4832McO2.A07 = yodA02;
                        c4832McO2.A0A = z2;
                        c4832McO2.A05 = str5;
                        c4832McO2.A06 = str6;
                        c4832McO2.A00 = gce;
                    }
                    numValueOf = Integer.valueOf(i);
                    if (num == 0Rv.A0C) {
                        String str7 = c5245MkV.A03;
                        c4366MMs = new C4366MMs();
                        c4366MMs.A00 = str7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c4366MMs = null;
                    }
                    if (mek == MEK.Success) {
                        if (c5245MkV.A06) {
                        }
                    }
                    String str8 = c4832McO3.A04;
                    String str9 = c4832McO3.A05;
                    String str10 = c4832McO3.A06;
                    gcE gce2 = c4832McO3.A00;
                    csz.A0g(str8);
                    csz.A0j(yodA02);
                    c4832McO2 = new C4832McO();
                    c4832McO2.A09 = z5;
                    c4832McO2.A08 = z6;
                    c4832McO2.A01 = c4365MMr;
                    c4832McO2.A04 = str8;
                    c4832McO2.A03 = numValueOf;
                    c4832McO2.A02 = c4366MMs;
                    c4832McO2.A07 = yodA02;
                    c4832McO2.A0A = z2;
                    c4832McO2.A05 = str9;
                    c4832McO2.A06 = str10;
                    c4832McO2.A00 = gce2;
                } while (!AbstractC1600L6t.A1a(value, c4832McO2, yoq));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIM(Context context, HatchGatingConfig hatchGatingConfig, Fr8 fr8, 5Bx r5) {
        super(3, r5);
        this.A02 = context;
        this.A01 = fr8;
        this.A03 = hatchGatingConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIM(5Bx r2, 7M1 r3, 1G5 r4) {
        super(3, r2);
        this.A02 = r4;
        this.A01 = r3;
    }
}
