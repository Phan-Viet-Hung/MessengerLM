package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHl extends Vuz implements fum {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHl(Uri uri, 6wr r3, N6I n6i, 5Bx r5, Function1 function1, 1X3 r7) {
        super(2, r5);
        this.$t = 0;
        this.A08 = n6i;
        this.A09 = r3;
        this.A03 = uri;
        this.A02 = function1;
        this.A07 = r7;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        5Bi r4;
        C4828McK c4828McK;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        int i;
        int i2;
        switch (this.$t) {
            case 0:
                N6I n6i = (N6I) this.A08;
                return new NHl((Uri) this.A03, (6wr) this.A09, n6i, r13, (Function1) this.A02, (1X3) this.A07);
            case TonePalette.NEUTRAL /* 1 */:
                r4 = (5Bi) this.A07;
                c4828McK = (C4828McK) this.A08;
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A09;
                i = this.A00;
                i2 = 1;
                break;
            default:
                r4 = (5Bi) this.A07;
                c4828McK = (C4828McK) this.A08;
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A09;
                i = this.A00;
                i2 = 2;
                break;
        }
        NHl nHl = new NHl(imagineGenerationImageRepository, c4828McK, r13, r4, i, i2);
        nHl.A02 = obj;
        return nHl;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0310 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:95:0x0242  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [X.1G5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    public final Object invokeSuspend(Object obj) throws Throwable {
        1HI r1;
        int i;
        5Oq r5;
        Object obj2;
        fvE fve;
        Object obj3;
        int i2;
        File file;
        1G5 r6;
        File file2;
        int i3;
        String strA0b;
        Object objA0j;
        File file3;
        int i4;
        Object obj4;
        1G5 r7;
        File file4;
        FL3 fl3;
        5Oq r8;
        Object obj5;
        Object objAQi = obj;
        switch (this.$t) {
            case 0:
                1HI r2 = 1HI.A02;
                Object objA0v = this.A01;
                String strA00 = 4HV.A00(1033);
                try {
                    try {
                        if (objA0v == 0) {
                            objA0v = Dhh.A0v(objAQi);
                            try {
                                N6I n6i = (N6I) this.A08;
                                String str = n6i.A0A;
                                String str2 = n6i.A04;
                                String strA02 = RoK.A02(str2);
                                String strA0l = QJX.A0l(str, str);
                                String strA0p = QJX.A0p(strA0l, strA0l, '\\');
                                int length = strA0p.length();
                                ArrayList arrayListA10 = 001.A10(length);
                                for (int i5 = 0; i5 < length; i5++) {
                                    char cCharAt = strA0p.charAt(i5);
                                    if (!Character.isLetterOrDigit(cCharAt) && !QJX.A1B(" ._-()", cCharAt)) {
                                        cCharAt = '_';
                                    }
                                    arrayListA10.add(Character.valueOf(cCharAt));
                                }
                                String strA0w = QJX.A0w(4HW.A12(QJb.A14("", "", "", arrayListA10)), new char[]{'.'});
                                if (QJX.A19(strA0w)) {
                                    strA0w = "artifact";
                                }
                                int length2 = strA02.length();
                                if (length2 == 0) {
                                    objA0j = 2aC.A07(strA0w, 120);
                                } else {
                                    String strA0b2 = 0SF.A0b(".", strA02);
                                    int length3 = strA0w.length();
                                    int length4 = strA0b2.length();
                                    if (strA0w.regionMatches(true, length3 - length4, strA0b2, 0, length4)) {
                                        strA0b = 2aC.A08(strA0w, length2 + 1);
                                        strA0w = 2aC.A06(strA0w, strA0b.length());
                                    } else {
                                        strA0b = 0SF.A0b(".", strA02);
                                    }
                                    String string = QJX.A0Z(2aC.A07(strA0w, 120 - strA0b.length())).toString();
                                    objA0j = 001.A0j(strA0b, 18m.A0m(QJX.A19(string) ? "artifact" : string));
                                }
                                6wr r11 = (6wr) this.A09;
                                file3 = (0KP) r11.A0D.invoke(objA0j, str2);
                                ((1G5) objA0v).element = file3;
                                Function3 function3 = r11.A0E;
                                Uri uri = (Uri) this.A03;
                                this.A04 = objA0v;
                                this.A05 = objA0j;
                                this.A06 = file3;
                                this.A00 = 0;
                                this.A01 = 1;
                                objAQi = function3.invoke(uri, file3, this);
                                if (objAQi == r2) {
                                    return r2;
                                }
                                i4 = 0;
                                obj4 = objA0v;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                e = e2;
                                i3 = 0;
                                0sS.A0L(strA00, "Artifact file action failed (%s)", new Object[]{001.A0d(e)});
                                Function1 function1 = (Function1) this.A02;
                                this.A04 = objA0v;
                                this.A05 = null;
                                this.A06 = null;
                                this.A00 = 0;
                                this.A01 = 4;
                                r6 = objA0v;
                                if (function1.invoke(this) == r2) {
                                    return r2;
                                }
                                if (i3 == 0) {
                                }
                                ((6wr) this.A09).A06.set(false);
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                th = th;
                                if (0 == 0 && (file = (File) objA0v.element) != null) {
                                    file.delete();
                                }
                                ((6wr) this.A09).A06.set(false);
                                throw th;
                            }
                        } else {
                            if (objA0v != 1) {
                                if (objA0v == 2) {
                                    i4 = this.A00;
                                    1G5 r9 = (1G5) this.A04;
                                    04M.A01(objAQi);
                                    r7 = r9;
                                    Unit unit = Unit.INSTANCE;
                                    if (i4 == 0 && (file4 = (File) r7.element) != null) {
                                        file4.delete();
                                    }
                                    ((6wr) this.A09).A06.set(false);
                                    return unit;
                                }
                                if (objA0v != 3) {
                                    i3 = this.A00;
                                    1G5 r10 = (1G5) this.A04;
                                    04M.A01(objAQi);
                                    r6 = r10;
                                    if (i3 == 0) {
                                        file2 = (File) r6.element;
                                        if (file2 != null) {
                                            file2.delete();
                                        }
                                    }
                                    ((6wr) this.A09).A06.set(false);
                                    return Unit.INSTANCE;
                                }
                                int i6 = this.A00;
                                1G5 r12 = (1G5) this.A04;
                                04M.A01(objAQi);
                                r6 = r12;
                                if (!001.A1V(objAQi)) {
                                    file2 = (File) r6.element;
                                    if (file2 != null) {
                                        file2.delete();
                                    }
                                }
                                ((6wr) this.A09).A06.set(false);
                                return Unit.INSTANCE;
                            }
                            i4 = this.A00;
                            file3 = (File) this.A06;
                            objA0j = this.A05;
                            1G5 r13 = (1G5) this.A04;
                            04M.A01(objAQi);
                            obj4 = r13;
                        }
                        if (!001.A1V(objAQi) || !file3.isFile() || file3.length() <= 0) {
                            0sS.A0F(strA00, "Artifact file download failed");
                            Function1 function2 = (Function1) this.A02;
                            this.A04 = obj4;
                            this.A05 = null;
                            this.A06 = null;
                            this.A00 = i4;
                            this.A01 = 2;
                            r7 = obj4;
                            if (function2.invoke(this) == r2) {
                                return r2;
                            }
                            Unit unit2 = Unit.INSTANCE;
                            if (i4 == 0) {
                                file4.delete();
                            }
                            ((6wr) this.A09).A06.set(false);
                            return unit2;
                        }
                        1X3 r14 = (1X3) this.A07;
                        String strA01 = RoK.A01(((N6I) this.A08).A04);
                        this.A04 = obj4;
                        this.A05 = null;
                        this.A06 = null;
                        this.A00 = i4;
                        this.A01 = 3;
                        objAQi = r14.invoke(file3, objA0j, strA01, this);
                        r6 = obj4;
                        if (objAQi == r2) {
                            return r2;
                        }
                        if (!001.A1V(objAQi)) {
                            file2 = (File) r6.element;
                            if (file2 != null) {
                                file2.delete();
                            }
                        }
                        ((6wr) this.A09).A06.set(false);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    e = e4;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                5zU r15 = (5zU) this.A02;
                r1 = 1HI.A02;
                int i7 = this.A01;
                i = 3;
                if (i7 != 0) {
                    if (i7 == 1) {
                        r5 = (5Oq) this.A04;
                        04M.A01(objAQi);
                    } else {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                throw 18k.A0i();
                            }
                            04M.A01(objAQi);
                            return Unit.INSTANCE;
                        }
                        obj2 = this.A05;
                        04M.A01(objAQi);
                    }
                    fve = new fvE(this.A08, new C6352NCb(objAQi, obj2, 1), 71);
                    obj3 = this.A07;
                    i2 = 8;
                    fl3 = new FL3(obj3, i2);
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A06 = null;
                    this.A01 = i;
                    if (fve.collect(fl3, this) == r1) {
                        return r1;
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objAQi);
                Object obj6 = this.A08;
                Object obj7 = this.A09;
                NIA niaA01 = NIA.A01(obj6, obj7, null, 47);
                1Eu r4 = 1Eu.A00;
                7Yu r3 = 1G9.A02(r4, niaA01, r15);
                r5 = 1G9.A02(r4, new NHp(obj6, obj7, null, this.A00, 2), r15);
                this.A02 = null;
                this.A03 = null;
                this.A04 = r5;
                this.A01 = 1;
                objAQi = r3.AQi(this);
                if (objAQi == r1) {
                    return r1;
                }
                obj2 = objAQi;
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A05 = objAQi;
                this.A01 = 2;
                objAQi = r5.AQi(this);
                if (objAQi == r1) {
                    return r1;
                }
                fve = new fvE(this.A08, new C6352NCb(objAQi, obj2, 1), 71);
                obj3 = this.A07;
                i2 = 8;
                fl3 = new FL3(obj3, i2);
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A05 = null;
                this.A06 = null;
                this.A01 = i;
                if (fve.collect(fl3, this) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            default:
                5zU r16 = (5zU) this.A02;
                r1 = 1HI.A02;
                int i8 = this.A01;
                i = 3;
                if (i8 != 0) {
                    if (i8 == 1) {
                        r8 = (5Oq) this.A04;
                        04M.A01(objAQi);
                    } else {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                throw 18k.A0i();
                            }
                            04M.A01(objAQi);
                            return Unit.INSTANCE;
                        }
                        obj5 = this.A05;
                        04M.A01(objAQi);
                    }
                    fve = new fvE(this.A08, new C6352NCb(objAQi, obj5, 2), 72);
                    obj3 = this.A07;
                    i2 = 9;
                    fl3 = new FL3(obj3, i2);
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A06 = null;
                    this.A01 = i;
                    if (fve.collect(fl3, this) == r1) {
                        return r1;
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objAQi);
                Object obj8 = this.A08;
                Object obj9 = this.A09;
                NIA niaA02 = NIA.A01(obj8, obj9, null, 48);
                1Eu r17 = 1Eu.A00;
                7Yu r18 = 1G9.A02(r17, niaA02, r16);
                r8 = 1G9.A02(r17, new NHp(obj8, obj9, null, this.A00, 5), r16);
                this.A02 = null;
                this.A03 = null;
                this.A04 = r8;
                this.A01 = 1;
                objAQi = r18.AQi(this);
                if (objAQi == r1) {
                    return r1;
                }
                obj5 = objAQi;
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A05 = objAQi;
                this.A01 = 2;
                objAQi = r8.AQi(this);
                if (objAQi == r1) {
                    return r1;
                }
                fve = new fvE(this.A08, new C6352NCb(objAQi, obj5, 2), 72);
                obj3 = this.A07;
                i2 = 9;
                fl3 = new FL3(obj3, i2);
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A05 = null;
                this.A06 = null;
                this.A01 = i;
                if (fve.collect(fl3, this) == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHl(ImagineGenerationImageRepository imagineGenerationImageRepository, C4828McK c4828McK, 5Bx r4, 5Bi r5, int i, int i2) {
        super(2, r4);
        this.$t = i2;
        this.A07 = r5;
        this.A08 = c4828McK;
        this.A09 = imagineGenerationImageRepository;
        this.A00 = i;
    }
}
