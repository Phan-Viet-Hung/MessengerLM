package X;

import android.graphics.Typeface;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lh4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2694Lh4 extends 1NX {
    public Long A00;
    public Long A01;

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    public 1Jx render(2Gk r23) {
        String strA02;
        csz.A0q(r23, 0);
        r23.A09(-258339525, 0);
        try {
            Integer num = 0Rv.A0u;
            InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) AbstractC1601L6u.A0y(r23, AbstractC4595MVu.A01);
            if (interfaceC6749NTt == null) {
                interfaceC6749NTt = C6001MzB.A00;
            }
            r23.A08(1796909132);
            try {
                C4407MOi c4407MOiG5m = interfaceC6749NTt.G5m(r23, num);
                r23.A07();
                r23.A07();
                Typeface typeface = c4407MOiG5m.A02;
                Long l = this.A01;
                long jLongValue = l != null ? l.longValue() : 002.A08();
                Long l2 = this.A00;
                String str = null;
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    if (jLongValue2 > 0) {
                        long j = jLongValue2 - jLongValue;
                        Long lValueOf = Long.valueOf(j);
                        long j2 = j / 86400;
                        if (j2 >= 1) {
                            strA02 = Fv8.A11(r23, (int) j2, 2131886106);
                        } else {
                            Mm1 mm1 = Mm1.A00;
                            strA02 = Mm1.A02(Fv7.A08(r23), lValueOf);
                        }
                        String strA04 = Mm1.A00.A04(r23.A0D.A0B, jLongValue, l2.longValue());
                        if (strA04 != null && strA04.length() > 0) {
                            str = strA04;
                        }
                    } else {
                        strA02 = null;
                    }
                } else {
                    strA02 = null;
                }
                r23.A09(-258339524, 0);
                CharSequence charSequence = (CharSequence) 2Gp.A00(r23, new Hi7(typeface, r23, this, strA02, str, 5), new Object[]{strA02, str, typeface});
                r23.A07();
                if (charSequence == null) {
                    return AbstractC1600L6t.A0P();
                }
                20X r1 = 1Rt.A02;
                1Rt r3 = 2H1.A0U(r1, Fv8.A0o());
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(AbstractC5293Mln.A04(r1, charSequence, 0Rv.A0Y));
                return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r23.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r23.A07();
            throw th2;
        }
    }
}
