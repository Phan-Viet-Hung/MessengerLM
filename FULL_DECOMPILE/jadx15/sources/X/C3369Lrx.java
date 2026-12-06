package X;

import android.graphics.drawable.GradientDrawable;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lrx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3369Lrx extends 1NX {
    public static final long A05;
    public static final long A06;
    public static final long A09;
    public static final long A0A;
    public static final Y8J A0B;
    public static final List A0C;
    public 1Rt A00;
    public C5305Mm2 A01;
    public List A02;
    public Function1 A03;
    public boolean A04;
    public static final long A08 = 2J6.A0A();
    public static final long A07 = 2J6.A0I();

    static {
        long jA0G = 2J6.A0G();
        A09 = jA0G;
        A0A = 2J6.A09();
        A06 = jA0G;
        A05 = 2J6.A0d(1);
        A0C = Arrays.asList(Fv6.A0u(120), Fv6.A0u(90), Fv6.A0u(110));
        A0B = AbstractC1601L6u.A0m();
    }

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        r6.A09(-219786601, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r6, C6563NMl.A03(r6, 93), new Object[0]);
            r6.A09(-219786600, 0);
            float[] fArr = (float[]) 2Gp.A00(r6, C6563NMl.A03(r6, 94), new Object[0]);
            r6.A07();
            if (!this.A02.isEmpty() || this.A04) {
                return AP1.A02(r6, this.A00, new C6605NOc(4, gradientDrawableA09, this, fArr), AbstractC1600L6t.A0D());
            }
            return null;
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
