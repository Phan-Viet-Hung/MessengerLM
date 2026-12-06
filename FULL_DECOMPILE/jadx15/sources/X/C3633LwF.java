package X;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3633LwF extends 1NX {
    public float A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public C2518LdT A03;
    public C5326MmW A04;
    public Boolean A05;
    public java.util.Map A06;
    public java.util.Map A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public fum A0K;
    public fum A0L;
    public fum A0M;
    public fum A0N;
    public fum A0O;
    public 1X3 A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    public static final int A03(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        int i2 = -1;
        if (i > 0) {
            float f7 = f3 / 2.0f;
            float f8 = f4 / 2.0f;
            float f9 = (f6 / 2.0f) * f5;
            ArrayList arrayListA0z = 001.A0z();
            int i3 = 0;
            int i4 = 0;
            do {
                double radians = Math.toRadians((i4 * 120.0f) - 120.0f);
                double d = f9;
                18l.A1P(Float.valueOf(((float) (Math.cos(radians) * d)) + f7), Float.valueOf(((float) (d * Math.sin(radians))) + f8), arrayListA0z);
                i4++;
            } while (i4 < i);
            Float fA05 = A05(arrayListA0z);
            float fFloatValue = fA05 != null ? fA05.floatValue() * 0.9f : 28.0f * f5;
            Iterator it = arrayListA0z.iterator();
            float f10 = Float.MAX_VALUE;
            while (it.hasNext()) {
                int i5 = i3 + 1;
                02y r2 = 18k.A1B(it);
                float fA00 = AbstractC1604L6x.A00(f - 18k.A02(r2.first), f2 - 18k.A02(r2.second));
                if (fA00 < fFloatValue && fA00 < f10) {
                    f10 = fA00;
                    i2 = i3;
                }
                i3 = i5;
            }
        }
        return i2;
    }

    public static final int A04(float f, float f2, float f3, float f4, int i) {
        Float fA0t;
        float f5;
        float f6;
        int i2 = -1;
        if (i > 0) {
            ArrayList arrayListA0z = 001.A0z();
            int i3 = 0;
            int i4 = 0;
            do {
                float f7 = 0.17f;
                if (i < 3 || i4 != 0) {
                    if (i >= 3) {
                        f5 = 0.73f;
                        if (i4 != 1) {
                        }
                        18l.A1P(fA0t, AbstractC1600L6t.A0t(f4, f7), arrayListA0z);
                        i4++;
                    }
                    if (i < 3 ? !(i == 2 && i4 == 1) : i4 != 2) {
                        fA0t = AbstractC1600L6t.A0t(f3, 0.5f);
                        f7 = 0.15f;
                    } else {
                        fA0t = AbstractC1600L6t.A0t(f3, 0.5f);
                        f7 = 0.85f;
                    }
                    18l.A1P(fA0t, AbstractC1600L6t.A0t(f4, f7), arrayListA0z);
                    i4++;
                } else {
                    f5 = 0.27f;
                }
                fA0t = AbstractC1600L6t.A0t(f3, f5);
                18l.A1P(fA0t, AbstractC1600L6t.A0t(f4, f7), arrayListA0z);
                i4++;
            } while (i4 < i);
            Float fA05 = A05(arrayListA0z);
            if (fA05 != null) {
                f3 = fA05.floatValue();
                f6 = 0.7f;
            } else {
                f6 = 0.15f;
            }
            float f8 = f3 * f6;
            Iterator it = arrayListA0z.iterator();
            float f9 = Float.MAX_VALUE;
            while (it.hasNext()) {
                int i5 = i3 + 1;
                02y r2 = 18k.A1B(it);
                float fA00 = AbstractC1604L6x.A00(f - 18k.A02(r2.first), f2 - 18k.A02(r2.second));
                if (fA00 < f8 && fA00 < f9) {
                    i2 = i3;
                    f9 = fA00;
                }
                i3 = i5;
            }
        }
        return i2;
    }

    public static final Float A05(List list) {
        if (list.size() < 2) {
            return null;
        }
        int size = list.size();
        float f = Float.MAX_VALUE;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            int size2 = list.size();
            for (int i3 = i2; i3 < size2; i3++) {
                float fA00 = AbstractC1604L6x.A00(18k.A02(((02y) list.get(i)).first) - 18k.A02(((02y) list.get(i3)).first), 18k.A02(((02y) list.get(i)).second) - 18k.A02(((02y) list.get(i3)).second));
                if (fA00 < f) {
                    f = fA00;
                }
            }
            i = i2;
        }
        return Float.valueOf(f);
    }

    public static List A06(2Gk r1, 1PX r2, 1PX r3, Object obj) {
        1PX r0 = 4qk.A01(r1, obj);
        r1.A07();
        return Arrays.asList(r2, r3, r0);
    }

    public static final 02y A07(float f, int i) {
        double radians = Math.toRadians((i * 120.0f) - 120.0f);
        double d = f / 2.0f;
        return 02y.A00(Fv7.A0w((float) (Math.cos(radians) * d)), Fv7.A0w((float) (d * Math.sin(radians))));
    }

    public static final void A08(Context context) {
        Vibrator vibrator;
        Object systemService = context.getSystemService("vibrator");
        if (!(systemService instanceof Vibrator) || (vibrator = (Vibrator) systemService) == null) {
            return;
        }
        vibrator.vibrate(VibrationEffect.createOneShot(10L, -1));
    }

    public static final boolean A09(View view, float f, float f2, boolean z) {
        if (view != null && view.getWidth() != 0 && view.getHeight() != 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            float fA02 = f - (iArr[0] + (AbstractC1600L6t.A02(view) / 2.0f));
            float fA03 = f2 - (iArr[1] + (AbstractC1600L6t.A03(view) / 2.0f));
            float fA04 = (AbstractC1600L6t.A02(view) / 2.0f) * 1.4f;
            if (z) {
                fA04 *= 1.3f;
            }
            if (AbstractC1604L6x.A00(fA02, fA03) < fA04) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0270 A[PHI: r88
      0x0270: PHI (r88v3 boolean) = (r88v0 boolean), (r88v4 boolean) binds: [B:101:0x026e, B:99:0x026a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x0280  */
    /* JADX WARN: Code duplicated, block: B:108:0x0283  */
    /* JADX WARN: Code duplicated, block: B:117:0x032d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0335  */
    /* JADX WARN: Code duplicated, block: B:123:0x0384  */
    /* JADX WARN: Code duplicated, block: B:125:0x038a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0392  */
    /* JADX WARN: Code duplicated, block: B:129:0x0396  */
    /* JADX WARN: Code duplicated, block: B:132:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:134:0x040f  */
    /* JADX WARN: Code duplicated, block: B:137:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:143:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:145:0x0510  */
    /* JADX WARN: Code duplicated, block: B:147:0x0516  */
    /* JADX WARN: Code duplicated, block: B:150:0x0540 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x055c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0576  */
    /* JADX WARN: Code duplicated, block: B:165:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:166:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:167:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:168:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:170:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:174:0x0616  */
    /* JADX WARN: Code duplicated, block: B:177:0x0652  */
    /* JADX WARN: Code duplicated, block: B:179:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:180:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:192:0x04cb A[EDGE_INSN: B:192:0x04cb->B:138:0x04cb BREAK  A[LOOP:2: B:121:0x037e->B:136:0x04bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x04bd A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x0280, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x038a, please report this as an issue */
    public 1Jx render(2Gk r92) {
        boolean z;
        boolean z2;
        boolean z3;
        2np r49;
        2np r50;
        NO8 no8;
        C6633NPe c6633NPe;
        boolean zA1Y;
        20X r26;
        1Rt r24;
        2JR r61;
        2JS r59;
        ArrayList arrayListA0z;
        int size;
        int i;
        1PX r21;
        int i2;
        1PX r10;
        1PX r9;
        1PX r8;
        1PX r7;
        1PX r6;
        C2518LdT c2518LdT;
        StatusElementModel.StatusEmojiElementModel statusEmojiElementModel;
        StatusElementType statusElementType;
        StatusElementType statusElementType2;
        C2518LdT c2518LdT2;
        C6559NMh c6559NMhA02;
        2IP r4;
        C2518LdT c2518LdT3;
        C1664L9f c1664L9fA03;
        1Rt r1;
        String strA0V;
        boolean z4;
        1PX r19;
        1PX r18;
        1PX r17;
        1PX r16;
        C2518LdT c2518LdT4;
        StatusElementModel statusElementModel;
        csz.A0q(r92, 0);
        float fA03 = C3620Lw1.A03(this.A01, (0ry) AbstractC1600L6t.A0y());
        C2518LdT c2518LdT5 = this.A03;
        List list = c2518LdT5.A07;
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : list) {
            if (obj instanceof StatusElementModel.StatusMusicElementModel) {
                arrayListA0z2.add(obj);
            }
        }
        List listA1S = QJb.A1S(arrayListA0z2, 1);
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        for (Object obj2 : listA1S) {
            linkedHashMapA13.put(((StatusElementModel.StatusMusicElementModel) obj2).A0A, obj2);
        }
        r92.A09(618997672, 0);
        try {
            boolean z5 = c2518LdT5.A0A;
            C4356MMg c4356MMg = (C4356MMg) C1664L9f.A01(r92, linkedHashMapA13, this, new Object[]{linkedHashMapA13, Boolean.valueOf(z5)}, 43);
            r92.A07();
            r92.A09(618997673, 0);
            2Vw.A00(r92, new C1664L9f(this, c4356MMg, 41), new Object[]{Boolean.valueOf(this.A0V), Fv3.A0t(z5), Integer.valueOf(linkedHashMapA13.size())});
            r92.A07();
            r92.A09(618997674, 0);
            2Vw.A00(r92, new C1664L9f(this, c4356MMg, 42), new Object[]{Boolean.valueOf(this.A0T)});
            r92.A07();
            r92.A09(618997675, 0);
            Float fValueOf = Float.valueOf(0.0f);
            1PX r11 = Fv4.A0K(r92, fValueOf);
            r92.A09(618997676, 0);
            1PX r12 = Fv4.A0K(r92, fValueOf);
            r92.A09(618997677, 0);
            List listA06 = A06(r92, r11, r12, fValueOf);
            r92.A09(618997678, 0);
            1PX r13 = Fv4.A0K(r92, fValueOf);
            r92.A09(618997679, 0);
            1PX r14 = Fv4.A0K(r92, fValueOf);
            r92.A09(618997680, 0);
            List listA07 = A06(r92, r13, r14, fValueOf);
            r92.A09(618997681, 0);
            Float fValueOf2 = Float.valueOf(1.0f);
            1PX r15 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058727, 0);
            1PX r20 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058728, 0);
            List listA08 = A06(r92, r15, r20, fValueOf2);
            r92.A09(2009058729, 0);
            1PX r22 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058730, 0);
            1PX r23 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058731, 0);
            List listA09 = A06(r92, r22, r23, fValueOf2);
            r92.A09(2009058732, 0);
            1PX r25 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058733, 0);
            1PX r27 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058734, 0);
            List listA010 = A06(r92, r25, r27, fValueOf);
            r92.A09(2009058735, 0);
            1PX r28 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058736, 0);
            1PX r29 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058758, 0);
            List listA011 = A06(r92, r28, r29, fValueOf);
            r92.A09(2009058759, 0);
            1PX r30 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058760, 0);
            1PX r31 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058761, 0);
            List listA012 = A06(r92, r30, r31, fValueOf);
            r92.A09(2009058762, 0);
            1PX r32 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058763, 0);
            1PX r33 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058764, 0);
            List listA013 = A06(r92, r32, r33, fValueOf2);
            r92.A09(2009058765, 0);
            1PX r34 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058766, 0);
            1PX r35 = Fv4.A0K(r92, fValueOf2);
            r92.A09(2009058767, 0);
            List listA014 = A06(r92, r34, r35, fValueOf2);
            r92.A09(2009058789, 0);
            1PX r36 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058790, 0);
            1PX r37 = Fv4.A0K(r92, fValueOf);
            r92.A09(2009058791, 0);
            List listA015 = A06(r92, r36, r37, fValueOf);
            r92.A09(2009058792, 0);
            2np r44 = L7B.A01(r92, 43);
            r92.A09(2009058793, 0);
            2np r48 = L7B.A01(r92, 41);
            r92.A09(2009058794, 0);
            2np r45 = L7B.A01(r92, 40);
            r92.A09(2009058795, 0);
            2np r51 = L7B.A01(r92, 39);
            r92.A09(2009058796, 0);
            2np r46 = L7B.A01(r92, 47);
            r92.A09(2009058797, 0);
            2np r47 = L7B.A01(r92, 48);
            r92.A09(2009058798, 0);
            2np r80 = L7B.A01(r92, 45);
            r92.A09(2009058820, 0);
            2np r83 = L7B.A01(r92, 46);
            r92.A09(2009058821, 0);
            2Vu r68 = L7B.A02(r92, 42);
            boolean z6 = this.A0Q;
            if (!z6) {
                z = false;
                if (z6) {
                    z2 = true;
                    if (c2518LdT5.A08.isEmpty()) {
                    }
                }
                if (!z) {
                    if (z2) {
                    }
                }
                r92.A09(2009058822, 0);
                r49 = L7B.A01(r92, 49);
                r92.A09(2009058823, 0);
                r50 = L7B.A01(r92, 44);
                no8 = new NO8(r48, r45, r51, r50, r44, r49, r68, this, listA011, listA06, listA012, listA07, listA013, listA08, listA014, listA09, listA015, listA010);
                r92.A09(2009058824, 0);
                2Vw.A00(r92, new fcc(2, listA06, listA011, listA08, listA010, listA014, listA015, listA07, listA09, listA012, listA013), new Object[]{list, c2518LdT5.A08});
                r92.A07();
                c6633NPe = new C6633NPe(r44, r48, r45, r49, r68, this, listA013, listA08, listA014, listA09, listA015, listA010);
                190.A03(98874);
                zA1Y = 18k.A1Y(1B2.A06(), 72342522171895149L);
                r26 = 1Rt.A02;
                r24 = Fv5.A0T(2QL.A06(r26), 100.0f);
                if (zA1Y) {
                    r24 = 20Y.A0c(r24, false);
                }
                if (z3) {
                    r24 = 20Y.A0W(20Y.A0U(20Y.A0B(r24), new C6599NNw(r44, r80, r46, r47, r83, this, no8, c6633NPe, fA03, z, z2)), new NO9(r44, r45, r46, r47, r48, r49, r50, r51, this, listA011, listA06, listA012, listA07, listA013, listA08, listA014, listA09, no8, fA03));
                }
                r61 = 2JR.A03;
                r59 = 2JS.A04;
                arrayListA0z = 001.A0z();
                size = list.size();
                i = 0;
                while (true) {
                    r21 = null;
                    if (i >= size) {
                        break;
                        break;
                    }
                    if (c2518LdT5.A0E) {
                        if (4HX.A1X(r68)) {
                        }
                    }
                    if (z) {
                        r19 = AbstractC1600L6t.A0O(listA06, i);
                        r18 = AbstractC1600L6t.A0O(listA07, i);
                        r17 = AbstractC1600L6t.A0O(listA08, i);
                        r16 = AbstractC1600L6t.A0O(listA09, i);
                        r21 = AbstractC1600L6t.A0O(listA010, i);
                    } else {
                        r19 = null;
                        r18 = null;
                        r17 = null;
                        r16 = null;
                    }
                    c2518LdT4 = this.A03;
                    statusElementModel = (StatusElementModel) QJb.A13(c2518LdT4.A07, i);
                    if (statusElementModel != null) {
                        String strA01 = statusElementModel.A01();
                        1Pz r38 = (1Pz) this.A06.get(strA01);
                        C5421Mpc c5421Mpc = (C5421Mpc) this.A07.get(strA01);
                        FbUserSession fbUserSession = this.A01;
                        MigColorScheme migColorScheme = this.A02;
                        boolean z7 = this.A0U;
                        Function1 function1 = this.A0F;
                        Function1 function2 = this.A0H;
                        Function1 function3 = this.A0I;
                        Function1 function4 = this.A0E;
                        Function0 function0 = this.A0D;
                        boolean z8 = this.A0R;
                        Function0 function5 = this.A08;
                        Function0 function6 = this.A0A;
                        boolean z9 = this.A0W;
                        Function0 function7 = this.A0C;
                        Boolean bool = this.A05;
                        boolean z10 = this.A0S;
                        1X3 r2 = this.A0P;
                        if (r2 != null) {
                        }
                        Function0 function8 = this.A09;
                        float f = this.A00;
                        C5326MmW c5326MmW = this.A04;
                        C6616NOn c6616NOnA02 = C6616NOn.A02(statusElementModel, this, 152);
                        C6616NOn c6616NOnA03 = C6616NOn.A02(statusElementModel, this, 153);
                        csz.A0q(fbUserSession, 0);
                        csz.A0q(migColorScheme, 1);
                        csz.A0l(function1);
                        csz.A0d(function3);
                        csz.A0e(function4);
                        csz.A0q(function0, 15);
                        C3607Lvo c3607Lvo = new C3607Lvo();
                        c3607Lvo.A02 = fbUserSession;
                        c3607Lvo.A09 = migColorScheme;
                        c3607Lvo.A0A = c2518LdT4;
                        c3607Lvo.A0D = statusElementModel;
                        c3607Lvo.A01 = i;
                        c3607Lvo.A08 = r38;
                        c3607Lvo.A0C = c5421Mpc;
                        c3607Lvo.A0U = z7;
                        c3607Lvo.A0M = function1;
                        c3607Lvo.A0N = function2;
                        c3607Lvo.A0P = function3;
                        c3607Lvo.A0L = function4;
                        c3607Lvo.A0V = z4;
                        c3607Lvo.A0Q = c6616NOnA02;
                        c3607Lvo.A0O = c6616NOnA03;
                        c3607Lvo.A0K = function0;
                        c3607Lvo.A0R = c6630NPb;
                        c3607Lvo.A0H = function8;
                        c3607Lvo.A0B = c4356MMg;
                        c3607Lvo.A0S = z8;
                        c3607Lvo.A0G = function5;
                        c3607Lvo.A0I = function6;
                        c3607Lvo.A0W = z9;
                        c3607Lvo.A0J = function7;
                        c3607Lvo.A0F = bool;
                        c3607Lvo.A0T = z10;
                        c3607Lvo.A0E = c5326MmW;
                        c3607Lvo.A06 = r19;
                        c3607Lvo.A07 = r18;
                        c3607Lvo.A05 = r17;
                        c3607Lvo.A03 = r16;
                        c3607Lvo.A04 = r21;
                        c3607Lvo.A00 = f;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AjZ.A00(c3607Lvo, strA01);
                        arrayListA0z.add(c3607Lvo);
                    }
                    i++;
                }
                i2 = 0;
                do {
                    if (z2) {
                        r10 = AbstractC1600L6t.A0O(listA011, i2);
                        r9 = AbstractC1600L6t.A0O(listA012, i2);
                        r8 = AbstractC1600L6t.A0O(listA013, i2);
                        r7 = AbstractC1600L6t.A0O(listA014, i2);
                        r6 = AbstractC1600L6t.A0O(listA015, i2);
                    } else {
                        r10 = null;
                        r9 = null;
                        r8 = null;
                        r7 = null;
                        r6 = null;
                    }
                    c2518LdT = this.A03;
                    statusEmojiElementModel = (StatusElementModel.StatusEmojiElementModel) QJb.A13(c2518LdT.A08, i2);
                    if (statusEmojiElementModel != null) {
                        02y r5 = A07(fA03, i2);
                        long j = ((1S9) r5.first).A00;
                        long j2 = ((1S9) r5.second).A00;
                        c2518LdT3 = this.A03;
                        if (!c2518LdT3.A0E) {
                            c1664L9fA03 = null;
                        } else if (c2518LdT3.A03 == StatusElementType.EMOJI) {
                            c1664L9fA03 = C1664L9f.A03(statusEmojiElementModel, this, 44);
                        } else {
                            c1664L9fA03 = C1664L9f.A03(statusEmojiElementModel, this, 45);
                        }
                        1Rt r56 = Fv5.A0T(2QL.A06(r26), 100.0f);
                        ArrayList arrayListA0z3 = 001.A0z();
                        1Rt r3 = AbstractC1603L6w.A0O(2QL.A0U(r26, 2ZX.A03), j, j2);
                        long jA0P = 2J6.A0P();
                        r1 = Fv5.A0W(r3, jA0P);
                        if (r10 != null) {
                            r1 = 5H5.A00(r7, Fv4.A0N(r8, 5H5.A06(r9, 5H5.A05(r10, 20Y.A0B(r1)))));
                            if (r6 != null) {
                                r1 = 5H5.A01(r6, r1);
                            }
                        }
                        ArrayList arrayListA0z4 = 001.A0z();
                        String str = statusEmojiElementModel.A01;
                        1i4 r39 = 1i4.A2u;
                        1zw r310 = 1zw.A07;
                        long jA0K = 2J6.A0K();
                        1S9 r40 = Fv5.A0r();
                        if (c2518LdT3.A0A) {
                            strA0V = 0SF.A0V("mood_emoji_key_", i2);
                        } else {
                            strA0V = null;
                        }
                        arrayListA0z4.add(new C3559Lv2(r39, r310, null, r40, str, strA0V, str, c1664L9fA03, jA0P, jA0K));
                        arrayListA0z3.add(new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                        r4 = new 2IP(r56, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z3, false);
                    } else {
                        statusElementType = c2518LdT.A03;
                        statusElementType2 = StatusElementType.EMOJI;
                        if (statusElementType != statusElementType2) {
                        }
                        02y r41 = A07(fA03, i2);
                        long j3 = ((1S9) r41.first).A00;
                        long j4 = ((1S9) r41.second).A00;
                        c2518LdT2 = this.A03;
                        if (c2518LdT2.A03 != statusElementType2) {
                            c6559NMhA02 = C6559NMh.A02(this, 67);
                        } else {
                            c6559NMhA02 = null;
                        }
                        1Rt r63 = Fv5.A0T(2QL.A06(r26), 100.0f);
                        ArrayList arrayListA0z5 = 001.A0z();
                        1Rt r42 = AbstractC1603L6w.A0O(2QL.A0U(r26, 2ZX.A03), j3, j4);
                        long jA0P2 = 2J6.A0P();
                        1Rt r410 = Fv5.A0W(r42, jA0P2);
                        ArrayList arrayListA0z6 = 001.A0z();
                        arrayListA0z6.add(new C3559Lv2(1i4.A2u, 1zw.A07, null, Fv5.A0r(), null, c2518LdT2.A0A ? 0SF.A0V("mood_emoji_placeholder_key_", i2) : null, null, c6559NMhA02, jA0P2, 2J6.A0K()));
                        arrayListA0z5.add(new 2IP(r410, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                        r4 = new 2IP(r63, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z5, false);
                    }
                    arrayListA0z.add(r4);
                    i2++;
                } while (i2 < 3);
                return new 2IP(r24, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z, false);
            }
            z = true;
            if (list.isEmpty()) {
                z = false;
                if (z6) {
                    z2 = true;
                    if (c2518LdT5.A08.isEmpty()) {
                    }
                }
            } else {
                z2 = true;
                if (c2518LdT5.A08.isEmpty()) {
                }
            }
            if (!z) {
                z3 = z2;
            }
            r92.A09(2009058822, 0);
            r49 = L7B.A01(r92, 49);
            r92.A09(2009058823, 0);
            r50 = L7B.A01(r92, 44);
            no8 = new NO8(r48, r45, r51, r50, r44, r49, r68, this, listA011, listA06, listA012, listA07, listA013, listA08, listA014, listA09, listA015, listA010);
            r92.A09(2009058824, 0);
            2Vw.A00(r92, new fcc(2, listA06, listA011, listA08, listA010, listA014, listA015, listA07, listA09, listA012, listA013), new Object[]{list, c2518LdT5.A08});
            r92.A07();
            c6633NPe = new C6633NPe(r44, r48, r45, r49, r68, this, listA013, listA08, listA014, listA09, listA015, listA010);
            190.A03(98874);
            zA1Y = 18k.A1Y(1B2.A06(), 72342522171895149L);
            r26 = 1Rt.A02;
            r24 = Fv5.A0T(2QL.A06(r26), 100.0f);
            if (zA1Y) {
                r24 = 20Y.A0c(r24, false);
            }
            if (z3) {
                r24 = 20Y.A0W(20Y.A0U(20Y.A0B(r24), new C6599NNw(r44, r80, r46, r47, r83, this, no8, c6633NPe, fA03, z, z2)), new NO9(r44, r45, r46, r47, r48, r49, r50, r51, this, listA011, listA06, listA012, listA07, listA013, listA08, listA014, listA09, no8, fA03));
            }
            r61 = 2JR.A03;
            r59 = 2JS.A04;
            arrayListA0z = 001.A0z();
            size = list.size();
            i = 0;
            while (true) {
                r21 = null;
                if (i >= size) {
                    break;
                }
                if (c2518LdT5.A0E) {
                    z4 = 4HX.A1X(r68) ? false : true;
                }
                if (z) {
                    r19 = AbstractC1600L6t.A0O(listA06, i);
                    r18 = AbstractC1600L6t.A0O(listA07, i);
                    r17 = AbstractC1600L6t.A0O(listA08, i);
                    r16 = AbstractC1600L6t.A0O(listA09, i);
                    r21 = AbstractC1600L6t.A0O(listA010, i);
                } else {
                    r19 = null;
                    r18 = null;
                    r17 = null;
                    r16 = null;
                }
                c2518LdT4 = this.A03;
                statusElementModel = (StatusElementModel) QJb.A13(c2518LdT4.A07, i);
                if (statusElementModel != null) {
                    String strA02 = statusElementModel.A01();
                    1Pz r311 = (1Pz) this.A06.get(strA02);
                    C5421Mpc c5421Mpc2 = (C5421Mpc) this.A07.get(strA02);
                    FbUserSession fbUserSession2 = this.A01;
                    MigColorScheme migColorScheme2 = this.A02;
                    boolean z11 = this.A0U;
                    Function1 function9 = this.A0F;
                    Function1 function10 = this.A0H;
                    Function1 function11 = this.A0I;
                    Function1 function12 = this.A0E;
                    Function0 function13 = this.A0D;
                    boolean z12 = this.A0R;
                    Function0 function14 = this.A08;
                    Function0 function15 = this.A0A;
                    boolean z13 = this.A0W;
                    Function0 function16 = this.A0C;
                    Boolean bool2 = this.A05;
                    boolean z14 = this.A0S;
                    1X3 r43 = this.A0P;
                    C6630NPb c6630NPb = r43 != null ? new C6630NPb(r43, statusElementModel, 1) : null;
                    Function0 function17 = this.A09;
                    float f2 = this.A00;
                    C5326MmW c5326MmW2 = this.A04;
                    C6616NOn c6616NOnA04 = C6616NOn.A02(statusElementModel, this, 152);
                    C6616NOn c6616NOnA05 = C6616NOn.A02(statusElementModel, this, 153);
                    csz.A0q(fbUserSession2, 0);
                    csz.A0q(migColorScheme2, 1);
                    csz.A0l(function9);
                    csz.A0d(function11);
                    csz.A0e(function12);
                    csz.A0q(function13, 15);
                    C3607Lvo c3607Lvo2 = new C3607Lvo();
                    c3607Lvo2.A02 = fbUserSession2;
                    c3607Lvo2.A09 = migColorScheme2;
                    c3607Lvo2.A0A = c2518LdT4;
                    c3607Lvo2.A0D = statusElementModel;
                    c3607Lvo2.A01 = i;
                    c3607Lvo2.A08 = r311;
                    c3607Lvo2.A0C = c5421Mpc2;
                    c3607Lvo2.A0U = z11;
                    c3607Lvo2.A0M = function9;
                    c3607Lvo2.A0N = function10;
                    c3607Lvo2.A0P = function11;
                    c3607Lvo2.A0L = function12;
                    c3607Lvo2.A0V = z4;
                    c3607Lvo2.A0Q = c6616NOnA04;
                    c3607Lvo2.A0O = c6616NOnA05;
                    c3607Lvo2.A0K = function13;
                    c3607Lvo2.A0R = c6630NPb;
                    c3607Lvo2.A0H = function17;
                    c3607Lvo2.A0B = c4356MMg;
                    c3607Lvo2.A0S = z12;
                    c3607Lvo2.A0G = function14;
                    c3607Lvo2.A0I = function15;
                    c3607Lvo2.A0W = z13;
                    c3607Lvo2.A0J = function16;
                    c3607Lvo2.A0F = bool2;
                    c3607Lvo2.A0T = z14;
                    c3607Lvo2.A0E = c5326MmW2;
                    c3607Lvo2.A06 = r19;
                    c3607Lvo2.A07 = r18;
                    c3607Lvo2.A05 = r17;
                    c3607Lvo2.A03 = r16;
                    c3607Lvo2.A04 = r21;
                    c3607Lvo2.A00 = f2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3607Lvo2, strA02);
                    arrayListA0z.add(c3607Lvo2);
                }
                i++;
            }
            i2 = 0;
            do {
                if (z2) {
                    r10 = AbstractC1600L6t.A0O(listA011, i2);
                    r9 = AbstractC1600L6t.A0O(listA012, i2);
                    r8 = AbstractC1600L6t.A0O(listA013, i2);
                    r7 = AbstractC1600L6t.A0O(listA014, i2);
                    r6 = AbstractC1600L6t.A0O(listA015, i2);
                } else {
                    r10 = null;
                    r9 = null;
                    r8 = null;
                    r7 = null;
                    r6 = null;
                }
                c2518LdT = this.A03;
                statusEmojiElementModel = (StatusElementModel.StatusEmojiElementModel) QJb.A13(c2518LdT.A08, i2);
                if (statusEmojiElementModel != null) {
                    02y r52 = A07(fA03, i2);
                    long j5 = ((1S9) r52.first).A00;
                    long j6 = ((1S9) r52.second).A00;
                    c2518LdT3 = this.A03;
                    if (!c2518LdT3.A0E) {
                        c1664L9fA03 = null;
                    } else if (c2518LdT3.A03 == StatusElementType.EMOJI) {
                        c1664L9fA03 = C1664L9f.A03(statusEmojiElementModel, this, 44);
                    } else {
                        c1664L9fA03 = C1664L9f.A03(statusEmojiElementModel, this, 45);
                    }
                    1Rt r57 = Fv5.A0T(2QL.A06(r26), 100.0f);
                    ArrayList arrayListA0z7 = 001.A0z();
                    1Rt r53 = AbstractC1603L6w.A0O(2QL.A0U(r26, 2ZX.A03), j5, j6);
                    long jA0P3 = 2J6.A0P();
                    r1 = Fv5.A0W(r53, jA0P3);
                    if (r10 != null && r9 != null && r8 != null && r7 != null) {
                        r1 = 5H5.A00(r7, Fv4.A0N(r8, 5H5.A06(r9, 5H5.A05(r10, 20Y.A0B(r1)))));
                        if (r6 != null) {
                            r1 = 5H5.A01(r6, r1);
                        }
                    }
                    ArrayList arrayListA0z8 = 001.A0z();
                    String str2 = statusEmojiElementModel.A01;
                    1i4 r312 = 1i4.A2u;
                    1zw r313 = 1zw.A07;
                    long jA0K2 = 2J6.A0K();
                    1S9 r411 = Fv5.A0r();
                    if (c2518LdT3.A0A) {
                        strA0V = 0SF.A0V("mood_emoji_key_", i2);
                    } else {
                        strA0V = null;
                    }
                    arrayListA0z8.add(new C3559Lv2(r312, r313, null, r411, str2, strA0V, str2, c1664L9fA03, jA0P3, jA0K2));
                    arrayListA0z7.add(new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                    r4 = new 2IP(r57, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z7, false);
                } else {
                    statusElementType = c2518LdT.A03;
                    statusElementType2 = StatusElementType.EMOJI;
                    if (statusElementType != statusElementType2 || c2518LdT.A0D) {
                        02y r412 = A07(fA03, i2);
                        long j7 = ((1S9) r412.first).A00;
                        long j8 = ((1S9) r412.second).A00;
                        c2518LdT2 = this.A03;
                        if (c2518LdT2.A03 != statusElementType2) {
                            c6559NMhA02 = C6559NMh.A02(this, 67);
                        } else {
                            c6559NMhA02 = null;
                        }
                        1Rt r64 = Fv5.A0T(2QL.A06(r26), 100.0f);
                        ArrayList arrayListA0z9 = 001.A0z();
                        1Rt r413 = AbstractC1603L6w.A0O(2QL.A0U(r26, 2ZX.A03), j7, j8);
                        long jA0P4 = 2J6.A0P();
                        1Rt r414 = Fv5.A0W(r413, jA0P4);
                        ArrayList arrayListA0z10 = 001.A0z();
                        arrayListA0z10.add(new C3559Lv2(1i4.A2u, 1zw.A07, null, Fv5.A0r(), null, c2518LdT2.A0A ? 0SF.A0V("mood_emoji_placeholder_key_", i2) : null, null, c6559NMhA02, jA0P4, 2J6.A0K()));
                        arrayListA0z9.add(new 2IP(r414, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
                        r4 = new 2IP(r64, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z9, false);
                    }
                    i2++;
                }
                arrayListA0z.add(r4);
                i2++;
            } while (i2 < 3);
            return new 2IP(r24, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z, false);
            z2 = false;
            if (!z) {
                if (z2) {
                }
            }
            r92.A09(2009058822, 0);
            r49 = L7B.A01(r92, 49);
            r92.A09(2009058823, 0);
            r50 = L7B.A01(r92, 44);
            no8 = new NO8(r48, r45, r51, r50, r44, r49, r68, this, listA011, listA06, listA012, listA07, listA013, listA08, listA014, listA09, listA015, listA010);
            r92.A09(2009058824, 0);
            2Vw.A00(r92, new fcc(2, listA06, listA011, listA08, listA010, listA014, listA015, listA07, listA09, listA012, listA013), new Object[]{list, c2518LdT5.A08});
            r92.A07();
            c6633NPe = new C6633NPe(r44, r48, r45, r49, r68, this, listA013, listA08, listA014, listA09, listA015, listA010);
            190.A03(98874);
            zA1Y = 18k.A1Y(1B2.A06(), 72342522171895149L);
            r26 = 1Rt.A02;
            r24 = Fv5.A0T(2QL.A06(r26), 100.0f);
            if (zA1Y) {
                r24 = 20Y.A0c(r24, false);
            }
            if (z3) {
                r24 = 20Y.A0W(20Y.A0U(20Y.A0B(r24), new C6599NNw(r44, r80, r46, r47, r83, this, no8, c6633NPe, fA03, z, z2)), new NO9(r44, r45, r46, r47, r48, r49, r50, r51, this, listA011, listA06, listA012, listA07, listA013, listA08, listA014, listA09, no8, fA03));
            }
            r61 = 2JR.A03;
            r59 = 2JS.A04;
            arrayListA0z = 001.A0z();
            size = list.size();
            i = 0;
            while (true) {
                r21 = null;
                if (i >= size) {
                    break;
                    break;
                }
                if (c2518LdT5.A0E) {
                    if (4HX.A1X(r68)) {
                    }
                }
                if (z) {
                    r19 = AbstractC1600L6t.A0O(listA06, i);
                    r18 = AbstractC1600L6t.A0O(listA07, i);
                    r17 = AbstractC1600L6t.A0O(listA08, i);
                    r16 = AbstractC1600L6t.A0O(listA09, i);
                    r21 = AbstractC1600L6t.A0O(listA010, i);
                } else {
                    r19 = null;
                    r18 = null;
                    r17 = null;
                    r16 = null;
                }
                c2518LdT4 = this.A03;
                statusElementModel = (StatusElementModel) QJb.A13(c2518LdT4.A07, i);
                if (statusElementModel != null) {
                    String strA03 = statusElementModel.A01();
                    1Pz r314 = (1Pz) this.A06.get(strA03);
                    C5421Mpc c5421Mpc3 = (C5421Mpc) this.A07.get(strA03);
                    FbUserSession fbUserSession3 = this.A01;
                    MigColorScheme migColorScheme3 = this.A02;
                    boolean z15 = this.A0U;
                    Function1 function18 = this.A0F;
                    Function1 function19 = this.A0H;
                    Function1 function110 = this.A0I;
                    Function1 function111 = this.A0E;
                    Function0 function112 = this.A0D;
                    boolean z16 = this.A0R;
                    Function0 function113 = this.A08;
                    Function0 function114 = this.A0A;
                    boolean z17 = this.A0W;
                    Function0 function115 = this.A0C;
                    Boolean bool3 = this.A05;
                    boolean z18 = this.A0S;
                    1X3 r415 = this.A0P;
                    if (r415 != null) {
                    }
                    Function0 function116 = this.A09;
                    float f3 = this.A00;
                    C5326MmW c5326MmW3 = this.A04;
                    C6616NOn c6616NOnA06 = C6616NOn.A02(statusElementModel, this, 152);
                    C6616NOn c6616NOnA07 = C6616NOn.A02(statusElementModel, this, 153);
                    csz.A0q(fbUserSession3, 0);
                    csz.A0q(migColorScheme3, 1);
                    csz.A0l(function18);
                    csz.A0d(function110);
                    csz.A0e(function111);
                    csz.A0q(function112, 15);
                    C3607Lvo c3607Lvo3 = new C3607Lvo();
                    c3607Lvo3.A02 = fbUserSession3;
                    c3607Lvo3.A09 = migColorScheme3;
                    c3607Lvo3.A0A = c2518LdT4;
                    c3607Lvo3.A0D = statusElementModel;
                    c3607Lvo3.A01 = i;
                    c3607Lvo3.A08 = r314;
                    c3607Lvo3.A0C = c5421Mpc3;
                    c3607Lvo3.A0U = z15;
                    c3607Lvo3.A0M = function18;
                    c3607Lvo3.A0N = function19;
                    c3607Lvo3.A0P = function110;
                    c3607Lvo3.A0L = function111;
                    c3607Lvo3.A0V = z4;
                    c3607Lvo3.A0Q = c6616NOnA06;
                    c3607Lvo3.A0O = c6616NOnA07;
                    c3607Lvo3.A0K = function112;
                    c3607Lvo3.A0R = c6630NPb;
                    c3607Lvo3.A0H = function116;
                    c3607Lvo3.A0B = c4356MMg;
                    c3607Lvo3.A0S = z16;
                    c3607Lvo3.A0G = function113;
                    c3607Lvo3.A0I = function114;
                    c3607Lvo3.A0W = z17;
                    c3607Lvo3.A0J = function115;
                    c3607Lvo3.A0F = bool3;
                    c3607Lvo3.A0T = z18;
                    c3607Lvo3.A0E = c5326MmW3;
                    c3607Lvo3.A06 = r19;
                    c3607Lvo3.A07 = r18;
                    c3607Lvo3.A05 = r17;
                    c3607Lvo3.A03 = r16;
                    c3607Lvo3.A04 = r21;
                    c3607Lvo3.A00 = f3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3607Lvo3, strA03);
                    arrayListA0z.add(c3607Lvo3);
                }
                i++;
            }
            i2 = 0;
            do {
                if (z2) {
                    r10 = AbstractC1600L6t.A0O(listA011, i2);
                    r9 = AbstractC1600L6t.A0O(listA012, i2);
                    r8 = AbstractC1600L6t.A0O(listA013, i2);
                    r7 = AbstractC1600L6t.A0O(listA014, i2);
                    r6 = AbstractC1600L6t.A0O(listA015, i2);
                } else {
                    r10 = null;
                    r9 = null;
                    r8 = null;
                    r7 = null;
                    r6 = null;
                }
                c2518LdT = this.A03;
                statusEmojiElementModel = (StatusElementModel.StatusEmojiElementModel) QJb.A13(c2518LdT.A08, i2);
                if (statusEmojiElementModel != null) {
                    02y r54 = A07(fA03, i2);
                    long j9 = ((1S9) r54.first).A00;
                    long j10 = ((1S9) r54.second).A00;
                    c2518LdT3 = this.A03;
                    if (!c2518LdT3.A0E) {
                        c1664L9fA03 = null;
                    } else if (c2518LdT3.A03 == StatusElementType.EMOJI) {
                        c1664L9fA03 = C1664L9f.A03(statusEmojiElementModel, this, 44);
                    } else {
                        c1664L9fA03 = C1664L9f.A03(statusEmojiElementModel, this, 45);
                    }
                    1Rt r58 = Fv5.A0T(2QL.A06(r26), 100.0f);
                    ArrayList arrayListA0z11 = 001.A0z();
                    1Rt r55 = AbstractC1603L6w.A0O(2QL.A0U(r26, 2ZX.A03), j9, j10);
                    long jA0P5 = 2J6.A0P();
                    r1 = Fv5.A0W(r55, jA0P5);
                    if (r10 != null) {
                        r1 = 5H5.A00(r7, Fv4.A0N(r8, 5H5.A06(r9, 5H5.A05(r10, 20Y.A0B(r1)))));
                        if (r6 != null) {
                            r1 = 5H5.A01(r6, r1);
                        }
                    }
                    ArrayList arrayListA0z12 = 001.A0z();
                    String str3 = statusEmojiElementModel.A01;
                    1i4 r315 = 1i4.A2u;
                    1zw r316 = 1zw.A07;
                    long jA0K3 = 2J6.A0K();
                    1S9 r416 = Fv5.A0r();
                    if (c2518LdT3.A0A) {
                        strA0V = 0SF.A0V("mood_emoji_key_", i2);
                    } else {
                        strA0V = null;
                    }
                    arrayListA0z12.add(new C3559Lv2(r315, r316, null, r416, str3, strA0V, str3, c1664L9fA03, jA0P5, jA0K3));
                    arrayListA0z11.add(new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
                    r4 = new 2IP(r58, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z11, false);
                } else {
                    statusElementType = c2518LdT.A03;
                    statusElementType2 = StatusElementType.EMOJI;
                    if (statusElementType != statusElementType2) {
                    }
                    02y r417 = A07(fA03, i2);
                    long j11 = ((1S9) r417.first).A00;
                    long j12 = ((1S9) r417.second).A00;
                    c2518LdT2 = this.A03;
                    if (c2518LdT2.A03 != statusElementType2) {
                        c6559NMhA02 = C6559NMh.A02(this, 67);
                    } else {
                        c6559NMhA02 = null;
                    }
                    1Rt r65 = Fv5.A0T(2QL.A06(r26), 100.0f);
                    ArrayList arrayListA0z13 = 001.A0z();
                    1Rt r418 = AbstractC1603L6w.A0O(2QL.A0U(r26, 2ZX.A03), j11, j12);
                    long jA0P6 = 2J6.A0P();
                    1Rt r419 = Fv5.A0W(r418, jA0P6);
                    ArrayList arrayListA0z14 = 001.A0z();
                    arrayListA0z14.add(new C3559Lv2(1i4.A2u, 1zw.A07, null, Fv5.A0r(), null, c2518LdT2.A0A ? 0SF.A0V("mood_emoji_placeholder_key_", i2) : null, null, c6559NMhA02, jA0P6, 2J6.A0K()));
                    arrayListA0z13.add(new 2IP(r419, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z14, false));
                    r4 = new 2IP(r65, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z13, false);
                }
                arrayListA0z.add(r4);
                i2++;
            } while (i2 < 3);
            return new 2IP(r24, (1S9) null, (1S9) null, r59, r59, r61, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r92.A07();
            throw th;
        }
    }
}
