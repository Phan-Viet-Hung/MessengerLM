package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MPn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4438MPn {
    public String A00;
    public Function0 A01;
    public Function1 A02;
    public C4855Mcm A03;
    public C4818McA A04;
    public MPH A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4438MPn) {
                C4438MPn c4438MPn = (C4438MPn) obj;
                if (!csz.areEqual(this.A00, c4438MPn.A00) || !csz.areEqual(this.A03, c4438MPn.A03) || !csz.areEqual(this.A04, c4438MPn.A04) || !csz.areEqual(this.A05, c4438MPn.A05) || !csz.areEqual(this.A02, c4438MPn.A02) || !csz.areEqual(this.A01, c4438MPn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, (((((((18k.A0A(this.A00) + 002.A04(this.A03)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A05)) * 31) + 18l.A04(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A00;
        C4855Mcm c4855Mcm = this.A03;
        C4818McA c4818McA = this.A04;
        MPH mph = this.A05;
        Function1 function1 = this.A02;
        Function0 function0 = this.A01;
        StringBuilder sbA0w = 001.A0w("Entry(surfaceLabel=", str);
        sbA0w.append(", dataModel=");
        sbA0w.append(c4855Mcm);
        sbA0w.append(", repositoryConfigs=");
        sbA0w.append(c4818McA);
        sbA0w.append(Fv2.A00(158));
        sbA0w.append(mph);
        sbA0w.append(", onInject=");
        sbA0w.append(function1);
        return 18n.A0U(function0, ", viewProvider=", sbA0w);
    }
}
