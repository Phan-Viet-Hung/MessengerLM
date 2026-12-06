package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3183Lox extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 1PX A02;
    public 1PX A03;
    public 5nA A04;
    public C2517LdS A05;
    public hVi A06;
    public 5OT A07;
    public 5Dx A08;
    public 66S A09;
    public Integer A0A;
    public List A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function0 A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    /* JADX WARN: Code duplicated, block: B:27:0x00da  */
    /* JADX WARN: Code duplicated, block: B:9:0x0045  */
    public 1Jx render(2Gk r28) {
        boolean z;
        boolean z2;
        1Jx c3616Lvx;
        csz.A0q(r28, 0);
        r28.A09(-687412156, 0);
        try {
            5OT r12 = this.A07;
            boolean z3 = r12.A03;
            5nA r11 = this.A04;
            5Dx r9 = this.A08;
            5t7 r13 = r12.A00;
            csz.A0q(r11, 2);
            csz.A0q(r9, 3);
            r28.A09(-978862298, 0);
            try {
                Boolean boolValueOf = Boolean.valueOf(z3);
                2Vu r22 = 2Vk.A01(r28, L75.A04(93), new Object[]{boolValueOf, r13});
                r28.A07();
                if (z3) {
                    z = 4HX.A1X(r22);
                }
                r28.A09(-978862297, 0);
                2Vw.A00(r28, new HiU(12, r9, r22, r13, z), new Object[]{Boolean.valueOf(z), r13, r9});
                r28.A07();
                r28.A09(-978862296, 0);
                2np r7 = 2nn.A00(r28, L75.A04(94));
                r28.A07();
                r28.A09(-978862295, 0);
                2Vw.A00(r28, C1617L7k.A04(r7, 45), new Object[]{boolValueOf, r13});
                r28.A07();
                r28.A09(-978862294, 0);
                Function1 function1A01 = 2Vi.A01(r28, new NOS(0, r11, r7, r22, r9, z3));
                r28.A07();
                r28.A09(-978862293, 0);
                5nA r8 = (5nA) C1617L7k.A01(r28, function1A01, new Object[]{function1A01}, 46);
                r28.A07();
                csz.A0q(r8, 1);
                r28.A07();
                hVi hvi = this.A06;
                if (hvi.A0n) {
                    r11 = r8;
                }
                if (z3) {
                    z2 = z ? false : true;
                }
                r28.A09(-687412155, 0);
                Function1 function1A02 = L8W.A02(r28, this, 49);
                Function0 function0 = this.A0F;
                if (function0 == null && this.A0D == null && this.A0E == null) {
                    List list = this.A0B;
                    boolean zIsEmpty = list.isEmpty();
                    FbUserSession fbUserSession = this.A01;
                    66S r6 = this.A09;
                    if (zIsEmpty) {
                        return new C3627Lw9(fbUserSession, this.A03, r11, null, hvi, r12, r6, this.A0A, this.A0I, this.A0H, false, false, z2);
                    }
                    1PX r14 = this.A03;
                    boolean z4 = this.A0I;
                    boolean z5 = this.A0H;
                    1PX r5 = this.A02;
                    boolean z6 = this.A0G;
                    L8W l8wA03 = L8W.A03(this, 48);
                    18n.A1B(fbUserSession, r12, r6, r11);
                    csz.A0k(r14);
                    c3616Lvx = new C3574LvH();
                    c3616Lvx.A00 = fbUserSession;
                    c3616Lvx.A06 = r12;
                    c3616Lvx.A07 = r6;
                    c3616Lvx.A03 = r11;
                    c3616Lvx.A08 = list;
                    c3616Lvx.A09 = l8wA03;
                    c3616Lvx.A05 = hvi;
                    c3616Lvx.A02 = r14;
                    c3616Lvx.A0D = z4;
                    c3616Lvx.A0B = z5;
                    c3616Lvx.A01 = r5;
                    c3616Lvx.A0A = z6;
                    c3616Lvx.A04 = null;
                    c3616Lvx.A0C = z;
                } else {
                    FbUserSession fbUserSession2 = this.A01;
                    66S r10 = this.A09;
                    1PX r15 = this.A03;
                    int i = this.A00;
                    Function0 function1 = this.A0D;
                    Integer num = this.A0A;
                    boolean z7 = this.A0I;
                    boolean z8 = this.A0H;
                    List list2 = this.A0B;
                    C2517LdS c2517LdS = this.A05;
                    if (z) {
                        if (c2517LdS != null) {
                            EnumC4065MAk enumC4065MAk = c2517LdS.A02;
                            EnumC4065MAk enumC4065MAk2 = c2517LdS.A03;
                            5nA r3 = c2517LdS.A00;
                            csz.A0q(enumC4065MAk, 0);
                            csz.A0q(enumC4065MAk2, 1);
                            csz.A0q(r3, 2);
                            c2517LdS = new C2517LdS(r3, enumC4065MAk, enumC4065MAk2, true);
                        } else {
                            c2517LdS = null;
                        }
                    }
                    Function0 function2 = this.A0E;
                    1PX r4 = this.A02;
                    boolean z9 = this.A0G;
                    AbstractC1602L6v.A19(0, 2, fbUserSession2, r10, r15);
                    csz.A0q(list2, 12);
                    c3616Lvx = new C3616Lvx();
                    c3616Lvx.A01 = fbUserSession2;
                    c3616Lvx.A07 = r12;
                    c3616Lvx.A08 = r10;
                    c3616Lvx.A04 = r11;
                    c3616Lvx.A06 = hvi;
                    c3616Lvx.A03 = r15;
                    c3616Lvx.A00 = i;
                    c3616Lvx.A0D = function0;
                    c3616Lvx.A0B = function1;
                    c3616Lvx.A09 = num;
                    c3616Lvx.A0H = z7;
                    c3616Lvx.A0G = z8;
                    c3616Lvx.A0A = list2;
                    c3616Lvx.A0E = function1A02;
                    c3616Lvx.A05 = c2517LdS;
                    c3616Lvx.A0C = function2;
                    c3616Lvx.A02 = r4;
                    c3616Lvx.A0F = z9;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3616Lvx;
            } catch (Throwable th) {
                r28.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r28.A07();
            throw th2;
        }
    }
}
