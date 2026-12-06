package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* JADX INFO: renamed from: X.NHw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6449NHw extends Vuz implements fum {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6449NHw(5Bx r2, Function0 function0) {
        super(2, r2);
        this.$t = 3;
        this.A02 = function0;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        int i;
        switch (this.$t) {
            case 0:
                return new C6449NHw((C4644MXs) this.A05, r11, (Function1) this.A04, (Function1) this.A02, (Function1) this.A03, this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A05;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A05;
                i = 2;
                break;
            default:
                C6449NHw c6449NHw = new C6449NHw(r11, (Function0) this.A02);
                c6449NHw.A03 = obj;
                return c6449NHw;
        }
        return new C6449NHw(obj2, r11, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r5;
        Object obj3;
        int i;
        C6449NHw c6449NHw;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                r5 = (5Bx) obj2;
                obj3 = this.A05;
                i = 1;
                c6449NHw = new C6449NHw(obj3, r5, i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r5 = (5Bx) obj2;
                obj3 = this.A05;
                i = 2;
                c6449NHw = new C6449NHw(obj3, r5, i);
                break;
            default:
                c6449NHw = (C6449NHw) 18k.A1C(obj2, obj, this);
                break;
        }
        return c6449NHw.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x021e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0222  */
    /* JADX WARN: Code duplicated, block: B:105:0x023c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x023d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0289  */
    /* JADX WARN: Code duplicated, block: B:132:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:158:0x0387  */
    /* JADX WARN: Code duplicated, block: B:160:0x038b  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:172:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    public final Object invokeSuspend(Object obj) throws JSONException, 0Up {
        int i;
        String str;
        String str2;
        boolean z;
        8Jm r1;
        Object obj2;
        4Di r2;
        NIE nieA04;
        int i2;
        List listA07;
        String str3;
        String str4;
        boolean z2;
        8Jm r3;
        Object obj3;
        4Di r4;
        NIE nieA05;
        Iterator it;
        Bitmap bitmap;
        Object objInvoke;
        2D0 r8;
        1xf r10;
        int i3;
        Object objA05 = obj;
        switch (this.$t) {
            case 0:
                1HI r5 = 1HI.A02;
                int i4 = this.A01;
                try {
                    if (i4 == 0) {
                        04M.A01(objA05);
                        Function1 function1 = (Function1) this.A04;
                        this.A01 = 1;
                        objA05 = function1.invoke(this);
                        if (objA05 == r5) {
                            return r5;
                        }
                    } else {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA05);
                    }
                    objInvoke = (C2422Lbj) objA05;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    if (this.A00 == ((C4644MXs) this.A05).A00) {
                        objInvoke = ((Function1) this.A02).invoke(e2);
                    }
                    return Unit.INSTANCE;
                }
                if (this.A00 == ((C4644MXs) this.A05).A00) {
                    ANR.A1M(this.A03, objInvoke);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r6 = 1HI.A02;
                int i5 = this.A01;
                boolean z3 = false;
                if (i5 != 0) {
                    if (i5 == 1) {
                        i2 = this.A00;
                        listA07 = (List) this.A02;
                        04M.A01(objA05);
                    } else if (i5 != 2) {
                        listA07 = (List) this.A02;
                        04M.A01(objA05);
                    } else {
                        i2 = this.A00;
                        listA07 = (List) this.A02;
                        04M.A01(objA05);
                        r3 = AbstractC1600L6t.A0e(Unit.INSTANCE);
                        obj3 = this.A05;
                        if (!(r3 instanceof 8Jm)) {
                            if (r3 instanceof M4F) {
                                throw 18k.A1A();
                            }
                            3CK r7 = 1GE.A00;
                            r4 = 1vc.A00;
                            nieA05 = NIE.A04(obj3, null, 87);
                            this.A02 = listA07;
                            this.A03 = null;
                            this.A04 = null;
                            this.A00 = i2;
                            this.A01 = 3;
                            if (1G9.A00(this, r4, nieA05) == r6) {
                                return r6;
                            }
                        }
                    }
                    it = listA07.iterator();
                    while (it.hasNext()) {
                        bitmap = ((C5120MhK) it.next()).A00;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                    }
                } else {
                    04M.A01(objA05);
                    AbstractC1600L6t.A0Y(((AbstractC1742LCp) this.A05).A01).markerStart(164823041);
                    M6T m6t = (M6T) this.A05;
                    if ("AI_BOT".equals(m6t.A0B)) {
                        i2 = 18k.A1Y(AbstractC1600L6t.A0W(m6t.A03), 36318793211066290L) ? 1 : 0;
                    }
                    M6T m6t2 = (M6T) this.A05;
                    1nX r9 = 39B.A05();
                    C5120MhK c5120MhK = m6t2.A05.A00.A00;
                    if (c5120MhK != null) {
                        r9.add(c5120MhK);
                    }
                    r9.addAll(m6t2.A05.A00.A01);
                    listA07 = 39B.A07(r9);
                    M6T m6t3 = (M6T) this.A05;
                    MEmuDataRepository mEmuDataRepository = m6t3.A04;
                    boolean z4 = m6t3.A0M;
                    if (i2 != 0) {
                        str3 = m6t3.A0B;
                        str4 = m6t3.A0C;
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                    if (!m6t3.A05.A06) {
                        z2 = m6t3.A0N;
                    }
                    ImagineSource imagineSource = m6t3.A0A.A03;
                    this.A02 = listA07;
                    this.A00 = i2;
                    this.A01 = 1;
                    objA05 = mEmuDataRepository.A05(imagineSource, (EnumC4147MDq) null, str3, str4, (String) null, listA07, this, z4, z2);
                    if (objA05 == r6) {
                        return r6;
                    }
                }
                r3 = (afs) objA05;
                M6T m6t4 = (M6T) this.A05;
                if (r3 instanceof 8Jm) {
                    C5128MhS c5128MhS = (C5128MhS) r3.A00;
                    m6t4.A0C(c5128MhS);
                    if (c5128MhS.A03) {
                        m6t4.A0D = c5128MhS.A01;
                        Yod yod = c5128MhS.A02;
                        if (yod.isEmpty() || ((yod instanceof Collection) && yod.isEmpty())) {
                            z3 = true;
                        } else {
                            Iterator it2 = yod.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    z3 = true;
                                }
                            } while (((anc) it2.next()).A01 == EnumC4206MFy.VERIFIED);
                        }
                        C5316MmJ c5316MmJ = m6t4.A05;
                        m6t4.A05 = C5316MmJ.A00(c5316MmJ.A00, c5316MmJ, c5128MhS, c5316MmJ.A04);
                        ((AbstractC1742LCp) m6t4).A00.A07(MHD.SUCCESS, m6t4.A0O);
                        AbstractC1600L6t.A0Y(((AbstractC1742LCp) m6t4).A01).markerEnd(164823041, (short) 2);
                        M6T.A01(m6t4, z3, z3);
                    } else {
                        3CK r11 = 1GE.A00;
                        4Di r12 = 1vc.A00;
                        NIE nieA06 = NIE.A04(m6t4, null, 86);
                        this.A02 = listA07;
                        this.A03 = null;
                        this.A04 = null;
                        this.A00 = i2;
                        this.A01 = 2;
                        if (1G9.A00(this, r12, nieA06) == r6) {
                            return r6;
                        }
                    }
                    r3 = AbstractC1600L6t.A0e(Unit.INSTANCE);
                } else if (!(r3 instanceof M4F)) {
                    throw 18k.A1A();
                }
                obj3 = this.A05;
                if (!(r3 instanceof 8Jm)) {
                    if (r3 instanceof M4F) {
                        throw 18k.A1A();
                    }
                    3CK r13 = 1GE.A00;
                    r4 = 1vc.A00;
                    nieA05 = NIE.A04(obj3, null, 87);
                    this.A02 = listA07;
                    this.A03 = null;
                    this.A04 = null;
                    this.A00 = i2;
                    this.A01 = 3;
                    if (1G9.A00(this, r4, nieA05) == r6) {
                        return r6;
                    }
                }
                it = listA07.iterator();
                while (it.hasNext()) {
                    bitmap = ((C5120MhK) it.next()).A00;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r14 = 1HI.A02;
                int i6 = this.A01;
                if (i6 == 0) {
                    04M.A01(objA05);
                    AbstractC1600L6t.A0Y(((AbstractC1742LCp) this.A05).A01).markerStart(164823041);
                    M6U m6u = (M6U) this.A05;
                    if ("AI_BOT".equals(m6u.A0C)) {
                        i = 18k.A1Y(AbstractC1600L6t.A0W(m6u.A03), 36318793211066290L) ? 1 : 0;
                    }
                    M6U m6u2 = (M6U) this.A05;
                    1nX r15 = 39B.A05();
                    C5120MhK c5120MhK2 = m6u2.A06.A00.A00;
                    if (c5120MhK2 != null) {
                        r15.add(c5120MhK2);
                    }
                    r15.addAll(m6u2.A06.A00.A01);
                    1nX r21 = 39B.A07(r15);
                    M6U m6u3 = (M6U) this.A05;
                    MEmuDataRepository mEmuDataRepository2 = m6u3.A04;
                    boolean z5 = m6u3.A0X;
                    if (i != 0) {
                        str = m6u3.A0C;
                        str2 = m6u3.A0D;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    C5316MmJ c5316MmJ2 = m6u3.A06;
                    if (!c5316MmJ2.A06 || m6u3.A0B.A05 == 0Rv.A0j) {
                        z = m6u3.A0Z;
                    }
                    ImagineSource imagineSource2 = m6u3.A0B.A03;
                    EnumC4147MDq enumC4147MDq = c5316MmJ2.A02;
                    String str5 = c5316MmJ2.A03;
                    this.A02 = null;
                    this.A00 = i;
                    this.A01 = 1;
                    objA05 = mEmuDataRepository2.A05(imagineSource2, enumC4147MDq, str, str2, str5, r21, this, z5, z);
                    if (objA05 == r14) {
                        return r14;
                    }
                } else if (i6 == 1) {
                    i = this.A00;
                    04M.A01(objA05);
                } else if (i6 != 2) {
                    04M.A01(objA05);
                } else {
                    i = this.A00;
                    04M.A01(objA05);
                    r1 = AbstractC1600L6t.A0e(Unit.INSTANCE);
                    obj2 = this.A05;
                    if (!(r1 instanceof 8Jm)) {
                        if (r1 instanceof M4F) {
                            throw 18k.A1A();
                        }
                        3CK r0 = 1GE.A00;
                        r2 = 1vc.A00;
                        nieA04 = NIE.A04(obj2, null, 101);
                        this.A02 = null;
                        this.A03 = null;
                        this.A04 = null;
                        this.A00 = i;
                        this.A01 = 3;
                        if (1G9.A00(this, r2, nieA04) == r14) {
                            return r14;
                        }
                    }
                }
                r1 = (afs) objA05;
                M6U m6u4 = (M6U) this.A05;
                if (r1 instanceof 8Jm) {
                    C5128MhS c5128MhS2 = (C5128MhS) r1.A00;
                    m6u4.A0C(c5128MhS2);
                    if (c5128MhS2.A03) {
                        m6u4.A0F = c5128MhS2.A01;
                        boolean zA1V = 18m.A1V(c5128MhS2.A00, false);
                        boolean zA1a = 18m.A1a(m6u4.A07.A03);
                        C5316MmJ c5316MmJ3 = m6u4.A06;
                        m6u4.A06 = C5316MmJ.A00(c5316MmJ3.A00, c5316MmJ3, c5128MhS2, c5316MmJ3.A04);
                        ((AbstractC1742LCp) m6u4).A00.A07(MHD.SUCCESS, m6u4.A0a);
                        AbstractC1600L6t.A0Y(((AbstractC1742LCp) m6u4).A01).markerEnd(164823041, (short) 2);
                        if (zA1V && zA1a) {
                            M6U.A01(m6u4);
                        } else {
                            C5316MmJ.A02(m6u4.A06, m6u4, null);
                            M6U.A03(m6u4);
                        }
                    } else {
                        3CK r16 = 1GE.A00;
                        4Di r17 = 1vc.A00;
                        NIE nieA07 = NIE.A04(m6u4, null, 100);
                        this.A02 = null;
                        this.A03 = null;
                        this.A04 = null;
                        this.A00 = i;
                        this.A01 = 2;
                        if (1G9.A00(this, r17, nieA07) == r14) {
                            return r14;
                        }
                    }
                    r1 = AbstractC1600L6t.A0e(Unit.INSTANCE);
                } else if (!(r1 instanceof M4F)) {
                    throw 18k.A1A();
                }
                obj2 = this.A05;
                if (!(r1 instanceof 8Jm)) {
                    if (r1 instanceof M4F) {
                        throw 18k.A1A();
                    }
                    3CK r18 = 1GE.A00;
                    r2 = 1vc.A00;
                    nieA04 = NIE.A04(obj2, null, 101);
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A00 = i;
                    this.A01 = 3;
                    if (1G9.A00(this, r2, nieA04) == r14) {
                        return r14;
                    }
                }
                break;
            default:
                5jS r19 = (5jS) this.A03;
                1HI r20 = 1HI.A02;
                int i7 = this.A01;
                if (i7 == 0) {
                    04M.A01(objA05);
                    r8 = new 2D0();
                    r10 = new 1xf();
                    i3 = 60;
                } else {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    i3 = this.A00;
                    r10 = (1xf) this.A05;
                    r8 = (2D0) this.A04;
                    04M.A01(objA05);
                }
                while (!r10.element && r8.element < i3) {
                    Scg scg = (Scg) ((Function0) this.A02).invoke();
                    NI9 ni9 = new NI9(r19, r8, (5Bx) null, r10, 27);
                    this.A03 = r19;
                    this.A04 = r8;
                    this.A05 = r10;
                    this.A00 = i3;
                    this.A01 = 1;
                    if (1wa.A00(this, ni9, scg) == r20) {
                        return r20;
                    }
                }
                r19.AXm((Throwable) null);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6449NHw(C4644MXs c4644MXs, 5Bx r3, Function1 function1, Function1 function2, Function1 function3, int i) {
        super(2, r3);
        this.$t = 0;
        this.A04 = function1;
        this.A00 = i;
        this.A05 = c4644MXs;
        this.A02 = function2;
        this.A03 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6449NHw(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A05 = obj;
    }
}
