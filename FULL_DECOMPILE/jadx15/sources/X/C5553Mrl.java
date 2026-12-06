package X;

import android.graphics.Color;
import android.view.View;
import com.facebook.quicklog.QuickEventImpl;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: X.Mrl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5553Mrl implements 4G6 {
    public static final MY1 A05 = new MY1("QPL", "QPL Events", -1);
    public final 19I A00 = 19H.A00(131394);
    public final 19I A01 = 19H.A00(16479);
    public volatile Integer A02 = 0Rv.A00;
    public volatile Pattern A03;
    public volatile boolean A04;

    private final void A00(17O r8, String str, String str2, long j) {
        if (iNX.A00(this.A03, r8.getMarkerId())) {
            String str3 = str2;
            if (str2 == null) {
                str3 = "";
            }
            if (this.A02 != 0Rv.A00) {
                if (this.A02 != 0Rv.A01) {
                    return;
                }
                Locale locale = Locale.US;
                csz.A0b(locale);
                if (!QJX.A1F(str.toLowerCase(locale), "cancel")) {
                    String lowerCase = str3.toLowerCase(locale);
                    if (!QJX.A1F(lowerCase, "fail") && !QJX.A1F(lowerCase, "cancel")) {
                        return;
                    }
                }
            }
            String strA00 = AbstractC5345Mmp.A00(r8.getMarkerId());
            LG1 lg1 = (LG1) 19I.A0F(this.A00);
            MY1 my1 = A05;
            StringBuilder sbA0u = 001.A0u(str);
            sbA0u.append(" ");
            if (str2 != null) {
                sbA0u.append(strA00);
                sbA0u.append(" ");
                sbA0u.append(str2);
            } else {
                sbA0u.append(strA00);
            }
            String string = sbA0u.toString();
            Date date = lg1.A08;
            if (j <= 0) {
                j = ((0J1) lg1.A03.DRE()).now();
            }
            date.setTime(j);
            String strA0o = lg1.A07.format(date);
            csz.A0a(strA0o);
            if (string != null) {
                strA0o = 0SF.A0o(strA0o, " ", string);
            }
            lg1.A04(my1, strA0o);
        }
    }

    public void Enu(17O r1) {
    }

    public void Eny(17O r10, int i, long j) {
        String str = r10.Amr().A06[i];
        0CS r2 = r10.Amr().A04[i];
        7Bt.A1A();
        A00(r10, "Point", 0SF.A0b(str, r2 == null ? "" : 002.A0N(" ", r2)), j / 1000000);
    }

    public void FjY(Integer num) {
        if (this.A02 != num) {
            this.A02 = num;
            if (this.A04) {
                Integer num2 = this.A02;
                Integer num3 = 0Rv.A00;
                0MK r3 = this.A00.A00;
                LG1 lg1 = (LG1) r3.get();
                if (num2 != num3) {
                    int iArgb = Color.argb(128, 255, 0, 0);
                    WeakReference weakReference = lg1.A01;
                    if (weakReference != null && weakReference.get() != null) {
                        Object obj = weakReference.get();
                        csz.A0p(obj);
                        Dhh.A14((View) obj, iArgb);
                    }
                    ((LG1) r3.get()).A07(false);
                    return;
                }
                int iArgb2 = Color.argb(128, 0, 0, 0);
                WeakReference weakReference2 = lg1.A01;
                if (weakReference2 != null && weakReference2.get() != null) {
                    Object obj2 = weakReference2.get();
                    csz.A0p(obj2);
                    Dhh.A14((View) obj2, iArgb2);
                }
                ((LG1) r3.get()).A07(true);
            }
        }
    }

    public void Flj(Pattern pattern) {
        this.A03 = pattern;
    }

    public /* synthetic */ void G2l(int i) {
    }

    public void onMarkerDrop(17O r10) {
        7Bt.A1A();
        QuickEventImpl quickEventImpl = (QuickEventImpl) r10;
        long j = quickEventImpl.A07 / 1000000;
        int iBYY = r10.BYY();
        long j2 = j + ((long) iBYY);
        short s = quickEventImpl.A0K;
        A00(r10, "Cancel", AbstractC1600L6t.A11(s != 0 ? 08N.A00(s) : null, 0SF.A0C(iBYY, "ms")), j2);
    }

    public void onMarkerRestart(17O r7) {
        7Bt.A1A();
        A00(r7, "Restart", null, -1L);
    }

    public void onMarkerStart(17O r9) {
        if (this.A04 && this.A02 == 0Rv.A00) {
            ((LG1) 19I.A0F(this.A00)).A07(true);
        }
        7Bt.A1A();
        A00(r9, "Start", null, ((QuickEventImpl) r9).A07 / 1000000);
    }

    public void onMarkerStop(17O r10) {
        7Bt.A1A();
        QuickEventImpl quickEventImpl = (QuickEventImpl) r10;
        long j = quickEventImpl.A07 / 1000000;
        int iBYY = r10.BYY();
        long j2 = j + ((long) iBYY);
        short s = quickEventImpl.A0K;
        A00(r10, "Stop ", AbstractC1600L6t.A11(s != 0 ? 08N.A00(s) : null, 0SF.A0C(iBYY, "ms")), j2);
    }

    public void setEnabled(boolean z) {
        if (this.A04 != z) {
            this.A04 = z;
            19I.A0D(this.A01).updateListenerMarkers();
            ((LG1) 19I.A0F(this.A00)).A07(z);
        }
    }
}
