package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: X.LvU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3587LvU extends 1NX {
    public final ME8 A00;
    public final List A01;
    public final float A02;
    public final 1js A03;
    public final 1js A04;

    public C3587LvU(1js r1, 1js r2, ME8 me8, List list, float f) {
        csz.A0n(list);
        this.A01 = list;
        this.A00 = me8;
        this.A03 = r1;
        this.A04 = r2;
        this.A02 = f;
    }

    public static final List A03(List list, int i) {
        ArrayList arrayListA10;
        if (list.size() <= i) {
            arrayListA10 = 39B.A02(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA10.add(Float.valueOf(1Zw.A02(18k.A02(it.next()))));
            }
        } else {
            arrayListA10 = 001.A10(i);
            int i2 = 0;
            while (i2 < i) {
                int size = (list.size() * i2) / i;
                i2++;
                List listSubList = list.subList(size, Math.max(size + 1, (list.size() * i2) / i));
                csz.A0n(listSubList);
                Iterator it2 = listSubList.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                float fA02 = 18k.A02(it2.next());
                while (it2.hasNext()) {
                    fA02 = Math.max(fA02, 18k.A02(it2.next()));
                }
                arrayListA10.add(Float.valueOf(1Zw.A02(fA02)));
            }
        }
        return arrayListA10;
    }

    public static final List A04(List list, int i) {
        csz.A0n(list);
        int i2 = 0;
        if (list.isEmpty()) {
            ArrayList arrayListA10 = 001.A10(i);
            while (i2 < i) {
                arrayListA10.add(Float.valueOf(0.0f));
                i2++;
            }
            return arrayListA10;
        }
        if (list.size() >= i) {
            return A03(list, i);
        }
        ArrayList arrayListA11 = 001.A10(i);
        while (i2 < i) {
            arrayListA11.add(Float.valueOf(1Zw.A02(18k.A02(list.get((list.size() * i2) / i)))));
            i2++;
        }
        return arrayListA11;
    }

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        r22.A09(-2034740271, 0);
        try {
            1js r1 = this.A03;
            1PS r3 = r22.A0D;
            int iA03 = AbstractC5343Mmn.A03(r1, r3, r22);
            r22.A09(-2034740270, 0);
            int iA04 = AbstractC5343Mmn.A04(this.A04, r3, r22);
            float f = this.A02;
            List list = this.A01;
            int iA05 = AbstractC1600L6t.A05(1Zw.A02(f) * list.size());
            Context context = r3.A0B;
            float fA00 = 18m.A00(context);
            boolean zA0q = 002.A0q(18l.A09(context).getLayoutDirection(), 1);
            r22.A09(-2034740269, 0);
            ME8 me8 = this.A00;
            LA5 la5 = (LA5) 2Gp.A00(r22, new NLA(this, fA00, iA05, iA03, iA04, zA0q), new Object[]{list, me8, Integer.valueOf(iA03), Integer.valueOf(iA04), Integer.valueOf(iA05), Float.valueOf(fA00), Boolean.valueOf(zA0q)});
            20X r4 = Fv3.A0R(r22);
            int size = list.size();
            float f2 = size * me8.barWidthDp;
            int i = size - 1;
            if (i < 0) {
                i = 0;
            }
            return new 2IP(20Y.A02(la5, Fv6.A0J(Fv5.A0P(r4, f2 + (i * me8.barGapDp)), me8.maxBarHeightDp)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
