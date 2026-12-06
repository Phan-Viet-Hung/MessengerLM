package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: X.KNw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0017KNw implements Q6w {
    public FbUserSession A00;
    public 4pq A01;
    public Q6w A02;
    public JkS A03;

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    public ImmutableList EJU(ImmutableList immutableList) {
        Object next;
        boolean z;
        int i;
        Integer num;
        Integer num2;
        int iA00;
        csz.A0n(immutableList);
        JkS jkS = this.A03;
        4pq r7 = this.A01;
        FbUserSession fbUserSession = this.A00;
        csz.A0o(r7);
        csz.A0q(fbUserSession, 2);
        Iterator it = immutableList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((PEs) next).A00 != NgB.A0d);
        PEs pEs = (PEs) next;
        int i2 = 0;
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            z = false;
            if (pEs != null) {
                num2 = pEs.A04;
                if (num2 == null) {
                    if (z) {
                        i2 = iA00;
                    }
                } else if (z) {
                    i2 = iA00;
                }
            }
        } else {
            Iterator it2 = immutableList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    if (pEs != null) {
                        num2 = pEs.A04;
                        if (num2 == null) {
                            if (z) {
                                i2 = iA00;
                            }
                        } else if (z) {
                            i2 = iA00;
                        }
                    }
                } else if (((PEs) it2.next()).A00 == NgB.A0X) {
                    z = true;
                    if (!18k.A1Y(1B2.A06(), 72344424838938877L)) {
                        if (pEs != null) {
                            num2 = pEs.A04;
                            if (num2 == null && num2.intValue() == 2) {
                                i2 = 2;
                            } else if (z && (iA00 = 4HW.A00(r7.ArJ(fbUserSession))) != 2) {
                                i2 = iA00;
                            }
                        }
                    }
                }
            }
        }
        jkS.A00 = i2;
        if (pEs != null && (num = pEs.A04) != null) {
            i = num.intValue() != 2 ? i2 : 2;
        }
        jkS.A01 = i;
        return i2 != 0 ? this.A02.EJU(immutableList) : immutableList;
    }
}
