package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3310Lr0 extends 1NX {
    public final Function0 A00;
    public final 1Rt A01;
    public final MigColorScheme A02;
    public final boolean A03;

    public C3310Lr0(1Rt r1, MigColorScheme migColorScheme, Function0 function0, boolean z) {
        csz.A0n(migColorScheme);
        csz.A0f(function0);
        this.A02 = migColorScheme;
        this.A03 = z;
        this.A00 = function0;
        this.A01 = r1;
    }

    public 1Jx render(2Gk r9) {
        csz.A0n(r9);
        EnumC4142MDl enumC4142MDl = this.A03 ? EnumC4142MDl.A02 : EnumC4142MDl.A03;
        MigColorScheme migColorScheme = this.A02;
        return Fv5.A0g(enumC4142MDl.iconName, 1zw.A07, 20Y.A0O(Fv4.A0V(2Jv.A09(C6614NOl.A00(Fv8.A0O(Fv4.A0S(1Rt.A02, 2J6.A0P())), this, 32), "android.widget.ImageView"), r9, enumC4142MDl.contentDescriptionRes), Fv6.A0t()).A00(this.A01), 3oJ.A00(migColorScheme), migColorScheme);
    }
}
