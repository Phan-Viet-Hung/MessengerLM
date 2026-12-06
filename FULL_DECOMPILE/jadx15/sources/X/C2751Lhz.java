package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lhz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2751Lhz extends 1NX {
    public FbUserSession A00;
    public Vln A01;
    public 9Ae A02;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public 1Jx render(2Gk r13) {
        int i;
        int i2;
        boolean z;
        String string;
        2LP r2;
        csz.A0q(r13, 0);
        Vln vln = this.A01;
        9Ae r4 = this.A02;
        Uut uutA04 = Ssq.A04(vln, r4, 53);
        String string2 = vln.getString(54);
        if (string2 == null || string2.length() == 0) {
            throw 001.A0O("The button style was not specified");
        }
        switch (string2.hashCode()) {
            case -1607815396:
                if (string2.equals("FLAT_PRIMARY")) {
                    i = 1024;
                    break;
                }
                throw 0SF.A06("Unsupported button style = ", string2);
            case -1011445051:
                if (string2.equals("OUTLINE_PRIMARY")) {
                    i = 4096;
                    break;
                }
                throw 0SF.A06("Unsupported button style = ", string2);
            case -311440009:
                if (string2.equals("OUTLINE_SECONDARY")) {
                    i = 8192;
                    break;
                }
                throw 0SF.A06("Unsupported button style = ", string2);
            case 1618520492:
                if (string2.equals("OUTLINE_WHITE")) {
                    i = 16384;
                    break;
                }
                throw 0SF.A06("Unsupported button style = ", string2);
            case 2073796962:
                if (string2.equals("FILLED")) {
                    i = 256;
                    break;
                }
                throw 0SF.A06("Unsupported button style = ", string2);
            case 2102276110:
                if (string2.equals("FLAT_SECONDARY")) {
                    i = 2048;
                    break;
                }
                throw 0SF.A06("Unsupported button style = ", string2);
            default:
                throw 0SF.A06("Unsupported button style = ", string2);
        }
        String string3 = vln.getString(58);
        if (string3 == null || string3.length() == 0) {
            throw 001.A0O("The button size was not specified");
        }
        int iHashCode = string3.hashCode();
        if (iHashCode == -2024701067) {
            if (string3.equals("MEDIUM")) {
                i2 = 2;
                int i3 = i | i2;
                String string4 = vln.getString(57);
                z = vln.getBoolean(55, true);
                Drawable drawableA00 = C4868Mcz.A00(r13.A0D, vln, r4, 56);
                string = vln.getString(33);
                Typeface typeface = C3404LsW.A07;
                FbUserSession fbUserSession = this.A00;
                if (z) {
                    r2 = new 2LP((1PS) null, (Function0) null, L89.A00(uutA04, this, r13, 16));
                } else {
                    r2 = null;
                }
                1Rt r0 = 20Y.A0e(1Rt.A02, z);
                if (uutA04 == null) {
                    string = null;
                }
                1Rt r1 = 20Y.A0R(r0, string);
                csz.A0q(fbUserSession, 0);
                C3404LsW c3404LsW = new C3404LsW();
                c3404LsW.A02 = fbUserSession;
                c3404LsW.A00 = i3;
                c3404LsW.A05 = string4;
                c3404LsW.A01 = drawableA00;
                c3404LsW.A06 = true;
                c3404LsW.A03 = r2;
                c3404LsW.A04 = r1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3404LsW, (02y[]) null, Fv9.A1b());
            }
            throw 0SF.A06("Unsupported button size = ", string3);
        }
        if (iHashCode == 72205083) {
            if (string3.equals("LARGE")) {
                i2 = 4;
                int i4 = i | i2;
                String string5 = vln.getString(57);
                z = vln.getBoolean(55, true);
                Drawable drawableA01 = C4868Mcz.A00(r13.A0D, vln, r4, 56);
                string = vln.getString(33);
                Typeface typeface2 = C3404LsW.A07;
                FbUserSession fbUserSession2 = this.A00;
                if (z) {
                    r2 = new 2LP((1PS) null, (Function0) null, L89.A00(uutA04, this, r13, 16));
                } else {
                    r2 = null;
                }
                1Rt r3 = 20Y.A0e(1Rt.A02, z);
                if (uutA04 == null) {
                    string = null;
                }
                1Rt r5 = 20Y.A0R(r3, string);
                csz.A0q(fbUserSession2, 0);
                C3404LsW c3404LsW2 = new C3404LsW();
                c3404LsW2.A02 = fbUserSession2;
                c3404LsW2.A00 = i4;
                c3404LsW2.A05 = string5;
                c3404LsW2.A01 = drawableA01;
                c3404LsW2.A06 = true;
                c3404LsW2.A03 = r2;
                c3404LsW2.A04 = r5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3404LsW2, (02y[]) null, Fv9.A1b());
            }
            throw 0SF.A06("Unsupported button size = ", string3);
        }
        if (iHashCode == 79011047 && string3.equals("SMALL")) {
            i2 = 1;
            int i5 = i | i2;
            String string6 = vln.getString(57);
            z = vln.getBoolean(55, true);
            Drawable drawableA02 = C4868Mcz.A00(r13.A0D, vln, r4, 56);
            string = vln.getString(33);
            Typeface typeface3 = C3404LsW.A07;
            FbUserSession fbUserSession3 = this.A00;
            if (z) {
                r2 = new 2LP((1PS) null, (Function0) null, L89.A00(uutA04, this, r13, 16));
            } else {
                r2 = null;
            }
            1Rt r6 = 20Y.A0e(1Rt.A02, z);
            if (uutA04 == null) {
                string = null;
            }
            1Rt r7 = 20Y.A0R(r6, string);
            csz.A0q(fbUserSession3, 0);
            C3404LsW c3404LsW3 = new C3404LsW();
            c3404LsW3.A02 = fbUserSession3;
            c3404LsW3.A00 = i5;
            c3404LsW3.A05 = string6;
            c3404LsW3.A01 = drawableA02;
            c3404LsW3.A06 = true;
            c3404LsW3.A03 = r2;
            c3404LsW3.A04 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return Fv3.A0Y(c3404LsW3, (02y[]) null, Fv9.A1b());
        }
        throw 0SF.A06("Unsupported button size = ", string3);
    }
}
