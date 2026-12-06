package X;

import android.R;
import com.facebook.quicklog.QuickEventImpl;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZM {
    public java.util.Map A00;

    public static final String A00(17O r5) {
        String str;
        StringBuilder sbA0v;
        17C r2 = ((QuickEventImpl) r5).A0U;
        boolean zEquals = "true".equals(r2.A0Q("is_warion"));
        String strA0Q = r2.A0Q(7Bq.A00(36));
        String strA0Q2 = r2.A0Q(7Bq.A00(549));
        if (!zEquals) {
            if ("video_home".equals(strA0Q) && "feed".equals(strA0Q2)) {
                return "Watch Feed";
            }
            str = "Watch ";
            if (strA0Q2 != null && strA0Q2.startsWith("topic")) {
                sbA0v = 001.A0v("Watch ");
            }
            return 001.A0j(strA0Q2, sbA0v);
        }
        str = "Warion ";
        sbA0v = 001.A0w(str, strA0Q);
        sbA0v.append(":");
        return 001.A0j(strA0Q2, sbA0v);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x011d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    public final MZM A01(17O r12, boolean z) {
        String strA0y;
        StringBuilder sbA0u;
        String strA0Q;
        QuickEventImpl quickEventImpl;
        int iBYY;
        String str;
        StringBuilder sbA0u2;
        String strA00;
        String strA0j;
        java.util.Map map = this.A00;
        QuickEventImpl quickEventImpl2 = (QuickEventImpl) r12;
        Integer numValueOf = Integer.valueOf(quickEventImpl2.A04);
        MM6 mm6 = new MM6();
        mm6.A00 = r12;
        mm6.A03 = z;
        switch (r12.getMarkerId()) {
            case 1900577:
                String strA0Q2 = quickEventImpl2.A0U.A0Q(Fv2.A00(113));
                if ("arltw_related_videos".equals(strA0Q2)) {
                    strA0y = "Warion Chaining TTRC";
                } else if ("arltw".equals(strA0Q2)) {
                    strA0y = "Watch Feed ARLTW TTRC";
                } else {
                    strA0y = "Watch Feed TTRC";
                }
                break;
            case 10223620:
                sbA0u = 001.A0u(A00(r12));
                strA0Q = " Tail Load";
                strA0y = 001.A0j(strA0Q, sbA0u);
                break;
            case 10223627:
                sbA0u = 001.A0w("Watch Topic ", quickEventImpl2.A0U.A0Q("topic"));
                strA0Q = " TTRC";
                strA0y = 001.A0j(strA0Q, sbA0u);
                break;
            case 10223633:
                strA0y = "Warion Transition";
                break;
            case 10223634:
                strA0y = 0SF.A0y(A00(r12), " Head Load (", quickEventImpl2.A0U.A0Q("fetch_reason"), ")");
                break;
            case 10236297:
                strA0Q = quickEventImpl2.A0U.A0Q(000.A00(309));
                sbA0u = 001.A0v("UDD Initial Load ");
                strA0y = 001.A0j(strA0Q, sbA0u);
                break;
            case R.raw.fallback_categories:
                sbA0u = 001.A0u(A00(r12));
                strA0Q = " Spinner";
                strA0y = 001.A0j(strA0Q, sbA0u);
                break;
            default:
                strA0y = AbstractC5345Mmp.A00(r12.getMarkerId());
                break;
        }
        mm6.A02 = strA0y;
        boolean z2 = mm6.A03;
        if (!z2) {
            QuickEventImpl quickEventImpl3 = mm6.A00;
            if (quickEventImpl3.A05 == 0) {
                String str2 = null;
                long j = quickEventImpl3.A07 / 1000000;
                0CR r8 = quickEventImpl3.A0B;
                if (r8 != null) {
                    int i = r8.A01;
                    for (int i2 = 0; i2 < i; i2++) {
                        j = r8.A03[i2] / 1000000;
                        str2 = r8.A06[i2];
                        if (str2 == null) {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        strA00 = iNY.A00(j);
                        sbA0u2 = 001.A0t(str2, "Last point: ");
                        sbA0u2.append(" ");
                        strA0j = 001.A0j(strA00, sbA0u2);
                    }
                }
                strA0j = null;
            } else if (z2) {
                strA0j = "Dropped";
            } else {
                quickEventImpl = mm6.A00;
                if (quickEventImpl.getMarkerId() == 10223634) {
                    quickEventImpl.A0U.A0Q("fetch_reason");
                }
                iBYY = quickEventImpl.BYY();
                if (iBYY <= 500) {
                    str = "Fluid";
                } else if (iBYY <= 1000) {
                    str = "Responsive";
                } else if (iBYY <= 2000) {
                    str = "Contingent";
                } else if (iBYY <= 3000) {
                    str = "Slow";
                } else {
                    str = "Outlier";
                }
                String strA01 = 08N.A00(quickEventImpl.A0K);
                sbA0u2 = 001.A0u(str);
                sbA0u2.append(" (");
                sbA0u2.append(strA01);
                strA00 = ")";
                strA0j = 001.A0j(strA00, sbA0u2);
            }
        } else if (z2) {
            strA0j = "Dropped";
        } else {
            quickEventImpl = mm6.A00;
            if (quickEventImpl.getMarkerId() == 10223634) {
                quickEventImpl.A0U.A0Q("fetch_reason");
            }
            iBYY = quickEventImpl.BYY();
            if (iBYY <= 500) {
                str = "Fluid";
            } else if (iBYY <= 1000) {
                str = "Responsive";
            } else if (iBYY <= 2000) {
                str = "Contingent";
            } else if (iBYY <= 3000) {
                str = "Slow";
            } else {
                str = "Outlier";
            }
            String strA02 = 08N.A00(quickEventImpl.A0K);
            sbA0u2 = 001.A0u(str);
            sbA0u2.append(" (");
            sbA0u2.append(strA02);
            strA00 = ")";
            strA0j = 001.A0j(strA00, sbA0u2);
        }
        mm6.A01 = strA0j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        java.util.Map mapA0o = Dhh.A0o(numValueOf, mm6, map);
        csz.A0n(mapA0o);
        MZM mzm = new MZM();
        mzm.A00 = mapA0o;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mzm;
    }
}
