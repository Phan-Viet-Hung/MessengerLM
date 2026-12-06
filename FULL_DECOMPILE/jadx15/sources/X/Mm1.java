package X;

import android.content.Context;
import android.content.res.Resources;
import java.util.AbstractMap;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mm1 {
    public static final Mm1 A00 = new Mm1();
    public static final ThreadLocal A01 = ThreadLocal.withInitial(NCO.A00);

    public static final 2qc A00(Context context) {
        Locale localeB0k = new 1DG().B0k();
        Object obj = A01.get();
        if (obj == null) {
            throw 001.A0P();
        }
        AbstractMap abstractMap = (AbstractMap) obj;
        Object obj2 = abstractMap.get(localeB0k);
        Object obj3 = obj2;
        if (obj2 == null) {
            Context applicationContext = context.getApplicationContext();
            2qc r2 = new 2qc();
            r2.A00 = new 2qd(applicationContext, localeB0k);
            2qc.A00(applicationContext, r2, localeB0k);
            abstractMap.put(localeB0k, r2);
            obj3 = r2;
        }
        return (2qc) obj3;
    }

    public static final String A01(Resources resources, long j) {
        int i;
        long j2;
        String string;
        if (j < 0) {
            j = -j;
        }
        long j3 = 60;
        if (j < 60) {
            string = resources.getString(2132019201);
        } else {
            long j4 = 3600;
            if (j >= 3600) {
                j3 = 86400;
                if (j < 86400) {
                    i = 2132019198;
                } else {
                    j4 = 604800;
                    i = 2132019202;
                    i = j < 604800 ? 2132019197 : 2132019200;
                    string = resources.getString(i, 001.A1Y((int) j2));
                }
                j2 = j / j4;
                string = resources.getString(i, 001.A1Y((int) j2));
            }
            j2 = j / j3;
            string = resources.getString(i, 001.A1Y((int) j2));
        }
        csz.A0a(string);
        return string;
    }

    public static final String A02(Resources resources, Long l) {
        int i;
        Object[] objArrA1Z;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        if (jLongValue < 60) {
            return null;
        }
        long j = jLongValue / 86400;
        if (j >= 1) {
            i = 2132019197;
            objArrA1Z = 001.A1Y((int) j);
        } else {
            long j2 = jLongValue / 3600;
            i = 2132019199;
            objArrA1Z = 001.A1Z(Integer.valueOf((int) j2), (int) ((jLongValue / 60) - TimeUnit.HOURS.toMinutes(j2)));
        }
        return resources.getString(i, objArrA1Z);
    }

    public final String A03(Context context, long j) {
        String strA1C;
        csz.A0n(context);
        try {
            strA1C = A00(context).A07().format(Dhi.A0q(j));
        } catch (Throwable th) {
            strA1C = 4HW.A1C(th);
        }
        if (strA1C instanceof 04K) {
            strA1C = "";
        }
        return strA1C;
    }

    public final String A04(Context context, long j, long j2) {
        String strA1C;
        String strA1C2;
        csz.A0q(context, 0);
        try {
            strA1C = A00(context).A06().format(Dhi.A0q(j2));
        } catch (Throwable th) {
            strA1C = 4HW.A1C(th);
        }
        if (strA1C instanceof 04K) {
            strA1C = "";
        }
        String str = strA1C;
        Calendar calendar = Calendar.getInstance();
        long j3 = j2 * 1000;
        calendar.setTimeInMillis(j3);
        int i = calendar.get(1);
        calendar.setTimeInMillis(j * 1000);
        if (i == calendar.get(1)) {
            return str;
        }
        try {
            strA1C2 = AbstractC1604L6x.A0k("yy", new 1DG().B0k(), j3);
        } catch (Throwable th2) {
            strA1C2 = 4HW.A1C(th2);
        }
        if (strA1C2 instanceof 04K) {
            strA1C2 = "";
        }
        String strA0z = 4HW.A0z(context.getResources(), str, strA1C2, 2132019196);
        csz.A0a(strA0z);
        return strA0z;
    }
}
