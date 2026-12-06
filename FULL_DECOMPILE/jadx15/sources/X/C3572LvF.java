package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3572LvF extends 1NX {
    public long A00;
    public 1Rt A01;
    public 1Rt A02;
    public 7HS A03;
    public MGY A04;
    public MGY A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public Function0 A0A;
    public Function1 A0B;
    public boolean A0C;

    public /* synthetic */ C3572LvF(1Rt r8, 1Rt r9, 7HS r10, MGY mgy, MGY mgy2, String str, String str2, Function1 function1, int i, boolean z) {
        boolean z2 = z;
        mgy = (i & 8) != 0 ? MGY.A2I : mgy;
        mgy2 = (i & 16) != 0 ? MGY.A2H : mgy2;
        long jA07 = 2J6.A07();
        str = (i & 64) != 0 ? null : str;
        z2 = (i & 128) != 0 ? true : z2;
        Integer num = 0Rv.A00;
        C6564NMm c6564NMmA05 = C6564NMm.A05(102);
        str2 = (i & 2048) != 0 ? null : str2;
        csz.A0g(mgy);
        csz.A0h(mgy2);
        this.A09 = null;
        this.A03 = r10;
        this.A01 = r8;
        this.A04 = mgy;
        this.A05 = mgy2;
        this.A00 = jA07;
        this.A07 = str;
        this.A0C = z2;
        this.A0B = function1;
        this.A06 = num;
        this.A0A = c6564NMmA05;
        this.A08 = str2;
        this.A02 = r9;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final WYh A03(1Jx r6, Function0 function0) {
        String str = this.A08;
        1Rt r3 = 2Jv.A09(2Jv.A07(this.A02, this.A07), "android.widget.Button");
        if (str != null) {
            r3 = 20Y.A0R(r3, str);
        }
        Integer num = 0Rv.A00;
        return AbstractC1600L6t.A0c(r6, r3, new Y8J(num, num, 0Rv.A0C), C6612NOj.A03(function0, 95), null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd A[PHI: r0
      0x00dd: PHI (r0v21 java.lang.Object) = (r0v20 java.lang.Object), (r0v38 java.lang.Object) binds: [B:30:0x00c3, B:35:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    public 1Jx render(2Gk r43) throws 0Up {
        Integer num;
        String str;
        long jA0E;
        long jA0E2;
        20X r5;
        boolean z;
        1Rt r1;
        ArrayList arrayListA0z;
        Object objInvoke;
        2JV r6;
        String str2;
        int iIntValue;
        long jA07;
        String str3;
        csz.A0q(r43, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r43);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        MGY mgy = this.A04;
        boolean zDwR = ns1A00.DwR();
        int iAYS = interfaceC7005NbaA00.AYS(mgy, zDwR);
        int iAYS2 = interfaceC7005NbaA00.AYS(this.A05, zDwR);
        long jA0d = 2J6.A0d(50);
        GradientDrawable gradientDrawableA08 = Fv4.A08(0);
        gradientDrawableA08.setColor(iAYS2);
        Fv4.A0w(gradientDrawableA08, r43, jA0d);
        r43.A09(1287138456, 0);
        try {
            7HS r9 = this.A03;
            Drawable drawableA02 = AbstractC5189MiZ.A02(r43, new NMI(iAYS, 23, r43, this), new Object[]{r9, Integer.valueOf(iAYS)});
            r43.A07();
            String str4 = this.A09;
            if ((str4 == null || QJX.A19(str4)) && r9 == null) {
                0sS.A0F("MetaAiOverlayButton", "Button has no label or icon.");
                return null;
            }
            7HS r2 = this.A03;
            if (r2 == null || !((str3 = this.A09) == null || QJX.A19(str3))) {
                num = (r2 != null || (str = this.A09) == null || QJX.A19(str)) ? 0Rv.A0C : 0Rv.A01;
            } else {
                num = 0Rv.A00;
            }
            int iIntValue2 = num.intValue();
            if (iIntValue2 != 1) {
                if (iIntValue2 == 2) {
                    jA0E = 2J6.A0M();
                } else {
                    if (iIntValue2 != 0) {
                        throw 18k.A1A();
                    }
                    jA0E = ANS.A07();
                    jA0E2 = jA0E;
                }
                r5 = 1Rt.A02;
                1Rt r3 = 2H1.A0C(20Y.A02(gradientDrawableA08, Fv6.A0g(r5, 1S9.A06(jA0E), jA0E2)), 2J6.A0K());
                z = this.A0C;
                r1 = 20Y.A0C(r3, z ? 1.0f : 0.45f);
                if (!z) {
                    r1 = Fv7.A0a(r1, this.A07);
                }
                1Rt r31 = r1.A00(this.A02);
                2JS r36 = 2JS.A04;
                2JR r37 = 2JR.A03;
                arrayListA0z = 001.A0z();
                objInvoke = this.A0A.invoke();
                if (objInvoke != null) {
                    arrayListA0z.add(objInvoke);
                } else if (drawableA02 != null) {
                    if (num == 0Rv.A00) {
                        jA07 = ANS.A07();
                    } else {
                        jA07 = this.A00;
                    }
                    objInvoke = 2ZU.A01(drawableA02, Fv6.A0Q(r5, jA07).A00(this.A01));
                    arrayListA0z.add(objInvoke);
                }
                if (str4 != null && !QJX.A19(str4)) {
                    iIntValue = this.A06.intValue();
                    if (iIntValue == 0 && iIntValue != 1) {
                        throw 18k.A1A();
                    }
                    arrayListA0z.add(new C3487Ltr(null, null, null, null, 1QN.A07, null, 1RT.A03, new C6046Mzu(MGY.A2I, MGV.A11, null, null, false, false), C3893M3c.A00, str4, null, null, null, 0, 0, 0, false, false));
                }
                r6 = new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
                if (!z) {
                    return r6;
                }
                str2 = this.A08;
                if (str2 != null) {
                    return A03(r6, C6563NMl.A03(this, 139));
                }
                C6612NOj c6612NOjA03 = C6612NOj.A03(this, 96);
                C5110MhA c5110MhAA00 = C5110MhA.A00(str2);
                1Pz r4 = c5110MhAA00.A00;
                WYh wYhA03 = A03(r6, C6570NMs.A00(c5110MhAA00, c6612NOjA03, 164));
                csz.A0q(wYhA03, 0);
                ((1Jx) wYhA03).mHandle = r4;
                return wYhA03;
            }
            jA0E = 2J6.A0E();
            jA0E2 = 2J6.A0E();
            r5 = 1Rt.A02;
            1Rt r7 = 2H1.A0C(20Y.A02(gradientDrawableA08, Fv6.A0g(r5, 1S9.A06(jA0E), jA0E2)), 2J6.A0K());
            z = this.A0C;
            r1 = 20Y.A0C(r7, z ? 1.0f : 0.45f);
            if (!z) {
                r1 = Fv7.A0a(r1, this.A07);
            }
            1Rt r32 = r1.A00(this.A02);
            2JS r38 = 2JS.A04;
            2JR r39 = 2JR.A03;
            arrayListA0z = 001.A0z();
            objInvoke = this.A0A.invoke();
            if (objInvoke != null) {
                arrayListA0z.add(objInvoke);
            } else if (drawableA02 != null) {
                if (num == 0Rv.A00) {
                    jA07 = ANS.A07();
                } else {
                    jA07 = this.A00;
                }
                objInvoke = 2ZU.A01(drawableA02, Fv6.A0Q(r5, jA07).A00(this.A01));
                arrayListA0z.add(objInvoke);
            }
            if (str4 != null) {
                iIntValue = this.A06.intValue();
                if (iIntValue == 0) {
                }
                arrayListA0z.add(new C3487Ltr(null, null, null, null, 1QN.A07, null, 1RT.A03, new C6046Mzu(MGY.A2I, MGV.A11, null, null, false, false), C3893M3c.A00, str4, null, null, null, 0, 0, 0, false, false));
            }
            r6 = new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, r39, (5tT) null, (String) null, arrayListA0z, false);
            if (!z) {
                return r6;
            }
            str2 = this.A08;
            if (str2 != null) {
                return A03(r6, C6563NMl.A03(this, 139));
            }
            C6612NOj c6612NOjA04 = C6612NOj.A03(this, 96);
            C5110MhA c5110MhAA01 = C5110MhA.A00(str2);
            1Pz r8 = c5110MhAA01.A00;
            WYh wYhA04 = A03(r6, C6570NMs.A00(c5110MhAA01, c6612NOjA04, 164));
            csz.A0q(wYhA04, 0);
            ((1Jx) wYhA04).mHandle = r8;
            return wYhA04;
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
