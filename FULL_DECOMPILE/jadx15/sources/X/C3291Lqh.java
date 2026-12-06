package X;

import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lqh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3291Lqh extends 1NX {
    public final 1Rt A00;
    public final InterfaceC6692NRm A01;
    public final boolean A02;

    public C3291Lqh(1Rt r1, InterfaceC6692NRm interfaceC6692NRm, boolean z) {
        csz.A0f(interfaceC6692NRm);
        this.A00 = r1;
        this.A02 = z;
        this.A01 = interfaceC6692NRm;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r22) throws 0Up {
        float f;
        MGY mgy;
        MGY mgy2;
        1S9 r12;
        ed4 ed4Var;
        csz.A0q(r22, 0);
        r22.A09(1646706416, 0);
        try {
            MEJ mej = (MEJ) 2Gp.A00(r22, C6562NMk.A04(this, 69), new Object[]{false});
            r22.A07();
            long jA08 = AbstractC5346Mmq.A08(r22, MGW.A0m);
            InterfaceC6692NRm interfaceC6692NRm = this.A01;
            C6214N6s c6214N6s = C6214N6s.A00;
            if (csz.areEqual(interfaceC6692NRm, c6214N6s)) {
                f = 0.2f;
            } else if (csz.areEqual(interfaceC6692NRm, C6219N6x.A00)) {
                f = 0.8f;
            } else {
                if (!csz.areEqual(interfaceC6692NRm, C6218N6w.A00) && !csz.areEqual(interfaceC6692NRm, C6215N6t.A00) && !csz.areEqual(interfaceC6692NRm, C6216N6u.A00) && !csz.areEqual(interfaceC6692NRm, C6217N6v.A00)) {
                    throw 18k.A1A();
                }
                f = 1.0f;
            }
            if (csz.areEqual(interfaceC6692NRm, c6214N6s) || csz.areEqual(interfaceC6692NRm, C6215N6t.A00) || csz.areEqual(interfaceC6692NRm, C6216N6u.A00)) {
                mgy = MGY.A2u;
            } else if (csz.areEqual(interfaceC6692NRm, C6219N6x.A00)) {
                mgy = MGY.A23;
            } else {
                if (!csz.areEqual(interfaceC6692NRm, C6218N6w.A00) && !csz.areEqual(interfaceC6692NRm, C6217N6v.A00)) {
                    throw 18k.A1A();
                }
                mgy = MGY.A3c;
            }
            if (csz.areEqual(interfaceC6692NRm, c6214N6s) || csz.areEqual(interfaceC6692NRm, C6218N6w.A00)) {
                mgy2 = MGY.A22;
            } else if (csz.areEqual(interfaceC6692NRm, C6219N6x.A00)) {
                mgy2 = MGY.A21;
            } else {
                if (!csz.areEqual(interfaceC6692NRm, C6215N6t.A00) && !csz.areEqual(interfaceC6692NRm, C6216N6u.A00) && !csz.areEqual(interfaceC6692NRm, C6217N6v.A00)) {
                    throw 18k.A1A();
                }
                mgy2 = MGY.A1z;
            }
            C6215N6t c6215N6t = C6215N6t.A00;
            if (csz.areEqual(interfaceC6692NRm, c6215N6t) || csz.areEqual(interfaceC6692NRm, C6216N6u.A00)) {
                r12 = null;
                ed4Var = new ed4(09E.A04(MVZ.A00.A00.A02), ImageView.ScaleType.FIT_CENTER, Fv7.A0W(1Rt.A02), (Integer) null, 270, Integer.valueOf(AbstractC5346Mmq.A04(r22, mej, mgy2)));
            } else {
                r12 = null;
                ed4Var = new ed4((Uri) null, ImageView.ScaleType.FIT_CENTER, 20Y.A0C(Fv4.A0S(1Rt.A02, jA08), f), 2131951884, (Integer) null, Integer.valueOf(AbstractC5346Mmq.A04(r22, mej, mgy2)));
            }
            1S9 r13 = r12;
            1S9 r14 = r12;
            1S9 r17 = r12;
            1S9 r18 = r12;
            1Rt r11 = AbstractC1604L6x.A0F(r22, 20Y.A0G(2H1.A0z(20Y.A0d(this.A00, true), Fv5.A0m(), r12, r13, r14, r12, r12, r17, r18, r12), AbstractC5346Mmq.A04(r22, mej, mgy)), (csz.areEqual(interfaceC6692NRm, c6215N6t) || csz.areEqual(interfaceC6692NRm, C6216N6u.A00)) ? AbstractC5346Mmq.A07(r22, MGT.A07) : ANS.A07());
            2JS r15 = 2JS.A04;
            2JR r16 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            if (!this.A02) {
                arrayListA0z.add(new C3673Lwt(ed4Var));
                if (interfaceC6692NRm instanceof C6216N6u) {
                    arrayListA0z.add(new C3673Lwt(ed4Var));
                }
            }
            return new 2IP(r11, r12, r13, r14, r15, r16, r17, r18, arrayListA0z, false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
